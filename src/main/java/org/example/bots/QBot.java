package org.example.bots;

import org.example.Board;
import org.example.Move;
import org.example.Position;
import org.example.learning.qlearn.QLearner;
import org.example.utils.IndexValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author erkankaryagdı
 * Bot sınıfının bir alt sınıfı olan QBot sınıfını tanımlar.
 * QBot sınıfı, bir QLearner nesnesi ve tahta ve renk özellikleri gibi özelliklere sahiptir.
 * act() metodu, tahtadaki durumu belirleyerek, QLearner nesnesi tarafından belirlenen hareketler arasından bir hareket seçer.
 * Tahtadaki hareketi yapar.
 */

public class QBot extends Bot {
    private final QLearner agent;

    public QBot(int color, Board board, QLearner learner) {
        super(color, board);
        this.agent = learner;
    }

    /**
     * "QBot" adlı sınıfın "act()" metodunu tanımlar.
     * Bu metod, tahta oyun durumunu (state) alır.
     * O anki durum için mümkün hamleleri (possibleActions) belirler ve bu hamleler arasından en iyi hamleyi (action) seçer.
     * Eğer seçilen hamle değeri sıfırdan küçükse rastgele bir hamle seçilir.
     */
    @Override
    public void act() {
        int state = getState();

        Set<Integer> possibleActions = getPossibleActions();
        List<Integer> possibleActionList = new ArrayList<>(possibleActions);

        int action = -1;
        if (!possibleActions.isEmpty()) {
            IndexValue iv = agent.selectAction(state, possibleActions);
            action = iv.getIndex();
            double value = iv.getValue();

            if (value <= 0) {
                action = possibleActionList.get(random.nextInt(possibleActionList.size()));
            }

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
     * QLearner agent'in stratejisini güncellemeyi amaçlar.
     * Bir oyunun kazanıcısı belirlenir ve kazanıcının renkine göre bir ödül ataması yapılır.
     * Sonra, oynanmış tüm hamleler geriye doğru taranır ve her hamlenin ödül değeri atanır.
     */
    @Override
    public void updateStrategy() {

        int winner = board.getWinner().getItem1();
        int strategyColor = getStrategyColor(winner);

        double reward = REWARD[strategyColor];

        for (int i = moves.size() - 1; i >= 0; --i) {
            Move move = moves.get(i);
            if (i >= moves.size() - 2) {
                move.reward = reward;
            }
            agent.update(move.oldState, move.action, move.newState, move.reward);
        }

    }
}
