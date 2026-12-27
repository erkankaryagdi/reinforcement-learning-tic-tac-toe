package org.example.actionselection;

import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.util.Set;

/**
 * @author erkankaryagdı
 * QModel ve bir eylem durumunun setinden bir eylem seçmek için "selectAction" metodunu uygular.
 * Bu metod, verilen QModel'de verilen durum için maksimum Q değerine sahip olan eylemi seçer ve bu eylemi tanımlayan bir "IndexValue" nesnesini döndürür.
 */
public class GreedyActionSelectionStrategy extends AbstractActionSelectionStrategy {
    @Override
    public IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState) {
        return model.actionWithMaxQAtState(stateId, actionsAtState);
    }

    /**
     * @return Object
     * GreedyActionSelectionStrategy sınıfının bir nesnesinin klonunu oluşturmak için kullanılan bir clone yöntemini tanımlar.
     */
    @Override
    public Object clone() {
        GreedyActionSelectionStrategy clone = new GreedyActionSelectionStrategy();
        return clone;
    }

    /**
     * @param obj Karşılaştırma yapılmak istenen bir nesnedir. Object türündedir, bu nedenle herhangi bir sınıfın nesnesi olabilir.
     * @return boolean
     * Nesnenin bir diğer nesne ile eşit olup olmadığını kontrol etmek için kullanılan bir eşitlik metodunu tanımlar.
     */
    @Override
    public boolean equals(Object obj) {
        return obj != null && obj instanceof GreedyActionSelectionStrategy;
    }
}
