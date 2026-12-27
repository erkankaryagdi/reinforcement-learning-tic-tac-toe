package org.example;

/**
 * Vector2D adında bir sınıf tanımlar. Bu sınıf, 2 boyutlu bir vektörü temsil eder. Vektörün x ve y koordinatlarını tutmak için X ve Y adında özel veri alanlarına sahiptir.
 * Vector2D sınıfı, 2 boyutlu vektörlerle çalışmak ve bu vektörlerin koordinatlarına erişmek için kullanılabilir.
 */

public class Vector2D {
    private int X, Y;

    /**
     * @param X parametresi, bir noktanın X koordinatını temsil eder.
     * @param Y parametresi, bir noktanın Y koordinatını temsil eder.
     *          * Sınıf ayrıca getX() ve getY() adında iki metoda sahiptir. Bu metotlar, vektörün x ve y koordinatlarını döndürür. Bu sayede vektörün koordinatlarını elde etmek için kullanılabilir.
     */
    public Vector2D(int X, int Y) {
        this.X = X;
        this.Y = Y;
    }

    /**
     * @return Sınıfın yapıcı metodu (Vector2D) vektörün x ve y koordinatlarını alır ve sınıfın özelliklerini bu değerlerle başlatır.
     */
    public int getX() {
        return X;
    }

    /**
     * @return Sınıfın yapıcı metodu (Vector2D) vektörün x ve y koordinatlarını alır ve sınıfın özelliklerini bu değerlerle başlatır.
     */
    public int getY() {
        return Y;
    }
}
