package org.example.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author furkangunes
 * Vektörlerle ilgili iki farklı işlem gerçekleştirmek için VectorUtils adında bir sınıf oluşturur.
 */
public class VectorUtils {
    /**
     * @param vlist Sıfır vektörlerin kaldırılacağı vektör listesini temsil eder.
     * @return 0 vektorleri listeden atar.
     * removeZeroVectors metodu, verilen bir vektör listesinden sıfır vektörleri kaldırmak için kullanılır.
     * Bu işlem, döngü ile her vektör için gerçekleştirilir ve eğer vektör sıfır değilse, vstarlist adındaki listeye eklenir.
     * Son olarak, sıfır vektörleri içermeyen liste döndürülür.
     */
    public static List<Vec> removeZeroVectors(Iterable<Vec> vlist) {
        List<Vec> vstarlist = new ArrayList<Vec>();
        for (Vec v : vlist) {
            if (!v.isZero()) {
                vstarlist.add(v);
            }
        }

        return vstarlist;
    }

    /**
     * @param vlist Sıfır vektörlerin kaldırılacağı vektör listesini temsil eder.
     * @return İkili vektör listesi yaratır.
     * normalize metodu, verilen bir vektör listesini normalize etmek için kullanılır.
     * Bu işlem, döngü ile her vektör için gerçekleştirilir.
     * Her vektör için vektörün norm değeri hesaplanır ve norms adlı listeye eklenir.
     * Daha sonra her vektör normalize edilir ve vstarlist adlı listeye eklenir.
     * Son olarak, normalize edilmiş vektörleri içeren liste ve her vektörün norm değerlerini içeren liste olan bir TupleTwo döndürülür.
     */
    public static TupleTwo<List<Vec>, List<Double>> normalize(Iterable<Vec> vlist) {
        List<Double> norms = new ArrayList<Double>();
        List<Vec> vstarlist = new ArrayList<Vec>();
        for (Vec v : vlist) {
            norms.add(v.norm(2));
            vstarlist.add(v.normalize());
        }

        return TupleTwo.create(vstarlist, norms);
    }
}
