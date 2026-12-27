package org.example.utils;

import java.util.List;

/**
 * @author furkangunes
 * Verilen bir vektör listesinden bir matris oluşturur.
 * Bu işlem, matrisin sütunlarını vektörlerin verilen listede yer aldığı sırada oluşturur.
 * Oluşan matris döndürülür.
 */
public class MatrixUtils {
    /**
     * Vektör kolon listesini matrise çevirir.
     * Matrisin satır ve sütun boyutlarını belirler ve her sütun için listedeki vektörlerden veri alır.
     */
    public static Matrix matrixFromColumnVectors(List<Vec> R) {
        int n = R.size();
        int m = R.get(0).getDimension();

        Matrix T = new Matrix(m, n);
        for (int c = 0; c < n; ++c) {
            Vec Rcol = R.get(c);
            for (int r : Rcol.getData().keySet()) {
                T.set(r, c, Rcol.get(r));
            }
        }
        return T;
    }
}
