package org.example.learning.sarsa;


import org.example.models.EligibilityTraceUpdateMode;
import org.example.utils.Matrix;

/**
 * @author erkankaryagdı
 * SARSA Lambda (Q-Learning yöntemi tabanlı) makine öğrenme algoritmasını uygulayan bir RL (Reinforcement Learning) yapay zeka sınıfıdır.
 * Sınıf, bir durum sayısı, bir aksiyon sayısı, bir alfa (öğrenme hızı), bir gamma (indirgeme oranı) ve bir başlangıç Q değeri ile inşa edilir.
 * Durumlar ve aksiyonlar arasındaki Q değerlerini günceller.
 */
public class SarsaLambdaLearner extends SarsaLearner {
    private double lambda = 0.9;
    private Matrix e;
    private EligibilityTraceUpdateMode traceUpdateMode = EligibilityTraceUpdateMode.ReplaceTrace;

    public EligibilityTraceUpdateMode getTraceUpdateMode() {
        return traceUpdateMode;
    }

    public void setTraceUpdateMode(EligibilityTraceUpdateMode traceUpdateMode) {
        this.traceUpdateMode = traceUpdateMode;
    }

    /**
     * @return "lambda" adında bir double değişkeninin getter ve setter metodlarını tanımlar.
     */
    public double getLambda() {
        return lambda;
    }

    public void setLambda(double lambda) {
        this.lambda = lambda;
    }

    /**
     * @return SarsaLambdaLearner sınıfının bir nesnenin kopyasını oluşturmasını sağlayan bir "clone" metodunu tanımlar.
     * "clone" metodu, this anahtar kelimesi ile çağırılan nesnenin kopyasını oluşturur ve döndürür.
     */
    @Override
    public Object clone() {
        SarsaLambdaLearner clone = new SarsaLambdaLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Kopyalama işlemi sırasında kullanılan SarsaAgent sınıfından bir nesneyi temsil eder.
     *            "SarsaLambdaLearner" sınıfındaki bir nesnenin özelliklerini başka bir "SarsaLearner" nesnesinden kopyalamak için kullanılan bir metodu tanımlar.
     */
    @Override
    public void copy(SarsaLearner rhs) {
        super.copy(rhs);

        SarsaLambdaLearner rhs2 = (SarsaLambdaLearner) rhs;
        lambda = rhs2.lambda;
        e = rhs2.e.makeCopy();
        traceUpdateMode = rhs2.traceUpdateMode;
    }

    /**
     * @param obj SarsaAgent sınıfının bir nesnesinin eşitlik kontrolünde karşılaştırılacağı nesneyi temsil eder.
     * @return (SarsaLambdaLearner) eşitliğinin kontrol edildiği bir equals metodu tanımlar.
     * Nesnenin eşitliği, super sınıfındaki (SarsaLearner) özellikleri ile birlikte lambda değeri, e nesnesinin eşitliği ve traceUpdateMode değerinin eşitliğine göre kontrol edilir.
     */
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof SarsaLambdaLearner) {
            SarsaLambdaLearner rhs = (SarsaLambdaLearner) obj;
            return rhs.lambda == lambda && e.equals(rhs.e) && traceUpdateMode == rhs.traceUpdateMode;
        }

