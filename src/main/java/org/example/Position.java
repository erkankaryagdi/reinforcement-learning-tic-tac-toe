package org.example;

import lombok.Getter;
import lombok.Setter;

/**
 * @author erkankaryagdı
 * "Position" adında bir sınıf tanımlamaktadır.
 * Bu sınıf, x ve y koordinatlarını içermektedir.
 * Bu sınıf ayrıca iki adet constructor metodu içermektedir.
 * Birincisi, hiçbir parametre almayan ve hiçbir işlem yapmayan bir constructor metodu, ikincisi ise iki parametre alan (x ve y) bir constructor metodu.
 * Bu sınıf ayrıca, "toInteger" ve "fromInteger" adlı iki adet metod içermektedir. "toInteger" metodu, bir "Board" nesnesi ve x, y koordinatlarını kullanarak bir tam sayıya dönüştürür.
 * "fromInteger" metodu, bir "Board" nesnesi ve bir tam sayı kullanarak x, y koordinatlarını içeren bir "Position" nesnesi oluşturur.
 */
@Getter
@Setter
public class Position {
    private int x;
    private int y;
    public int BOUND;


    public Position() {

    }

    /**
     * @param x parametresi, bir noktanın x koordinatını temsil eder.
     * @param y parametresi, bir noktanın y koordinatını temsil eder.
     *          x ve y değerleri verilen bir pozisyonun x ve y değerlerini saklayan bir nesne oluşturmak için kullanılan bir "Position" sınıfının constructor'ıdır.
     */

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @param board bir Board nesnesini (board parametresi) ve bir tam sayı değerini döndürür.
     * @return Pozisyonlari numaralandırır.
     */
    public int toInteger(Board board) {
        return x * board.size() + y;
    }

    /**
     * @param board    parametresi, Board tipinde bir nesneyi temsil eder.
     * @param intValue parametresi, bir tamsayı değerini temsil eder.
     * @return Pozisyon numaralarını x ve y koordinatlarina döndürür.
     */
    public static Position fromInteger(Board board, int intValue) {
        int x = (int) Math.floor((double) intValue / board.size());
        int y = intValue - x * board.size();
        return new Position(x, y);
    }
}
