package org.example.learning.qlearn;

import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Set;

/**
 * @author erkankaryagdı
 * Q-öğrenme algoritmasını kullanan bir agent sınıfıdır.
 * Q-Learning algoritmasını kullanarak bir agent yazmak için QAgent sınıfını tanımlar.
 * Bu sınıf, QLearner sınıfını kullanarak Q-Learning algoritmasını uygulayan bir agent oluşturur.
 * QAgent sınıfı, bir agentin mevcut durumunu, önceki durumunu ve önceki aksiyonunu saklar.
 * Agentin mevcut durumda seçeceği aksiyonu seçer. Ayrıca, agentin öğrendiği bilgiyi güncellemek için update metodunu içerir.
 * Bu sınıf, Q-Learning algoritmasını uygulayan bir agent oluşturmak için gerekli olan tüm fonksiyonları sağlar.
 */
public class QAgent implements Serializable {
    private QLearner learner;
    private int currentState;
    private int prevState;

    /**
     * prevState'te alınan aksiyon
     */
    private int prevAction;

    public int getCurrentState() {
        return currentState;
    }

    public int getPrevState() {
        return prevState;
    }

    /**
     * @return Önceki durumda alınan aksiyonu döndürür.
     */
    public int getPrevAction() {
        return prevAction;
    }

    public void start(int currentState) {
        this.currentState = currentState;
        this.prevAction = -1;
        this.prevState = -1;
    }

    /**
     * @return "selectAction()" adını taşımaktadır ve hiç bir değişken almaz.
     * Bu metod içerisinde, QAgent sınıfının QLearner nesnesinin selectAction() metodu çağrılır.
     */
    public IndexValue selectAction() {
        return learner.selectAction(currentState);
    }

    /**
     * @param actionsAtState Bu, Set<Integer> türünden bir nesnedir ve mevcut durumdaki geçerli eylemlerin bir koleksiyonunu temsil eder.
     * @return "selectAction(Set<Integer> actionsAtState)" adını taşımaktadır ve 1 tane değişken alır.
     * Bu metod içerisinde, QAgent sınıfının QLearner nesnesinin selectAction() metodu çağrılır.
     */
    public IndexValue selectAction(Set<Integer> actionsAtState) {
        return learner.selectAction(currentState, actionsAtState);
    }

    /**
     * @param actionTaken     Bir tamsayı değeridir ve alınan eylemi temsil eder. Bu parametre, update metoduna geçilir.
     * @param newState        Bir tamsayı değeridir ve yeni durumu temsil eder.
     * @param immediateReward Bir ondalık sayı değeridir ve anlık ödülü temsil eder.
     *                        "update(int actionTaken, int newState, double immediateReward)" adını taşımaktadır ve 3 tane değişken alır.
     *                        Bu metod içerisinde, QAgent sınıfının "update(int actionTaken, int newState, Set<Integer> actionsAtNewState, double immediateReward)" metodu çağrılır.
     *                        Alınan 3 değişken ile birlikte çağrılır.
     *                        Ancak 4. değişken olarak null değer verilir.
     */
    public void update(int actionTaken, int newState, double immediateReward) {
        update(actionTaken, newState, null, immediateReward);
    }

    /**
     * @param actionTaken       Bir tamsayı değeridir ve alınan eylemi temsil eder. Bu parametre, update metoduna geçilir.
     * @param newState          Bir tamsayı değeridir ve yeni durumu temsil eder.
     * @param actionsAtNewState Set<Integer> türünden bir nesnedir ve yeni durumdaki geçerli eylemlerin bir koleksiyonunu temsil eder.
     * @param immediateReward   Bir ondalık sayı değeridir ve anlık ödülü temsil eder.
     *                          "update(int actionTaken, int newState, Set<Integer> actionsAtNewState, double immediateReward)" adını taşımaktadır.
     *                          4 tane değişken alır.
     *                          Bu metod içerisinde, QLearner nesnesinin "update" metodu çağrılır ve alınan 4 değişken ile birlikte çağrılır.
     *                          Daha sonra, "prevState" ve "prevAction" değişkenleri için "currentState" ve "actionTaken" değerleri kullanılır.
     *                          En sonunda "currentState" değişkeni "newState" ile güncellenir.
     */
    public void update(int actionTaken, int newState, Set<Integer> actionsAtNewState, double immediateReward) {

        learner.update(currentState, actionTaken, newState, actionsAtNewState, immediateReward);

        prevState = currentState;
        prevAction = actionTaken;

        currentState = newState;
    }

