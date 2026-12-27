package org.example.utils;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author furkangunes
 * Vec adında bir sınıfdır.
 * Bu sınıf, vektörleri temsil etmek için kullanılır.
 * Sınıf, vektörün boyutunu, varsayılan değerini, vektörün içerdiği değerleri tutan bir mapi ve bir id değişkeni içerir.
 * Metodlar arasında vektörleri kopyalamak, vektörleri eşit olup olmadıklarını kontrol etmek, vektörleri normalize etmek gibi işlemler yapmak için metodlar bulunur.
 * Bu metodlar sayesinde vektörlerin boyutları, değerleri, normları gibi özellikleri kolayca elde edilir ve değiştirilir.
 */
@Getter
@Setter
public class Vec implements Serializable {
    private Map<Integer, Double> data = new HashMap<Integer, Double>();
    private int dimension;
    private double defaultValue;
    private int id = -1;

    /**
     * Boş vektör yaratır.
     */
    public Vec() {

    }

    /**
     * @param v Yeni vektörün temelindeki double dizisini temsil eder.
     *          Gelen arraye göre vektör yaratır.
     *          Verilen double dizisi (v) ile yeni bir vektör oluşturmak için kullanılan bir constructor'dır.
     */
    public Vec(double[] v) {
        for (int i = 0; i < v.length; ++i) {
            set(i, v[i]);
        }
    }

    /**
     * @param dimension Vektörün boyutunu temsil eder.
     *                  (Vec(int dimension)) Sadece boyutu verilen bir vektör oluşturmak için kullanılır.
     *                  Bu constructor, vektörün boyutunu tanımlar ve varsayılan değerini sıfır olarak ayarlar.
     */
    public Vec(int dimension) {
        this.dimension = dimension;
        defaultValue = 0;
    }

