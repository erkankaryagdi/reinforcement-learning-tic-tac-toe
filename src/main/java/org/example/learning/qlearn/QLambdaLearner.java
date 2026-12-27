package org.example.learning.qlearn;

import org.example.models.EligibilityTraceUpdateMode;
import org.example.utils.Matrix;

import java.util.Set;

/**
 * @author erkankaryagdı
 * Q-öğrenme yöntemine dayanan bir öğrenme algoritması olan Lambda Q-öğrenme yöntemini gerçekleştirir.
 * Q-lambda öğrenme algoritmasının bir Java uygulamasıdır.
 * Bu kod, bir Q öğrenme uygulamasının temel işlevlerini gerçekleştirir, ancak ayrıca "lambda" değişkenini ve "e" adındaki bir matrisi kullanarak hafıza işlevini de ekler.
 * Bu matris, olası hareketlerin olası sonuçlarının ödülünü tutar ve bu değerler, öğrenme sırasında güncellenir.
 * Bu kod, Q öğrenme algoritmasının özelliklerini ve öğrenme sırasında hafıza kullanarak öğrenmenin nasıl gerçekleştirileceğini gösterir.
 */
public class QLambdaLearner extends QLearner {
    private double lambda = 0.9;
    private Matrix e;
    private EligibilityTraceUpdateMode traceUpdateMode = EligibilityTraceUpdateMode.ReplaceTrace;

    /**
     * @return "EligibilityTraceUpdateMode" adlı bir özellik için getter metodunu tanımlar.
     * Bu metod, "traceUpdateMode" adlı özellik değerini döndürür ve bu değer, QLambdaLearner sınıfının bir örneğinde kaydedilir.
     */
    public EligibilityTraceUpdateMode getTraceUpdateMode() {
        return traceUpdateMode;
    }

    /**
     * @param traceUpdateMode parametresi, QLambdaLearner sınıfındaki iz bırakma güncelleme modunu belirler.
     *                        "traceUpdateMode" adlı özelliğine "traceUpdateMode" adlı parametre değerini atar.
     *                        Bu, nesnenin hangi takip güncelleme modunu kullanacağını belirler.
     */
    public void setTraceUpdateMode(EligibilityTraceUpdateMode traceUpdateMode) {
        this.traceUpdateMode = traceUpdateMode;
    }

    /**
     * @return "lambda" adlı özelliğinin değerini döndürür.
     */
    public double getLambda() {
        return lambda;
    }

    /**
     * @param lambda parametresi, QLambdaLearner sınıfındaki iz bırakan parametreyi temsil eder.
     *               Bir nesnenin "lambda" adlı özelliğine "lambda" adlı parametre değerini atar.
     *               Bu özellik, belli bir algoritmada kullanılan bir değişken olabilir ve ne işe yaradığı algoritmanın içeriğine bağlı olarak değişebilir.
     */
    public void setLambda(double lambda) {
        this.lambda = lambda;
    }

    /**
     * @return QLambdaLearner sınıfından bir nesnenin kopyasını oluşturur ve oluşan kopya nesnesini geri döndürür.
     * 'copy(this)' metodu, mevcut nesnenin özelliklerini kopyalanacak nesnenin özelliklerine kopyalar.
     */
    public QLambdaLearner makeCopy() {
        QLambdaLearner clone = new QLambdaLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs QAgent tipinde bir nesnedir ve kopyalanacak QAgent'ın kaynağıdır.
     *            QLambdaLearner sınıfından bir nesnenin özelliklerini başka bir nesnenin özelliklerine kopyalar.
     *            "super.copy(rhs)" ile öncelikle QLearner sınıfından miras alınmış özellikler kopyalanır.
     *            Daha sonra, "rhs2" değişkeni ile gelen nesnenin özellikleri kopyalanır.
     *            Özellikler arasında "lambda" değişkeni, "e" nesnesi ve "traceUpdateMode" değişkeni yer almaktadır.
     *            "e.makeCopy()" ile e nesnesinin kopyası oluşturulur.
     */
    @Override
    public void copy(QLearner rhs) {
        super.copy(rhs);

        QLambdaLearner rhs2 = (QLambdaLearner) rhs;
        lambda = rhs2.lambda;
        e = rhs2.e.makeCopy();
        traceUpdateMode = rhs2.traceUpdateMode;
    }

    /**
     * @param learner tipinde bir nesnedir ve öğrenme modelini temsil eder. Bu parametre, QAgent sınıfının yapıcı metoduna geçilir.
     *                QLearner nesnesini parametre olarak alır ve bu nesnenin özelliklerini kopyalar.
     *                Aynı zamanda, "e" değişkeni için yeni bir Matrix nesnesi oluşturur.
     */
    public QLambdaLearner(QLearner learner) {
        copy(learner);
        e = new Matrix(model.getStateCount(), model.getActionCount());
    }

    /**
     * @param obj Object tipinde bir nesnedir ve karşılaştırma yapılacak nesneyi temsil eder.
     * @return QLambdaLearner sınıfının eşitliğini kontrol etmek için kullanılan bir eşitlik işlevi (equals method) içermektedir.
     * İlk olarak, sınıfın ana sınıfının (superclass) eşitliği kontrol edilir.
     * Eğer objenin ana sınıfı ile karşılaştırılan objenin ana sınıfı eşit değilse, false döndürülür.
     */
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof QLambdaLearner) {
            QLambdaLearner rhs = (QLambdaLearner) obj;
            return rhs.lambda == lambda && e.equals(rhs.e) && traceUpdateMode == rhs.traceUpdateMode;
        }

