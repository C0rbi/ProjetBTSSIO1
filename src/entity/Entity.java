package entity;

import java.awt.image.BufferedImage;

public class Entity {

    public int x, y;
    public int speed;

    public BufferedImage left0, left1, left2, left3, right0, right1, right2, right3;
    public BufferedImage lidle0, lidle1, lidle2, lidle3, ridle0, ridle1, ridle2, ridle3;
    public String direction;

    public int sprintCounter = 0;
    public int sprintNum = 1;

    public int idleCounter = 0;
    public int idleNum = 1;
}
