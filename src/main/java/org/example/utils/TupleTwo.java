package org.example.utils;

/**
 * @param <T1> İlk öğenin türünü temsil eder.
 * @param <T2> İkinci öğenin türünü temsil eder.
 *             İki objeli bir classdır.
 *             İki farklı tipte veri içeren TupleTwo adında bir sınıf oluşturur.
 *             Bu sınıf, item1 ve item2 adında iki özellik içerir.
 *             Bu özellikler, TupleTwo sınıfının yapılandırıcısı tarafından ayarlanır ve daha sonra okunabilir veya yeniden ayarlanabilir.
 * @author furkangunes
 */
public class TupleTwo<T1, T2> {
    private T1 item1;
    private T2 item2;

    public TupleTwo(T1 item1, T2 item2) {
        this.item1 = item1;
        this.item2 = item2;
    }

    public T1 getItem1() {
        return item1;
    }

    public void setItem1(T1 item1) {
        this.item1 = item1;
    }

    public T2 getItem2() {
        return item2;
    }

    public void setItem2(T2 item2) {
        this.item2 = item2;
    }

    public static <U1, U2> TupleTwo<U1, U2> create(U1 item1, U2 item2) {
        return new TupleTwo<U1, U2>(item1, item2);
    }

    /**
     * @param o Karşılaştırılacak nesneyi temsil eder.
     * @return TupleTwo sınıfının eşitliğini kontrol etmek için kullanılan equals() metodunun yeniden yazılmış bir uygulamasıdır.
     * Metod ilk olarak, this nesnesinin girdi nesnesi o ile eşit olup olmadığını kontrol eder. Eğer eşitse true döndürür.
     * Sonra, TupleTwo sınıfındaki item1 ve item2 özellikleri ile girdi nesnesinin item1 ve item2 özellikleri karşılaştırılır.
     * Eğer herhangi bir özellik eşit değilse false döndürür, aksi halde true döndürür.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        TupleTwo<?, ?> tupleTwo = (TupleTwo<?, ?>) o;

        if (item1 != null ? !item1.equals(tupleTwo.item1) : tupleTwo.item1 != null)
            return false;
        return item2 != null ? item2.equals(tupleTwo.item2) : tupleTwo.item2 == null;

    }

    /**
     * @return TupleTwo sınıfının hash kodunu hesaplamak için kullanılan hashCode() metodudur.
     * Metod, TupleTwo sınıfındaki item1 ve item2 özelliklerinin hash kodlarını hesaplar.
     * Eğer item1 veya item2 null ise 0 değerini kullanır.
     * Daha sonra item1 ve item2 özelliklerinin hash kodları toplanır ve 31 ile çarpılır.
     * Bu, özelliklerin hash kodlarının birleştirilmesini sağlar ve nihai sonuç olarak TupleTwo nesnesinin hash kodu döndürülür.
     */
    @Override
    public int hashCode() {
        int result = item1 != null ? item1.hashCode() : 0;
        result = 31 * result + (item2 != null ? item2.hashCode() : 0);
        return result;
    }
}
