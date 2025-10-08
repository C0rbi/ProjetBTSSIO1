package Main;

import entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{
    // extends JPanel permet de fair hériter (c une sub class de JPanel)
    // implements Runnable c pour que Thread puise fonctionner

    // SCREEN SETTINGS
    final int originalTileSize = 16; // final, une seule utilisation. Ça fait 16x16px en taille
    final int scale = 3; // Pour agrandir la taille de la tile

    public final int tileSize = originalTileSize * scale; // 16 x 3 = 48x48
    final int maxScreenCol = 16; // nb de clone ---
    final int MaxScreenRow = 12; // nb de étage 12 |
    final int screenWidth = tileSize * maxScreenCol; // largeur de l'écran 768px
    final int screenHeight = tileSize * MaxScreenRow; // hauteur de l'écran 576px

    // FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread; // la class Thread c la main boucle pour avoir 60fps (refresh plein de foix)
    Player player = new Player(this, keyH);

    // Set player default position
    int playerX = 100;
    int playerY = 100;
    int speed = 4;

    public GamePanel() {

        this.setPreferredSize(new Dimension(screenWidth, screenHeight)); // permet de donner la taille de l'écran avec sa width et sa height
        this.setBackground(Color.BLACK); // Met la couleur du background en noir
        this.setDoubleBuffered(true); // Les process vont être fait en arrière-plans dans un buffer (augment les performance).
        this.addKeyListener(keyH); // permet à la fenêtre de reconnaitre le clavier
        this.setFocusable(true); // IMPORTANT : autorise le panel à capter le clavier (askip)
    }

    public void startGameThread() {

        gameThread = new Thread(this); // donne tout la class actuel dans le constructeur
        gameThread.start(); // Call la méthodes run
    }

    // la Class Thread quand elle est appelé utilise automatiquement les méthodes run
    @Override
    public void run() {

        double drawInterval = 1000000000/FPS; // 1*10^9 c des nanoseconde ducoup 1s / 60
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {

            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta --;
                drawCount ++;
            }

            if (timer >= 1000000000) {
                System.out.println("FPS " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update() {

        player.update();
    }

    public void paintComponent(Graphics g) {

        // sur GPanel on utilise paintComponent et Graphics c comme ca.
        super.paintComponent(g); // quand on utilise paintComponent// t, on fait comme ça.

        Graphics2D g2 = (Graphics2D)g;
        // paintComponent c bien, mais avec Graphics2D, tu peux faire plus de truc

        player.draw(g2);

        g2.dispose(); // permet de moin use des ressources, sa release les resources utiliser
    }
}
