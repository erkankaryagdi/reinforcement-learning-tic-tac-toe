package org.example;

import org.example.utils.TupleTwo;

import java.util.ArrayList;
import java.util.List;

/**
 * @author erkankaryagdı
 * "Board" adında bir Java sınıfıdır.
 * Bu sınıf, oyun tahtasını temsil eder ve oyunun durumunu saklamaya yarar.
 * Her board yeni bir oyunu temsil eder.
 * Bu sınıf, iki yapılandırıcı içerir: birincisi, tahtanın boyutunu belirtmeden oluşur ve varsayılan olarak 3x3 boyutunda bir tahta oluşturur.
 * İkincisi, tahtanın boyutunu belirleyebilir olarak ayarlamaktır.
 * Sınıf, tahtayı temsil eden 2 boyutlu bir int dizisi içerir.
 * Bu sınıf, oyunun durumunu değiştirmek için move() metodunu, oyunun durumunu okumak için getCell() metodunu, oynanabilecek hamleleri almak için getPossibleActions() metodunu,
 * oyunun kazananını almak için getWinner() metodunu,
 * oyunun devam edip edemeyeceğini kontrol etmek için canBePlayed() metodunu içerir.
 * Bu sınıf ayrıca, oyunun durumunu ekrana yazdırmak için toString() metodunu içerir.
 */
public class Board {
    private int[][] board;

    /**
     * Board adında bir 2 boyutlu tamsayı dizisi oluşturulur. Bu dizi, oyun tahtasını temsil eder.
     * Moves adında bir ArrayList oluşturulur. Bu liste, oyunun hareket geçmişini saklamak için kullanılır.
     * Bir döngü kullanarak board dizisinin her bir satırına (3 satır) erişilir.
     * Her satır için, board[i] ifadesiyle satıra ait bir tamsayı dizisi oluşturulur. Bu dizinin uzunluğu 3'tür, çünkü her satırda 3 hücre vardır.
     * Yapıcı metodun tamamlanmasıyla, Board sınıfının bir örneği oluşturulduğunda board ve Moves değişkenleri başlangıç değerleriyle hazır hale gelir.
     */
    public Board() {
        board = new int[3][];
        Moves = new ArrayList<>();
        for (int i = 0; i < board.length; ++i) {
            board[i] = new int[3];
        }
    }

    /**
     * Moves değişkeni, TupleTwo<Vector2D, Integer> türündeki öğeleri içeren bir liste olarak tanımlanır. TupleTwo sınıfı, birinci öğesi Vector2D ve ikinci öğesi Integer olan ikili değerleri temsil eder.
     */
    private ArrayList<TupleTwo<Vector2D, Integer>> Moves;

    /**
     * @return getMoves metodu, Moves listesini döndürür. Bu sayede, bu metot çağrıldığında Moves listesinin içeriği kullanıcıya geri döndürülür.
     */
    public ArrayList<TupleTwo<Vector2D, Integer>> getMoves() {
        return Moves;
    }

    /**
     * @param size Board 3x3 olarak tasarlanmasını temsil eder.
     */

    public Board(int size) {
        assert (size < 10);
        Moves = new ArrayList<>();
        board = new int[size][];
        for (int i = 0; i < board.length; ++i) {
            board[i] = new int[size];
        }
    }

    /**
     * @return Oyun tahtasını temsil eden board adlı bir 2 boyutlu tamsayı dizisini döndüren getBoard metodu tanımını içermektedir.
     */
    public int[][] getBoard() {
        return board;
    }

    /**
     * @return board adlı 2 boyutlu tamsayı dizisinin bir boyutunu döndürür. Özellikle, board.length ifadesi, dizinin birinci boyutunun uzunluğunu (satır sayısını) temsil eder.
     */
    public int size() {
        return board.length;
    }

    /**
     * @param pos Metot, bir pozisyon (Position) ve bir oyuncu numarası (who) parametresini alır ve geriye bir şey döndürmez
     * @param who Gönderilen hamlenin pozisyonu ve kim tarafından gönderildiği işler.
     */
    public void move(Position pos, int who) {
        assert (who == 1 || who == 2);
        assert (board[pos.getX()][pos.getY()] == 0);
        board[pos.getX()][pos.getY()] = who;
        Moves.add(new TupleTwo<>(new Vector2D(pos.getX(), pos.getY()), who));
    }


