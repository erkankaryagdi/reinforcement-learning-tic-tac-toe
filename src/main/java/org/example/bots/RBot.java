package org.example.bots;

import org.example.Board;
import org.example.Move;
import org.example.Position;
import org.example.learning.rlearn.RLearner;
import org.example.utils.IndexValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author erkankaryagdı
 * "RBot" adında bir oyun botu sınıfını tanımlar.
 * Bot sınıfı, renk ve tahta bilgilerini alarak çalışır.
 * Botun hareket etme ve stratejisini güncelleme işlemleri mevcuttur.
 * Hareket etme işlemi, mevcut durumu (state) alır, mümkün hareketleri (possibleActions) belirler.
 * RLearner aracı kullanarak en iyi hareketi (action) seçer ve tahtaya yapar.
 */
public class RBot extends Bot {
    private final RLearner agent;

    public RBot(int color, Board board, RLearner learner) {
        super(color, board);
        this.agent = learner;
    }

    /**
     * Agentinin (renkli) eylemlerinin seçimini yapmasını ve bu eylemlerin etkilerini kaydetmesini yönetir.
     * Agent, geçerli durum (state) için mümkün olan eylemlerin bir listesini alır ve bunlardan birini (action) seçer.
     * Eğer seçilen değer (value) 0'dan küçükse, rastgele bir eylem seçilir.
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

        if (action != -1) {
            int newState = getState();
            moves.add(new Move(state, action, newState, 0, possibleActions));
        }
    }

    /**
     * Oyunun sonucunu değerlendirmek ve oyun sırasında yapılan hareketlerin değerini güncellemek için kullanılır.
     * Öncelikle oyunun kazananı belirlenir ve kazanma durumunun (winner) renkli durumu (strategyColor) belirlenir.
     * Sonra, oyun sırasındaki tüm hareketler (moves) tersine işlenir ve her bir hareket için ödül (reward) belirlenir.
     * Agent, her hareket için geçerli durumun (oldState) hareketin (action) sonucu olan durumun (newState) ve geçerli durumdaki mümkün eylemlerin (actionsAtNextState) listesi kullanarak stratejisini günceller.
     */

    @Override
    public void updateStrategy() {

        int winner = board.getWinner().getItem1();
        int strategyColor = getStrategyColor(winner);

        double reward = REWARD[strategyColor];

        /**
         * Verilen hareket listesinin tüm hareketlerinde "agent" nesnesini güncellemeyi hedefler.
         */
        for (int i = moves.size() - 1; i >= 0; --i) {
            Move next_move = moves.get(i);
            if (i != moves.size() - 1) {
                next_move = moves.get(i + 1);
            }
            Move current_move = moves.get(i);
            if (i >= moves.size() - 2) {
                current_move.reward = reward;
            }
            Set<Integer> actionsAtNextState = next_move.possibleActions;
            agent.update(current_move.oldState, current_move.action, current_move.newState, actionsAtNextState, current_move.reward);
        }

    }
}