    /**
     * @param dimension Vektörün boyutunu temsil eder.
     * @param data      Vektörün bileşenlerini ve değerlerini temsil eden bir harita yapısıdır.
     *                  (Vec(int dimension, Map<Integer, Double> data)) ise boyutunu ve verilerini verilen bir map ile oluşan bir vektör oluşturmak için kullanılır.
     *                  Bu constructor, vektörün boyutunu tanımlar ve varsayılan değerini sıfır olarak ayarlar.
     */
    public Vec(int dimension, Map<Integer, Double> data) {
        this.dimension = dimension;
        defaultValue = 0;

        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            set(entry.getKey(), entry.getValue());
        }
    }

    /**
     * @return Vektörü kopyalar.
     */
    public Vec makeCopy() {
        Vec clone = new Vec(dimension);
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     *            Dışarıdan gelen vektörü içe kopyalar.
     *            Vec nesnesinin değerlerini kopyalamak için kullanılan bir metoddur.
     *            Öncelikle, varsayılan değer, kopyalanacak "Vec" nesnenin varsayılan değeri olarak ayarlanır.
     *            Sonra, boyut ve id değişkenleri de aynı şekilde kopyalanır.
     *            Daha sonra, "data" Map nesnesi temizlenir ve kopyalanacak "Vec" nesnesinin "data" Map nesnesindeki tüm girdiler kopyalanır.
     */
    public void copy(Vec rhs) {
        defaultValue = rhs.defaultValue;
        dimension = rhs.dimension;
        id = rhs.id;

        data.clear();
        for (Map.Entry<Integer, Double> entry : rhs.data.entrySet()) {
            data.put(entry.getKey(), entry.getValue());
        }
    }

    /**
     * @param i     Ayarlanacak bileşenin indeksini temsil eder.
     * @param value Ayarlanacak bileşenin değerini temsil eder.
     *              Vektörü gelen indekse göre değer atar.
     *              İndekste verilen bir değeri ayarlamak için kullanılan bir metoddur.
     *              Öncelikle, eğer verilen değer, varsayılan değer ile eşitse, hiçbir işlem yapılmaz ve metod geri döner.
     *              Daha sonra, verilen indekste verilen değer "data" Map nesnesine eklenir.
     *              Eğer verilen indeks, mevcut boyuttan büyükse, boyut değişkeni güncellenir ve verilen indekse eşit hale getirilir.
     */
    public void set(int i, double value) {
        if (value == defaultValue) return;

        data.put(i, value);
        if (i >= dimension) {
            dimension = i + 1;
        }
    }


    /**
     * @param i Ayarlanacak bileşenin indeksini temsil eder.
     * @return i.değeri döndürür.
     */
    public double get(int i) {
        return data.getOrDefault(i, defaultValue);
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Vektörlerin eşitliğini kontrol eder.
     * Nesnenin eşit olup olmadığını kontrol etmek için kullanılan bir eşitlik yöntemidir.
     * Verilen nesne null değil ve "Vec" sınıfından türetilmişse, iki nesnenin boyutları eşit mi kontrol edilir.
     * Boyutlar eşit değilse, false döndürülür. Sonra, iki nesnenin içindeki anahtar-değer çiftlerinin sayısı eşit mi kontrol edilir.
     * Sayılar eşit değilse, false döndürülür.
     * Daha sonra, her iki nesnenin içindeki anahtarlar karşılaştırılır ve eşleşen anahtarlar için değerler karşılaştırılır.
     * Herhangi bir değer eşleşmiyorsa, false döndürülür.
     * Son olarak, defaultValue değişkeni kontrol edilir ve eşleşmiyorsa, herhangi bir değer içermeyen indeksler için kontrol edilir.
     * Bir eşleşme yoksa, false döndürülür. Eğer tüm kontroller geçerli ise, true döndürülür
     */
    @Override
    public boolean equals(Object rhs) {
        if (rhs != null && rhs instanceof Vec) {
            Vec rhs2 = (Vec) rhs;
            if (dimension != rhs2.dimension) {
                return false;
            }

            if (data.size() != rhs2.data.size()) {
                return false;
            }

            for (Integer index : data.keySet()) {
                if (!rhs2.data.containsKey(index)) return false;
                if (!DoubleUtils.equals(data.get(index), rhs2.data.get(index))) {
                    return false;
                }
            }

            if (defaultValue != rhs2.defaultValue) {
                for (int i = 0; i < dimension; ++i) {
                    if (data.containsKey(i)) {
                        return false;
                    }
                }
            }

            return true;
        }

        return false;
    }

    /**
     * @param value Ayarlanacak bileşenin değerini temsil eder.
     *              Tüm indekslere value değerini atar.
     *              Bir "value" değeri ile tüm anahtar-değer çiftleri için Map nesnesinde "data" değişkeninde "defaultValue" değişkenine atar.
     *              Bu, tüm Map'deki anahtarların değerlerini verilen değere eşitler.
     */
    public void setAll(double value) {
        defaultValue = value;
        for (Integer index : data.keySet()) {
            data.put(index, defaultValue);
        }
    }

    /**
     * @param indices Maksimum değeri arayacağımız indekslerin kümesini temsil eder.
     * @return En yüksek değerli indeksi getirir.
     * "indices" adlı Set nesnesinde belirtilen indeksler arasındaki en büyük değeri içeren bir "IndexValue" nesnesi döndürür.
     * "indices" nesnesi null ise, tüm indeksler arasındaki en büyük değeri içeren bir "IndexValue" nesnesi döndürür.
     * "data" adlı bir Map nesnesi kullanılır ve her indeks için bir değer var.
     * Eğer indeks için bir değer yoksa, Double.NEGATIVE_INFINITY değeri kullanılır.
     */
    public IndexValue indexWithMaxValue(Set<Integer> indices) {
        if (indices == null) {
            return indexWithMaxValue();
        } else {
            IndexValue iv = new IndexValue();
            iv.setIndex(-1);
            iv.setValue(Double.NEGATIVE_INFINITY);
            for (Integer index : indices) {
                double value = data.getOrDefault(index, Double.NEGATIVE_INFINITY);
                if (value > iv.getValue()) {
                    iv.setIndex(index);
                    iv.setValue(value);
                }
            }
            return iv;
        }
    }

    /**
     * @return Verilen bir veri kümesi içerisinde en yüksek değere sahip index'i ve değeri döndüren bir fonksiyonu temsil eder.
     * Öncelikle, 'IndexValue' adında bir nesne oluşturulur ve bu nesnenin indexi ve değeri en küçük mümkün değere ayarlanır.
     * Daha sonra verilen veri kümesinde döngü ile her bir girdi için, girdinin değeri mevcut 'IndexValue' nesnesinin değerinden büyükse, 'IndexValue' nesnesinin değeri ve indexi güncellenir.
     * 'IndexValue' nesnesinin geçerli bir değeri yoksa, varsayılan değer atanır. Eğer 'IndexValue' nesnesinin değeri varsayılan değerden küçükse, veri kümesinde eksik olan indexler aranır.
     * İlk eksik index için 'IndexValue' nesnesinin değeri varsayılan değerle ve indexiyle güncellenir.
     * Son olarak, 'IndexValue' nesnesi döndürülür.
     */
    public IndexValue indexWithMaxValue() {
        IndexValue iv = new IndexValue();
        iv.setIndex(-1);
        iv.setValue(Double.NEGATIVE_INFINITY);


        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            if (entry.getKey() >= dimension) continue;

            double value = entry.getValue();
            if (value > iv.getValue()) {
                iv.setValue(value);
                iv.setIndex(entry.getKey());
            }
        }

        if (!iv.isValid()) {
            iv.setValue(defaultValue);
        } else {
            if (iv.getValue() < defaultValue) {
                for (int i = 0; i < dimension; ++i) {
                    if (!data.containsKey(i)) {
                        iv.setValue(defaultValue);
                        iv.setIndex(i);
                        break;
                    }
                }
            }
        }

        return iv;// 'IndexValue' nesnesi döndürülür.
    }

    /**
     * @param vlist Projeksiyonu gerçekleştireceğimiz vektör listesini temsil eder.
     * @return Vektörü (this) belirli bir vektör listesi (vlist) üzerinde ortogonal olarak projekte eder.
     * Öncelikle, 'b' vektörünün başlangıç değeri, 'this' vektörüdür.
     * Daha sonra, verilen vektör listesinde (vlist) döngü ile her bir vektör için, 'b' vektörü, kendisinin (b) o vektör (v) üzerinde yaptığı projeksiyonu çıkarılarak güncellenir.
     * Son olarak, projekte edilmiş ortogonal 'b' vektörü döndürülür.
     */
    public Vec projectOrthogonal(Iterable<Vec> vlist) {
        Vec b = this;
        for (Vec v : vlist) {
            b = b.minus(b.projectAlong(v));
        }

        return b;
    }

    /**
     * @param vlist Projeksiyonu gerçekleştireceğimiz vektör listesini temsil eder.
     * @param alpha Projeksiyon katsayılarını depolamak için kullanılan bir harita (map) yapısını temsil eder.
     * @return Vektör dizisi (vlist) içinde bulunan vektörlerin bize verilen bir vektörü (this) ne kadar yatay olarak benzediğini ve bu vektörlerin ortogonal (dik) kısmını hesaplamak için kullanılır.
     * Bu işlem sonucunda, her vektör için bir alpha değeri elde edilir ve son olarak b vektörünün ortogonal kısmı döndürülür.
     */
    public Vec projectOrthogonal(List<Vec> vlist, Map<Integer, Double> alpha) {
        Vec b = this;
        for (int i = 0; i < vlist.size(); ++i) {
            Vec v = vlist.get(i);
            double norm_a = v.multiply(v);

            if (DoubleUtils.isZero(norm_a)) {
                return new Vec(dimension);
            }
            double sigma = multiply(v) / norm_a;
            Vec v_parallel = v.multiply(sigma);

            alpha.put(i, sigma);

            b = b.minus(v_parallel);
        }

        return b;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Projeksiyon, vektörler arasındaki ilişkileri ifade etmek için kullanılan bir matematik kavramıdır.
     * Verilen vektörün normunun karesi hesaplanır.
     * Eğer bu norm sıfırdan farklıysa, öncelikle verilen vektörün çarpımı yapılır ve sonra bu çarpım ile verilen vektörün normunun karesi arasında bölme işlemi yapılır.
     * Bu işlem sonucu oluşan değer sigma olarak adlandırılır.
     * Son olarak, sigma ile verilen vektör arasında çarpım işlemi yapılır ve son olarak oluşan vektör geri döndürülür.
     */
    public Vec projectAlong(Vec rhs) {
        double norm_a = rhs.multiply(rhs);

        if (DoubleUtils.isZero(norm_a)) {
            return new Vec(dimension);
        }
        double sigma = multiply(rhs) / norm_a;
        return rhs.multiply(sigma);
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Vektör nesnesi ile bir sayı arasında çarpım işlemi yapar ve sonucu bir Vec nesnesi olarak döndürür.
     * Öncelikle, klon bir kopya yapar ve HashMap içinde belirli bir indekste bulunan değerler ile verilen sayı arasında çarpımlar yapılır.
     */
    public Vec multiply(double rhs) {
        Vec clone = (Vec) this.makeCopy();
        for (Integer i : data.keySet()) {
            clone.data.put(i, rhs * data.get(i));
        }
        return clone; //Bu değiştirilmiş klon nesnesi geri döndürülür.
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Gelen rhs ile vektörü çarpıyor.
     * Vektör nesnesinin çarpımını hesaplar ve sonucu double tipinde bir sayı olarak döndürür.
     */
    public double multiply(Vec rhs) {
        double productSum = 0;
        if (defaultValue == 0) {
            for (Map.Entry<Integer, Double> entry : data.entrySet()) {
                productSum += entry.getValue() * rhs.get(entry.getKey());
            }
        } else {
            for (int i = 0; i < dimension; ++i) { //Eğer defaultValue sıfır ise , HashMap ile çarpımlar toplanır, degilse iki vektörün için belirli bir indekste değerler alınır ve çarpımları hesaplanır ve çarpımlar toplamlarına eklenir.
                productSum += get(i) * rhs.get(i);
            }
        }
        /**
         * Ve sonucu geri döndürür.
         */
        return productSum;
    }

    /**
     * @param scalar Vektörün elemanlarını üssünü almak için kullanılan skaler değerdir.
     * @return Vektörün skaler kadar karesini alır.
     * Vektör nesnesinin her bir elemanını belirli bir skalar (double tipinde bir sayı) ile üst alır ve sonucu yeni bir Vec nesnesi olarak döndürür.
     * Bu işlem matematikte "element-wise power" olarak bilinir.
     * Bu kod, verilen Vec nesnesinin veri yapısı olarak kullanılan HashMap'i kullanarak bunu gerçekleştirir.
     * İlk olarak, her bir indekste değerler alınır ve skalar ile üstleri hesaplanır. Sonra, yeni bir Vec nesnesi oluşturulur ve hesaplanan üstler yeni Vec nesnesinin veri yapısına eklenir.
     */
    public Vec pow(double scalar) {
        Vec result = new Vec(dimension);
        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            result.data.put(entry.getKey(), Math.pow(entry.getValue(), scalar));
        }
        return result;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Vektörün toplamını alır.
     * Vec nesnesinin başka bir Vec nesnesiyle toplamını alır.
     * Sonucu yeni bir Vec nesnesi olarak döndürür.
     * İki vektör arasındaki toplam, her indeks için iki vektörün değerlerinin toplamıdır.
     * Bu kod, iki vektörün veri yapısı olarak kullanılan iki HashMap'i kullanarak bunu gerçekleştirir.
     * İlk olarak, her iki vektör için de belirli bir indekste değerler alınır ve toplamları hesaplanır.
     * Sonra, yeni bir Vec nesnesi oluşturulur ve hesaplanan toplamlar yeni Vec nesnesinin veri yapısına eklenir.
     */

    public Vec add(Vec rhs) {
        Vec result = new Vec(dimension);
        int index;
        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            index = entry.getKey();
            result.data.put(index, entry.getValue() + rhs.data.get(index));
        }
        for (Map.Entry<Integer, Double> entry : rhs.data.entrySet()) {
            index = entry.getKey();
            if (result.data.containsKey(index)) continue;
            result.data.put(index, entry.getValue() + data.get(index));
        }

        return result;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Vektörün farkını alır.
     * Bir Vec nesnesinin başka bir Vec nesnesiyle farkını alır.
     * Sonucu yeni bir Vec nesnesi olarak döndürür.
     * İki vektör arasındaki fark, her indeks için iki vektörün değerlerinin farkıdır.
     * Bu kod, iki vektörün veri yapısı olarak kullanılan iki HashMap'i kullanarak bunu gerçekleştirir.
     * İlk olarak, her iki vektör için de belirli bir indekste değerler alınır ve farkları hesaplanır.
     * Sonra, yeni bir Vec nesnesi oluşturulur ve hesaplanan farklar yeni Vec nesnesinin veri yapısına eklenir.
     */
    public Vec minus(Vec rhs) {
        Vec result = new Vec(dimension);
        int index;
        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            index = entry.getKey();
            result.data.put(index, entry.getValue() - rhs.data.get(index));
        }
        for (Map.Entry<Integer, Double> entry : rhs.data.entrySet()) {
            index = entry.getKey();
            if (result.data.containsKey(index)) continue;
            result.data.put(index, data.get(index) - entry.getValue());
        }

        return result;
    }

    /**
     * @return Vektörün toplamını alır.
     * Verilen "data" adlı bir map içindeki tüm değerlerin toplamını hesaplamak için kullanılmaktadır.
     * Bu toplam, map içindeki tüm girdilerin değerlerinin toplamı ile "defaultValue" değişkeni kullanılarak map içinde olmayan ancak dimension değişkeni tarafından belirlenen girdilerin sayısı kadar çarpılması sonucu elde edilen toplamın toplamıdır.
     * Bu kodun sonucu olarak, hesaplanan toplam değeri geri döndürülür.
     */
    public double sum() {
        double sum = 0;

        for (Map.Entry<Integer, Double> entry : data.entrySet()) {
            sum += entry.getValue();
        }
        sum += defaultValue * (dimension - data.size());

        return sum;
    }

    /**
     * @return Matrisin tüm elemanlarının toplamını hesaplar ve bunun sıfır olup olmadığını kontrol eder.
     * Matristeki tüm elemanların toplamı sıfırsa, metod true döndürür ve matris sıfır matrisidir.
     * Aksi takdirde, metod false döndürür ve matris sıfır matrisi değildir.
     */
    public boolean isZero() {
        return DoubleUtils.isZero(sum());
    }

    /**
     * @param level Norm hesaplamasında kullanılan norm seviyesini belirten bir tamsayı değeridir.
     * @return Vektörler için norm hesaplamak için kullanılır.
     * Norm, vektörün uzunluğunu ifade eder ve 1, 2 veya p normları olarak adlandırılabilir.
     * p norm, vektörün tüm elemanlarının p. kuvvetine kadar olan toplamının p. kuvvetinin köküdür.
     * Bu kod, 1, 2 ve p normlarını hesaplamak için kullanılır.
     */
    public double norm(int level) {
        if (level == 1) {
            double sum = 0;
            for (Double val : data.values()) {
                sum += Math.abs(val);
            }
            if (!DoubleUtils.isZero(defaultValue)) {
                sum += Math.abs(defaultValue) * (dimension - data.size());
            }
            /**
             * * 1 norm, vektörün tüm elemanlarının mutlak değerlerinin toplamıdır.
             */
            return sum;
            /**
             * * 2 norm, vektörün tüm elemanlarının karesinin toplamının kareköküdür.
             */
        } else if (level == 2) {
            double sum = multiply(this);
            if (!DoubleUtils.isZero(defaultValue)) {
                sum += (dimension - data.size()) * (defaultValue * defaultValue);
            }
            return Math.sqrt(sum);
        } else {
            double sum = 0;
            for (Double val : this.data.values()) {
                sum += Math.pow(Math.abs(val), level);
            }
            if (!DoubleUtils.isZero(defaultValue)) {
                sum += Math.pow(Math.abs(defaultValue), level) * (dimension - data.size());
            }
            return Math.pow(sum, 1.0 / level);
        }
    }

    /**
     * @return Matrisi normalize ediyorum.
     * normalize() metodunu tanımlar.
     * Normalize metodu, verilen vektörün 2 norm'unu hesaplar ve vektörün her elemanını bu norm değerine böler.
     * Bu işlem sonucunda, vektörün her elemanının toplamı 1 olur.
     * Bu metod, vektörün her elemanının oranını koruyan bir şekilde yeniden boyutlandırılmasını sağlar.
     * Eğer vektörün norm'u sıfır ise, boyutu aynı olan bir vektör döndürür.
     * Ayrıca, vektörün kopyasını oluşturarak orjinal veriyi değiştirmemektedir.
     */
    public Vec normalize() {
        double norm = norm(2);
        if (DoubleUtils.isZero(norm)) {
            return new Vec(dimension);
        }
        Vec clone = new Vec(dimension);
        clone.setAll(defaultValue / norm);

        for (Integer k : data.keySet()) {
            clone.data.put(k, data.get(k) / norm);
        }
        return clone;
    }
}
