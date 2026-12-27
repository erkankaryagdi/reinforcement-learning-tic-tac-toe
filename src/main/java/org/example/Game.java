package org.example;

import org.example.bots.Bot;
import org.example.bots.QBot;
import org.example.bots.RBot;
import org.example.bots.SarsaBot;
import org.example.dojos.DojoQ;
import org.example.dojos.DojoR;
import org.example.dojos.DojoSarsa;
import org.example.learning.qlearn.QLearner;
import org.example.learning.rlearn.RLearner;
import org.example.learning.sarsa.SarsaLearner;
import org.example.utils.TupleTwo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Random;
import java.util.function.Consumer;

/**
 * @author erkankaryagdı
 * "Game" adında bir JPanel uzantılı bir Java sınıfıdır.
 * Bu sınıf, bir oyun tahtası için grafik oluşturmak için kullanılır.
 * Board nesnesi alır ve tahtayı çizmek için kullanır.
 * Sınıf, üç tür öğrenme algoritmasını (Q-learning, R-learning ve Sarsa) eğitmek için trainQ(), trainR() ve trainSarsa() metodlarını içerir.
 * Bu metodlar, oyunun eğitim sürecini başlatır ve eğitim tamamlandığında öğrenme modelini geri döndürür.
 * Sınıf ayrıca, oyunun yeni bir oyunu başlatmak için newGame() metodunu içerir.
 * Kullanıcının tahtada tıklama yaptığında oyunun durumunu değiştirmek için playerAct() metodunu içerir.
 * Bu sınıf ayrıca, eğitilmiş bir model ile çalışan bir bot oluşturmak için QBot, RBot ve SarsaBot sınıflarını kullanır.
 */
public class Game extends JPanel {

    public static final int SCREEN_WIDTH = 700;
    public static final int SCREEN_HEIGHT = 700;

    private final Board board;

    private Boolean IsGameFinished;
    private Boolean IsGameStart;
    private int CurrentTurnColor;
    private GameType gameType;
    private TupleTwo<Vector2D, Vector2D> FinishLine;

    private Bot bot1;
    private Bot bot2;
    private Boolean ıs_bot_thınkıng = false;
    private Font font = new Font("Arrial", Font.BOLD, 96);
    private Font moveListFont = new Font("Arrial", Font.PLAIN, 20);

    private static final Random random = new Random();
    private String message;


