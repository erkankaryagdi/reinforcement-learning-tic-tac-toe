package org.example.utils;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author furkangunes
 * Bu, bir Matrix nesnesini tanımlayan bir Java sınıfıdır.
 * Matrix sınıfı, bir satır haritasından (Map<Integer, Vec>) ve matrisin satır ve sütun sayısını depolayan iki tam sayıdan oluşur.
 * Matrisi oluşturmak ve işlemek için set(), get(), makeCopy(), copy(), setAll() ve columnVectors() gibi yöntemleri kullanıyorum.
 * Özel alanları için Getter ve Setter ek açıklamalarını ekliyorum.
 */
@Getter
@Setter
public class Matrix implements Serializable {
    private Map<Integer, Vec> rows = new HashMap<>();
    private int rowCount;
    private int columnCount;
    private double defaultValue;

    public Matrix() {

    }

    /**
     * @param A İnşa edilecek matrisin temelini oluşturan 2D double dizisi.
     *          AxA bir matris yaratır.
     *          Bu kod, verilen bir 2 boyutlu dizi olan A matrisini kullanarak bir Matrix nesnesi oluşturur.
     *          İlk olarak, A matrisinin satırları için döngü oluşturulur ve her satır için, satırın içindeki sütunlar için bir döngü oluşturulur.
     *          Her bir hücrenin değeri, belirtilen satır ve sütun indekslerine göre set metodu ile matriste ayarlanır.
     */
    public Matrix(double[][] A) {
        for (int i = 0; i < A.length; ++i) {
            double[] B = A[i];
            for (int j = 0; j < B.length; ++j) {
                set(i, j, B[j]);
            }
        }
    }

    /**
     * @param rowIndex  Güncellenecek veya ayarlanacak satırın indeksi.
     * @param rowVector Yeni satır vektörü.
     *                  Bu kod, verilen satır indeksine ve satır vektörüne göre bir matriste satırı ayarlar.
     *                  Öncelikle, verilen satır vektörünün indeksi satır indeksi olarak ayarlanır.
     *                  Daha sonra, belirtilen satır indeksine ve satır vektörüne göre rows adlı bir hashmap içinde satırı saklar.
     */
    public void setRow(int rowIndex, Vec rowVector) {
        rowVector.setId(rowIndex);
        rows.put(rowIndex, rowVector);
    }

