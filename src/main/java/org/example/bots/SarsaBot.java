package org.example.bots;

import org.example.Board;
import org.example.Move;
import org.example.Position;
import org.example.learning.sarsa.SarsaLearner;
import org.example.utils.IndexValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author erkankaryagdı
 * SarsaBot adında bir tahta oyunu botu yapımını tanımlayan bir Java sınıfıdır.
 * Bot sınıfından türeyen SarsaBot, oyun tahtasının durumunu (state) belirler,
 * Uygulanabilir aksiyonları (possibleActions) seçer ve oyun tahtası üzerinde hamle yapar.
 * Daha sonra, oyunun sonucunu (winner) belirleyerek, belirli bir ödül (reward) ile sırasıyla tüm hamleleri günceller.
 */
public class SarsaBot extends Bot {
    private final SarsaLearner agent;

    /**
     * @param color   Bir tamsayı değeridir ve bir oyuncunun rengini temsil eder.
     * @param board   Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param learner SarsaLearner sınıfından bir nesnedir ve bir Sarsa öğrenme algoritmasını temsil eder.
     *                "SarsaBot" sınıfının yapıcı metodunu tanımlar.
     *                Yapıcı metod, "color" ve "board" değişkenlerini ve "learner" isminde bir "SarsaLearner" nesnesini alır.
     *                Değerleri "super" anahtar kelimesi ile üst sınıf olan "Bot" sınıfına gönderir.
     *                Ayrıca, yapıcı metod "agent" adlı bir özelliği de tanımlar"SarsaBot" sınıfının yapıcı metodunu tanımlar.
     */

    public SarsaBot(int color, Board board, SarsaLearner learner) {
        super(color, board);
        this.agent = learner;
    }

    /**
     * Oyunu oynayan bir oyuncunun (SarsaBot) nasıl hareket etmesi gerektiğini tanımlar.
     * Oyuncunun mevcut durumunu (state) belirler ve oyuncunun yapabileceği tüm aksiyonları (possibleActions) belirler.
     * Sonra, oyuncunun seçeceği aksiyonu belirlemek için (IndexValue) "agent.selectAction" metodunu çağırır.
     * Eğer aksiyonun değeri sıfırdan küçükse, oyuncu rastgele bir aksiyon seçer.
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
     * Oynanan hamlelerin sonrasındaki önceki durumların aksiyonlarının ödüllendirilmesi için oyun sonrasında "agent" i güncellemektir.
     * Oyunun kazananı belirlenir ve ona göre ödül değeri belirlenir.
     * Daha sonra son yapılan hamle ilk yapılan hamleye doğru iterasyon yapılır.
     * Hamlelerin ödüllendirilmesi için agent güncellenir.
     */
    @Override
    public void updateStrategy() {


        int winner = board.getWinner().getItem1();
        int strategyColor = getStrategyColor(winner);

        double reward = REWARD[strategyColor];

        for (int i = moves.size() - 1; i >= 0; --i) {
            Move next_move = moves.get(i);
            if (i != moves.size() - 1) {
                next_move = moves.get(i + 1);
            }
            Move current_move = moves.get(i);
            if (i >= moves.size() - 2) {
                current_move.reward = reward;
            }
            agent.update(current_move.oldState, current_move.action, current_move.newState, next_move.action, current_move.reward);
        }

    }
}