    /**
     * @param lambda Bir ondalık sayı değeridir ve Eligibility Trace yönteminde kullanılan bir parametredir.
     *               "enableEligibilityTrace(double lambda)" adını taşımaktadır ve bir tamsayı değer alır.
     *               Metod içerisinde, QLambdaLearner sınıfından yeni bir nesne oluşturulur ve "acll" değişkenine atanır.
     *               Bu nesnenin "lambda" değeri alınan değer ile ayarlanır.
     */
    public void enableEligibilityTrace(double lambda) {
        QLambdaLearner acll = new QLambdaLearner(learner);
        acll.setLambda(lambda);
        learner = acll;
    }

    /**
     * @return QAgent sınıfının "learner" değişkenine erişmek ve bu değişkeni değiştirmek için kullanılan metodları içermektedir.
     */
    public QLearner getLearner() {
        return learner;
    }

    public void setLearner(QLearner learner) {
        this.learner = learner;
    }

    /**
     * @param stateCount  Bir tamsayı değeridir ve durum sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param actionCount Bir tamsayı değeridir ve eylem sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param alpha       Bir ondalık sayı değeridir ve öğrenme hızını (learning rate) temsil eder.
     * @param gamma       Bir ondalık sayı değeridir ve indirim faktörünü (discount factor) temsil eder.
     * @param initialQ    Bir ondalık sayı değeridir ve başlangıçta tüm durum-eylem çiftlerine atanan başlangıç değerini temsil eder.
     *                    5 değişken alır: stateCount, actionCount, alpha, gamma ve initialQ.
     *                    İçerisinde, QLearner sınıfından yeni bir nesne oluşturulur ve "learner" değişkenine atanır.
     */
    public QAgent(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        learner = new QLearner(stateCount, actionCount, alpha, gamma, initialQ);
    }

    /**
     * @param learner QLearner tipinde bir nesnedir ve öğrenme modelini temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     *                Mevcut nesnenin "learner" değişkenine alınan değişken atanır.
     */
    public QAgent(QLearner learner) {
        this.learner = learner;
    }

    /**
     * @param stateCount  Bir tamsayı değeridir ve durum sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     * @param actionCount Bir tamsayı değeridir ve eylem sayısını temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     *                    stateCount ve actionCount adında iki integer değişken alır.
     *                    İçerisinde, QLearner sınıfından yeni bir nesne oluşturulur ve "learner" değişkenine atanır.
     */
    public QAgent(int stateCount, int actionCount) {
        learner = new QLearner(stateCount, actionCount);
    }

    public QAgent() {

    }

    /**
     * @return Bu QAgent nesnesinin bir kopyasını oluşturur.
     * QAgent sınıfının bir kopyasını oluşturmak için kullanılır.
     * Yeni bir QAgent nesnesi oluşturulur ve "clone" değişkenine atanır.
     * Daha sonra, "copy" metodu kullanılarak mevcut nesnenin bilgileri klon nesnesine kopyalanır.
     */
    public QAgent makeCopy() {
        QAgent clone = new QAgent();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs QAgent tipinde bir nesnedir ve kopyalanacak QAgent'ın kaynağıdır.
     *            QAgent sınıfının bir nesnesinin diğer bir nesnesinin özelliklerini kopyalama işlemi yapar.
     *            Bu metod, "rhs" adındaki QAgent nesnesinin özelliklerini "this" nesnesine kopyalar.
     */
    public void copy(QAgent rhs) {
        learner.copy(rhs.learner);
        prevAction = rhs.prevAction;
        prevState = rhs.prevState;
        currentState = rhs.currentState;
    }

    /**
     * @param obj Object tipinde bir nesnedir ve karşılaştırma yapılacak nesneyi temsil eder.
     * @return QAgent sınıfı için "equals" metodunun override edilmiş halidir.
     * Bu metod, iki QAgent nesnenin eşit olup olmadığını kontrol etmek için kullanılır.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof QAgent) {
            QAgent rhs = (QAgent) obj;
            return prevAction == rhs.prevAction && prevState == rhs.prevState && currentState == rhs.currentState && learner.equals(rhs.learner);
        }
        return false;
    }
}
