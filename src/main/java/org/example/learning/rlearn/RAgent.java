package org.example.learning.rlearn;

import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "Reinforcement Learning" (RL) yapmak için kullanılan bir "RAgent" sınıfını tanımlar.
 * Bu sınıf, bir RL öğrencisi olan RLearner sınıfını içerir ve RL öğrencisi tarafından kullanılan bazı metodları uygular.
 * Bu metodlar arasında, bir eylem seçme, güncelleme ve kopyalama gibi işlemler yer alır.
 */
public class RAgent implements Serializable {
    private RLearner learner;
    private int currentState;
    private int currentAction;
    private double currentValue;

    public int getCurrentState() {
        return currentState;
    }

    public int getCurrentAction() {
        return currentAction;
    }

    public void start(int currentState) {
        this.currentState = currentState;
    }

    /**
     * @return RAgent yapisinin kopyasini olusturur.
     * RAgent sınıfının bir kopyasını oluşturur ve oluşan kopyayı döndürür.
     * Yeni oluşan nesne, mevcut nesnenin aynı değerlerine sahip olacaktır.
     */
    public RAgent makeCopy() {
        RAgent clone = new RAgent();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Kopyalanacak RAgent örneğini temsil eden RAgent türünde bir nesnedir.
     *            RAgent nesnesinin diğer bir RAgent nesnesinden kopyalanmasını sağlar.
     *            Metodun içinde, kopyalanacak olan nesnenin (rhs) mevcut durumu, mevcut aksiyonu ve RLearner nesnesi kopyalanır.
     */
    public void copy(RAgent rhs) {
        currentState = rhs.currentState;
        currentAction = rhs.currentAction;
        learner.copy(rhs.learner);
    }

    /**
     * @param obj Karşılaştırma yapılacak Object türünde bir nesnedir.
     * @return RAgent sınıfının eşitliğini kontrol etmek için kullanılan equals() metodunun override edilmiş hali.
     * Eşitliğin kontrolü yapılırken, sağdaki nesnenin (rhs) learner, currentAction ve currentState değerleri ile soldaki nesnenin (this) learner, currentAction ve currentState değerleri karşılaştırılır.
     * Eğer tüm değerler eşitse, true döndürülür. Eğer en az biri farklıysa, false döndürülür.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof RAgent) {
            RAgent rhs = (RAgent) obj;
            if (!learner.equals(rhs.learner)) return false;
            if (currentAction != rhs.currentAction) return false;
            return currentState == rhs.currentState;
        }
        return false;
    }

    /**
     * @return "selectAction()" metodunun çağrılması durumunda, metodun içindeki "selectAction(null)" ifadesiyle metodun ekstra bir parametresi yoksa null değerini kabul eden "selectAction(Set<Integer> actionsAtState)" metodunu çağırmaktadır.
     */
    public IndexValue selectAction() {
        return selectAction(null);
    }

    /**
     * @param actionsAtState Tamsayı kümesidir ve geçerli durumda (state) mevcut olan eylemlerin kümesini temsil eder.
     * @return RAgent sınıfı içinde yer alan bir metod olarak tanımlanmış.
     * Metodun adı "selectAction" ve iki parametre alıyor.
     * Birincisi "actionsAtState" adında bir Set türünde,
     * ikincisi ise hiçbir parametre almayan "null" değeri.
     * Metodun amacı, mevcut eylemi belirlemek için öğrenci (learner) sınıfının "selectAction" metodunu çağırmak
     */
    public IndexValue selectAction(Set<Integer> actionsAtState) {

        if (currentAction == -1) {
            IndexValue iv = learner.selectAction(currentState, actionsAtState);
            currentAction = iv.getIndex();
            currentValue = iv.getValue();
        }
        return new IndexValue(currentAction, currentValue);
    }

    /**
     * @param newState        Tamsayıdır ve yeni durumu (state) temsil eder. Bu, güncelleme işlemiyle ilişkilendirilen geçerli durumun yeni değeridir.
     * @param immediateReward Ondalık sayıdır ve anlık ödülü temsil eder.
     *                        "update" metodunun bir overloadıdır ve önceki eylem sonucu olarak yeni bir durum ve hemen elde edilen bir ödül alır.
     *                        Bu metod, gerçekleştirilen eylem ve hemen elde edilen ödülle öğrenme yapısını günceller.
     */
    public void update(int newState, double immediateReward) {
        update(newState, null, immediateReward);
    }

    /**
     * @param newState        Tamsayıdır ve yeni durumu (state) temsil eder. Bu, güncelleme işlemiyle ilişkilendirilen geçerli durumun yeni değeridir.
     * @param actionsAtState  Tamsayı kümesidir ve yeni durumda (state) mevcut olan eylemlerin kümesini temsil eder.
     * @param immediateReward Ondalık sayıdır ve anlık ödülü temsil eder.
     *                        (RAgent) nesnesinin güncellenmesini sağlar.
     *                        Öğrenici, mevcut durumunu, mevcut eylemini, yeni durumu, eylemlerin mevcut durumda olduğu kümeyi ve anlık ödülü kullanarak öğrenir.
     *                        Öğrenici, mevcut eylemi güncelledikten sonra mevcut eylemi -1 olarak ayarlar ve mevcut durumu yeni duruma günceller.
     */
    public void update(int newState, Set<Integer> actionsAtState, double immediateReward) {
        if (currentAction != -1) {
            learner.update(currentState, currentAction, newState, actionsAtState, immediateReward);
            currentState = newState;
            currentAction = -1;
        }
    }

    public RAgent() {

    }

    /**
     * @return RAgent sınıfının bir özellik olan "learner" değişkenine erişim sağlar.
     * "getLearner()" metodu ile sınıf içinde tanımlanmış "learner" değişkeninin değerine erişilir.
     * "setLearner(RLearner learner)" metodu ile "learner" değişkeninin değeri değiştirilir.
     */
    public RLearner getLearner() {
        return learner;
    }

    public void setLearner(RLearner learner) {
        this.learner = learner;
    }

    /**
     * @param stateCount  Tamsayıdır ve durum (state) sayısını temsil eder.
     * @param actionCount Tamsayıdır ve eylem (action) sayısını temsil eder
     * @param alpha       Ondalık sayıdır ve öğrenme hızını temsil eder.
     * @param beta        Ondalık sayıdır ve belirsizlik keşif faktörünü temsil eder.
     * @param rho         Ondalık sayıdır ve ödül tahmin faktörünü temsil eder.
     * @param initialQ    Ondalık sayıdır ve başlangıçta tüm Q değerlerinin atanacağı başlangıç değerini temsil eder.
     *                    stateCount, actionCount, alpha, beta, rho ve initialQ değerlerini alır ve bu değerlere göre bir RLearner nesnesi oluşturur.
     */
    public RAgent(int stateCount, int actionCount, double alpha, double beta, double rho, double initialQ) {
        learner = new RLearner(stateCount, actionCount, alpha, beta, rho, initialQ);
    }

    /**
     * @param stateCount  Tamsayıdır ve durum (state) sayısını temsil eder.
     * @param actionCount Tamsayıdır ve eylem (action) sayısını temsil eder
     *                    stateCount ve actionCount değerlerini alır ve bunları kullanarak bir RLearner nesnesi oluşturur.
     */
    public RAgent(int stateCount, int actionCount) {
        learner = new RLearner(stateCount, actionCount);
    }
}
