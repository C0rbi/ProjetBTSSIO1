package entity;

import Main.GamePanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Player extends Entity{

    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        setDefaultValues();
        getPlayerImage();
    }

    // Setter
    public void setDefaultValues() {

        x = 100;
        y = 100;
        speed = 4;
        direction = "left_idle";
    }

    // Getter
    public void getPlayerImage() {

        try {

            left0 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/lwalkRun_0.png")));
            left1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/lWalkRun_1.png")));
            left2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/lWalkRun_2.png")));
            left3 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/lWalkRun_3.png")));
            right0 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/rWalkRun_0.png")));
            right1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/rWalkRun_1.png")));
            right2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/rWalkRun_2.png")));
            right3 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/walkRun_/rWalkRun_3.png")));

            lidle0 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/lidle_0.png")));
            lidle1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/lidle_1.png")));
            lidle2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/lidle_2.png")));
            lidle3 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/lidle_3.png")));
            ridle0 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/ridle_0.png")));
            ridle1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/ridle_1.png")));
            ridle2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/ridle_2.png")));
            ridle3 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/idle_/ridle_3.png")));

        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        // en haut c négatif et en bas positif, à droite c positif et à gauche négatif
        // Walk movement
        if (keyH.upPressed) {
            y -= speed;
        }
        if (keyH.downPressed) {
            y += speed;
        }
        if (keyH.leftPressed) {
            direction = "left";
            x -= speed;
        } else if (Objects.equals(direction, "left")) {
            direction = "left_idle";
        }
        if (keyH.rightPressed) {
            direction = "right";
            x += speed;
        } else if (Objects.equals(direction, "right")) {
            direction = "right_idle";
        }

        sprintCounter ++;
        if (sprintCounter > 10) {
            sprintCounter = 0;
            if (sprintNum < 4) {
                sprintNum ++;
            } else {
                sprintNum = 1;
            }
        }

        idleCounter ++;
        if (idleCounter > 20) {
            idleCounter = 0;
            if (idleNum < 4) {
                idleNum ++;
            } else {
                idleNum = 1;
            }
        }

    }

    public void draw(Graphics2D g2) {

//        g2.setColor(Color.white);
//        g2.fillRect(x, y, gp.tileSize, gp.tileSize); // X Y width height

        BufferedImage image = null;

        switch (direction) {
            case "left":
                if (sprintNum == 1) {
                    image = left0;
                } else if (sprintNum == 2) {
                    image = left1;
                } else if (sprintNum == 3) {
                    image = left2;
                } else if (sprintNum == 4) {
                    image = left3;
                }
                break;
            case "right":
                if (sprintNum == 1) {
                    image = right0;
                } else if (sprintNum == 2) {
                    image = right1;
                } else if (sprintNum == 3) {
                    image = right2;
                } else if (sprintNum == 4) {
                    image = right3;
                }
                break;
            case "left_idle":
                if (idleNum == 1) {
                    image = lidle0;
                } else if (idleNum == 2) {
                    image = lidle1;
                } else if (idleNum == 3) {
                    image = lidle2;
                } else if (idleNum == 4) {
                    image = lidle3;
                }
                break;
            case "right_idle":
                if (idleNum == 1) {
                    image = ridle0;
                } else if (idleNum == 2) {
                    image = ridle1;
                } else if (idleNum == 3) {
                    image = ridle2;
                } else if (idleNum == 4) {
                    image = ridle3;
                }
                break;
        }
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }
}
