package org.example.bots;

import org.example.Board;
import org.example.Move;
import org.example.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author erkankaryagdı
 * Oyun için bir "Bot" sınıfıdır.
 * Bot sınıfı, oyundaki renk, tahtayı, oyun geçmişini ve oyunun belirli bir stratejiyi temsil eder.
 * "act()" ve "updateStrategy()" metodları, oyun esnasında Bot'un nasıl hareket edeceğini ve stratejisini güncelleyeceğini belirtir.
 * "getState()" metodu, oyunun mevcut durumunu ifade eden bir sayı değerini verir.
 */
public abstract class Bot {
    protected final int color;
    protected final Board board;

    protected List<Move> moves = new ArrayList<>();
    protected static Random random = new Random(42);

    protected double[] REWARD = new double[3];

    /**
     * @param color Bir tamsayı değeridir ve bir oyuncunun rengini temsil eder.
     * @param board Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     *              Renk ve tahta girdilerini alır ve "color" ve "board" instance değişkenlerine atar.
     *              Ayrıca, REWARD dizisi için 0. indeksine -3, 1. indeksine 100 ve 2. indeksine -100 değerlerini atar.
     */
    public Bot(int color, Board board) {
        this.color = color;
        this.board = board;

        REWARD[0] = -3;
        REWARD[1] = 100;
        REWARD[2] = -100;
    }

    public abstract void act();

    public abstract void updateStrategy();


    /**
     * @param boardColor Tahtadaki bir hücrenin renk değerini temsil eden bir tamsayı.
     * @return int
     * Tahta rengini girdi olarak alır ve eğer tahta rengi "color" instance değişkeninin değerine eşit ise 1, eğer tahta rengi 0 ise 0, aksi halde 2 değerini döndürür.
     */
    protected int getStrategyColor(int boardColor) {
        if (boardColor == color) return 1;
        else if (boardColor == 0) return 0;
        else return 2;
    }

    /**
     * @return Tahtadaki hücreleri tarar ve her hücrenin rengine göre "getStrategyColor" fonksiyonunu çağırarak bir durum (state) değerini hesaplar.
     * Her hücrenin rengi, state değerinin 3'e göre üçlemesi ile eklenir. Elde edilen state değeri döndürür.
     */

    public int getState() {
        int state = 0;
        for (int i = 0; i < board.size(); ++i) {
            for (int j = 0; j < board.size(); ++j) {
                int strategyColor = getStrategyColor(board.getCell(i, j));
                state = state * 3 + strategyColor;
            }
        }
        return state;
    }

    /**
     * @return Olası hamlelerin bir Set içinde Integer değerlerini döndürür.
     * İşlem olarak, tahtadan olası hamleleri bir List olarak alır ve daha sonra bu hamleleri tahtaya göre Integer değere dönüştürür
     */

    public Set<Integer> getPossibleActions() {
        List<Position> actions = board.getPossibleActions();
        return actions.stream().map(pos -> pos.toInteger(board)).collect(Collectors.toSet());
    }

    /**
     * "moves" adındaki veri yapısının içeriğini temizler.
     */

    public void clearHistory() {
        moves.clear();
    }


}