    /**
     * @param pos Metot, bir pozisyon (Position) ve bir oyuncu numarası (who) parametresini alır ve geriye bir şey döndürmez
     * @return getCell(Position pos) metodu, Position türünde bir parametre alır. Bu parametre, tahtadaki bir hücrenin konumunu temsil eder. Metot, belirtilen konumdaki hücrenin değerini board dizisinden alarak döndürür.
     */
    public int getCell(Position pos) {
        return board[pos.getX()][pos.getY()];
    }

    /**
     * @param x GetCell adında bir public metot tanımlar. Bu metot, x ve y koordinatlarındaki bir hücrenin değerini (board[x][y]) döndürür.
     * @param y GetCell adında bir public metot tanımlar. Bu metot, x ve y koordinatlarındaki bir hücrenin değerini (board[x][y]) döndürür.
     * @return getCell(int x, int y) metodu, iki tamsayı parametresi alır: x ve y. Bu parametreler, tahtadaki bir hücrenin satır ve sütun indekslerini temsil eder. Metot, belirtilen indekslere sahip hücrenin değerini board dizisinden alarak döndürür.
     */
    public int getCell(int x, int y) {
        return board[x][y];
    }

    /**
     * @return Botların eğitiminden önce hücre bilgilerini gönderir.
     */
    public List<Position> getPossibleActions() {
        /**
         * Boş bir List<Position> olan result oluşturulur. Bu liste, boş pozisyonların saklanacağı liste olacak.
         */
        List<Position> result = new ArrayList<>();

        /**
         * İki döngü kullanarak tahta üzerindeki her bir pozisyonu kontrol eder. İlk döngü satırları (i'yi temsil eder) dolaşırken, ikinci döngü sütunları (j'yi temsil eder) dolaşır.
         * Her bir pozisyon için, board adında bir tahta dizisi içindeki değer kontrol edilir. Eğer değer 0 ise (yani pozisyon boşsa), o zaman yeni bir Position nesnesi oluşturulur ve bu nesne result listesine eklenir.
         */
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j] == 0) {
                    result.add(new Position(i, j));
                }
            }
        }

        return result;
    }

    /**
     * @return int
     * Yatay dikey ve çapraz sekilde kazanan var mı varsa da birinci oyuncu mu ikinci oyuncu mu olduğunu döndürür.
     */

    public TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>> getWinner() {
        int rowCount = board.length;
        int colCount = board[0].length;

        int who;

        /**
         * Oyun tahtasının satırlarını kontrol eder ve bu satırdaki tüm hücrelerin aynı değerle dolduğunu belirlerse, bu satırın kazandığı oyuncusunun değerini döndürür.
         */
        for (int i = 0; i < rowCount; ++i) {
            who = board[i][0];
            if (who == 0) continue;
            boolean done = true;
            for (int j = 0; j < colCount; ++j) {
                if (board[i][j] != who) {
                    done = false;
                    break;
                }
            }
            if (done)
                return new TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>>(who, new TupleTwo<Vector2D, Vector2D>(new Vector2D(i, 0), new Vector2D(i, colCount - 1)));
        }

        /**
         * Tahta üzerinde bulunan bir satırın (board[][i] dizisinde bulunan satır) tüm elemanlarının aynı değerde olup olmadığını kontrol eder.
         */
        for (int i = 0; i < colCount; ++i) {
            who = board[0][i];
            if (who == 0) continue;
            boolean done = true;
            for (int j = 0; j < rowCount; ++j) {
                if (board[j][i] != who) {
                    done = false;
                    break;
                }
            }
            /**
             * Kod bloğu içinde, bir TupleTwo nesnesi döndürülüyor. Bu nesne, birinci değer olarak bir Integer ve ikinci değer olarak da başka bir TupleTwo içeren bir çift değerini temsil eder.
             */
            if (done)
                return new TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>>(who, new TupleTwo<Vector2D, Vector2D>(new Vector2D(0, i), new Vector2D(rowCount - 1, i)));

        }

        /**
         * Tic-Tac-Toe oyunu oynayan kullanıcıların oyunu kazanıp kazanmadıklarını belirlemek için bir kazanma kontrol fonksiyonu yazdırıyorum.
         * Özellikle, kod 0 hariç bir değere sahip olan ve tahtadaki tüm sütunların aynı olduğu bir satırın bulunup bulunmadığını kontrol ederim.
         */
        who = board[0][0];
        if (who != 0) {
            boolean done = true;
            for (int i = 0; i < rowCount; ++i) {
                if (board[i][i] != who) {
                    done = false;
                    break;
                }
            }
            /**
             * Kod bloğu içinde, bir TupleTwo nesnesi döndürülüyor. Bu nesne, birinci değer olarak bir Integer ve ikinci değer olarak da başka bir TupleTwo içeren bir çift değerini temsil eder.
             */
            if (done)
                return new TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>>(who, new TupleTwo<Vector2D, Vector2D>(new Vector2D(0, 0), new Vector2D(rowCount - 1, colCount - 1)));
        }

        /**
         * Tahtadaki tüm satırlar, sütunlar ve çaprazları tarar ve eğer bir oyuncunun tüm hücrelerinin aynı olduğunu tespit ederse o oyuncusunu kazanana döndürür.
         */
        who = board[0][colCount - 1];
        if (who != 0) {
            boolean done = true;
            for (int i = 0; i < rowCount; ++i) {
                if (board[i][rowCount - i - 1] != who) {
                    done = false;
                    break;
                }
            }
            /**
             * Kod bloğu içinde, bir TupleTwo nesnesi döndürülüyor. Bu nesne, birinci değer olarak bir Integer ve ikinci değer olarak da başka bir TupleTwo içeren bir çift değerini temsil eder.
             */
            if (done)
                return new TupleTwo<Integer, TupleTwo<Vector2D, Vector2D>>(who, new TupleTwo<Vector2D, Vector2D>(new Vector2D(rowCount - 1, 0), new Vector2D(0, colCount - 1)));
        }
        /**
         * TupleTwo genel olarak bir ikili değeri temsil eden bir sınıftır. Bu metot, 0 değeri ve ikinci değeri null olan bir TupleTwo nesnesini döndürür.
         */
        return new TupleTwo<>(0, null);
    }

    /**
     * @return bool
     * Oynanabilecek hamle kalmamışsa veya kazanan varsa oyun oynanamaz (false) döner.Diğer türlü true döner.
     */
    public boolean canBePlayed() {
        if (getPossibleActions().isEmpty()) {
            return false;
        }
        if (getWinner().getItem1() != 0) {
            return false;
        }
        return true;
    }

    /**
     * @return board nesnesinin, tablo şeklindeki string ifadesini oluşturmak için toString() metodunun override edilmiş halidir.
     * Bu metodun çıktısı, board nesnesinin 2 boyutlu dizi olarak gösterimi olacak.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (j != 0) sb.append('\t');
                sb.append(board[i][j]);
            }
            /**
             * sb" adında bir StringBuilder nesnesi oluşturulur. StringBuilder, metinsel verileri verimli bir şekilde birleştirmek ve değiştirmek için kullanılan bir sınıftır.
             */
            sb.append("\n");
        }
        /**
         * Döngüler tamamlandığında, StringBuilder nesnesi bir stringe dönüştürülerek elde edilen string döndürülür.
         */
        return sb.toString();
    }

    /**
     * Board hareketlerini sıfırlar.
     */
    public void reset() {
        Moves.clear();
        /** Moves" adında bir liste (veya koleksiyon) temizlenir.
         * Bu liste, oyun sırasında yapılan hamleleri saklamak için kullanılabilir.
         * Reset işlemi, oyunun başlangıcında veya oyun sona erdiğinde bu hamle listesini sıfırlamak için kullanılabilir.
         */
        for (int i = 0; i < board.length; ++i) {
            /**İki döngü kullanılarak "board" adında bir dizi (array) sıfırlanır.
             * Bu dizi, oyun tahtasını temsil eder ve oyunun ilerleyişi sırasında yapılan hamlelerin durumunu tutar.
             * İlk döngü, dizi boyutu kadar döner ve satır indeksini temsil eder.
             */
            for (int j = 0; j < board.length; ++j) {
                board[i][j] = 0;
            }
        }
    }
}