        return false;
    }

    public QLambdaLearner() {
        super();
    }

    /**
     * @param stateCount  Durum sayısını temsil eder. Bu parametre, Q değerlerinin ve iz bırakan matrisin boyutunu belirler.
     * @param actionCount Eylem sayısını temsil eder. Bu parametre, Q değerlerinin ve iz bırakan matrisin boyutunu belirler.
     *                    QLambdaLearner sınıfının constructor metodunu içermektedir.
     *                    Bu metod, stateCount ve actionCount değerleri ile çağrıldığında, QLambdaLearner sınıfının nesnesini oluşturur.
     */
    public QLambdaLearner(int stateCount, int actionCount) {
        super(stateCount, actionCount);
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @param stateCount  Durum sayısını temsil eder. Bu parametre, Q değerlerinin ve iz bırakan matrisin boyutunu belirler.
     * @param actionCount Eylem sayısını temsil eder. Bu parametre, Q değerlerinin ve iz bırakan matrisin boyutunu belirler.
     * @param alpha       Öğrenme hızını temsil eder. Bu parametre, Q değerlerinin güncellenmesinde kullanılan öğrenme hızını belirler.
     * @param gamma       İndirim faktörünü temsil eder. Bu parametre, gelecekteki ödüllerin mevcut ödüllere olan etkisini belirler.
     * @param initialQ    Başlangıç Q değerini temsil eder. Bu parametre, Q değerlerinin başlangıç değerini belirler.
     *                    QLambdaLearner sınıfının constructor metodunu içermektedir.
     *                    Bu metod, stateCount, actionCount, alpha, gamma ve initialQ değerleri ile çağrıldığında, QLambdaLearner sınıfının nesnesini oluşturur.
     *                    Daha sonra, "e" adındaki Matrix nesnesi oluşturulur.
     *                    Bu Matrix nesnesi, stateCount ve actionCount değerleri ile birlikte oluşur.
     */
    public QLambdaLearner(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        super(stateCount, actionCount, alpha, gamma, initialQ);
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @return
     */
    public Matrix getEligibility() {
        return e;
    }

    /**
     * @param e
     */
    public void setEligibility(Matrix e) {
        this.e = e;
    }

    /**
     * @param currentStateId       Mevcut durumun benzersiz bir kimlik numarasını temsil eder. Bu parametre, güncelleme işleminin gerçekleştirildiği mevcut durumu belirtir.
     * @param currentActionId      Mevcut eylemin benzersiz bir kimlik numarasını temsil eder. Bu parametre, güncelleme işleminin gerçekleştirildiği mevcut eylemi belirtir.
     * @param nextStateId          Bir sonraki durumun benzersiz bir kimlik numarasını temsil eder. Bu parametre, güncelleme işleminden sonra geçiş yapılacak olan sonraki durumu belirtir.
     * @param actionsAtNextStateId Bir sonraki durumda mevcut olan eylemlerin kümesini temsil eder.
     * @param immediateReward      Anlık ödül değerini temsil eder. Bu parametre, mevcut durumda gerçekleştirilen eylemin ardından elde edilen anlık ödülü belirtir.
     *                             QLambdaLearner sınıfının update metodunu içermektedir.
     */
    @Override
    public void update(int currentStateId, int currentActionId, int nextStateId, Set<Integer> actionsAtNextStateId, double immediateReward) {
        double oldQ = model.getQ(currentStateId, currentActionId);

        double alpha = model.getAlpha(currentStateId, currentActionId);

        double gamma = model.getGamma();

        double maxQ = maxQAtState(nextStateId, actionsAtNextStateId);

        double td_error = immediateReward + gamma * maxQ - oldQ;

        int stateCount = model.getStateCount();
        int actionCount = model.getActionCount();

        e.set(currentStateId, currentActionId, e.get(currentStateId, currentActionId) + 1);

        /**
         * Öncelikle, geçerli durum ve eylem için eski Q değeri elde edilir.
         * Daha sonra, geçerli durum ve eylem için alpha değeri elde edilir.
         * Gamma değeri de elde edilir.
         * Bu döngüler, tüm durumlar ve tüm eylemler için Q değerlerini güncellemek için kullanılır.
         */
        for (int stateId = 0; stateId < stateCount; ++stateId) {
            for (int actionId = 0; actionId < actionCount; ++actionId) {
                oldQ = model.getQ(stateId, actionId);
                double newQ = oldQ + alpha * td_error * e.get(stateId, actionId);

                model.setQ(currentStateId, currentActionId, newQ);

                if (actionId != currentActionId) {
                    e.set(currentStateId, actionId, 0);
                } else {
                    e.set(stateId, actionId, e.get(stateId, actionId) * gamma * lambda);
                }
            }
        }


    }

}
