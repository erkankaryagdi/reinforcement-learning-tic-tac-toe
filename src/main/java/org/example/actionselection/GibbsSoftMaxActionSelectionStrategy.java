package org.example.actionselection;


import org.example.models.QModel;
import org.example.utils.IndexValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "GibbsSoftMaxActionSelectionStrategy" adlı bir sınıfı tanımlar.
 * Bu sınıf, QModel adlı bir modeli ve bir durumun aksiyonlarının bir kümesini kullanarak bir aksiyon seçme işlemini yapar.
 * Seçilen aksiyon, modelin Q değerlerine dayanarak "softmax" yöntemi kullanılarak belirlenir.
 * Rastgele bir sayı kullanılarak belirlenen bu değer, durum için mevcut olan aksiyonlar arasından en yüksek Q değerine sahip olan aksiyonu seçer.
 */
public class GibbsSoftMaxActionSelectionStrategy extends AbstractActionSelectionStrategy {

    private Random random = null;


    public GibbsSoftMaxActionSelectionStrategy() {
        random = new Random();
    }

    public GibbsSoftMaxActionSelectionStrategy(Random random) {
        this.random = random;
    }

    /**
     * @return Object
     * GibbsSoftMaxActionSelectionStrategy sınıfının "clone" adlı bir metodunu tanımlar.
     * Bu metod, GibbsSoftMaxActionSelectionStrategy sınıfından bir nesne oluşturur ve bu nesnenin kopyasını döndürür.
     */
    @Override
    public Object clone() {
        GibbsSoftMaxActionSelectionStrategy clone = new GibbsSoftMaxActionSelectionStrategy();
        return clone;
    }

    /**
     * @param stateId        Bir durumu temsil eden bir tamsayı değeridir. Fonksiyon, bu duruma bağlı olarak bir eylem seçecektir.
     * @param model          QModel sınıfından bir nesnedir ve durum-eylem çiftlerinin değerlerini tahmin etmek için kullanılan bir model veya algoritmayı temsil eder.
     * @param actionsAtState Set<Integer> türündeki bir nesnedir ve belirli bir durumdaki mevcut olan eylemlerin bir koleksiyonunu temsil eder.
     * @return Verilen bir durum için mevcut olan aksiyonların bir listesini oluşturur.
     * Eğer "actionsAtState" adlı set boş değilse, bu set içindeki tüm aksiyonların id'leri listeye eklenir.
     * set boşsa, modelin aksiyon sayısı kadar döngü yapılır ve tüm aksiyonların id'leri listeye eklenir.
     */
    @Override
    public IndexValue selectAction(int stateId, QModel model, Set<Integer> actionsAtState) {
        List<Integer> actions = new ArrayList<Integer>();
        if (actionsAtState == null) {
            for (int i = 0; i < model.getActionCount(); ++i) {
                actions.add(i);
            }
        } else {
            for (Integer actionId : actionsAtState) {
                actions.add(actionId);
            }
        }

        /**
         * Oluşturulan aksiyonların listesi için aksiyonların olasılıklarını hesaplar.
         * İlk olarak, her aksiyon için bir p değeri "Math.exp(model.getQ(stateId, actionId))" fonksiyonu kullanılarak hesaplanır.
         * Daha sonra bu değerlerin toplamı "sum" değişkenine eklenir ve her bir p değeri "plist" adlı bir listeye eklenir.
         */
        double sum = 0;
        List<Double> plist = new ArrayList<Double>();
        for (int i = 0; i < actions.size(); ++i) {
            int actionId = actions.get(i);
            double p = Math.exp(model.getQ(stateId, actionId));
            sum += p;
            plist.add(sum);
        }

        /**
         * QModel verilerine dayalı olarak belirli bir durumda (stateId) bir aksiyon seçmenizi sağlar.
         * Aksiyonlar (actions) belirlenir ve her aksiyon için Q değeri (model.getQ(stateId, actionId)) öncelikli olarak hesaplanır.
         * Daha sonra bu değerlerin çarpanı (sum) hesaplanır ve her aksiyon için bu çarpanın bir kısmı (plist) belirlenir.
         */
        IndexValue iv = new IndexValue();
        iv.setIndex(-1);
        iv.setValue(Double.NEGATIVE_INFINITY);

        double r = sum * random.nextDouble();
        for (int i = 0; i < actions.size(); ++i) {

            if (plist.get(i) >= r) {
                int actionId = actions.get(i);
                iv.setValue(model.getQ(stateId, actionId));
                iv.setIndex(actionId);
                break;
            }
        }

        /**
         * Seçilen aksiyonun Q değeri ve aksiyonun indeksi ile birlikte döndürülen IndexValue nesnesi (iv) döndürülür.
         */
        return iv;
    }
}
