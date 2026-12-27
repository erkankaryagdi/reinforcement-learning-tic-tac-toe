package org.example.learning.sarsa;

import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Set;

/**
 * @author erkankaryagdı
 * Sarsa öğrenme modelinin algoritmasıdır.
 * SARSA algoritması kullanarak bir agent yapısını tanımlayan bir sınıfı içerir.
 * Bu sınıf, bir SARSA öğrencisi ile çalışır ve mevcut durum, mevcut aksiyon, geçerli değer, önceki durum ve önceki aksiyon gibi durum ve aksiyon bilgilerini saklar.
 * Sınıf, aksiyon seçme, güncelleme ve diğer SARSA öğrenme işlemlerini içerir.
 */
public class SarsaAgent implements Serializable {
    private SarsaLearner learner;
    private int currentState;
    private int currentAction;
    private double currentValue;
    private int prevState;
    private int prevAction;

    public int getCurrentState() {
        return currentState;
    }

    /**
     * @return Mevcut durumun veya aksiyonun devamı için gerekli bilgilerin kaydedilmesi (getCurrentAction, getPrevState, getPrevAction)
     * Başlangıç durumunu tanımlama (start)
     * Seçilen aksiyonun veya değerin döndürülmesi (selectAction)
     * SARSA güncellemesi yapılması (update)
     */
    public int getCurrentAction() {
        return currentAction;
    }

    public int getPrevState() {
        return prevState;
    }

    public int getPrevAction() {
        return prevAction;
    }

    public void start(int currentState) {
        this.currentState = currentState;
        this.prevState = -1;
        this.prevAction = -1;
    }

    /**
     * @return "selectAction()" adında bir fonksiyon tanımlar ve bu fonksiyon null değeri alan "selectAction(Set<Integer> actionsAtState)" fonksiyonunu çağırır.
     */
    public IndexValue selectAction() {
        return selectAction(null);
    }

    /**
     * @param actionsAtState Mevcut durumda gerçekleştirilebilecek aksiyon kümesini temsil eder.
     * @return "learner.selectAction()" metodunu çağırır ve seçilen aksiyonun indeksini ve değerini kaydeder.
     */
    public IndexValue selectAction(Set<Integer> actionsAtState) {
        if (currentAction == -1) {
            IndexValue iv = learner.selectAction(currentState, actionsAtState);
            currentAction = iv.getIndex();
            currentValue = iv.getValue();
        }
        /**
         * Yeni bir IndexValue nesnesi oluşturulur ve bu nesne, currentAction (geçerli eylem) ve
         * currentValue (geçerli değer) değerleriyle birlikte oluşturulur.
         * IndexValue sınıfı, bir eylem veya indeks değeriyle ona karşılık gelen bir değeri içeren bir veri yapısıdır.
         */
        return new IndexValue(currentAction, currentValue);
    }

    /**
     * @param actionTaken     Gerçekleştirilen aksiyonun indeksini temsil eder.
     * @param newState        Aksiyonun sonucunda geçilen yeni durumu temsil eder.
     * @param immediateReward Gerçekleştirilen aksiyonun hemen ardından elde edilen anlık ödülü temsil eder.
     *                        (actionTaken, newState, immediateReward) alır ve "update" metodunun diğer versiyonunu çağırarak bu 3 parametreyi kullanır.
     */
    public void update(int actionTaken, int newState, double immediateReward) {
        update(actionTaken, newState, null, immediateReward);
    }

    /**
     * @param actionTaken       Mevcut durumda alınan eylemi temsil eder.
     * @param newState          Geçiş yapılan yeni durumu temsil eder.
     * @param actionsAtNewState Yeni durumda mevcut olan eylemlerin kümesini temsil eder.
     * @param immediateReward   Anlık ödülü temsil eder. Bu değer, double türünde bir değer olmalıdır.
     *                          Sarsa öğrenme yöntemi ile bir agentin öğrenme güncellemesini yapar.
     *                          Geçerli durumdaki eylem seçimi, geçerli ödül ve yeni durum girdileri ile önceki durum ve eylem değerleri güncellenir
     */
    public void update(int actionTaken, int newState, Set<Integer> actionsAtNewState, double immediateReward) {

        IndexValue iv = learner.selectAction(currentState, actionsAtNewState);
        int futureAction = iv.getIndex();

        learner.update(currentState, actionTaken, newState, futureAction, immediateReward);

        prevState = this.currentState;
        this.prevAction = actionTaken;

        currentAction = futureAction;
        currentState = newState;
    }


