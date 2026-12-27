package org.example.learning.sarsa;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.example.actionselection.AbstractActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategy;
import org.example.actionselection.ActionSelectionStrategyFactory;
import org.example.actionselection.EpsilonGreedyActionSelectionStrategy;
import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.io.Serializable;
import java.util.Random;
import java.util.Set;

/**
 * @author erkankaryagdı
 * Sarsa öğrenme modelinin algoritmasıdır.
 * Sarsa yöntemini kullanarak makine öğrenmesi yapmak için bir SarsaLearner sınıfını tanımlar.
 * Sarsa yöntemi, bir durumda seçilen bir aksiyonun ardından verilen ödül ve sonraki duruma dayanarak mevcut durum-aksiyon çiftlerinin Q-değerlerini günceller.
 * Bu sınıf, Q-Model sınıfını kullanarak durumlar ve aksiyonlar için Q-değerlerini saklar ve EpsilonGreedyActionSelectionStrategy kullanarak aksiyon seçimini yapar
 */

public class SarsaLearner implements Serializable, Cloneable {
    protected QModel model;
    private ActionSelectionStrategy actionSelectionStrategy;

    public String toJson() {
        return JSON.toJSONString(this, SerializerFeature.BrowserCompatible);
    }

    public static SarsaLearner fromJson(String json) {
        return JSON.parseObject(json, SarsaLearner.class);
    }

