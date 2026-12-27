package org.example.learning.actorcritic;


import org.example.models.EligibilityTraceUpdateMode;
import org.example.utils.Matrix;

import java.util.Set;
import java.util.function.Function;

/**
 * @author erkankaryagdı
 * actorCriticLambdaLearner sınıfı actorCriticLearner sınıfının bir türevidir.
 * Actor-critic öğrenme yöntemini kullanan bir öğrenme algoritmasını temsil etmektedir.
 * Actor-Critic Lambda öğrenme algoritmasının bir uygulamasını temsil eder.
 * Bu algoritma, bir actor ve bir critic olarak adlandırılan iki ayrı sistemi kullanır.
 * Actor, bir eylem seçmek için kullanılır ve critic ise bu seçilen eylemlerin ne kadar iyi olduğunu değerlendirmek için kullanılır.
 * Bu kod, actor ve critic'in çalışmasının nasıl koordine edildiğini ve nasıl öğrenildiğini tanımlar.
 * Özellikle, kod, Q değerlerini güncelleme işlemleri için eligibility trace kullanır ve lambda parametresini kullanarak, öğrenmenin ne kadar geriye gitmesini istediğini belirler.
 */
public class ActorCriticLambdaLearner extends ActorCriticLearner {
    private Matrix e;
    private double lambda = 0.9;
    private EligibilityTraceUpdateMode traceUpdateMode = EligibilityTraceUpdateMode.ReplaceTrace;

    public ActorCriticLambdaLearner() {
        super();
    }

