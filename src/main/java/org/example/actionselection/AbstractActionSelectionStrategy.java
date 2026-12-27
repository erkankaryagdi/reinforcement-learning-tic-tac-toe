package org.example.actionselection;

import org.example.models.QModel;
import org.example.models.UtilityModel;
import org.example.utils.IndexValue;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "AbstractActionSelectionStrategy" adında bir soyut sınıf tanımlar.
 * Bu sınıf, "ActionSelectionStrategy" arayüzünü uygular.
 * "QModel" ve "UtilityModel" gibi farklı modeller için aksiyon seçme stratejilerini uygulamak için kullanılabilir.
 */
public abstract class AbstractActionSelectionStrategy implements ActionSelectionStrategy {

    private String prototype;
    protected Map<String, String> attributes = new HashMap<String, String>();

    public String getPrototype() {
        return prototype;
    }

    /**
     * @param stateId        Bir durumu temsil eden bir tamsayı değeridir. Fonksiyon, bu duruma bağlı olarak bir eylem seçecek.
     * @param model          QModel nesnesidir. QModel, durum-eylem çiftlerinin değerlerini tahmin etmek için kullanılan bir model veya algoritmayı temsil eder.
     * @param actionsAtState Set<Integer> nesnesidir ve belirli bir durumda mevcut olan eylemlerin bir koleksiyonunu temsil eder.
     * @return QModel nesnesi, bir durum kimliği (stateId) ve bu durumdaki olası aksiyonların bir kümesi (actionsAtState) alan
     * bu verilere dayanarak seçilen bir aksiyonun IndexValue sınıfından bir nesnesini döndüren bir Java metodudur.
     */

    public IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState) {
        return new IndexValue();
    }

    /**
     * @param stateId        Bir durumu temsil eden bir tamsayı değeridir. Fonksiyon, bu duruma bağlı olarak bir eylem seçecek.
     * @param model          QModel nesnesidir. QModel, durum-eylem çiftlerinin değerlerini tahmin etmek için kullanılan bir model veya algoritmayı temsil eder.
     * @param actionsAtState Set<Integer> nesnesidir ve belirli bir durumda mevcut olan eylemlerin bir koleksiyonunu temsil eder.
     * @return stateId) ve bu durumdaki olası aksiyonların bir kümesi (actionsAtState) alan
     * bu verilere dayanarak seçilen bir aksiyonun IndexValue sınıfından bir nesnesini döndüren Java metodu içeren AbstractActionSelectionStrategy sınıfını tanımlar.
     */

    public IndexValue selectAction(int stateId, UtilityModel model, Set<Integer> actionsAtState) {
        return new IndexValue();
    }

    public AbstractActionSelectionStrategy() {
        prototype = this.getClass().getCanonicalName();
    }

    /**
     * @param attributes Özelliklerin anahtar-değer çiftleri olarak depolandığı bir HashMap<String, String> nesnesi.
     *                   AbstractActionSelectionStrategy sınıfının bir constructor'ıdır
     *                   HashMap<String, String> nesnesi parametre olarak alır.
     *                   Bu parametredeki değerleri sınıfın attributes değişkenine atar.
     */


    public AbstractActionSelectionStrategy(HashMap<String, String> attributes) {
        this.attributes = attributes;
        if (attributes.containsKey("prototype")) {
            this.prototype = attributes.get("prototype");
        }
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    /**
     * @param obj Karşılaştırma yapılmak istenen bir nesnedir. Object türündedir, bu nedenle herhangi bir sınıfın nesnesi olabilir.
     * @return boolean
     * "AbstractActionSelectionStrategy" sınıfının "equals" metodunu tanımlar.
     * Gelen obje ile eşitlik kontrolünü yapar.
     * Bu metod, bir "ActionSelectionStrategy" nesnenin eşitliğini kontrol etmek için kullanılır.
     * İki nesne eşit olduğunda, nesnenin "prototype" değeri aynı ve "attributes" map'indeki anahtarlar ve değerler de aynı olmalıdır.
     */
    @Override
    public boolean equals(Object obj) {
        ActionSelectionStrategy rhs = (ActionSelectionStrategy) obj;
        if (!prototype.equalsIgnoreCase(rhs.getPrototype())) return false;
        for (Map.Entry<String, String> entry : rhs.getAttributes().entrySet()) {
            if (!attributes.containsKey(entry.getKey())) {
                return false;
            }
            if (!attributes.get(entry.getKey()).equals(entry.getValue())) {
                return false;
            }
        }
        for (Map.Entry<String, String> entry : attributes.entrySet()) {
            if (!rhs.getAttributes().containsKey(entry.getKey())) {
                return false;
            }
            if (!rhs.getAttributes().get(entry.getKey()).equals(entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    /**
     * @return Object
     * Nesne kopyalanır.
     */
    @Override
    public abstract Object clone();
}