    /**
     * @return SarsaLearner sınıfından bir nesnenin bir kopyasını oluşturur ve döndürür.
     */
    public SarsaLearner makeCopy() {
        SarsaLearner clone = new SarsaLearner();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs "SarsaLearner" nesnesinin bir başka "SarsaLearner" nesnesinin değerlerini kopyalamayı sağlar.
     *            İki nesnenin "model" ve "actionSelectionStrategy" özellikleri kopyalanır.
     */
    public void copy(SarsaLearner rhs) {
        model = rhs.model.makeCopy();
        actionSelectionStrategy = (ActionSelectionStrategy) ((AbstractActionSelectionStrategy) rhs.actionSelectionStrategy).clone();
    }

    /**
     * @param obj SarsaAgent sınıfının bir nesnesinin eşitlik kontrolünde karşılaştırılacağı nesneyi temsil eder.
     * @return SarsaLearner nesnenin başka bir SarsaLearner nesnesi ile eşit olup olmadığını kontrol etmek için yazılmış bir "equals()" metodudur.
     * Eğer her iki özellik de eşitse, metod true değerini döndürür, aksi takdirde false döndürür.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof SarsaLearner) {
            SarsaLearner rhs = (SarsaLearner) obj;
            if (!model.equals(rhs.model)) return false;
            return actionSelectionStrategy.equals(rhs.actionSelectionStrategy);
        }
        return false;
    }

    /**
     * @return "SarsaLearner" sınıfındaki "model" değişkenine erişme ve değer atama işlemlerini yapmak için kullanılır.
     * "getModel()" fonksiyonu sınıfın içindeki "model" değişkenini döndürür
     */
    public QModel getModel() {
        return model;
    }

    public void setModel(QModel model) {
        this.model = model;
    }


    public String getActionSelection() {
        return ActionSelectionStrategyFactory.serialize(actionSelectionStrategy);
    }

    public void setActionSelection(String conf) {
        this.actionSelectionStrategy = ActionSelectionStrategyFactory.deserialize(conf);
    }

    public SarsaLearner() {

    }

    /**
     * @param stateCount  SarsaLearner sınıfının bir örneğinin oluşturulması için kullanılacak durum (state) sayısını temsil eder.
     * @param actionCount SarsaLearner sınıfının bir örneğinin oluşturulması için kullanılacak eylem (action) sayısını temsil eder.
     *                    alpha (öğrenme oranı), gamma (diskont oranı) ve başlangıç Q değeri için varsayılan değerleri belirler.
     *                    (alpha = 0.1, gamma = 0.7, initialQ = 0.1).
     */
    public SarsaLearner(int stateCount, int actionCount) {
        this(stateCount, actionCount, 0.1, 0.7, 0.1);
    }

    /**
     * @param model                   Öğrenme modelini temsil eder.
     * @param actionSelectionStrategy Eylem seçim stratejisini temsil eder
     *                                Yeni bir SarsaLearner nesnesi oluşturmak için kullanılır ve girdi olarak verilen QModel ve ActionSelectionStrategy nesnelerini sınıfın içindeki ilgili alanlarına atar.
     */

    public SarsaLearner(QModel model, ActionSelectionStrategy actionSelectionStrategy) {
        this.model = model;
        this.actionSelectionStrategy = actionSelectionStrategy;
    }

    /**
     * @param stateCount  Durum sayısını temsil eder.
     * @param actionCount Eylem sayısını temsil eder.
     * @param alpha       Öğrenme hızını temsil eder.
     * @param gamma       İndirim faktörünü temsil eder.
     * @param initialQ    Başlangıç Q değerini temsil eder
     *                    durum sayısı, aksiyon sayısı, alpha (öğrenme oranı), gamma (diskont oranı) ve başlangıç Q değeri parametrelerini kabul eder.
     *                    Kurucu metod, Q modelini oluşturur, alpha ve gamma değerlerini ayarlar ve aksiyon seçme stratejisi olarak "Epsilon Greedy" stratejisini kullanır.
     */
    public SarsaLearner(int stateCount, int actionCount, double alpha, double gamma, double initialQ) {
        model = new QModel(stateCount, actionCount, initialQ);
        model.setAlpha(alpha);
        model.setGamma(gamma);
        actionSelectionStrategy = new EpsilonGreedyActionSelectionStrategy();
    }

    /**
     * @param args Main metoduna komut satırından argümanlar geçirilebilir ve bu argümanlar args dizisi içinde tutulur.
     *             Başlangıçta 100 durum ve 10 aksiyon bulunur ve SARSA öğrenme algoritması bu durumlar ve aksiyonlar üzerinde çalışır.
     *             Ardından 1000 kez bu adımları tekrar eder ve her bir adımda önceki durumdan yeni duruma geçerken kazanılan ödülü ve yeni durumdaki beklenen aksiyonu günceller.
     *             Q değerlerini günceller ve bu sayede en uygun aksiyonları seçer.
     */
    public static void main(String[] args) {
        int stateCount = 100;
        int actionCount = 10;

        SarsaLearner learner = new SarsaLearner(stateCount, actionCount);

        double reward = 0;
        Random random = new Random();
        int currentStateId = random.nextInt(stateCount);
        int currentActionId = learner.selectAction(currentStateId).getIndex();

        for (int time = 0; time < 1000; ++time) {
            /**
             *  Mevcut eylem kimliği yazdırılır
             */
            System.out.println("Controller does action-" + currentActionId);

            int newStateId = random.nextInt(actionCount);
            reward = random.nextDouble();
            /**
             * Yeni durum kimliği yazdırılır.
             * Kontrolcü ödül alır
             */
            System.out.println("Now the new state is " + newStateId);
            System.out.println("Controller receives Reward = " + reward);

            int futureActionId = learner.selectAction(newStateId).getIndex();

            System.out.println("Controller is expected to do action-" + futureActionId);
            /**
             * Öğrenici güncellenir (learn)
             */
            learner.update(currentStateId, currentActionId, newStateId, futureActionId, reward);
            /**
             * Mevcut durum ve eylem kimlikleri güncellenir.
             */
            currentStateId = newStateId;
            currentActionId = futureActionId;
        }
    }

    /**
     * @param stateId        Mevcut durumun kimlik numarasını temsil eden bir tamsayı.
     * @param actionsAtState Mevcut durumda mevcut olan eylemlerin bir kümesini temsil eden Set<Integer> türünde bir nesne.
     * @return En yüksek Q değerine sahip aksiyonu seçer ve bu aksiyonun indeksi ve değeri olarak geri döndürür.
     */
    public IndexValue selectAction(int stateId, Set<Integer> actionsAtState) {
        return actionSelectionStrategy.selectAction(stateId, model, actionsAtState);
    }

    /**
     * @param stateId Mevcut durumun kimlik numarasını temsil eden bir tamsayı.
     * @return Q değerlerini kontrol ederek en yüksek Q değerine sahip aksiyonu seçer ve bu aksiyonun indeksi ve değeri olarak geri döndürür.
     */
    public IndexValue selectAction(int stateId) {
        return selectAction(stateId, null);
    }

    /**
     * @param stateId         Güncellenen Q değerinin ilişkilendirildiği mevcut durumun kimlik numarasını temsil eden bir tamsayı.
     * @param actionId        Güncellenen Q değerinin ilişkilendirildiği mevcut eylemin kimlik numarasını temsil eden bir tamsayı.
     * @param nextStateId     Mevcut durumdan sonraki duruma geçildiğindeki durumun kimlik numarasını temsil eden bir tamsayı.
     * @param nextActionId    Mevcut durumdan sonraki durumda seçilen eylemin kimlik numarasını temsil eden bir tamsayı.
     * @param immediateReward Mevcut durumdan sonraki duruma geçilmesiyle elde edilen anlık ödülü temsil eden bir ondalık sayı.
     *                        Eski Q değerini alır, bunun yerine güncellenmiş Q değerini hesaplar ve model üzerinde günceller.
     */
    public void update(int stateId, int actionId, int nextStateId, int nextActionId, double immediateReward) {
        double oldQ = model.getQ(stateId, actionId);

        double alpha = model.getAlpha(stateId, actionId);

        double gamma = model.getGamma();

        double nextQ = model.getQ(nextStateId, nextActionId);

        double newQ = oldQ + alpha * (immediateReward + gamma * nextQ - oldQ);

        model.setQ(stateId, actionId, newQ);
    }


}
