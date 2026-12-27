package org.example.dojos;

import org.apache.log4j.BasicConfigurator;
import org.example.Board;
import org.example.bots.NaiveBot;
import org.example.bots.QBot;
import org.example.learning.qlearn.QLearner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author erkankaryagdı
 * Q-learning algoritmasını kullanarak bir tic-tac-toe oyunu oynayan Q botun eğitimini gerçekleştirir.
 * Bot, rastgele seçim yapan bir diğer bot karşısında eğitilir ve sonra test edilir.
 * Eğitim ve test işlemleri, belirli bir sayıda bölüm için gerçekleştirilir.
 * Eğitim sırasında, bot oyunun sonunda kazandığı durumlarda öğrenir ve kaybettiği durumlarda unutur.
 * Test sırasında, bot rastgele seçim yapan bir diğer bot karşısında test edilir ve kazanma oranı hesaplanır.
 */
public class DojoQ {

    private static final Logger logger = LoggerFactory.getLogger(DojoQ.class);

    /**
     * @param board    Board sınıfından bir nesnedir ve bir oyun tahtasını temsil eder.
     * @param model    QLearner sınıfından bir nesnedir ve Q-öğrenme algoritmasını temsil eder.
     * @param episodes Bir tamsayı değeridir ve oyunun kaç bölüm (episode) boyunca oynanacağını belirler.
     * @return Oyunu oynamak için bir Q-öğrenimi modeli ve iki bot (biri Q-öğrenimi yapılmış, diğeri "naif" bir bot) kullanır.
     * Öğrenme modeli, tekrar eden oyunlar sonucunda daha iyi kararlar almasını sağlar.
     * Kod, belirli bir sayıda oyun oynatır ve her oyun sonunda kazananı takip eder.
     * Sonunda, kazanma oranı hesaplanır ve döndürülür.
     */
    public static double test(Board board, QLearner model, int episodes) {

        QBot bot1 = new QBot(1, board, model);
        NaiveBot bot2 = new NaiveBot(2, board);

        int wins = 0;
        int loses = 0;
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
            loses += winner == 2 ? 1 : 0;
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
     * @return "Board" adı verilen bir oyun tahtasında "QBot" ve "NaiveBot" adı verilen iki bot arasında belirli bir sayıda "episodes" adı verilen oyun oynatarak eğitir.
     * Her oyun sonunda, kazanan botun öğrenme stratejisi güncellenir ve oyun tahtası yeniden başlatılır.
     * Eğitim sonunda, eğitilmiş "QLearner" modeli geri döndürülür.
     */
    public static QLearner trainAgainstSelf(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        QLearner learner = new QLearner(stateCount, actionCount);

        QBot bot1 = new QBot(1, board, learner);
        NaiveBot bot2 = new NaiveBot(2, board);

        /**
         * "episodes" değişkeni kadar oyun döngüsü oluşturur.
         * Her döngüde "bot1" ve "bot2" oyunlarının geçmişi silinir ve oyun tahtası sıfırlanır.
         */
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
     * @return "board" oyun tahtasını ve "episodes" (döngü sayısı) kullanarak öğrenme işlemini gerçekleştirir.
     * İlk olarak, bir "QLearner" nesnesi oluşturulur ve bir "QBot" ve "NaiveBot" oluşturulur.
     * Döngüler içinde her biri bir oyun oynatılır, kazanan bot belirlenir ve "QBot" öğrenme stratejisi güncellenir.
     * Sonunda, "QLearner" nesnesi döndürülür ve botun öğrendiği bilgi bu nesnede saklanır.
     */
    public static QLearner trainAgainstNaiveBot(Board board, int episodes) {


        int stateCount = (int) Math.pow(3, board.size() * board.size());
        int actionCount = board.size() * board.size();

        QLearner learner = new QLearner(stateCount, actionCount);

        QBot bot1 = new QBot(1, board, learner);
        NaiveBot bot2 = new NaiveBot(2, board);

        int wins = 0;

        /**
         * bot1 ve bot2 nesnelerinin geçmişini temizler.
         * Günlük (log) mesajında döngünün mevcut adımını ve toplam adım sayısını yazdırır.
         * Oyun tahtasını sıfırlar.
         * Tahta üzerinde oyun oynanabilir olduğu sürece, bot1 ve bot2 sırasıyla hareket yapar.
         * Günlük mesajda kazananı (board.getWinner()) yazdırır.
         * bot1 stratejisini günceller.
         * Günlük mesajda tahtayı yazdırır.
         * Kazananın 1 olduğu durumlarda (board.getWinner().getItem1() == 1), kazanma sayısını artırır.
         * Günlük mesajda kazanma sayısını (wins) yazdırır.
         * Başarı oranını ((wins * 100) / (i + 1)) yazdırır.
         */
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

            logger.info("win time: {}", (wins));
            logger.info("success rate: {} %", (wins * 100) / (i + 1));
        }

        return learner;
    }

    /**
     * @param args Bir dizi String nesnesidir ve Java programının komut satırı argümanlarını temsil eder.
     *             Oyun tahtası oluşturulur ve "trainAgainstNaiveBot" metodu ile Q-Learning algoritması kullanarak bir oyun botu eğitilir.
     *             Daha sonra, eğitilen bot ile rastgele bir bot arasında oyunlar oynatılır ve eğitilen botun kazanma oranı hesaplanır.
     */
    public static void main(String[] args) {


        BasicConfigurator.configure();
        Board board = new Board();
        QLearner model = trainAgainstNaiveBot(board, 100000);


        double cap = test(board, model, 1000);
        logger.info("Q-Learn Bot beats Random Bot in {} % of the games", cap * 100);
    }

}
