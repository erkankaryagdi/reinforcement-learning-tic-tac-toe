package org.example.actionselection;


import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.util.Random;
import java.util.Set;

/**
 * @author erkankaryagdı
 * SoftMaxActionSelectionStrategy classdır.
 * QModel'i kullanarak bir eylem seçim yapmak için kullanılabilecek bir yöntemi (selectAction) ve bu yöntemi kullanarak seçilen eylemin yapılandırılmasını sağlar.
 */
public class SoftMaxActionSelectionStrategy extends AbstractActionSelectionStrategy {
    private Random random = new Random();

    /**
     * @return Object
     * SoftMaxActionSelectionStrategy sınıfının bir nesnesinin kopyasını oluşturmak için kullanılan clone() metodunu yinelemektedir.
     */
    @Override
    public Object clone() {
        SoftMaxActionSelectionStrategy clone = new SoftMaxActionSelectionStrategy(random);
        return clone;
    }

    /**
     * @param obj Karşılaştırma yapılmak istenen bir nesnedir. Object türündedir, bu nedenle herhangi bir sınıfın nesnesi olabilir.
     * @return boolean
     * SoftMaxActionSelectionStrategy sınıfının "equals" metodunu tanımlar.
     * Metod, bir nesnenin SoftMaxActionSelectionStrategy sınıfından bir instance olup olmadığını kontrol eder.
     */
    @Override
    public boolean equals(Object obj) {
        return obj != null && obj instanceof SoftMaxActionSelectionStrategy;
    }

    public SoftMaxActionSelectionStrategy() {

    }

    /**
     * @param random Random sınıfından bir nesnedir ve rastgele sayı üretmek için kullanılır.
     *               SoftMaxActionSelectionStrategy sınıfının bir constructor metodudur.
     *               Bir "Random" nesnesi alır ve sınıf içindeki "random" değişkenine atar.
     */
    public SoftMaxActionSelectionStrategy(Random random) {
        this.random = random;
    }

    /**
     * @param stateId        Bir durumu temsil eden bir tamsayı değeridir. Fonksiyon, bu duruma bağlı olarak bir eylem seçecektir.
     * @param model          QModel sınıfından bir nesnedir ve durum-eylem çiftlerinin değerlerini tahmin etmek için kullanılan bir model veya algoritmayı temsil eder.
     * @param actionsAtState Set<Integer> türündeki bir nesnedir ve belirli bir durumdaki mevcut olan eylemlerin bir koleksiyonunu temsil eder.
     * @return (stateId) Q değerleri üzerinden SoftMax yöntemi kullanarak durum için bir eylem (IndexValue) seçer.
     * Eylemi model (QModel) üzerinden belirlenen eylemler arasından seçer (actionsAtState).
     */
    @Override
    public IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState) {
        return model.actionWithSoftMaxQAtState(stateId, actionsAtState, random);
    }
}
