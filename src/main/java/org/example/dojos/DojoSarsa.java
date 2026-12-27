package org.example.dojos;

import org.example.Board;
import org.example.bots.NaiveBot;
import org.example.bots.SarsaBot;
import org.example.learning.sarsa.SarsaLearner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author erkankaryagdı
 * Tic-Tac-Toe oyununu oynamak ve öğrenmek için SARSA algoritmasını kullanan bir Java uygulamasıdır.
 * İki oyuncu, birbirleriyle ya da rastgele oyuncula oynayabilir ve oyun sonunda SARSA öğrenici, stratejilerini güncelleyebilir.
 * Ayrıca, SARSA öğrenicinin rastgele oyuncula karşı ne kadar başarılı olduğu 100 oyun sonucu test edilir.
 */
public class DojoSarsa {

    private static final Logger logger = LoggerFactory.getLogger(DojoSarsa.class);

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param model    SarsaLearner sınıfından bir nesnedir ve Sarsa-öğrenme algoritmasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return Oyun tahtası (Board), bir SARSA öğrenme modeli (SarsaLearner) ve bir dizi bölüm (episodes) ile ilişkili olarak,
     * bir SARSA Bot (SarsaBot) ve bir Naive Bot (NaiveBot) arasındaki oyunların sonuçlarını hesaplar.
     * Oyunların kazanma oranını geri döndürür.
     */

    public static double test(Board board, SarsaLearner model, int episodes) {

        SarsaBot bot1 = new SarsaBot(1, board, model);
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
            int winner = board.getWinner().getItem1();
            logger.info("Winner: {}", winner);
            wins += winner == 1 ? 1 : 0;
        }
        /**
         * Kazanma sayısını toplam oyun sayısına bölerek bir kazanma oranı hesaplanır.
         * wins değişkeni kazanma sayısını, episodes değişkeni toplam oyun sayısını temsil eder.
         * Burada wins * 1.0 ifadesi, bir kesirsel bölme işlemi gerçekleştirmek için kullanılır ve sonuç ondalık bir sayı olur.
         */
        return wins * 1.0 / episodes;

    }

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return Oyun tahtası (Board) ve bir dizi bölüm (episodes) ile ilişkili olarak,
     * iki SARSA Bot'un (SarsaBot) kendi aralarında oynadıkları oyunlar sonucu bir SARSA öğrenme modeli (SarsaLearner) entegre eder.
     * Entegre edilen öğrenme modelini döndürür.
     */

    public static SarsaLearner trainAgainstSelf(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        SarsaLearner learner = new SarsaLearner(stateCount, actionCount);

        SarsaBot bot1 = new SarsaBot(1, board, learner);
        SarsaBot bot2 = new SarsaBot(2, board, learner);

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
            bot2.updateStrategy();
            logger.info("board: \n{}", board);
        }

        return learner;
    }

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return Oyun tahtası (Board) ve bir dizi bölüm (episodes) ile ilişkili olarak,
     * SARSA Bot'un (SarsaBot) basit bir Bot'a (NaiveBot) karşı oynadığı oyunlar sonucu bir SARSA öğrenme modeli (SarsaLearner) entegre eder.
     * Entegre edilen öğrenme modelini döndürür.
     * Ayrıca, SARSA Bot'un kazma oranını da hesaplar ve ekrana yazar.
     */

    public static SarsaLearner trainAgainstNaiveBot(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        SarsaLearner learner = new SarsaLearner(stateCount, actionCount);

        SarsaBot bot1 = new SarsaBot(1, board, learner);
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
            wins += board.getWinner().getItem1() == 1 ? 1 : 0;
            logger.info("success rate: {} %", (wins * 100) / (i + 1));
        }

        return learner;
    }

    /**
     * @param args Bir dizi String nesnesidir ve Java programının komut satırı argümanlarını temsil eder.
     *             Model, "trainAgainstNaiveBot" metoduyla 30000 bölüm süresince eğitilir.
     *             Sonra, "test" metodu ile model 100 bölüm süresince rastgele bir botla oynanır.
     *             Bu oyunların kazanma oranı hesaplanır ve sonuç olarak "SARSA Bot beats Random Bot in {}% of the games" log mesajı ile gösterilir.
     */

    public static void main(String[] args) {

        Board board = new Board();
        SarsaLearner model = trainAgainstNaiveBot(board, 100000);


        double cap = test(board, model, 100);
        logger.info("SARSA Bot beats Random Bot in {} % of the games", cap * 100);
    }

}
