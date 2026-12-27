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
 * "NaiveBot" adında bir Java sınıfdır.
 * Sınıf, bir oyun tahtası ve oyun tahtasındaki konumların rengini (beyaz, siyah veya boş) modellemeyi amaçlar.
 * Oyun tahtasındaki hamleleri tahmin etmek için bir strateji kullanmayan basit bir oyun botu yapılandırır.
 */
public class NaiveBot {
    protected final int color;
    protected final Board board;

    /**
     * @param color Bir tamsayı değeridir ve bir oyuncunun rengini temsil eder.
     * @param board Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     *              "color" ve "board" adlı iki parametre alır ve bu parametreleri nesnenin "color" ve "board" özelliklerine atar.
     */
    public NaiveBot(int color, Board board) {
        this.color = color;
        this.board = board;
    }

    /**
     * "NaiveBot" nesnesinin hareket etme davranışını tanımlar.
     * İlk olarak "getState" metodu kullanılarak nesnenin durumu (state) alınır.
     * Daha sonra "getPossibleActions" metodu kullanılarak mümkün olan hareketlerin bir kümesi belirlenir.
     * Bu hareketlerden bir tanesi rastgele seçilir ve board nesnesine "move" metodu ile uygulanır.
     */
    public void act() {
        int state = getState();

        Set<Integer> possibleActions = getPossibleActions();
        List<Integer> possibleActionList = new ArrayList<>(possibleActions);

        int action = -1;
        if (!possibleActions.isEmpty()) {
            action = possibleActionList.get(random.nextInt(possibleActionList.size()));
            Position pos = Position.fromInteger(board, action);
            board.move(pos, color);
        }
        /**
         * Eğer action değeri -1 değilse yeni bir durum oluşturulur.
         * Bir Move nesnesi oluşturulur ve bu nesne, state (mevcut durum), action (eylem),
         * newState (yeni durum) ve 0 (başlangıç değeri) değerleriyle birlikte oluşturulur.
         * Bu Move nesnesi, bir durumdan başka bir duruma yapılan bir hamleyi temsil eder.
         */
        if (action != -1) {
            int newState = getState();
            moves.add(new Move(state, action, newState, 0));
        }
    }

    /**
     * Bot stratejileri güncellenir.
     */
    public void updateStrategy() {

    }

    protected List<Move> moves = new ArrayList<>();
    protected static Random random = new Random(42);

    protected double[] REWARD = new double[3];

    /**
     * @param boardColor Bir tamsayı değeridir ve bir oyun tahtasının rengini temsil eder.
     * @return Tahta rengi için strateji rengini belirler.
     * Eğer tahta rengi kodunun renk değişkeni ile aynı ise 1 döndürür.
     * Tahta rengi 0 ise 0 döndürür ve diğer durumlarda 2 döndürür.
     */

    protected int getStrategyColor(int boardColor) {
        if (boardColor == color) return 1;
        else if (boardColor == 0) return 0;
        else return 2;
    }

    /**
     * @return Tahtadaki hücrelerin durumunu tanımlayan bir metodu tanımlar.
     * İlk olarak, 0 değerinde bir durum değişkeni oluşturur.
     * Daha sonra, tahtanın boyutu kadar döngü yapar ve her hücrenin durumunu alır ve strateji rengini getStrategyColor metodu ile belirler.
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
     * @return Tahtadaki olası hareketleri alan bir metodu tanımlar.
     * Tahtadaki olası hareketler listesi üzerinde geçerli bir stream oluşturur.
     * Her pozisyonun, tahtaya göre Integer'a dönüştürülmesi için bir toInteger metodunu çağırır.
     */

    public Set<Integer> getPossibleActions() {
        List<Position> actions = board.getPossibleActions();
        return actions.stream().map(pos -> pos.toInteger(board)).collect(Collectors.toSet());
    }

    /**
     * Board ve ögrenme resetlenir.
     */
    public void clearHistory() {
        moves.clear();
    }


}