    /**
     * @param dimension Oluşturulacak birim matrisin boyutu.
     * @return Bu kod, verilen boyut değerine göre bir identity (kimlik) matrisi oluşturur.
     * Öncelikle, verilen boyut değerine göre bir Matrix nesnesi oluşturulur.
     * Daha sonra, matrisin satır sayısı kadar bir döngü oluşturulur.
     * Her döngü içinde, matrisin köşegen hücrelerine 1 değeri atanır.
     * Bu işlem sonunda oluşan matris kimlik matrisidir. Bu metod sonunda oluşan matris döndürülür.
     */
    public static Matrix identity(int dimension) {
        Matrix m = new Matrix(dimension, dimension);
        for (int i = 0; i < m.getRowCount(); ++i) {
            m.set(i, i, 1);
        }
        return m;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Objenin esitligini kontrol ediyor.
     * Bu kod, Matrix sınıfının equals metodunun override edilmiş halidir.
     * Bu metod, verilen bir nesnenin (rhs) Matrix sınıfından bir nesne olup olmadığını ve eşit olup olmadığını kontrol eder.
     * Öncelikle, verilen nesnenin null olmadığı ve Matrix sınıfından bir nesne olduğu kontrol edilir.
     * Eğer verilen nesne Matrix sınıfından bir nesne değilse, false döndürülür.
     */
    @Override
    public boolean equals(Object rhs) {
        /**
         * Verilen nesnenin satır ve sütun sayısı ile karşılaştırılır.
         * Eğer satır ve sütun sayıları eşit değilse, false döndürülür.
         */
        if (rhs != null && rhs instanceof Matrix) {
            Matrix rhs2 = (Matrix) rhs;
            if (rowCount != rhs2.rowCount || columnCount != rhs2.columnCount) {
                return false;
            }
            /**
             * Sonra, defaultValue değerleri ile karşılaştırılır.
             * Eğer eşitse, rows adlı hashmap içindeki her bir satırın eşit olup olmadığı kontrol edilir.
             * Eğer eşit değilse, false döndürülür.
             * Eğer defaultValue değerleri farklı ise, her bir hücrenin değeri kontrol edilir ve eşit olmadığı takdirde false döndürülür.
             */
            if (defaultValue == rhs2.defaultValue) {
                for (Integer index : rows.keySet()) {
                    if (!rhs2.rows.containsKey(index)) return false;
                    if (!rows.get(index).equals(rhs2.rows.get(index))) {
                        System.out.println("failed!");
                        return false;
                    }
                }
                /**
                 * Sonra, defaultValue değerleri ile karşılaştırılır.
                 * Eğer eşitse, rows adlı hashmap içindeki her bir satırın eşit olup olmadığı kontrol edilir.
                 * Eğer eşit değilse, false döndürülür.
                 * Eğer defaultValue değerleri farklı ise, her bir hücrenin değeri kontrol edilir ve eşit olmadığı takdirde false döndürülür.
                 */
                for (Integer index : rhs2.rows.keySet()) {
                    if (!rows.containsKey(index)) return false;
                    if (!rhs2.rows.get(index).equals(rows.get(index))) {
                        System.out.println("failed! 22");
                        return false;
                    }
                }
            } else {
                /**
                 * Eğer defaultValue değerleri farklı ise, her bir hücrenin değeri kontrol edilir ve eşit olmadığı takdirde false döndürülür.
                 */
                for (int i = 0; i < rowCount; ++i) {
                    for (int j = 0; j < columnCount; ++j) {
                        if (this.get(i, j) != rhs2.get(i, j)) {
                            return false;
                        }
                    }
                }
            }

            return true;
        }

        return false;
    }

    /**
     * @return Matrisin kopyasını yaratır.
     * Bu kod, bir matrisin kopyasını oluşturmaya yarar.
     * Yeni bir Matrix nesnesi oluşturulur ve bu nesnenin satır ve sütun sayısı, kopyalanacak matrisin satır ve sütun sayısıyla aynıdır.
     */
    public Matrix makeCopy() {
        Matrix clone = new Matrix(rowCount, columnCount);
        clone.copy(this);
        return clone;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     *            Parametreden gelen matrisi içe kopyalar.
     *            Bir matrisin içeriğini başka bir matris'e kopyalamak için kullanılır.
     *            İlk olarak, kopyalanacak matrisin satır ve sütun sayısı kopyalanan matrisin satır ve sütun sayılarıyla aynı olarak ayarlanır.
     *            Aynı zamanda, kopyalanacak matrisin varsayılan değeri de kopyalanan matrisin varsayılan değeri olarak ayarlanır.
     */
    public void copy(Matrix rhs) {
        rowCount = rhs.rowCount;
        columnCount = rhs.columnCount;
        defaultValue = rhs.defaultValue;
        /**
         * Sonra, kopyalanacak matrisin içeriği temizlenir ve kopyalanan matrisin içeriği kopyalanacak matris'e kopyalanır.
         */
        rows.clear();

        for (Map.Entry<Integer, Vec> entry : rhs.rows.entrySet()) {
            rows.put(entry.getKey(), entry.getValue().makeCopy());
        }
    }


    /**
     * @param rowIndex    Değerin atanacağı matrisin satır indeksi.
     * @param columnIndex Değerin atanacağı matrisin sütun indeksi.
     * @param value       Atanacak olan değer.
     *                    Matrisin bir hücresinin değeri set edilir.
     *                    Belirtilen satır ve sütun indekslerine sahip bir matriste belirtilen değeri ayarlar.
     */
    public void set(int rowIndex, int columnIndex, double value) {
        Vec row = rowAt(rowIndex);
        row.set(columnIndex, value);
        if (rowIndex >= rowCount) {
            rowCount = rowIndex + 1;
        }
        if (columnIndex >= columnCount) {
            columnCount = columnIndex + 1;
        }
    }


    /**
     * @param rowCount    Matrisin satır sayısı.
     * @param columnCount Matrisin sütun sayısı.
     *                    row ve column göre matris yaratır.
     *                    Bir matris oluşturmak için kullanılır.
     *                    Matrisin satır ve sütun sayısını belirler.
     *                    Varsayılan değer olarak 0 ayarlar.
     *                    Ayrıca, belirli bir satırın dizinine göre satırı döndürür.
     *                    Eğer satır daha önce oluşturulmamışsa, yeni bir "Vec" nesnesi oluşturur ve tüm değerleri varsayılan değere ayarlar.
     *                    Daha sonra, satırın dizinini ve o satırı "rows" adlı bir hashmap'e ekler.
     */
    public Matrix(int rowCount, int columnCount) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.defaultValue = 0;
    }

    /**
     * @param rowIndex rowIndex parametresi, rowAt metoduna geçirilen satırın indisini belirtir.
     * @return Belirli bir satırın Vec nesnesini döndürür.
     * İlgili satırın Vec nesnesi alınır.
     * Yeni bir Vec nesnesi oluşturulur ve varsayılan değerlerle doldurulur.
     * Oluşturulan Vec nesnesi, ilgili satırın indis değeriyle ilişkilendirilerek `rows` haritasına eklenir.
     */
    public Vec rowAt(int rowIndex) {
        Vec row = rows.get(rowIndex);
        if (row == null) {
            row = new Vec(columnCount);
            row.setAll(defaultValue);
            row.setId(rowIndex);
            rows.put(rowIndex, row);
        }
        return row;
    }

    /**
     * @param value Atanacak olan değer.
     *              Gelen değer tüm hücrelere atanır.
     *              Verilen bir değerle tüm matrisin değerlerini değiştirir.
     *              Öncelikle, matristeki varsayılan değer değiştirilir.
     *              Sonra, matristeki tüm satırların değerleri verilen değerle değiştirilir.
     *              Bu işlem tüm matrisin elemanlarının aynı değerle değiştirilmesini sağlar.
     */
    public void setAll(double value) {
        defaultValue = value;
        for (Vec row : rows.values()) {
            row.setAll(value);
        }
    }

    /**
     * @param rowIndex    İstenen elemanın bulunduğu satırın indeksi.
     * @param columnIndex İstenen elemanın bulunduğu sütunun indeksi.
     * @return Koordinatlara göre hücrenin değeri çekilir.
     * Belirtilen satır ve sütun indekslerine göre matrisin içinde bulunan bir değeri döndürür.
     * Öncelikle, belirtilen satır indeksi için bir "Vec" nesnesi çağırılır ve eğer bu nesne yoksa, yeni bir "Vec" nesnesi oluşturulur ve sütun sayısına göre ayarlanır.
     * Oluşturulan veya önceden var olan "Vec" nesnesinden belirtilen sütun indeksine göre değer döndürülür.
     */
    public double get(int rowIndex, int columnIndex) {
        Vec row = rowAt(rowIndex);
        return row.get(columnIndex);
    }

    /**
     * @return Var olan matris kolonları liste halinde geri döndürür.
     * Verilen matrisin sütun vektörlerini döndürür.
     * Kod, matrisin sütun sayısını alır ve her bir sütun için bir vektör oluşturur.
     * Daha sonra, her bir satır için matristeki değerleri vektörün ilgili indeksine atar ve tüm sütun vektörlerini bir liste olarak geri döndürür.
     */
    public List<Vec> columnVectors() {
        Matrix A = this;
        int n = A.getColumnCount();
        int rowCount = A.getRowCount();

        List<Vec> Acols = new ArrayList<Vec>();
        /**
         * Matrisin sütunları için döngü yapılır.
         * Yeni bir Vec nesnesi oluşturulur ve varsayılan değerle doldurulur.
         */
        for (int c = 0; c < n; ++c) {
            Vec Acol = new Vec(rowCount);
            Acol.setAll(defaultValue);
            Acol.setId(c);
            /**
             * Her bir satır için işlemler yapılır.
             * Vec nesnesinin ilgili indisine matrisin ilgili elemanı atanır.
             */
            for (int r = 0; r < rowCount; ++r) {
                Acol.set(r, A.get(r, c));
            }
            /**
             * Oluşturulan Vec nesnesi Acols listesine eklenir.
             */
            Acols.add(Acol);
        }
        /**
         * `Acols` değişkeni döndürülür.
         */
        return Acols;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return iki matrisin çarpımını hesaplamak için kullanılır.
     * İlk olarak, kontrol edilir ve eğer ilk matrisin kolon sayısı ile ikinci matrisin satır sayısı eşit değilse hata mesajı verilir ve null döndürülür.
     * Sonra, sonuç matrisi oluşturulur ve tüm değerleri varsayılan değer olarak ayarlanır.
     * İkinci matrisin sütunları listesine erişilir ve her satır için her sütun ile çarpılır.
     * Elde edilen değerler sonuç matrisine atanır ve sonuç matrisi döndürülür.
     */
    public Matrix multiply(Matrix rhs) {
        if (this.getColumnCount() != rhs.getRowCount()) {
            System.err.println("1.Matrisin kolon sayısı ile 2.Matrisin satır sayısı eşit olmalıdır.");
            return null;
        }

        Vec row1;
        Vec col2;

        Matrix result = new Matrix(getRowCount(), rhs.getColumnCount());
        result.setAll(defaultValue);

        List<Vec> rhsColumns = rhs.columnVectors();
        /**
         * `rows` mapindeki her bir öğe için döngü yapılır.
         * Satırın indis değeri alınır.
         * rhsColumns listesinin her bir öğesi için döngü yapılır.
         * Sütunun değeri alınır.
         * Sonucun ilgili indisine, satırı sütunla çarpıp sonucu yerleştirir.
         */
        for (Map.Entry<Integer, Vec> entry : rows.entrySet()) {
            int r1 = entry.getKey();
            row1 = entry.getValue();
            for (int c2 = 0; c2 < rhsColumns.size(); ++c2) {
                col2 = rhsColumns.get(c2);
                result.set(r1, c2, row1.multiply(col2));
            }
        }
        /**
         * `result` değişkeni döndürülür.
         */
        return result;
    }

    /**
     * @return Verilen matrisin simetrik olup olmadığını kontrol etmek için kullanılır.
     * Eğer matrisin satır sayısı ve sütun sayısı eşit değilse, matris simetrik değildir ve false döndürür.
     * Eğer satır sayısı ve sütun sayısı eşitse, matrisin her bir hücresi için satır ve sütun indeksleri arasındaki eşitliği kontrol eder.
     * Eğer herhangi bir hücre için satır ve sütun indeksleri arasındaki değerler eşit değilse, matris simetrik değildir ve false döndürür.
     * Eğer tüm hücreler için satır ve sütun indeksleri arasındaki değerler eşitse, matris simetriktir ve true döndürür.
     */
    @JSONField(serialize = false)
    public boolean isSymmetric() {
        if (getRowCount() != getColumnCount()) return false;

        for (Map.Entry<Integer, Vec> rowEntry : rows.entrySet()) {
            int row = rowEntry.getKey();
            Vec rowVec = rowEntry.getValue();

            for (Integer col : rowVec.getData().keySet()) {
                if (row == col.intValue()) continue;
                if (DoubleUtils.equals(rowVec.get(col), this.get(col, row))) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * @param rhs Karşılaştırılacak nesne.
     * @return Bir matris ile bir vektörün çarpımını yapar.
     */
    public Vec multiply(Vec rhs) {
        if (this.getColumnCount() != rhs.getDimension()) {
            System.err.println("Matrisin kolon sayısı Vektörün uzunluğuna eşit olmalıdır.");
        }

        /**
         * Eğer matrisin kolon sayısı vektörün boyutu ile eşit değilse, hata mesajı verir.
         * Daha sonra, her satır için matrisin satır vektörü ve vektörün çarpımını hesaplar ve sonuç olarak bir vektör döndürür.
         */
        Vec row1;
        Vec result = new Vec(getRowCount());
        for (Map.Entry<Integer, Vec> entry : rows.entrySet()) {
            row1 = entry.getValue();
            result.set(entry.getKey(), row1.multiply(rhs));
        }
        return result;
    }


}
