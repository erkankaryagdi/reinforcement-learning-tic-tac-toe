package org.example.models;


import org.example.utils.IndexValue;
import org.example.utils.Matrix;
import org.example.utils.Vec;
import lombok.Getter;
import lombok.Setter;

import java.util.*;


/**
 * @author erkankaryagdı
 * Q, durum-eylem kombinasyonunun modelidir.
 */
@Getter
@Setter
public class QModel {
    /**
     * (state_id, action_id) çifti için Q değeri
     * Q, durum-eylem kombinasyonunun modelidir, bunun bir durumun faydasından farklı olduğuna dikkat ediyorum.
     */
    private Matrix Q;
    /**
     * Öğrenme oranı için \alpha[s, a] değeri: alpha(state_id, action_id)
     */
    private Matrix alphaMatrix;

    /**
     * indirim faktörü
     */
    private double gamma = 0.7;

    private int stateCount;
    private int actionCount;

    public QModel(int stateCount, int actionCount, double initialQ) {
        this.stateCount = stateCount;
        this.actionCount = actionCount;
        Q = new Matrix(stateCount, actionCount);
        alphaMatrix = new Matrix(stateCount, actionCount);
        Q.setAll(initialQ);
        alphaMatrix.setAll(0.1);
    }

    public QModel(int stateCount, int actionCount) {
        this(stateCount, actionCount, 0.1);
    }

    public QModel() {

    }

    /**
     * @param rhs Karşılaştırılacak olan nesnenin referansını temsil eden bir Object türü.
     * @return boolean
     * Gelen objenin eşitlik kontrolünü yapıyorum.
     */
    @Override
    public boolean equals(Object rhs) {
        if (rhs != null && rhs instanceof QModel) {
            QModel rhs2 = (QModel) rhs;


            if (gamma != rhs2.gamma) return false;


            if (stateCount != rhs2.stateCount || actionCount != rhs2.actionCount) return false;

            if ((Q != null && rhs2.Q == null) || (Q == null && rhs2.Q != null)) return false;
            if ((alphaMatrix != null && rhs2.alphaMatrix == null) || (alphaMatrix == null && rhs2.alphaMatrix != null))
                return false;

            return !((Q != null && !Q.equals(rhs2.Q)) || (alphaMatrix != null && !alphaMatrix.equals(rhs2.alphaMatrix)));

        }
        return false;
    }

