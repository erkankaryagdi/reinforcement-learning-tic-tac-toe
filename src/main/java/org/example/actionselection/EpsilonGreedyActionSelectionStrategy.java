package org.example.actionselection;


import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.util.*;

/**
 * @author erkankaryagdı
 */
public class EpsilonGreedyActionSelectionStrategy extends AbstractActionSelectionStrategy {
    public static final String EPSILON = "epsilon";
    private Random random = new Random();

    /**
     * @return Object
     * EpsilonGreedyActionSelectionStrategy sınıfının nesnesinin kopyasını oluşturmak için clone() metodunun çalışmasını tanımlar.
     */
    @Override
    public Object clone() {
        EpsilonGreedyActionSelectionStrategy clone = new EpsilonGreedyActionSelectionStrategy();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs EpsilonGreedyActionSelectionStrategy sınıfından bir nesnedir. copy metoduna geçilen rhs nesnesi, kopyalanacak verileri içerir.
     *            "EpsilonGreedyActionSelectionStrategy" nesnesinin başka bir "EpsilonGreedyActionSelectionStrategy" nesnesindeki değerlerini kopyalama işlevini yerine getirir.
     *            Bu işlem, "random" değişkenini ve "attributes" mapini içerecektir.
     */
    public void copy(EpsilonGreedyActionSelectionStrategy rhs) {
        random = rhs.random;
        for (Map.Entry<String, String> entry : rhs.attributes.entrySet()) {
            attributes.put(entry.getKey(), entry.getValue());
        }
    }

    /**
     * @param obj Karşılaştırma yapılmak istenen bir nesnedir. Object türündedir, bu nedenle herhangi bir sınıfın nesnesi olabilir.
     * @return boolean
     * Bu metod, belirtilen nesnenin EpsilonGreedyActionSelectionStrategy sınıfından bir nesne olup olmadığını ve epsilon değerinin eşit olup olmadığını kontrol eder.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj instanceof EpsilonGreedyActionSelectionStrategy) {
            EpsilonGreedyActionSelectionStrategy rhs = (EpsilonGreedyActionSelectionStrategy) obj;
            if (epsilon() != rhs.epsilon()) return false;
            // if(!random.equals(rhs.random)) return false;
            return true;
        }
        return false;
    }

    /**
     * @return "EpsilonGreedyActionSelectionStrategy" nesnesi oluşturur ve epsilon değerini döndürür.
     * Eğer epsilon değeri verilmemişse varsayılan değer 0.1 olarak ayarlanır.
     */
    private double epsilon() {
        return Double.parseDouble(attributes.get(EPSILON));
    }


    public EpsilonGreedyActionSelectionStrategy() {
        epsilon(0.1);
    }

    /**
     * @param attributes HashMap<String, String> türündeki bir nesnedir ve yapılandırma özniteliklerini temsil eder.
     *                   "EpsilonGreedyActionSelectionStrategy" sınıfının constructor'ıdır ve HashMap tipindeki "attributes" değişkenini alır.
     *                   Bu constructor, hash map'deki değerleri "super" anahtar kelimesi ile üst sınıfın (base class) constructor'ına iletir.
     */
    public EpsilonGreedyActionSelectionStrategy(HashMap<String, String> attributes) {
        super(attributes);
    }

    /**
     * @param value Double türündeki bir değeri temsil eder. epsilon metodu, value parametresini kullanarak EPSILON olarak adlandırılan bir özniteliği (attributes) günceller.
     *              (epsilon değerini belirleyen faktör) epsilon stratejisi için bir özelliği olarak saklamak için kullanılan "attributes" Map nesnesine ekler.
     *              Bu epsilon değeri, seçilecek aksiyonların nasıl belirleneceğini tanımlayan bir faktördür
     */
    private void epsilon(double value) {
        attributes.put(EPSILON, "" + value);
    }

    /**
     * @param random Random sınıfından bir nesnedir ve rastgele sayı üretmek için kullanılır. EpsilonGreedyActionSelectionStrategy sınıfının yapılandırıcı metodu, random parametresini alır.
     *               epsilon-greedy aksiyon seçim stratejisi için bir constructor metodunu tanımlar.
     *               Constructor metod, rastgele sayı üretmek için bir "random" nesnesi alır ve epsilon değerini varsayılan olarak 0.1 olarak ayarlar.
     */
    public EpsilonGreedyActionSelectionStrategy(Random random) {
        this.random = random;
        epsilon(0.1);
    }

    /**
     * @param stateId        Bu, bir durumu temsil eden bir tamsayı değeridir. Fonksiyon, bu duruma bağlı olarak bir eylem seçecektir.
     * @param model          QModel sınıfından bir nesnedir ve durum-eylem çiftlerinin değerlerini tahmin etmek için kullanılan bir model veya algoritmayı temsil eder.
     * @param actionsAtState Set<Integer> türündeki bir nesnedir ve belirli bir durumdaki mevcut olan eylemlerin bir koleksiyonunu temsil eder.
     * @return "selectAction" metodunun yapısını tanımlar.
     * Metod, verilen bir "stateId", QModel ve actionsAtState (durumdaki aksiyonların kümesi) girdileriyle birlikte çalışır.
     * Bir random sayı üretilir ve eğer bu sayı 1 - epsilon değerinden küçükse, modelin durumdaki en yüksek Q değerine sahip aksiyonunu döndürür.
     */
    @Override
    public IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState) {
        if (random.nextDouble() < 1 - epsilon()) {
            return model.actionWithMaxQAtState(stateId, actionsAtState);
        } else {
            int actionId;
            if (actionsAtState != null && !actionsAtState.isEmpty()) {
                List<Integer> actions = new ArrayList<>(actionsAtState);
                actionId = actions.get(random.nextInt(actions.size()));
            } else {
                actionId = random.nextInt(model.getActionCount());
            }
            /**
             *  Belirli bir modelin getQ metodu kullanılarak, bir durum ve eylem için bir Q değeri alınır.
             *  Aldığımız Q değerini, IndexValue sınıfının bir örneğiyle birlikte döndürürüz.
             *  IndexValue sınıfı, bir eylem kimliği ve ona karşılık gelen bir değeri içeren bir veri yapısıdır.
             */
            double Q = model.getQ(stateId, actionId);
            return new IndexValue(actionId, Q);
        }
    }
}
