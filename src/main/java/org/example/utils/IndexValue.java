package org.example.utils;

import lombok.Getter;
import lombok.Setter;

/**
 * @author furkangunes
 * @version 1.0.0
 * "IndexValue" adında bir Java sınıfıdır.Board class
 * Bu sınıf, bir index ve bir double değerinin tutulmasını sağlar.
 * Sınıf, iki tane yapılandırıcı metod içerir.
 * Birincisi, hiçbir parametre almayan ve hiçbir işlem yapmayan bir yapılandırıcıdır.
 * İkincisi, index ve value değerlerini alan bir yapılandırıcıdır.
 */
@Getter
@Setter
public class IndexValue {
    /**
     * indexvalue
     */
    private int index;
    private double value;

    public IndexValue() {

    }

    public IndexValue(int index, double value) {
        this.index = index;
        this.value = value;
    }

    /**
     * @return İndexin kopyasını yaratır.
     * Sınıf, bir nesnenin kopyasını oluşturmak için "makeCopy" metodunu içerir.
     * Bu metod, sınıfın yeni bir nesnesini oluşturur ve mevcut nesnenin index ve value değerlerini kopyalar.
     */
    public IndexValue makeCopy() {
        IndexValue clone = new IndexValue();
        clone.setValue(value);
        clone.setIndex(index);
        return clone;
    }

    /**
     * @param rhs Karşılaştırılacak olan nesne.
     * @return Gelen objenin indexe değere olan eşitligini kontrol eder.
     * Sınıf, "equals" metodunu yeniden tanımlar.
     * Bu metod, iki nesnenin index ve value değerlerini karşılaştırır ve eğer eşitse true döndürür.
     * Aksi halde false döndürür.
     */
    @Override
    public boolean equals(Object rhs) {
        if (rhs != null && rhs instanceof IndexValue) {
            IndexValue rhs2 = (IndexValue) rhs;
            return index == rhs2.index && value == rhs2.value;
        }
        return false;
    }

    /**
     * @return Sınıf, "isValid" metodunu içerir.
     * Bu metod, index değerinin -1 olup olmadığını kontrol eder.
     */
    public boolean isValid() {
        return index != -1;
    }

}