    /**
     * @return QModel
     * Objenin kendisini klonlar.
     */
    public QModel makeCopy() {
        QModel clone = new QModel();
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Karşılaştırılacak olan nesnenin referansını temsil eden bir Object türü.
     *            Gelen objeyi içe kopyalar.
     */
    public void copy(QModel rhs) {
        gamma = rhs.gamma;
        stateCount = rhs.stateCount;
        actionCount = rhs.actionCount;
        Q = rhs.Q == null ? null : rhs.Q.makeCopy();
        alphaMatrix = rhs.alphaMatrix == null ? null : rhs.alphaMatrix.makeCopy();
    }


    public double getQ(int stateId, int actionId) {
        return Q.get(stateId, actionId);
    }


    public void setQ(int stateId, int actionId, double Qij) {
        Q.set(stateId, actionId, Qij);
    }


    public double getAlpha(int stateId, int actionId) {
        return alphaMatrix.get(stateId, actionId);
    }


    public void setAlpha(double defaultAlpha) {
        this.alphaMatrix.setAll(defaultAlpha);
    }

    /**
     * @param stateId        İşlem yapılacak durumun kimliğini temsil eden bir tamsayı.
     * @param actionsAtState İşlem yapılacak durumda geçerli olan eylemlerin bir kümesini temsil eden Set<Integer> türünden bir nesne.
     * @return (stateId) maksimum Q değerine sahip aksiyonun indeksini ve değerini döndürür.
     * Aksiyonlar belirli bir durumda (actionsAtState) belirlenmiş olabilir veya tüm aksiyonlar için arama yapılabilir.
     * Bu arama Q matrisinin satır vektörünü (rowVector) kullanarak yapılır ve en yüksek değere sahip indeks ve değer geri döndürülür.
     */
    public IndexValue actionWithMaxQAtState(int stateId, Set<Integer> actionsAtState) {
        Vec rowVector = Q.rowAt(stateId);
        return rowVector.indexWithMaxValue(actionsAtState);
    }

    /**
     * @param initialQ Başlangıçtaki Q değerlerini temsil eden bir double sayı.
     *                 Q değişkeninin tüm elemanlarını initialQ değerine eşitler.
     */
    private void reset(double initialQ) {
        Q.setAll(initialQ);
    }

    /**
     * @param stateId        Durumun kimlik numarasını temsil eden bir tamsayı.
     * @param actionsAtState Belirli bir durumda mümkün olan eylemlerin bir kümesini temsil eden bir Set<Integer>.
     * @param random         Rastgele sayı üretmek için kullanılan java.util.Random sınıfından bir nesne.
     * @return stateId mevcut olan eylemler arasından softmax fonksiyonu kullanarak rastgele bir eylem seçer.
     * Eylemler, bir Set nesnesi olarak (actionsAtState) veya varsayılan olarak tüm eylemler (actionCount) olarak verilir.
     * Softmax fonksiyonu, her eylemin Q değerini (rowVector) kullanarak her eylem için olasılık değerini hesaplar.
     * Rastgele bir sayı (r) ile olasılık değerleri arasından karşılaştırılır ve olasılık değeri en yüksek olan eylem seçilir ve sonuç olarak geri döndürülür.
     */
    public IndexValue actionWithSoftMaxQAtState(int stateId, Set<Integer> actionsAtState, Random random) {
        Vec rowVector = Q.rowAt(stateId);
        double sum = 0;
        /**
         * `actionsAtState` değişkeni `null` ise kontrol edilir.
         * `actionsAtState` değişkeni boş bir küme (HashSet) olarak oluşturulur.
         * `actionCount` sayısı kadar döngü yapılır.
         * Her bir öğe, `actionsAtState` kümesine eklenir.
         */
        if (actionsAtState == null) {
            actionsAtState = new HashSet<>();
            for (int i = 0; i < actionCount; ++i) {
                actionsAtState.add(i);
            }
        }
        /**
         * Yeni bir boş ArrayList oluşturulur.
         * actionsAtState listesindeki her bir öğe için döngü yapılır.
         * Her bir öğe actions listesine eklenir.
         */
        List<Integer> actions = new ArrayList<>();
        for (Integer actionId : actionsAtState) {
            actions.add(actionId);
        }
        /**
         * Kumulatif olasılık değerlerini tutmak için bir dizi oluşturulur.
         * Toplam değeri hesaplamak için bir değişken tanımlanır.
         * Eylem listesindeki her bir eylem için işlemler yapılır.
         * Eylemin ağırlığı toplama eklenir.
         * Kumulatif olasılık değeri, toplam değerle güncellenir ve diziye atanır
         */
        double[] acc = new double[actions.size()];
        for (int i = 0; i < actions.size(); ++i) {
            sum += rowVector.get(actions.get(i));
            acc[i] = sum;
        }
        /**
         * Softmax değerlendirme yöntemini kullanarak verilen durumda maksimum Q değerine sahip bir eylemi seçmek için kullanılır.
         * İlk olarak, rastgele bir sayı (r) üretilir ve bu sayı, toplam değerlerin aralığında olmalıdır.
         * Ardından, döngü aracılığıyla her bir eylem için bir kümelenmiş toplam değer (acc) hesaplanır.
         * Her iterasyonda, toplam değer r'den büyük veya eşit olduğunda, bu eylem seçilir ve IndexValue nesnesine atanır.
         * Döngü tamamlandığında, seçilen eylem IndexValue nesnesi olarak döndürülür.
         */
        double r = random.nextDouble() * sum;
        /**
         * Sonuç için bir IndexValue nesnesi oluşturulur.
         * Eylem listesindeki her bir öğe için kontrol yapılır.
         * Kumulatif olasılık, rastgele sayıya eşit veya büyük hale gelene kadar kontrol edilir.
         * Seçilen eylem kimliği ve değeri IndexValue nesnesine kaydedilir
         */
        IndexValue result = new IndexValue();
        for (int i = 0; i < actions.size(); ++i) {
            if (acc[i] >= r) {
                int actionId = actions.get(i);
                result.setIndex(actionId);
                result.setValue(rowVector.get(actionId));
                break;
            }
        }
        /**
         * `result` değişkeni döndürülür
         */
        return result;
    }
}
