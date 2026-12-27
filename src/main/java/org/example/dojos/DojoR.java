package org.example.dojos;

import org.example.Board;
import org.example.bots.NaiveBot;
import org.example.bots.RBot;
import org.example.learning.rlearn.RLearner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author erkankaryagdı
 * R öğrenme modelinin iterasyonlarının hesaplanıp değerlendirildiği kısımdır.
 * 1,2,0 durumlarına göre board üzerindeki iterasyonlari hesaplanır.
 * tic-tac-toe oyunu için "R-Learn Bot" adında bir makine öğrenmesi modelini entegre etmekte ve eğitmektedir.
 * İki farklı yöntemle eğitim yapılabilmektedir: train ve train_2.
 * İlk yöntemde hem R-Learn Bot hem de Naive Bot (random hareket yapan bot) kullanılırken, ikinci yöntemde sadece R-Learn Bot ve Naive Bot kullanılır.
 */
public class DojoR {

    private static final Logger logger = LoggerFactory.getLogger(DojoR.class);

    public static double test(Board board, RLearner model, int episodes) {

        RBot bot1 = new RBot(1, board, model);
        NaiveBot bot2 = new NaiveBot(2, board);

        int wins = 0;
        int loses = 0;
        for (int i = 0; i < episodes; ++i) {
            bot1.clearHistory();
            bot2.clearHistory();
            /**
             * iterasyon değerini gösterir.
             */
            logger.info("Iteration: {} / {}", (i + 1), episodes);
            board.reset();
            while (board.canBePlayed()) {
                bot1.act();
                bot2.act();
            }
            /**
             * Kazanan oyuncunun öngörülen rakamını gösterir.
             */
            int winner = board.getWinner().getItem1();
            logger.info("Winner: {}", winner);
            wins += winner == 1 ? 1 : 0;
            loses += winner == 2 ? 1 : 0;
        }

        return wins * 1.0 / episodes;

    }

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return Tahta ve oyun oynama sayısı (bölümler) girdileri ile çalışır ve öğrenme modelini döndürür.
     * Öğrenme modeli, tahtadaki durumlar ve hareketler arasındaki ödül fonksiyonunu tanımlar.
     * Oyunun oynanması sırasında, iki bot tarafından hareketler gerçekleştirilir
     */

    public static RLearner train(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        RLearner learner = new RLearner(stateCount, actionCount);

        RBot bot1 = new RBot(1, board, learner);
        RBot bot2 = new RBot(2, board, learner);

        for (int i = 0; i < episodes; ++i) {
            bot1.clearHistory();
            bot2.clearHistory();
            /**
             * "episodes" değişkeni kadar oyun döngüsü oluşturur.
             * Her döngüde "bot1" ve "bot2" oyunlarının geçmişi silinir ve oyun tahtası sıfırlanır.
             */
            logger.info("Iteration: {} / {}", (i + 1), episodes);
            board.reset();
            while (board.canBePlayed()) {
                bot1.act();
                bot2.act();
            }
            logger.info("winner: {}", board.getWinner());
            bot1.updateStrategy();
            bot2.updateStrategy();
            logger.info("board: \n{}", board);
        }

        return learner;
    }

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return İki bottan biri RLearner sınıfından oluşturulan bir bot (bot1),
     * diğeri ise NaiveBot sınıfından oluşturulan bir bot (bot2)dir.
     * RLearner botu eğitilirken, NaiveBot botu referans olarak kullanılır.
     * Her bir episode boyunca, tahta oyunu oynanır ve kazanan bot belirlenir.
     */
    public static RLearner train_2(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        RLearner learner = new RLearner(stateCount, actionCount);

        RBot bot1 = new RBot(1, board, learner);
        NaiveBot bot2 = new NaiveBot(2, board);

        int wins = 0;

        for (int i = 0; i < episodes; ++i) {
            bot1.clearHistory();
            bot2.clearHistory();

            logger.info("Iteration: {} / {}", (i + 1), episodes);
            board.reset();
            while (board.canBePlayed()) {
                bot1.act();
                bot2.act();
            }
            logger.info("winner: {}", board.getWinner());
            bot1.updateStrategy();
            logger.info("board: \n{}", board);

            /**
             * Botun başarı oranını gösterir.
             */
            wins += board.getWinner().getItem1() == 1 ? 1 : 0;
            logger.info("success rate: {} %", (wins * 100) / (i + 1));
        }

        return learner;
    }

    /**
     * @param args Bir dizi String nesnesidir ve Java programının komut satırı argümanlarını temsil eder.
     *             "Board" nesnesi oluşturur ve bu nesnenin üzerinde "train_2" metodunu çağırarak RLearner modelini eğitir.
     *             Daha sonra, modeli kullanarak "test" metodunu çağırarak R-Learn Bot ile Random Bot arasındaki oyunların başarı oranını ölçer.
     */

    public static void main(String[] args) {

        Board board = new Board();
        RLearner model = train_2(board, 100000);

        /**
         * R botun random bota karsilik olarak ne kadar basarili olduğunu gösterir.
         */
        double cap = test(board, model, 1000);
        logger.info("R-Learn Bot beats Random Bot in {} % of the games", cap * 100);
    }

}
