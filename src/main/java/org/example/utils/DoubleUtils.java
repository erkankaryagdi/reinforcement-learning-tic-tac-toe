package org.example.utils;

/**
 * Doubledan kaynaklı bitsel değer hatalarını gidermek için oluşturulan sınıfdır.
 * "DoubleUtils" adında bir Java sınıfıdır.
 * Bu sınıf, kullanıcı tarafından belirtilen iki double değerin eşit olup olmadığını kontrol etmek için kullanılır.
 * Bir double değerin sıfır olup olmadığını kontrol etmek için iki yöntem içerir.
 */
public class DoubleUtils {
    /**
     * @param a1 Karşılaştırılacak olan double değer.
     * @param a2 Karşılaştırılacak olan double değer.
     * @return "equals" metodu, iki double değerinin eşit olup olmadığını kontrol etmek için kullanılır.
     * Bu metod, iki double değer arasındaki absolüt farkı alır ve bunu 1e-10'dan küçük olup olmadığına bakar.
     * Eğer absolüt fark 1e-10'dan küçükse, bu iki double değerinin eşit olduğu kabul edilir ve metod true değerini döndürür.
     */
    public static boolean equals(double a1, double a2) {
        return Math.abs(a1 - a2) < 1e-10;
    }

    /**
     * @param a Kontrol edilecek olan double değer.
     * @return "isZero" metodu, bir double değerin sıfır olup olmadığını kontrol etmek için kullanılır.
     * Bu metod, bir double değerin 1e-20'den küçük olup olmadığına bakar.
     */
    public static boolean isZero(double a) {
        return a < 1e-20;
    }
}
