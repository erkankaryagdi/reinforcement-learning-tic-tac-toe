package org.example;


import org.apache.log4j.BasicConfigurator;

import javax.swing.*;
import java.awt.*;

/**
 * @author erkankaryagdı
 * "Application" adında JFrame uzantılı bir Java sınıfıdır.
 * Bu sınıf, grafik arabirimli bir uygulama oluşturmak için kullanılır.
 * "Game" nesnesi oluşturur ve bu nesnenin üzerine ekleme yapar.
 * "Game" nesnesi, bir "Board" nesnesi alır ve oyun tahtasını temsil eder.
 * "Q-Train", "R-Train" ve "Sarsa-Train" düğmelerini ekler.
 * Her düğmeye basıldığında, "Game" nesnesi tarafından Q-learning, R-learning ve Sarsa öğrenme algoritmalarını eğitmek için trainQ(), trainR() ve trainSarsa() metodlarını çağırıyorum.
 * Ayrıca, "New Game" düğmesini ekleyip ve bu düğmeye basıldığında, "Game" nesnesi tarafından newGame() metodunu çağırılır.
 * Bu sınıf, pencere boyutunu ayarlamak için setSize() metodunu kullanır ve uygulama başlatıldığında pencereyi ekranda gösterir.
 */
public class Application extends JFrame {
    /**
     * Tasarlanmış UI ekrana yansıtılmasıdır.
     */
    public Application() {

        initUI();
    }

    /**
     * Oyunu yaratır.Bot eğitim butonlarını ve yeni oyun başlat butonunu yerleştirilir.
     * Game sınıfının bir örneği oluşturulur ve bir Board (tahta) nesnesiyle birlikte Game nesnesine verilir.
     */
    private void initUI() {

        /**
         * Oyun nesnesi, BorderLayout.CENTER konumuna eklenerek merkezde yer alacak şekilde arayüzün ana bileşeni olarak eklenir.
         */
        Game game = new Game(new Board());
        add(game, BorderLayout.CENTER);

        /**
         * Komut düğmelerini içerecek bir commands paneli oluşturulur ve BorderLayout.SOUTH konumuna eklenir.
         */
        JPanel commands = new JPanel(new BorderLayout());
        add(commands, BorderLayout.SOUTH);


        /**
         * "Q-Train" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi trainQ metoduyla Q öğrenme algoritmasını eğitmeye başlar ve eğitim tamamlandığında bir iletişim kutusu görüntüler.
         */
        JButton btnTrainQ = new JButton("Q-Train");
        btnTrainQ.addActionListener(e -> {
            game.trainQ(V -> {
                JOptionPane.showMessageDialog(Application.this,
                        "Training completed");
            });
        });
        commands.add(btnTrainQ, BorderLayout.WEST);

        /**
         * "R-Train" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi trainR metoduyla R öğrenme algoritmasını eğitmeye başlar ve eğitim tamamlandığında bir iletişim kutusu görüntüler.
         */
        JButton btnTrainR = new JButton("R-Train");
        btnTrainR.addActionListener(e -> {
            game.trainR(V -> {
                JOptionPane.showMessageDialog(Application.this,
                        "Training completed");
            });
        });
        commands.add(btnTrainR, BorderLayout.CENTER);

        /**
         * "Sarsa-Train" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi trainSarsa metoduyla Sarsa öğrenme algoritmasını eğitmeye başlar ve eğitim tamamlandığında bir iletişim kutusu görüntüler.
         */
        JButton btnTrainSarsa = new JButton("Sarsa-Train");
        btnTrainSarsa.addActionListener(e -> {
            game.trainSarsa(V -> {
                JOptionPane.showMessageDialog(Application.this,
                        "Training completed");
            });
        });
        commands.add(btnTrainSarsa, BorderLayout.EAST);

        /**
         * Yeni oyun seçeneklerini içerecek bir newGamePanel oluşturulur ve commands panele eklenir.
         */
        JPanel newGamePanel = new JPanel(new BorderLayout());
        commands.add(newGamePanel, BorderLayout.SOUTH);

        /**
         * "New Player VS Player" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi newGame metoduyla oyuncu vs. oyuncu türünde yeni bir oyun başlatır.
         */
        JButton btnNewPlayervsPlayerGame = new JButton("New Player VS Player");
        btnNewPlayervsPlayerGame.addActionListener(e -> game.newGame(GameType.PLAYER_VS_PLAYER));
        newGamePanel.add(btnNewPlayervsPlayerGame, BorderLayout.WEST);

        /**
         * "New Player VS Bot" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi newGame metoduyla oyuncu vs. bot türünde yeni bir oyun başlatır.
         */
        JButton btnNewPlayervsBotGame = new JButton("New Player VS Bot");
        btnNewPlayervsBotGame.addActionListener(e -> game.newGame(GameType.PLAYER_VS_BOT));
        newGamePanel.add(btnNewPlayervsBotGame, BorderLayout.CENTER);

        /**
         * "New Bot VS Bot" adında bir düğme oluşturulur ve tıklanma olayı tanımlanır. Düğmeye tıklandığında, oyun nesnesi newGame metoduyla bot vs. bot türünde yeni bir oyun başlatır.
         */
        JButton btnNewBotvsBotGame = new JButton("New Bot VS Bot");
        btnNewBotvsBotGame.addActionListener(e -> game.newGame(GameType.BOT_VS_BOT));
        newGamePanel.add(btnNewBotvsBotGame, BorderLayout.EAST);

        /**
         * Uygulama penceresinin başlığı "Application" olarak ayarlanır.
         */
        setTitle("Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setSize(new Dimension(Game.SCREEN_WIDTH + 300, Game.SCREEN_HEIGHT + 80));

    }

    /**
     * @param args Metot String türünde bir dizi olan args parametresini alır ve Exception türünde bir hata fırlatabilir.
     * @throws Exception Java application başlatıcısıdır.
     */
    public static void main(String[] args) throws Exception {

        BasicConfigurator.configure();
        EventQueue.invokeLater(() -> {
            Application ex = new Application();
            ex.setVisible(true);
        });
    }
}

