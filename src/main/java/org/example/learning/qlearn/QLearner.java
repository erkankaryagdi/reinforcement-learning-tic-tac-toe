package org.example.learning.qlearn;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.example.actionselection.AbstractActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategyFactory;
import org.example.actionselection.EpsilonGreedyActionSelectionStrategy;
import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Set;

/**
 * @author erkankaryagdı
 * Q-Learning algoritmasını kullanan bir QLearner sınıfını tanımlar.
 * Q-Learning, bir öğrenme algoritmasıdır ve makine öğrenimi için kullanılır.
 * Bu kod, bir QModel sınıfından oluşan bir modeli ve bir ActionSelectionStrategy sınıfından oluşan bir actionSelectionStrategy değişkenini içerir.
 * Bu sınıf, Q-Learning algoritmasını uygulamak için gerekli olan selectAction, update gibi metodları içerir.
 */

public class QLearner implements Serializable, Cloneable {
    protected QModel model;

    private ActionSelectionStrategy actionSelectionStrategy = new EpsilonGreedyActionSelectionStrategy();

    /**
     * @return Q ogrenme modelinin kopyasini olusturur.
     * QLearner sınıfının bir nesnesinin kopyasını oluşturmak için kullanılır.
     * Bu yöntem, QLearner sınıfından bir nesnenin kopyasını oluşturur ve bu kopyayı geri döndürür.
     */
    public QLearner makeCopy() {
        QLearner clone = new QLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @return QLearner sınıfının nesnelerini JSON formatına dönüştürür ve dönüştürülmüş veriyi bir dize olarak döndürür.
     */
    public String toJson() {
        return JSON.toJSONString(this, SerializerFeature.BrowserCompatible);
    }

    public static QLearner fromJson(String json) {
        return JSON.parseObject(json, QLearner.class);
    }

    /**
     * @param rhs QLearner tipinde bir nesnedir ve kopyalanacak QAgent'ın kaynağıdır.
     *            QLearner nesnesinin (rhs) değerlerini kopyalamak için kullanılıyor.
     *            İçerisinde yer alan model ve actionSelectionStrategy değişkenleri kopyalanıyor ve kopyalanmış nesne geri döndürülüyor.
     */
    public void copy(QLearner rhs) {
        model = rhs.model.makeCopy();
        actionSelectionStrategy = (ActionSelectionStrategy) ((AbstractActionSelectionStrategy) rhs.actionSelectionStrategy).clone();
    }

    /**
     * @param obj Object tipinde bir nesnedir ve karşılaştırma yapılacak nesneyi temsil eder.
     * @return QLearner sınıfının eşitliğini kontrol etmek için bir eşitlik operatörü uygulaması sağlar.
     * 'equals()' metodu, verilen bir nesnenin (obj) QLearner sınıfına ait olduğunu ve model ve actionSelectionStrategy özellikleriyle aynı olduğunu kontrol eder.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof QLearner) {
            QLearner rhs = (QLearner) obj;
            if (!model.equals(rhs.model)) return false;
            return actionSelectionStrategy.equals(rhs.actionSelectionStrategy);
        }
        return false;
    }

    /**
     * @return QLearner sınıfının bir örneğinde saklanan QModel nesnesini döndürür.
     */
    public QModel getModel() {
        return model;
    }

    public void setModel(QModel model) {
        this.model = model;
    }

    /**
     * @return QLearner sınıfının bir örneğinde kullanılan ActionSelectionStrategy nesnesinin diziye dönüştürülmüş haliyle (getActionSelection() metodu) veya diziye dönüştürülmüş haliyle (setActionSelection(String conf) metodu) erişebilmemizi ve değiştirebilmemizi sağlar.
     */
    public String getActionSelection() {
        return ActionSelectionStrategyFactory.serialize(actionSelectionStrategy);
    }

    public void setActionSelection(String conf) {
        this.actionSelectionStrategy = ActionSelectionStrategyFactory.deserialize(conf);
    }

    public QLearner() {

    }

    /**
     * @param stateCount  Bir tamsayı değeridir ve durum sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param actionCount Bir tamsayı değeridir ve eylem sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     *                    stateCount, actionCount, 0.1, 0.7 ve 0.1 değerleriyle QLearner nesnesi oluşturur.
     *                    QModel modeli ve bir ActionSelectionStrategy actionSelectionStrategy'i alır ve bunları QLearner nesnesinin özellikleri olarak ayarlar.
     */
    public QLearner(int stateCount, int actionCount) {
        this(stateCount, actionCount, 0.1, 0.7, 0.1);
    }

    public QLearner(QModel model, ActionSelectionStrategy actionSelectionStrategy) {
        this.model = model;
        this.actionSelectionStrategy = actionSelectionStrategy;
    }

    /**
     * @param stateCount  Durum sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param actionCount Bir tamsayı değeridir ve eylem sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param alpha       Öğrenme hızını temsil eder. Bu parametre, Q değerlerinin güncellenmesinde kullanılan öğrenme hızını belirler.
     * @param gamma       İndirim faktörünü temsil eder. Bu parametre, gelecekteki ödüllerin mevcut ödüllere olan etkisini belirler.
     * @param initialQ    Başlangıç Q değerini temsil eder. Bu parametre, Q değerlerinin başlangıç değerini belirler.
     *                    Metod, durum sayısı, eylem sayısı, alpha, gamma ve başlangıç Q değerleri gibi parametreleri alır.
     *                    Bunları kullanarak yeni bir QModel ve EpsilonGreedyActionSelectionStrategy nesneleri oluşturur.
     */
    public QLearner(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        model = new QModel(stateCount, actionCount, initialQ);
        model.setAlpha(alpha);
        model.setGamma(gamma);
        actionSelectionStrategy = new EpsilonGreedyActionSelectionStrategy();
    }

    /**
     * @param stateId        Bir durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param actionsAtState Belirli bir durumda mevcut olan eylemlerin bir kümesini temsil eder.
     * @return (stateId) mevcut olan eylemler arasında (actionsAtState) Q değerlerinin en yüksek olanını bulur ve bu değeri döndürür.
     */
    protected double maxQAtState(int stateId, Set<Integer> actionsAtState) {
        IndexValue iv = model.actionWithMaxQAtState(stateId, actionsAtState);
        double maxQ = iv.getValue();
        return maxQ;
    }

    /**
     * @param stateId        Bir durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param actionsAtState Belirli bir durumda mevcut olan eylemlerin bir kümesini temsil eder.
     * @return (stateId) ve o durumda gerçekleşebilecek aksiyonların seti (actionsAtState) kullanarak, ActionSelectionStrategy sınıfından türetilmiş bir nesnenin (actionSelectionStrategy) selectAction metodunu çağırır.
     */
    public IndexValue selectAction(int stateId, Set<Integer> actionsAtState) {
        return actionSelectionStrategy.selectAction(stateId, model, actionsAtState);
    }

    /**
     * @param stateId Bir durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @return stateId) için uygun olan eylemi seçmek için kullanılır. Eylem seçimi için actionSelectionStrategy sınıfı kullanılır.
     * Eylem seçimi yaparken, durumun ID'si (stateId) ve model verileri kullanılır.
     */
    public IndexValue selectAction(int stateId) {
        return selectAction(stateId, null);
    }

    /**
     * @param stateId         Bir durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param actionId        Gerçekleştirilen eylemin benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param nextStateId     Bir sonraki durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param immediateReward Anlık ödülün bir ondalık sayı değeridir.
     *                        Q-learning algoritmasının güncelleme adımını gerçekleştirir.
     *                        Q-learning algoritması, agentin bir durumda (stateId) hangi aksiyonu (actionId) seçtiği, sonraki duruma (nextStateId) geçiş yaptığı ve bu geçişin agent için ne kadar ödül sağladığı (immediateReward) bilgilerini kullanarak, Q-matrisini günceller.
     */
    public void update(int stateId, int actionId, int nextStateId, double immediateReward) {
        update(stateId, actionId, nextStateId, null, immediateReward);
    }

    /**
     * @param stateId              Bir durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param actionId             Gerçekleştirilen eylemin benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param nextStateId          Bir sonraki durumun benzersiz kimliğini temsil eden bir tamsayı değeridir.
     * @param actionsAtNextStateId Bir sonraki durumda gerçekleştirilebilecek eylemlerin bir kümesini temsil eden Set<Integer> türünde bir nesnedir.
     * @param immediateReward      Anlık ödülün bir ondalık sayı değeridir.
     *                             Q-Learning yöntemi kullanarak bir agent'ın öğrenmesini sağlar.
     *                             Q-Learning, bir agent'ın bir durumda ne yapması gerektiğini öğrenmesi için kullanılan bir öğrenme yöntemidir.
     *                             Bu kod, agent'ın mevcut durumdaki (stateId) yaptığı eylem (actionId) ve sonrasındaki duruma (nextStateId) göre Q değerlerini günceller.
     */
    public void update(int stateId, int actionId, int nextStateId, Set<Integer> actionsAtNextStateId, double immediateReward) {

        double oldQ = model.getQ(stateId, actionId);

        double alpha = model.getAlpha(stateId, actionId);

        double gamma = model.getGamma();

        double maxQ = maxQAtState(nextStateId, actionsAtNextStateId);

        double newQ = oldQ + alpha * (immediateReward + gamma * maxQ - oldQ);

        model.setQ(stateId, actionId, newQ);
    }


}
