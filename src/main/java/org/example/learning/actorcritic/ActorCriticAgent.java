package org.example.learning.actorcritic;

import org.example.utils.Vec;

import java.io.Serializable;
import java.util.Set;
import java.util.function.Function;

/**
 * @author erkankaryagdı
 * Actor-Critic yöntemi kullanarak öğrenme yapabilecek bir agent sınıfıdır.
 * Actor-Critic yöntemi, ayrıca bir aktör ve bir kritik olmak üzere iki farklı yapı içerir.
 * Aktör, eylem seçimini yaparken kullanılan politika yapısını temsil eder.
 * Kritik ise sistemin durum değerlerinin değerini değerlendirmek için kullanılan yapıdır.
 * Bu kod içinde, agent sınıfının öğrenme yapabilmesi için gerekli olan ActorCriticLearner sınıfını kullanır.
 * Bu sınıf agent'ın eylem seçimini yapmasını, güncellemesini ve öğrenme yapmasını sağlar.
 * Bu kod ayrıca, agentin geçmiş durumlarını, eylemlerini ve mevcut durumlarını saklamasını ve bunları kullanmasını sağlar.
 */
public class ActorCriticAgent implements Serializable {
    private ActorCriticLearner learner;
    private int currentState;
    private int prevState;
    private int prevAction;

    /**
     * @param lambda parametresi, geriye doğru izlenebilirlik (eligibility trace) algoritmasında kullanılan bir parametreyi ifade eder.
     *               Öğrenme sırasında ödül çeşitlerinin hatırlanma oranını ayarlar.
     *               "Eligibility trace" özelliği, öğrenmenin geriye dönük etkilerini dikkate almasını sağlar.
     *               Bu kod, "lambda" değerini kullanarak bir ActorCriticLambdaLearner nesnesi oluşturur.
     *               Bu nesnenin "lambda" özelliğini ayarlar.
     *               Daha sonra, bu nesnenin "learner" özelliğine atanır.
     *               Bu, öğrenmenin "eligibility trace" özelliği ile yapılmasını sağlar.
     */

    public void enableEligibilityTrace(double lambda) {
        ActorCriticLambdaLearner acll = new ActorCriticLambdaLearner(learner);
        acll.setLambda(lambda);
        learner = acll;
    }

    /**
     * @param stateId parametresi, başlatılacak işlem veya durumun kimliğini veya tanımlayıcısını ifade eder.
     *                Öğrenme sırasında kullanılacak başlangıç durumunu ayarlar.
     *                start metodu içerisinde, agent'ın başlangıç durumunun belirlendiği bir stateId parametresi alıyor.
     *                Agent'ın mevcut durumu stateId olarak ayarlanıyor, önceki aksiyon ve önceki durum değişkenleri ise sıfır olarak ayarlanıyor.
     *                Bu metod, agent'ın yeni bir öğrenme döngüsüne başlaması için kullanılıyor.
     */

    public void start(int stateId) {
        currentState = stateId;
        prevAction = -1;
        prevState = -1;
    }

    /**
     * @return Öğrenme sırasında kullanılacak öğrenici (öğretici) modeli döndürür.
     */

    public ActorCriticLearner getLearner() {
        return learner;
    }

    /**
     * @param learner parametresi, ActorCriticLearner sınıfından bir öğrenici nesnesini temsil eder.
     *                Öğrenme sırasında kullanılacak öğrenici (öğretici) modelini ayarlar.
     */
    public void setLearner(ActorCriticLearner learner) {
        this.learner = learner;
    }

    /**
     * @param stateCount  parametresi, bir tamsayı değerini temsil eder. Bu parametre, bir durum (state) sayısını ifade eder.
     * @param actionCount parametresi, bir tamsayı değerini temsil eder. Bu parametre, bir işlem (action) sayısını ifade eder.
     *                    ActorCriticAgent nesnesi oluştururken stateCount ve actionCount parametreleriyle birlikte çağrılırsa, stateCount ve actionCount değerleriyle bir ActorCriticLearner nesnesi oluşturur.
     *                    Bunu learner değişkenine atar.
     *                    Bu, oyunun durumlarının ve aksiyonların sayısını temsil eder ve bu sayıları kullanarak agent'in öğrenmesi için gerekli olan verileri oluşturur.
     */
    public ActorCriticAgent(int stateCount, int actionCount) {
        learner = new ActorCriticLearner(stateCount, actionCount);
    }

    public ActorCriticAgent() {

    }

    /**
     * @param learner parametresi, ActorCriticLearner sınıfından bir öğrenici nesnesini temsil eder.
     *                ActorCriticAgent sınıfının bir örneğini oluştururken kullanılabilir ve verilen ActorCriticLearner nesnesini sınıfın öğesine atar.
     */
    public ActorCriticAgent(ActorCriticLearner learner) {
        this.learner = learner;
    }