    /**
     * @return SarsaAgent sınıfının içinde learner özelliğinin erişim metodlarını sağlar.
     * getLearner metodu learner özelliğinin değerini döndürür
     */
    public SarsaLearner getLearner() {
        return learner;
    }

    public void setLearner(SarsaLearner learner) {
        this.learner = learner;
    }

    /**
     * @param stateCount  Durum sayısını temsil eder.
     * @param actionCount Eylem sayısını temsil eder.
     * @param alpha       Öğrenme oranını temsil eder.
     * @param gamma       İndirim faktörünü temsil eder.
     * @param initialQ    Başlangıçta Q değerlerinin ne olacağını temsil eder.
     *                    "SarsaAgent" nesnesinin oluşturulması için 3 farklı yapılandırıcı tanımlar.
     *                    İlki belirli bir stateCount, actionCount, alpha, gamma ve initialQ değerleri kullanılarak bir SarsaLearner nesnesi oluşturur.
     *                    Nesneyi SarsaAgent nesnesinin "learner" alanına atar.
     */
    public SarsaAgent(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        learner = new SarsaLearner(stateCount, actionCount, alpha, gamma, initialQ);
    }

    public SarsaAgent(int stateCount, int actionCount) {
        learner = new SarsaLearner(stateCount, actionCount);
    }

    public SarsaAgent(SarsaLearner learner) {
        this.learner = learner;
    }

    public SarsaAgent() {

    }

    /**
     * @param lambda Sarsa(lambda) öğrenme algoritmasında kullanılan lambda değerini temsil eder.
     *               "enableEligibilityTrace" adlı bir metodun içeriğini gösterir.
     *               Bu metodun amacı, "SarsaLambdaLearner" adlı bir öğrenme yöntemini (lambda parametresi ile belirtilen) "learner" nesnesine atamak ve aktifleştirmektir.
     */
    public void enableEligibilityTrace(double lambda) {
        SarsaLambdaLearner acll = new SarsaLambdaLearner(learner);
        acll.setLambda(lambda);
        learner = acll;
    }

    /**
     * @return SarsaAgent sınıfından bir nesnenin kopyasını oluşturmaya yarayan "makeCopy()" adlı bir metod tanımlar.
     */
    public SarsaAgent makeCopy() {
        SarsaAgent clone = new SarsaAgent();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Kopyalama işlemi sırasında kullanılan SarsaAgent sınıfından bir nesneyi temsil eder.
     *            SarsaAgent sınıfının bir nesnesini (rhs) başka bir SarsaAgent nesnesine (this) kopyalamayı sağlar.
     */
    public void copy(SarsaAgent rhs) {
        learner.copy(rhs.learner);
        currentAction = rhs.currentAction;
        currentState = rhs.currentState;
        prevAction = rhs.prevAction;
        prevState = rhs.prevState;
    }

    /**
     * @param obj SarsaAgent sınıfının bir nesnesinin eşitlik kontrolünde karşılaştırılacağı nesneyi temsil eder.
     * @return "equals" metodunu override ederek, SarsaAgent nesnesinin diğer bir SarsaAgent nesnesiyle eşit olup olmadığını kontrol eder.
     * Eşitliğin kontrolü, prevAction, prevState, currentAction, currentState ve learner özelliklerinin eşit olması şartıyla yapılır.
     * Eğer tüm özellikler eşit ise true döndürür, aksi takdirde false döndürür.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof SarsaAgent) {
            SarsaAgent rhs = (SarsaAgent) obj;
            return prevAction == rhs.prevAction
                    && prevState == rhs.prevState
                    && currentAction == rhs.currentAction
                    && currentState == rhs.currentState
                    && learner.equals(rhs.learner);
        }
        return false;
    }
}
