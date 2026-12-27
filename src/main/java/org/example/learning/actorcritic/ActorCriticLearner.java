package org.example.learning.actorcritic;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.example.actionselection.AbstractActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategyFactory;
import org.example.actionselection.GibbsSoftMaxActionSelectionStrategy;
import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Set;
import java.util.function.Function;

/**
 * @author erkankaryagdı
 * Actor-critic öğrenme algoritmasının bir uygulamasını temsil eden bir Java sınıfıdır.
 * Actor-critic öğrenme algoritmasını kullanarak, bir oyun gibi bir etkinlikte oyuncunun eylemlerini seçmek için kullanılabilir.
 */
public class ActorCriticLearner implements Serializable {
    protected QModel P;
    protected ActionSelectionStrategy actionSelectionStrategy;

    public String toJson() {
        return JSON.toJSONString(this, SerializerFeature.BrowserCompatible);
    }

    public static ActorCriticLearner fromJson(String json) {
        return JSON.parseObject(json, ActorCriticLearner.class);
    }

    /**
     * @return Kendisinin bir kopyasını oluşturarak ve başka bir actor-critic öğrenme algoritması nesnesinin özelliklerini kendi özelliklerine kopyalar.
     */
    public Object makeCopy() {
        ActorCriticLearner clone = new ActorCriticLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs parametresi, bir ActorCriticLearner nesnesini temsil eder.
     *            ActorCriticLearner nesnesinin özelliklerini başka bir ActorCriticLearner nesnesine kopyalar.
     */
    public void copy(ActorCriticLearner rhs) {
        P = rhs.P.makeCopy();
        actionSelectionStrategy = (ActionSelectionStrategy) ((AbstractActionSelectionStrategy) rhs.actionSelectionStrategy).clone();
    }

    /**
     * @param obj parametresi, bir Object türündeki nesneyi temsil eder.
     * @return ActorCriticLearner sınıfındaki "equals" metodunun override edilmiş bir versiyonudur.
     * Override edilmiş metod, iki nesnenin eşit olup olmadığını kontrol etmek için kullanılır.
     * Bu kod, iki ActorCriticLearner nesnesinin P ve actionSelection özelliklerinin eşit olup olmadığını kontrol eder.
     * Eğer iki nesnenin P ve actionSelection özellikleri eşit ise, metod true değerini döndürür, aksi takdirde false değerini döndürür.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof ActorCriticLearner) {
            ActorCriticLearner rhs = (ActorCriticLearner) obj;
            return P.equals(rhs.P) && getActionSelection().equals(rhs.getActionSelection());
        }
        return false;
    }

    /**
     * QModel sınıfını kullanarak davranış seçicisini temsil eder ve ActionSelectionStrategy sınıfını kullanarak değer öğrenicisini temsil eder.
     */
    public ActorCriticLearner() {

    }

    /**
     * @param stateCount  Durumların sayısını temsil eden bir tamsayı değeri.
     * @param actionCount Eylemlerin sayısını temsil eden bir tamsayı değeri.
     *                    ActorCriticLearner sınıfının bir constructor'ıdır.
     *                    Bu constructor, stateCount, actionCount, 1, 0.7 ve 0.01 gibi parametreleri alır.
     *                    Bu parametreler, sistemin durum sayısı, sistemin aksiyon sayısı, Gamma, Alpha ve epsilon değerlerini belirler.
     *                    Bu constructor, yapılandırıcı metodunun çağrıldığı anda yapılandırmak için kullanılır.
     */
    public ActorCriticLearner(int stateCount, int actionCount) {
        this(stateCount, actionCount, 1, 0.7, 0.01);
    }

    /**
     * @param stateId        Durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param actionsAtState Durumda mümkün olan eylemlerin kümesi.
     * @return stateId için bir eylem seçer.
     * Bu işlemi gerçekleştirmek için, kod "actionSelectionStrategy" adlı bir nesnenin "selectAction" metodunu kullanır.
     * Bu metod, verilen durum için en uygun eylemi seçer ve seçilen eylem ile ilgili bilgileri "IndexValue" tipinde bir nesne olarak döndürür.
     */
    public int selectAction(int stateId, Set<Integer> actionsAtState) {
        IndexValue iv = actionSelectionStrategy.selectAction(stateId, P, actionsAtState);
        return iv.getIndex();
    }

    /**
     * @param stateId Durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @return stateId göre bir eylem seçmenin yapılmasını sağlar.
     * Eylem seçimi yaparken, ek bir bilgiye ihtiyaç duyulmaz (null) ve seçilen eylem, selectAction(stateId, null) metodu aracılığıyla geri döndürülür.
     */
    public int selectAction(int stateId) {
        return selectAction(stateId, null);
    }

    /**
     * @param stateCount  Durumların sayısını temsil eden bir tamsayı değeri.
     * @param actionCount Eylemlerin sayısını temsil eden bir tamsayı değeri.
     * @param beta        Öğrenme hızını temsil eden bir ondalık sayı değeri.
     * @param gamma       Gelecekteki ödüllerin indirgeme faktörünü temsil eden bir ondalık sayı değeri.
     * @param initialP    Başlangıç değeri olarak kullanılan Q değerlerini temsil eden bir ondalık sayı değeri.
     *                    ActorCriticLearner sınıfının yapılandırıcı metodunu tanımlar.
     *                    Bu metod, bir QModel oluşturur, stateCount, actionCount, initialP değerleri kullanılarak, ve P değişkenine atar.
     *                    Ayrıca, beta ve gamma değerleri P değişkeni için ayarlanır ve actionSelectionStrategy değişkeni için GibbsSoftMaxActionSelectionStrategy oluşturulur.
     */
    public ActorCriticLearner(int stateCount, int actionCount, double beta, double gamma, double initialP) {
        P = new QModel(stateCount, actionCount, initialP);
        P.setAlpha(beta);
        P.setGamma(gamma);

        actionSelectionStrategy = new GibbsSoftMaxActionSelectionStrategy();
    }

    /**
     * @param currentStateId  Güncellenen durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param currentActionId Güncellenen eylemin benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param newStateId      Yeni durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param immediateReward Anlık ödül değeri olarak kullanılan ondalık sayı.
     * @param V               Bir tamsayı durum kimliği alıp ondalık bir değer döndüren bir Function nesnesi.
     *                        geçerli durumun (currentStateId), geçerli aksiyonun (currentActionId), yeni durumun (newStateId) ve hemen ödülün (immediateReward) değerleri ile birlikte çağrılır ve belirli bir Q değerini günceller.
     */
    public void update(int currentStateId, int currentActionId, int newStateId, double immediateReward, Function<Integer, Double> V) {
        update(currentStateId, currentActionId, newStateId, null, immediateReward, V);
    }

    /**
     * @param currentStateId    Güncellenen durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param currentActionId   Güncellenen eylemin benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param newStateId        Yeni durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param actionsAtNewState Yeni durumda mümkün olan eylemlerin kümesi.
     * @param immediateReward   Anlık ödül değeri olarak kullanılan ondalık sayı.
     * @param V                 Bir tamsayı durum kimliği alıp ondalık bir değer döndüren bir Function nesnesi.
     *                          Actor-Critic öğrenme algoritmasının güncelleme adımını gerçekleştirmek için kullanılır.
     *                          Bu adımda Q değeri, Q-Learning algoritmasının belirli bir versiyonu olan Temporal Difference (TD) hata formülü kullanılarak güncellenir.
     *                          TD hata, şu andaki ödülün (immediateReward) ve yeni durumdaki (newStateId) beklenen değerin (V.apply(newStateId)) farkıdır.
     *                          Bu güncelleme, P adlı nesnenin Q değerleri matrisinde yapılır.
     *                          Bu kod, mevcut eylem ve durum için alfa (beta) adlı öğrenme hızı parametresini kullanır.
     */
    public void update(int currentStateId, int currentActionId, int newStateId, Set<Integer> actionsAtNewState, double immediateReward, Function<Integer, Double> V) {
        double td_error = immediateReward + V.apply(newStateId) - V.apply(currentStateId);

        double oldP = P.getQ(currentStateId, currentActionId);
        double beta = P.getAlpha(currentStateId, currentActionId);
        double newP = oldP + beta * td_error;
        P.setQ(currentStateId, currentActionId, newP);
    }

    /**
     * @return Bir etkinlikte oyuncunun eylemlerini seçmek için, bir öğrenme algoritması olarak actor-critic öğrenme algoritmasını kullaniyoruz.
     */
    public String getActionSelection() {
        return ActionSelectionStrategyFactory.serialize(actionSelectionStrategy);
    }

    public void setActionSelection(String conf) {
        this.actionSelectionStrategy = ActionSelectionStrategyFactory.deserialize(conf);
    }

    public QModel getP() {
        return P;
    }

    public void setP(QModel p) {
        P = p;
    }
}