    /**
     * @return Bu actorCriticAgent nesnesinin bir kopyasını oluşturur.
     */
    public ActorCriticAgent makeCopy() {
        ActorCriticAgent clone = new ActorCriticAgent();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs parametresi, başka bir ActorCriticAgent nesnesini temsil eder ve kopyalanacak verilerin kaynağıdır.
     *            ActorCriticAgent nesnesinin diğer bir "ActorCriticAgent" nesnesinden kopyalanmasını sağlar.
     *            Öğrenci (learner) ve önceki eylem (prevAction), önceki durum (prevState) ve mevcut durum (currentState) değişkenleri kopyalanır.
     */
    public void copy(ActorCriticAgent rhs) {
        learner = (ActorCriticLearner) rhs.learner.makeCopy();
        prevAction = rhs.prevAction;
        prevState = rhs.prevState;
        currentState = rhs.currentState;
    }

    /**
     * @param obj parametresi, karşılaştırılacak diğer nesneyi temsil eder.
     * @return ActorCriticAgent sınıfının eşitlik kontrolü için equals metodunu override eder.
     * Metod, gelen "obj" parametresinin ActorCriticAgent sınıfından olup olmadığını kontrol eder.
     * obj ActorCriticAgent sınıfından ise, learner, prevAction, prevState ve currentState değişkenlerinin eşitliğini kontrol eder.
     * Tüm değişkenler eşit ise true döndürür, aksi halde false döndürür.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof ActorCriticAgent) {
            ActorCriticAgent rhs = (ActorCriticAgent) obj;
            return learner.equals(rhs.learner) && prevAction == rhs.prevAction && prevState == rhs.prevState && currentState == rhs.currentState;

        }
        return false;
    }

    /**
     * @param actionsAtState parametresi, belirli bir durumda (state) mevcut olan işlemlerin kümesini ifade eder.
     * @return (currentState) seçilebilecek tüm aksiyonları (actionsAtState) alır.
     * Öğrenme algoritması (learner) kullanarak hangi aksiyonun seçilmesi gerektiği kararını verir.
     * Seçilen aksiyonun numarasını geri döndürür.
     */
    public int selectAction(Set<Integer> actionsAtState) {
        return learner.selectAction(currentState, actionsAtState);
    }

    /**
     * @return ActorCriticAgent sınıfının bir örneğinde tanımlanmış olan learner nesnesinin selectAction metodunu çağırır.
     * Geçerli durumda (currentState) seçilecek aksiyonu seçer.
     * Bu metodun çağrısı sonucunda seçilen aksiyonun numarası döndürülür.
     */
    public int selectAction() {
        return learner.selectAction(currentState);
    }

    /**
     * @param actionTaken     parametresi, bir tamsayı değerini temsil eder.
     * @param newState        parametresi, bir tamsayı değerini temsil eder.
     * @param immediateReward parametresi, bir ondalık sayı değerini temsil eder.
     * @param V               parametresi, bir Vec nesnesini temsil eder. Bu parametre, bir vektörü ifade eder.
     *                        update metodunun bir soyağacıdır ve kullanıcının belirttiği "actionTaken", "newState", "immediateReward" ve "V" değişkenlerini kullanarak öğrenme işlemlerini gerçekleştirir.
     *                        Metodun içerisinde "update(actionTaken, newState, null, immediateReward, V)" ifadesi ile çağrılır ve null değerinin kullanıldığı görülür.
     *                        Bu ifade ile metodun başka bir soyağacına gitmekte ve orada geri kalan işlemler yapılmaktadır.
     */
    public void update(int actionTaken, int newState, double immediateReward, final Vec V) {
        update(actionTaken, newState, null, immediateReward, V);
    }

    /**
     * @param actionTaken       parametresi, bir tamsayı değerini temsil eder.
     * @param newState          parametresi, bir tamsayı değerini temsil eder.
     * @param actionsAtNewState parametresi, bir tamsayı kümesini temsil eder.
     * @param immediateReward   parametresi, bir ondalık sayı değerini temsil eder.
     * @param V                 parametresi, bir Vec nesnesini temsil eder. Bu parametre, bir vektörü ifade eder.
     *                          Bu metod, belirli bir eylem (actionTaken),
     *                          yeni bir durum (newState),
     *                          yeni durumda yapılabilir eylemlerin bir kümesi (actionsAtNewState),
     *                          hemen elde edilen ödül (immediateReward) ve tüm durumlar için bir değer vektörü (V) gibi parametreleri alır.
     *                          Metod içinde, learner nesnesi (ActorCriticLearner sınıfından) için "update" metodu çağrılır.
     *                          Bu, learner nesnesinin geçerli parametreleri kullanarak öğrenme yapmasını sağlar.
     */
    public void update(int actionTaken, int newState, Set<Integer> actionsAtNewState, double immediateReward, final Vec V) {

        learner.update(currentState, actionTaken, newState, actionsAtNewState, immediateReward, new Function<Integer, Double>() {
            public Double apply(Integer stateId) {
                return V.get(stateId);
            }
        });

        prevAction = actionTaken;
        prevState = currentState;

        currentState = newState;
    }

}