        return false;
    }

    public SarsaLambdaLearner() {
        super();
    }

    /**
     * @param stateCount  SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak durum (state) sayısını temsil eder.
     * @param actionCount SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak eylem (action) sayısını temsil eder.
     *                    "stateCount" ve "actionCount" girdileri ile oluşturulan bir nesne üzerinde, "super" methodu çağırarak "SarsaLearner" sınıfından kalıtım alır.
     *                    "stateCount" x "actionCount" boyutunda bir "Matrix" nesnesi oluşturur.
     */
    public SarsaLambdaLearner(int stateCount, int actionCount) {
        super(stateCount, actionCount);
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @param stateCount  SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak durum (state) sayısını temsil eder.
     * @param actionCount SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak eylem (action) sayısını temsil eder.
     * @param alpha       SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak öğrenme oranını (learning rate) temsil eder.
     * @param gamma       SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak indirim faktörünü (discount factor) temsil eder.
     * @param initialQ    SarsaLambdaLearner sınıfının bir örneğinin oluşturulması için kullanılacak başlangıç Q değerini temsil eder.
     *                    SarsaLambdaLearner sınıfının bir constructor metodunu tanımlar.
     *                    stateCount ve actionCount değerlerini alır.
     *                    Bu değerleri kullanarak super anahtar kelimesi ile SarsaLearner sınıfındaki benzer constructor metodunu çağırır.
     *                    Daha sonra, Matrix tipinde bir e değişkeni oluşturur ve bu değişkenin değerini stateCount ve actionCount değerlerine göre ayarlar.
     */
    public SarsaLambdaLearner(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        super(stateCount, actionCount, alpha, gamma, initialQ);
        e = new Matrix(stateCount, actionCount);
    }

    /**
     * @param learner learner parametresi, mevcut bir SarsaLearner örneğinin kopyasını alarak yeni bir SarsaLambdaLearner örneği oluşturmak için kullanılır.
     *                "SarsaLambdaLearner" nesnesi oluşturur ve bu nesne için "learner" parametresinde verilen "SarsaLearner" nesnesinin değerlerini kopyalar.
     *                Ayrıca, "e" adında bir matris tanımlar
     */
    public SarsaLambdaLearner(SarsaLearner learner) {

        copy(learner);
        e = new Matrix(model.getStateCount(), model.getActionCount());
    }

    public Matrix getEligibility() {
        return e;
    }

    public void setEligibility(Matrix e) {
        this.e = e;
    }

    /**
     * @param currentStateId  Güncellenen durumun benzersiz kimliğini temsil eder. Bu, mevcut durumun bir tanımlayıcısıdır.
     * @param currentActionId Uygulanan eylemin benzersiz kimliğini temsil eder. Bu, mevcut eylemin bir tanımlayıcısıdır.
     * @param nextStateId     Gelecek durumun benzersiz kimliğini temsil eder. Bu, bir sonraki durumun bir tanımlayıcısıdır.
     * @param nextActionId    Gelecek durumda uygulanacak eylemin benzersiz kimliğini temsil eder. Bu, bir sonraki eylemin bir tanımlayıcısıdır.
     * @param immediateReward Anlık ödül değerini temsil eder. Bu, mevcut durumda alınan anlık ödülün bir sayısal değeridir.
     *                        Q değerinin güncellenmesini sağlar.
     */
    @Override
    public void update(int currentStateId, int currentActionId, int nextStateId, int nextActionId, double immediateReward) {

        /**
         * Geçerli Q değeri ($Q_t(s_t, a_t)$) hesaplanır.
         */
        double oldQ = model.getQ(currentStateId, currentActionId);

        /**
         * Öğrenme oranı (alpha) ve indirgeme oranı (gamma) değerleri model tarafından sağlanır.
         */
        double alpha = model.getAlpha(currentStateId, currentActionId);

        double gamma = model.getGamma();
        /**
         * Gelecekteki en iyi tahmin ($max_a Q_t(s_{t+1}, a)$) hesaplanır.
         */
        double nextQ = model.getQ(nextStateId, nextActionId);
        /**
         * TD hatası ($td_error$) hesaplanır ve Q değerinin güncellenmesi için kullanılır.
         */
        double td_error = immediateReward + gamma * nextQ - oldQ;

        int stateCount = model.getStateCount();
        int actionCount = model.getActionCount();
        /**
         * E matrisinin güncellenmesi ile birlikte Q değerlerinin tüm durum ve aksiyonlar için güncellenmesi gerçekleştirilir.
         */
        e.set(currentStateId, currentActionId, e.get(currentStateId, currentActionId) + 1);

        for (int stateId = 0; stateId < stateCount; ++stateId) {
            for (int actionId = 0; actionId < actionCount; ++actionId) {
                oldQ = model.getQ(stateId, actionId);

                double newQ = oldQ + alpha * td_error * e.get(stateId, actionId);

                model.setQ(stateId, actionId, newQ);

                if (actionId != currentActionId) {
                    e.set(currentStateId, actionId, 0);
                } else {
                    e.set(stateId, actionId, e.get(stateId, actionId) * gamma * lambda);
                }
            }
        }
    }

}