    /**
     * @param stateCount  parametresi, bir tamsayı değerini temsil eder.
     * @param actionCount parametresi, bir tamsayı değerini temsil eder.
     *                    ActorCriticLambdaLearner adlı bir sınıfın yapılandırıcısını oluşturur.
     *                    Bu yapılandırıcı, stateCount ve actionCount adlı iki parametre alır ve bunları kullanarak ActorCriticLearner sınıfından kalıtım alan bir nesne oluşturur.
     *                    Aynı zamanda, stateCount ve actionCount değerleri kullanılarak yeni bir Matrix nesnesi oluşturur ve bu nesnenin değişkeni "e"ye atanır.
     */
    public ActorCriticLambdaLearner(int stateCount, int actionCount) {
        super(stateCount, actionCount);
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @param learner parametresi, bir ActorCriticLearner nesnesini temsil eder.
     *                ActorCriticLambdaLearner sınıfının bir constructor'ıdır.
     *                Bu constructor, bir ActorCriticLearner nesnesi alır ve bu nesnenin bilgilerini kopyalar.
     *                Ayrıca, stateCount ve actionCount değerlerini kullanarak e adında bir Matrix nesnesi oluşturur.
     *                Bu Matrix nesnesi epsilon (λ) değerlerini tutmak için kullanılır.
     */
    public ActorCriticLambdaLearner(ActorCriticLearner learner) {
        copy(learner);
        e = new Matrix(P.getStateCount(), P.getActionCount());
    }

    /**
     * @param stateCount  parametresi, bir tamsayı değerini temsil eder.
     * @param actionCount parametresi, bir tamsayı değerini temsil eder.
     * @param alpha       parametresi, bir ondalık sayı değerini temsil eder.
     * @param gamma       parametresi, bir ondalık sayı değerini temsil eder.
     * @param lambda      parametresi, bir ondalık sayı değerini temsil eder.
     * @param initialP    parametresi, bir ondalık sayı değerini temsil eder.
     *                    ActorCriticLambdaLearner sınıfının constructor'ını tanımlar.
     *                    Bu constructor, öncelikle stateCount ve actionCount adında iki int değişkeni alır.
     *                    Daha sonra bu değişkenler kullanılarak super sınıfın constructor'ı çağrılır ve öğrenme parametreleri değişkeni alınır.
     *                    Bu constructor ayrıca e adında bir Matrix nesnesi oluşturur ve stateCount ve actionCount değişkenlerini kullanarak oluşturur.
     */
    public ActorCriticLambdaLearner(int stateCount, int actionCount, double alpha, double gamma, double lambda, double initialP) {
        super(stateCount, actionCount, alpha, gamma, initialP);
        this.lambda = lambda;
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @return "Eligibility Trace Update Mode" adı verilen bir değişkeni ve bu değişkeni okuma / yazma işlemlerini gerçekleştiren iki metodu içerir.
     */
    public EligibilityTraceUpdateMode getTraceUpdateMode() {
        return traceUpdateMode;
    }

    public void setTraceUpdateMode(EligibilityTraceUpdateMode traceUpdateMode) {
        this.traceUpdateMode = traceUpdateMode;
    }

    /**
     * @return "lambda" değişkeninin getter ve setter metodlarını tanımlar.
     * 'getLambda()' metodu, tanımlanmış olan lambda değişkeninin değerini döndürür.
     * 'setLambda(double lambda)' metodu ise, lambda değişkeninin değerini verilen parametre ile günceller.
     */
    public double getLambda() {
        return lambda;
    }

    public void setLambda(double lambda) {
        this.lambda = lambda;
    }

    /**
     * @return Kopyalama işlemini yapar.
     */
    public ActorCriticLambdaLearner makeCopy() {
        ActorCriticLambdaLearner clone = new ActorCriticLambdaLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs parametresi, bir ActorCriticLearner nesnesini temsil eder.
     *            "ActorCriticLearner" nesnesinden alınan değerleri, ActorCriticLambdaLearner nesnesine kopyalamak için kullanılır.
     */
    @Override
    public void copy(ActorCriticLearner rhs) {
        super.copy(rhs);

        ActorCriticLambdaLearner rhs2 = (ActorCriticLambdaLearner) rhs;
        e = rhs2.e.makeCopy();
        lambda = rhs2.lambda;
        traceUpdateMode = rhs2.traceUpdateMode;
    }

    /**
     * @param obj parametresi, bir Object türündeki nesneyi temsil eder.
     * @return ActorCriticLambdaLearner sınıfının eşitliğini kontrol etmek için kullanılır.
     * Eşitliği kontrol etmek için super sınıfın eşitlik metodunu çağırır.
     * Objekt parametresi ActorCriticLambdaLearner sınıfından bir örnek ise, e değişkeninin eşitliği, lambda değişkeninin eşitliği ve traceUpdateMode değişkeninin eşitliği kontrol edilir.
     * Eğer tüm değişkenler eşit ise true, aksi halde false döndürülür.
     */
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof ActorCriticLambdaLearner) {
            ActorCriticLambdaLearner rhs = (ActorCriticLambdaLearner) obj;
            return e.equals(rhs.e) && lambda == rhs.lambda && traceUpdateMode == rhs.traceUpdateMode;
        }

        return false;
    }

    public Matrix getEligibility() {
        return e;
    }

    public void setEligibility(Matrix e) {
        this.e = e;
    }

    /**
     * @param currentStateId    Güncellenen durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param currentActionId   Güncellenen eylemin benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param newStateId        Yeni durumun benzersiz kimliği (ID) olarak kullanılan tamsayı değeri.
     * @param actionsAtNewState Yeni durumda mümkün olan eylemlerin kümesi.
     * @param immediateReward   Anlık ödül değeri olarak kullanılan ondalık sayı.
     * @param V                 Bir tamsayı durum kimliği alıp ondalık bir değer döndüren bir Function nesnesi.
     *                          "Actor-Critic Lambda Learner" adlı sınıfın güncelleme metodunu tanımlar.
     *                          Bu metod parametreleri alır.
     *                          Bu metod, mevcut durumdaki Q değerini güncellemek için kullanılan "Actor-Critic with Eligibility Traces" yönteminin bir uygulamasını gerçekleştirir.
     *                          Bu yöntem, TD hata değerini hesaplar, geçmiş durumlar ve eylemler için "eligibility traces" (e) değerlerini günceller.
     *                          Q değerlerini yeniden değerlendirir.
     */
    @Override
    public void update(int currentStateId, int currentActionId, int newStateId, Set<Integer> actionsAtNewState, double immediateReward, Function<Integer, Double> V) {

        double td_error = immediateReward + V.apply(newStateId) - V.apply(currentStateId);

        int stateCount = P.getStateCount();
        int actionCount = P.getActionCount();

        double gamma = P.getGamma();

        e.set(currentStateId, currentActionId, e.get(currentStateId, currentActionId) + 1);
        /**
         * StateCount kadar dış döngü oluşturulur.
         * actionCount kadar iç döngü oluşturulur.
         * Mevcut Q değeri alınır.
         * Öğrenme hızı (alpha) ve TD hatası kullanılarak yeni Q değeri hesaplanır
         * Yeni Q değeri kaydedilir.
         */
        for (int stateId = 0; stateId < stateCount; ++stateId) {
            for (int actionId = 0; actionId < actionCount; ++actionId) {

                double oldP = P.getQ(stateId, actionId);
                double alpha = P.getAlpha(currentStateId, currentActionId);
                double newP = oldP + alpha * td_error * e.get(stateId, actionId);

                P.setQ(stateId, actionId, newP);
                /**
                 * Şu anki eylem kimliği, işlenen eylem kimliğiyle aynı değilse, ilgili hafıza öğesi sıfırlanır (e = 0)
                 * Aksi takdirde, hafıza öğesi gamma * lambda ile çarpılarak güncellenir
                 */
                if (actionId != currentActionId) {
                    e.set(currentStateId, actionId, 0);
                } else {
                    e.set(stateId, actionId, e.get(stateId, actionId) * gamma * lambda);
                }
            }
        }
    }


}
