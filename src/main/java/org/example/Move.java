package org.example;

import java.util.HashSet;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "Move" adında bir Java sınıfı tanımlar.
 * Bu sınıf, bir oyun için bir hareketi tanımlamak için kullanılabilir.
 * Hareket, eski durum, yeni durum, eylem ve ödül içerebilir.
 * Ayrıca, mümkün olan eylemleri içeren bir Set nesnesi de içerebilir.
 * Sınıf, iki yapılandırıcı içerir. Birincisi, eski durum, eylem, yeni durum ve ödül gerektirir.
 * İkincisi, eski durum, eylem, yeni durum, ödül ve mümkün olan eylemleri içeren bir Set gerektirir.
 * Bu sınıf, oyunun durum geçmişini ve oyunun mevcut durumunda mümkün olan eylemleri saklamak için kullanılabilir.
 */
public class Move {
    public int oldState;
    public int newState;
    public int action;
    public double reward;
    public Set<Integer> possibleActions = new HashSet<>();

    /**
     * @param oldState parametresi, bir önceki durumu temsil eder.
     * @param action   parametresi, yapılan eylemi temsil eder.
     * @param newState parametresi, yeni durumu temsil eder.
     * @param reward   parametresi, ödül değerini temsil eder.
     *                 Move adında bir sınıfın yapıcı (constructor) metodunu tanımlar. Bu metodun amacı, Move sınıfının bir örneğini oluştururken gerekli olan parametreleri almak ve sınıfın özelliklerini bu parametrelerle başlatmaktır.
     *                 Yapıcı metodun parametreleri şunlardır:
     *                 oldState: Bir önceki durumu temsil eden bir tamsayı değeri.
     *                 action: Gerçekleştirilen eylemi temsil eden bir tamsayı değeri.
     *                 newState: Yeni durumu temsil eden bir tamsayı değeri.
     *                 reward: Eylemin alındığı durum için verilen ödülü temsil eden bir ondalık sayı değeri.
     */
    public Move(int oldState, int action, int newState, double reward) {
        this.oldState = oldState;
        this.action = action;
        this.newState = newState;
        this.reward = reward;
    }

    /**
     * @param oldState        parametresi, bir önceki durumu temsil eder.
     * @param action          parametresi, yapılan eylemi temsil eder.
     * @param newState        parametresi, yeni durumu temsil eder.
     * @param reward          parametresi, ödül değerini temsil eder.
     * @param possibleActions Yukarıdaki parametrelere göre hareket yaratır.
     *                        Yapıcı metodun içinde, parametrelerle sınıfın özellikleri (oldState, action, newState, reward, possibleActions) başlatılır. Bu sayede Move sınıfının örnekleri bu parametrelerle oluşturulabilir ve ilgili durum bilgilerini içerebilir.
     */
    public Move(int oldState, int action, int newState, double reward, Set<Integer> possibleActions) {
        this.oldState = oldState;
        this.action = action;
        this.newState = newState;
        this.reward = reward;
        this.possibleActions = possibleActions;

    }
}
