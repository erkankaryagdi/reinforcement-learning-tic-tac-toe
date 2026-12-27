package org.example.learning.rlearn;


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
 * "RLearner" adında bir sınıf tanımlar.
 * Bu sınıf, Q-öğrenme (Q-Learning) yöntemi kullanarak bir agentın eylem seçimini yapmasını sağlar.
 * Sınıf, bir QModel nesnesi, bir ActionSelectionStrategy nesnesi, rho ve beta değişkenleri gibi öğrenme parametrelerini içerir.
 */
public class RLearner implements Serializable, Cloneable {

    private QModel model;
    private ActionSelectionStrategy actionSelectionStrategy;
    private double rho;
    private double beta;

    public String toJson() {
        return JSON.toJSONString(this, SerializerFeature.BrowserCompatible);
    }

    public static RLearner fromJson(String json) {
        return JSON.parseObject(json, RLearner.class);
    }

    public RLearner makeCopy() {
        RLearner clone = new RLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Kopyalanacak RAgent örneğini temsil eden RAgent türünde bir nesnedir.
     *            RLearner sınıfının bir nesnenin kopyasını oluşturmak için kullanılır.
     *            'rhs' adlı RLearner nesnesinden alınan değerler, kopyalanan nesnenin değerlerine atanır.
     *            Özellikle, 'model' özelliği için 'makeCopy' metodu kullanılır,
     *            'actionSelectionStrategy' özelliği için 'clone' metodu kullanılır ve 'rho' ve 'beta' özellikleri doğrudan atanır.
     */
    public void copy(RLearner rhs) {
        model = rhs.model.makeCopy();
        actionSelectionStrategy = (ActionSelectionStrategy) ((AbstractActionSelectionStrategy) rhs.actionSelectionStrategy).clone();
        rho = rhs.rho;
        beta = rhs.beta;
    }

    /**
     * @param obj Karşılaştırma yapılacak Object türünde bir nesnedir.
     * @return RLearner sınıfının "equals" metodunun override edilmiş hali olup, verilen bir objenin RLearner sınıfından olup olmadığını
     * RLearner sınıfındaki özelliklerin (model, actionSelectionStrategy, rho, beta) eşitliğini kontrol eder.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof RLearner) {
            RLearner rhs = (RLearner) obj;
            if (!model.equals(rhs.model)) return false;
            if (!actionSelectionStrategy.equals(rhs.actionSelectionStrategy)) return false;
            if (rho != rhs.rho) return false;
            return beta == rhs.beta;
        }
        return false;
    }

    public RLearner() {

    }

    /**
     * @return sınıfın "rho" değişkeninin değerini döndürür.
     */
    public double getRho() {
        return rho;
    }

    /**
     * @param rho Ondalık sayıdır ve ödül tahmin faktörünü temsil eder.
     *            sınıfın "rho" ve "beta" değişkenlerinin atama işlemlerini yapmaktadır.
     *            "setRho" metodu ile "rho" değişkenine verilen değer atanır.
     *            "getBeta" metodu ile "beta" değişkeninin değeri döndürülür.
     *            "setBeta" metodu ile "beta" değişkenine verilen değer atanır.
     */
    public void setRho(double rho) {
        this.rho = rho;
    }

    public double getBeta() {
        return beta;
    }

    public void setBeta(double beta) {
        this.beta = beta;
    }

    /**
     * @return sınıfın "model" değişkenini döndürür.
     */
    public QModel getModel() {
        return model;

    }

    /**
     * @param model Bir QModel örneğini temsil eder.
     *              "model" ve "actionSelectionStrategy" değişkenlerinin atama ve seri hale getirme/deseri hale getirme işlemlerini yapmaktadır.
     */
    public void setModel(QModel model) {
        this.model = model;
    }

    public String getActionSelection() {
        return ActionSelectionStrategyFactory.serialize(actionSelectionStrategy);
    }

    public void setActionSelection(String conf) {
        this.actionSelectionStrategy = ActionSelectionStrategyFactory.deserialize(conf);
    }

    /**
     * @param stateCount  Tamsayıdır ve durum (state) sayısını temsil eder.
     * @param actionCount Tamsayıdır ve eylem (action) sayısını temsil eder
     *                    stateCount ve actionCount değerleriyle çağrıldığında, kurulum için bu değerleri kullanır.
     *                    Ayrıca varsayılan değerleri (alpha=0.1, beta=0.1, rho=0.7, initial_Q=0.1) kullanarak QModel ve EpsilonGreedyActionSelectionStrategy nesnelerini oluşturur.
     */
    public RLearner(int stateCount, int actionCount) {
        this(stateCount, actionCount, 0.1, 0.1, 0.7, 0.1);
    }

    /**
     * @param state_count  RLearner sınıfının başlatılacağı durum sayısını belirtir.
     * @param action_count RLearner sınıfında kullanılacak aksiyonların sayısını belirtir.
     * @param alpha        Öğrenme hızını (learning rate) belirtir.
     * @param beta         Keşif ve sömürme arasındaki dengeyi kontrol eden bir parametredir.
     * @param rho          Gelecekteki ödüllerin indirim faktörünü belirtir.
     * @param initial_Q    Başlangıçta tüm durum-aksiyon çiftleri için tahmin edilen değeri belirtir.
     *                     state_count, action_count, alpha, beta, rho ve initial_Q adlı parametreleri alır.
     *                     Bu parametreler ile QModel nesnesi oluşturulur ve alpha değeri ayarlanır.
     *                     Ayrıca, rho ve beta değerleri sınıfın özelliklerine atanır.
     *                     En son olarak, actionSelectionStrategy özelliğine EpsilonGreedyActionSelectionStrategy adlı bir nesne atanır.
     */
    public RLearner(int state_count, int action_count, double alpha, double beta, double rho, double initial_Q) {
        model = new QModel(state_count, action_count, initial_Q);
        model.setAlpha(alpha);

        this.rho = rho;
        this.beta = beta;

        actionSelectionStrategy = new EpsilonGreedyActionSelectionStrategy();
    }

    /**
     * @param stateId        Belirli bir durumun benzersiz bir kimliğini temsil eder.
     * @param actionsAtState Verilen durumda gerçekleştirilebilecek aksiyon kümesini temsil eder.
     * @return (stateId) için mümkün olan eylemler arasından Q değeri en yüksek olan eylemi seçer ve o eylemin Q değerini döndürür.
     * Bu fonksiyon, "model" nesnesinden "actionWithMaxQAtState" metodunu kullanarak bu işlemi gerçekleştirir.
     */
    private double maxQAtState(int stateId, Set<Integer> actionsAtState) {
        IndexValue iv = model.actionWithMaxQAtState(stateId, actionsAtState);
        double maxQ = iv.getValue();
        return maxQ;
    }

    /**
     * @param currentState         Mevcut durumu temsil eder.
     * @param actionTaken          Mevcut durumda gerçekleştirilen aksiyonu temsil eder.
     * @param newState             Bir sonraki durumu temsil eder.
     * @param actionsAtNextStateId Bir sonraki durumda gerçekleştirilebilecek aksiyon kümesini temsil eder.
     * @param immediate_reward     Mevcut durum ve gerçekleştirilen aksiyon sonucunda elde edilen anlık ödülü temsil eder.
     *                             Q-Learning algoritmasının güncelleme adımını gerçekleştirir.
     *                             Bu adımda, mevcut durumdaki eylemlerin Q değerleri güncellenir.
     *                             Öncelikle, mevcut durum ve seçilen eylem için eski Q değeri alınır.
     *                             Daha sonra öğrenme hızı (alpha), yeni durumdaki en yüksek Q değeri (maxQ), rho (belli bir sabit değer) ve anlık ödül kullanılarak yeni Q değeri hesaplanır.
     */
    public void update(int currentState, int actionTaken, int newState, Set<Integer> actionsAtNextStateId, double immediate_reward) {
        double oldQ = model.getQ(currentState, actionTaken);

        double alpha = model.getAlpha(currentState, actionTaken); // learning rate;

        double maxQ = maxQAtState(newState, actionsAtNextStateId);

        double newQ = oldQ + alpha * (immediate_reward - rho + maxQ - oldQ);

        double maxQAtCurrentState = maxQAtState(currentState, null);
        if (newQ == maxQAtCurrentState) {
            rho = rho + beta * (immediate_reward - rho + maxQ - maxQAtCurrentState);
        }

        model.setQ(currentState, actionTaken, newQ);
    }

    /**
     * @param stateId        Belirli bir durumun benzersiz bir kimliğini temsil eder.
     * @param actionsAtState Verilen durumda gerçekleştirilebilecek aksiyon kümesini temsil eder.
     * @return Eylem seçme stratejisi kullanarak, belirtilen durum kimliği ve durumda mevcut olan eylemler kümesi için en uygun eylemi seçmenizi sağlar.
     */
    public IndexValue selectAction(int stateId, Set<Integer> actionsAtState) {
        return actionSelectionStrategy.selectAction(stateId, model, actionsAtState);
    }
}