    /**
     * @param board Board tipinde bir board parametresi alır.
     *              Board tanımlanır.
     *              Programın açılır pencere ölçüleri belirlenir.
     *              Mouseeventler yakalanır.
     */
    public Game(Board board) {
        IsGameFinished = false;
        IsGameStart = false;
        this.board = board;
        setSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        addMouseListener(new MouseListener() {
            /**
             *
             * @param e the event to be processed
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                playerAct(e);
            }

            /**
             *
             * @param e the event to be processed
             */
            @Override
            public void mousePressed(MouseEvent e) {

            }

            /**
             *
             * @param e the event to be processed
             */
            @Override
            public void mouseReleased(MouseEvent e) {

            }

            /**
             *
             * @param e the event to be processed
             */
            @Override
            public void mouseEntered(MouseEvent e) {

            }

            /**
             *
             * @param e the event to be processed
             */
            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
    }

    /**
     * @param callback callback parametresi, Consumer<Boolean> fonksiyonel arabirimini temsil eder.
     *                 trainQ adında bir metodu içermektedir. Bu metot, Q öğrenme algoritmasını kullanarak bir modeli eğitmek için kullanılır.
     *                 Thread nesnesi içinde bir iş parçacığı başlatılır. Bu, uzun sürecek bir işlemi asenkron olarak gerçekleştirmek için kullanılır.
     *                 Başlamadan önce bir mesaj atanır ve bu mesajın gösterilmesini sağlamak için repaint metodu çağrılır.
     *                 İş parçacığına 500 milisaniye uyku verilir. Bu, mesajın görüntülenmesini sağlamak için bir bekleme süresidir.
     *                 DojoQ.trainAgainstNaiveBot metodu kullanılarak Q öğrenme algoritması kullanılarak bir model eğitilir. Bu model, model_q değişkenine atanır.
     *                 QBot nesneleri oluşturulur ve bot1 ve bot2 değişkenlerine atanır. Bu botlar, Q öğrenme modelini kullanarak oyun tahtasında hareket yapabilen botlardır.
     *                 Mesaj sıfırlanır ve tahta sıfırlanır. Bu, eğitimin tamamlandığını ve yeni bir oyun başlatılabileceğini belirtir.
     *                 repaint metodu çağrılarak tahtanın güncellenmesi sağlanır.
     *                 İşlem tamamlandığında, callback fonksiyonu çağrılır ve true değeri iletilir.
     */
    public void trainQ(Consumer<Boolean> callback) {
        new Thread(() -> {
            message = "Q Learn Started!";
            repaint();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            QLearner model_q = DojoQ.trainAgainstNaiveBot(board, 100000);
            this.bot1 = new QBot(1, board, model_q);
            this.bot2 = new QBot(2, board, model_q);
            message = null;
            board.reset();
            repaint();
            callback.accept(true);
        }).start();
    }

    /**
     * @param callback callback parametresi, Consumer<Boolean> fonksiyonel arabirimini temsil eder.
     *                 trainR adında bir metodu içermektedir. Bu metot, R öğrenme (Reinforcement Learning) algoritmasını kullanarak bir modeli eğitmek için kullanılır.
     *                 Thread nesnesi içinde bir iş parçacığı başlatılır. Bu, uzun sürecek bir işlemi asenkron olarak gerçekleştirmek için kullanılır.
     *                 Başlamadan önce bir mesaj atanır ve bu mesajın gösterilmesini sağlamak için repaint metodu çağrılır.
     *                 İş parçacığına 500 milisaniye uyku verilir. Bu, mesajın görüntülenmesini sağlamak için bir bekleme süresidir.
     *                 DojoR.train_2 metodu kullanılarak R öğrenme algoritması kullanılarak bir model eğitilir. Bu model, model_r değişkenine atanır.
     *                 RBot nesneleri oluşturulur ve bot1 ve bot2 değişkenlerine atanır. Bu botlar, R öğrenme modelini kullanarak oyun tahtasında hareket yapabilen botlardır.
     *                 Mesaj sıfırlanır ve tahta sıfırlanır. Bu, eğitimin tamamlandığını ve yeni bir oyun başlatılabileceğini belirtir.
     *                 repaint metodu çağrılarak tahtanın güncellenmesi sağlanır.
     *                 İşlem tamamlandığında, callback fonksiyonu çağrılır ve true değeri iletilir.
     */
    public void trainR(Consumer<Boolean> callback) {
        new Thread(() -> {
            message = "R Learn Started!";
            repaint();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            RLearner model_r = DojoR.train_2(board, 100000);
            this.bot1 = new RBot(1, board, model_r);
            this.bot2 = new RBot(2, board, model_r);
            message = null;
            board.reset();
            repaint();
            callback.accept(true);
        }).start();
    }

    /**
     * @param callback callback parametresi, Consumer<Boolean> fonksiyonel arabirimini temsil eder.
     *                 trainSarsa adında bir metodu içermektedir. Bu metot, Sarsa öğrenme algoritmasını kullanarak bir modeli eğitmek için kullanılır.
     *                 Thread nesnesi içinde bir iş parçacığı başlatılır. Bu, uzun sürecek bir işlemi asenkron olarak gerçekleştirmek için kullanılır.
     *                 Başlamadan önce bir mesaj atanır ve bu mesajın gösterilmesini sağlamak için repaint metodu çağrılır.
     *                 İş parçacığına 500 milisaniye uyku verilir. Bu, mesajın görüntülenmesini sağlamak için bir bekleme süresidir.
     */
    public void trainSarsa(Consumer<Boolean> callback) {
        new Thread(() -> {
            message = "Sarsa Learn Started!";
            repaint();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            /**
             * "DojoSarsa" adlı bir modelin eğitimini yapar ve eğitilen modeli "SarsaBot" adlı bir nesneye atar.
             * Aynı zamanda "message" değişkenini sıfırlar.
             * Tahta (board) sıfırlanır.
             */
            SarsaLearner model_sarsa = DojoSarsa.trainAgainstNaiveBot(board, 100000);
            this.bot1 = new SarsaBot(1, board, model_sarsa);
            this.bot2 = new SarsaBot(2, board, model_sarsa);
            message = null;
            board.reset();
            repaint();
            callback.accept(true);
        }).start();
    }

    /**
     * Eski oyun sıfırlanır.Yeni oyun yaratılır.
     * Sıfırlanmış oyun tahtasının görsel olarak updatei yapılır.
     */
    public void newGame(GameType gameType) {
        message = null;
        IsGameFinished = false;
        IsGameStart = true;
        this.gameType = gameType;
        FinishLine = null;
        CurrentTurnColor = 2;
        board.reset();
        if (bot1 != null) {
            bot1.clearHistory();
        }
        if (bot2 != null) {
            bot2.clearHistory();
        }
        if (gameType == GameType.PLAYER_VS_BOT) {
            if (bot1 != null) {
                if (random.nextBoolean()) {
                    bot1.act();
                }
            }
            /**
             * "repaint()" metodu çağrılıyor. Bu metot, grafiksel bir bileşenin (muhtemelen bir oyun tahtası veya kullanıcı arayüzü) yeniden çizilmesini sağlar.
             */
            repaint();
            /**
             * Oyun türü BOT_VS_BOT ise, bir Thread (iş parçacığı) oluşturuluyor. İş parçacığı, PlayBotvsBot() adlı bir metodu çalıştıran bir nesneyi temsil eder. Bu iş parçacığı, yeni bir thread üzerinde çalıştırılır.
             */
        } else if (gameType == GameType.BOT_VS_BOT) {
            new Thread(new Runnable() {
                /**
                 * run() metodu içinde PlayBotvsBot() metodu çağrılır. Bu metot, botlar arasında bir oyunun otomatik olarak oynatılmasını gerçekleştirir. Bu, botların kendi stratejilerine göre hamleler yapmasını ve oyunu ilerletmesini sağlar.
                 */
                @Override
                public void run() {
                    PlayBotvsBot();
                }
            }).start();
        }
    }

    /**
     * PlayBotvsBot adında özel bir metodu içermektedir. Bu metod, botların birbirine karşı oynadığı bir oyunun akışını kontrol eder.
     * board.canBePlayed() koşulu sağlandığı sürece, yani oyun devam ettiği sürece bir döngü çalışır.
     * Eğer CurrentTurnColor değişkeni 2 ise, sıra bot2'nin hamle yapmasına gelmiştir. bot2.act() metodu çağrılarak bot2'nin hareketi gerçekleştirilir.
     * Eğer CurrentTurnColor değişkeni 1 ise, sıra bot1'in hamle yapmasına gelmiştir. bot1.act() metodu çağrılarak bot1'in hareketi gerçekleştirilir.
     * CurrentTurnColor değişkeni, sıranın diğer bot'a geçmesi için değiştirilir. Eğer CurrentTurnColor 1 ise, 2 olarak güncellenir, aksi halde 1 olarak güncellenir.
     * Tahta görüntüsünün güncellenmesi için repaint() metodu çağrılır.
     * 500 milisaniye uyku verilir, bu da botların hamlelerinin biraz gecikmeli olarak gerçekleştirilmesini sağlar.
     * Bu kod parçası, botların birbirine karşı oynadığı bir oyunda sıra düzenlemesi yapar ve tahta üzerindeki değişiklikleri takip eder. Oyunun bitip bitmediğini kontrol eder ve belirli bir süre gecikmeli olarak botların hareketlerini gerçekleştirir.
     */
    private void PlayBotvsBot() {
        while (board.canBePlayed()) {
            if (CurrentTurnColor == 2) {
                bot2.act();
            } else if (CurrentTurnColor == 1) {
                bot1.act();
            }
            CurrentTurnColor = CurrentTurnColor == 1 ? 2 : 1;
            repaint();
            try {
                Thread.sleep(500);
            } catch (Exception r) {

            }
        }
        /**
         * Oyunun bitiş durumunu kontrol eder ve oyunun sonucunu belirler.
         * IsGameFinished değişkeni true olarak atanır, yani oyunun bittiği bilgisi verilir.
         * board.getWinner() metodu çağrılarak oyunun kazananı ve bitiş çizgisi elde edilir. Bu bilgiler winner değişkenine atanır.
         * Eğer winner.getItem1() değeri 1 ise, bot 2'nin kazandığı durumda olduğu anlamına gelir. Bu durumda message değişkenine "Bot 2 Win!" mesajı atanır.
         * Eğer winner.getItem1() değeri 2 ise, bot 1'in kazandığı durumda olduğu anlamına gelir. Bu durumda message değişkenine "Bot 1 Win!" mesajı atanır.
         * Eğer winner.getItem1() değeri ne 1 ne de 2 ise, oyunun berabere bittiği durumda olduğu anlamına gelir. Bu durumda message değişkenine "Game Ended!" mesajı atanır.
         * Tahta görüntüsünün güncellenmesi için repaint() metodu çağrılır.
         */
        IsGameFinished = true;
        TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>> winner = board.getWinner();
        FinishLine = winner.getItem2();
        if (winner.getItem1() == 1) {
            message = "Bot 2 Win!";
        } else if (winner.getItem1() == 2) {
            message = "Bot 1 Win!";
        } else {
            message = "Game Ended!";
        }
        repaint();
    }

    /**
     * @param e parametresi, MouseEvent türünde bir olayı temsil eder.
     *          Oyuncunun fare tıklamasıyla hareket ettiği durumu kontrol eder.
     *          playerAct adında bir metot tanımlanmıştır, bu metot bir MouseEvent parametresi alır.
     *          Oyun türü PLAYER_VS_BOT ise aşağıdaki işlemler gerçekleştirilir. Aksi takdirde metottan çıkılır.
     *          Bot düşünüyorsa (ıs_bot_thınkıng değeri true ise), metottan çıkılır.
     *          Tahta üzerinde oynanabilir durumdaysa (board.canBePlayed() değeri true ise), aşağıdaki işlemler gerçekleştirilir.
     */
    private void playerAct(MouseEvent e) {

        if (gameType == GameType.PLAYER_VS_BOT) {
            if (ıs_bot_thınkıng)
                return;

            /**
             * Fare tıklamasının x ve y koordinatlarından, tahtanın üzerindeki hücrenin konumunu hesaplamak için gerekli hesaplamalar yapılır.
             * Eğer hesaplanan hücre boşsa (board.getCell(x, y) == 0), yani oynanabilir durumdaysa, oyuncunun hamlesi gerçekleştirilir.
             * Hamle, board.move metoduna oyuncunun seçtiği konumu (Position(x, y)) ve oyuncunun kimliğini (2) parametre olarak vererek yapılır.
             */
            if (board.canBePlayed()) {

                int x = (int) (3.0 * e.getX() / SCREEN_WIDTH);
                int y = (int) (3.0 * e.getY() / SCREEN_HEIGHT);
                if (board.getCell(x, y) == 0) {
                    board.move(new Position(x, y), 2);
                }


                /**
                 * repaint() metodu çağrılarak tahta görüntüsü güncellenir.
                 * Thread sınıfından botthread adında bir nesne oluşturulur. Bu nesne, bir iş parçacığı oluşturmak için kullanılır.
                 * Runnable arayüzünü uygulayan bir anonim sınıf tanımlanır. Bu sınıf, iş parçacığının çalışma mantığını içerir.
                 * Anonim sınıfın run() metodu içerisinde botların hamle yapması sağlanır. Botların hamlelerini gerçekleştiren kod burada yer alır.
                 * İş parçacığı oluşturulur ve başlatılır.
                 */
            }
            repaint();
            Thread botthread = new Thread(new Runnable() {
                /**
                 *Thread objesi üzerinde çalışan bir run metodu tanımlar.
                 * Run metodu, oyunun oynanabilir olduğu sürece çalışır ve 2 saniye bekler.
                 */
                @Override
                public void run() {

                    /**
                     * Eğer bot_q, bot_r veya bot_sarsa nesneleri null değilse, bu nesnelerin "act" metodunu çalıştırır.
                     */
                    if (board.canBePlayed()) {
                        try {
                            ıs_bot_thınkıng = true;
                            Thread.sleep(2000);
                        } catch (Exception r) {
                        }
                        if (bot1 != null) {
                            bot1.act();
                        }
                    }
                    /**
                     * Oyunun oynanabilir olmaması durumunda kazanılan oyunu belirler ve botun stratejisini günceller.
                     */
                    if (!board.canBePlayed()) {
                        IsGameFinished = true;
                        TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>> winner = board.getWinner();
                        FinishLine = winner.getItem2();
                        if (winner.getItem1() == 1) {
                            message = "Bot Win!";
                        } else if (winner.getItem1() == 2) {
                            message = "You Win!";
                        } else {
                            message = "Game Ended!";
                        }

                        /**
                         *  bot1 değişkeninin null olup olmadığını kontrol eder.
                         */
                        if (bot1 != null) {
                            bot1.updateStrategy();
                            bot1.clearHistory();
                        }

                    }
                    /**
                     * "is_bot_thinking" değişkeninin değerini false yapar ve "repaint()" metodunu çağırarak ekranı yeniler.
                     */
                    ıs_bot_thınkıng = false;
                    repaint();
                }
            });
            botthread.start();
        } else if (gameType == GameType.PLAYER_VS_PLAYER) {
            int x = (int) (3.0 * e.getX() / SCREEN_WIDTH);
            int y = (int) (3.0 * e.getY() / SCREEN_HEIGHT);
            if (board.getCell(x, y) == 0) {
                board.move(new Position(x, y), CurrentTurnColor);
            }

            repaint();

            /**
             * Oyunun bitiş durumunu kontrol eder ve oyuncular arasında sırayla hamle yapılmasını sağlar.
             * if (!board.canBePlayed()) ifadesiyle, tahtanın oynanabilir durumda olup olmadığı kontrol edilir. Yani tahta üzerinde daha fazla hamle yapılamayacak bir duruma gelinip gelinmediği kontrol edilir.
             * Eğer tahta oynanabilir durumda değilse, aşağıdaki işlemler gerçekleştirilir:
             * IsGameFinished değişkeni true olarak atanır, yani oyunun bittiği bilgisi verilir.
             * board.getWinner() metodu çağrılarak oyunun kazananı ve bitiş çizgisi elde edilir. Bu bilgiler winner değişkenine atanır.
             * winner.getItem1() değeri 1 ise, oyuncu 2'nin kazandığı durumda olduğu anlamına gelir. Bu durumda message değişkenine "Player 2 Win!" mesajı atanır.
             * winner.getItem1() değeri 2 ise, oyuncu 1'in kazandığı durumda olduğu anlamına gelir. Bu durumda message değişkenine "Player 1 Win!" mesajı atanır.
             * winner.getItem1() değeri ne 1 ne de 2 ise, oyunun berabere bittiği durumda olduğu anlamına gelir. Bu durumda message değişkenine "Game Ended!" mesajı atanır.
             */
            if (!board.canBePlayed()) {
                IsGameFinished = true;
                TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>> winner = board.getWinner();
                FinishLine = winner.getItem2();
                if (winner.getItem1() == 1) {
                    message = "Player 2 Win!";
                } else if (winner.getItem1() == 2) {
                    message = "Player 1 Win!";
                } else {
                    message = "Game Ended!";
                }

            }
            /**
             * CurrentTurnColor değişkeni, sıradaki oyuncunun renk kimliğini değiştirir.
             * Eğer CurrentTurnColor 1 ise, sıradaki oyuncu 2 olur. Eğer CurrentTurnColor 2 ise, sıradaki oyuncu 1 olur.
             */
            CurrentTurnColor = CurrentTurnColor == 1 ? 2 : 1;
        }
    }


    /**
     * @param g <code>Graphics</code>
     *          Oynama grafik yansıtma bölümüdür.
     */

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.black);
        g.drawLine(0, 0, 0, SCREEN_HEIGHT);
        g.drawLine(SCREEN_WIDTH / 3, 0, SCREEN_WIDTH / 3, SCREEN_HEIGHT);
        g.drawLine(SCREEN_WIDTH * 2 / 3, 0, SCREEN_WIDTH * 2 / 3, SCREEN_HEIGHT);
        g.drawLine(SCREEN_WIDTH, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

        g.drawLine(0, 0, SCREEN_WIDTH, 0);
        g.drawLine(0, SCREEN_HEIGHT / 3, SCREEN_WIDTH, SCREEN_HEIGHT / 3);
        g.drawLine(0, SCREEN_HEIGHT * 2 / 3, SCREEN_WIDTH, SCREEN_HEIGHT * 2 / 3);
        g.drawLine(0, SCREEN_HEIGHT, SCREEN_WIDTH, SCREEN_HEIGHT);


        int size = SCREEN_WIDTH / 6;

        /**
         * Oyunu oynanırken ekranda X ve O harflerinin görsel olarak nasıl çizileceğini belirlemek için kullanılır.
         * Kod, 3x3 bir tahtanın her hücresinin değerini (0, 1 veya 2) kontrol eder.
         */

        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                int cell = board.getCell(i, j);
                int x = i * SCREEN_WIDTH / 3 + size - 48;
                int y = j * SCREEN_HEIGHT / 3 + size + 48;
                if (cell == 0) {
                    continue;
                }
                /**
                 * Hücredeki değere göre ekranda bir X veya O harfi çizilmesini sağlar.
                 */
                String string_draw = cell == 1 ? "O" : "X";
                if (cell == 1) {
                    g.setColor(Color.red);
                } else {
                    g.setColor(Color.black);
                }

                /**
                 * X harfi siyah, O harfi kırmızı renkte görüntülenir ve her harf, belirtilen bir font ve boyutta çizilir.
                 */
                g.setFont(font);
                g.drawString(string_draw, x, y);
            }
        }
        /**
         * IsGameFinished değişkeni true ise ve FinishLine değişkeni null değilse, aşağıdaki işlemler gerçekleştirilir:
         * FinishLine değişkeni, bitiş çizgisinin başlangıç ve bitiş noktalarını içeren bir TupleTwo<Vector2D, Vector2D> nesnesidir.
         * Başlangıç noktasının X ve Y koordinatları, SCREEN_WIDTH ve SCREEN_HEIGHT değerlerine göre hesaplanır. SCREEN_WIDTH ve SCREEN_HEIGHT, ekranın genişliği ve yüksekliğini temsil eder.
         * Bitiş noktasının X ve Y koordinatları da aynı şekilde hesaplanır.
         * Başlangıç ve bitiş noktaları arasında bir çizgi çizilir, bu çizgi bitiş çizgisini temsil eder.
         * Çizginin başlangıç noktası (X1, Y1) ve bitiş noktası (X2, Y2) olarak belirlenir.
         * Grafik nesnesi olan g üzerinde drawLine metodu kullanılarak çizgi çizilir.
         */
        if (IsGameFinished && FinishLine != null) {
            int X1 = FinishLine.getItem1().getX() * SCREEN_WIDTH / 3 + SCREEN_WIDTH / 6;
            int Y1 = FinishLine.getItem1().getY() * SCREEN_HEIGHT / 3 + SCREEN_HEIGHT / 6;

            int X2 = FinishLine.getItem2().getX() * SCREEN_WIDTH / 3 + SCREEN_WIDTH / 6;
            int Y2 = FinishLine.getItem2().getY() * SCREEN_HEIGHT / 3 + SCREEN_HEIGHT / 6;

            g.drawLine(X1, Y1, X2, Y2);
        }
        /**
         * if (IsGameStart) ifadesiyle, oyunun başlamış olup olmadığı kontrol edilir. Eğer oyun başlamışsa, aşağıdaki işlemler gerçekleştirilir.
         * g.setFont(moveListFont) ve g.setColor(Color.black) ifadeleriyle yazı tipi ve renk ayarları yapılır. Bu, hamle listesinin nasıl görüntüleneceğini belirler.
         * g.drawString(" Hamleler", SCREEN_WIDTH, 20) ifadesiyle, "Hamleler" başlığı tahta üzerinde belirtilir. Bu başlık, hamle listesinin başladığını gösterir.
         * Hamle listesini oluşturan döngü başlar. board.getMoves() metoduyla tahtadaki hamle listesi elde edilir.
         * Her hamle için aşağıdaki işlemler gerçekleştirilir:
         * Hamlenin metin formatı oluşturulur. Bu format, hamle yapan oyuncunun adını, hamle yapılacak konumu ve yapılan hamleyi içerir.
         * X ve Y koordinatları, hamlenin ekrandaki konumunu belirlemek için kullanılır.
         * g.setFont(moveListFont) ve g.setColor(Color.black) ifadeleriyle yazı tipi ve renk ayarları yapılır.
         * g.drawString(text, X, Y) ifadesiyle hamle metni ekrana çizdirilir.
         * i değeri artırılarak bir sonraki hamle için konum belirlenir.
         * Hamle listesi tamamlandığında döngü sona erer.
         */
        if (IsGameStart) {
            g.setFont(moveListFont);
            g.setColor(Color.black);
            g.drawString("          Hamleler", SCREEN_WIDTH, 20);
            int i = 0;
            for (TupleTwo<Vector2D, Integer> move : board.getMoves()) {
                String text = (" • " + GetNameByColor(move.getItem2())) + " | " + (move.getItem1().getY() + 1) + ", " + (move.getItem1().getX() + 1) + " Hamlesini yaptı !";
                int X = SCREEN_WIDTH;
                int Y = 40 + i * 40;
                g.setFont(moveListFont);
                g.setColor(Color.black);
                g.drawString(text, X, Y);
                i++;
            }
        }
/**
 *
 * Java Graphics nesnesi kullanarak ekranın ortasında bir mesajı kırmızı renkte ve "Helvetica" fontu, BOLD ve 14 boyutunda yazdırmak için kullanılmaktadır.
 * Öncelikle, "message" değişkeninin null olmadığı kontrol edilir. Eğer değişken null değilse, "small" adında bir Font nesnesi oluşturulur ve "Helvetica", BOLD ve 14 boyutunda olarak tanımlanır.
 * Daha sonra, "fm" adlı bir FontMetrics nesnesi oluşturulur ve "small" fontu kullanılarak elde edilir.
 * Ardından, Graphics nesnesi için kırmızı renk ve "small" fontu ayarlanır ve ekran genişliği ile mesaj genişliği arasındaki farkın yarısı kadar mesaj, ekranın ortasında 60px yukarıda yazdırılır.
 */
        if (message != null) {
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics fm = getFontMetrics(small);

            g.setColor(Color.red);
            g.setFont(small);

            g.drawString(message, (SCREEN_WIDTH - fm.stringWidth(message)) / 2,
                    60);
        }
    }

    /**
     * @param color parametresi, bir tamsayı değerini temsil eder.Bir renk değeri (color) parametresi alır ve bir String değeri döndürür.
     * @return Belirli bir renk koduna (oyuncu numarası) karşılık gelen oyuncu adını döndürmek için kullanılır.
     * GetNameByColor metodu aşağıdaki işlemleri gerçekleştirir:
     * color parametresi, oyuncunun renk kodunu temsil eder.
     * gameType değişkeni, oyun türünü belirten enum değerini içerir (PLAYER_VS_BOT, PLAYER_VS_PLAYER, BOT_VS_BOT).
     * İlgili oyun türüne bağlı olarak, color değeriyle eşleşen oyuncu adı döndürülür.
     */
    private String GetNameByColor(int color) {
        /**
         * gameType PLAYER_VS_BOT ise:
         * color 1 ise, oyuncu adı "Bot" olarak döndürülür.
         * color 2 ise, oyuncu adı "Player" olarak döndürülür.
         */
        if (gameType == GameType.PLAYER_VS_BOT) {
            if (color == 1) {
                return "Bot";
            } else if (color == 2) {
                return "Player";
            }
            /**
             * gameType PLAYER_VS_PLAYER ise:
             * color 1 ise, oyuncu adı "Player 2" olarak döndürülür.
             * color 2 ise, oyuncu adı "Player 1" olarak döndürülür.
             */
        } else if (gameType == GameType.PLAYER_VS_PLAYER) {
            if (color == 1) {
                return "Player 2";
            } else if (color == 2) {
                return "Player 1";
            }
            /**
             * gameType BOT_VS_BOT ise:
             * color 1 ise, oyuncu adı "Bot 2" olarak döndürülür.
             * color 2 ise, oyuncu adı "Bot 1" olarak döndürülür.
             */
        } else if (gameType == GameType.BOT_VS_BOT) {
            if (color == 1) {
                return "Bot 2";
            } else if (color == 2) {
                return "Bot 1";
            }
        }

        /**
         * Eğer yukarıdaki koşulların hiçbiri sağlanmazsa, "Unknown Player" olarak belirtilen bir varsayılan oyuncu adı döndürülür.
         */
        return "Unknown Player";
    }
}
