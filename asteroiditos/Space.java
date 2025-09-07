import greenfoot.*;  
import java.util.List; 

public class Space extends World {
    private Counter scoreCounter;
    private Rocket rocket;
    private int startAsteroids = 3;
    private int startStars = 300;
    private int numberOfAsteroids = 0;

    public Space() { 
        super(600, 400, 1); 
        GreenfootImage background = getBackground();
        background.setColor(Color.BLACK);
        background.fill();
        Rocket rocket = new Rocket();
        addObject(rocket, getWidth()/2 + 100, getHeight()/2);
        addAsteroids(startAsteroids);
        createStars(startStars);
        scoreCounter = new Counter("Score: ");
        addObject(scoreCounter, 60, 380);
        Explosion.initializeImages();
    }

    public void act() { 
        checkAsteroids(); 
    }

    private void checkAsteroids() {
        if (numberOfAsteroids < 1) {
            removeObjects(getObjects(Rocket.class));
        }
    }

    public void removeAsteroids() { 
        numberOfAsteroids = numberOfAsteroids - 1; 
    }

    private void addAsteroids(int count) {
        for(int i = 0; i < count; i++) {
            int x = Greenfoot.getRandomNumber(getWidth()/2);
            int y = Greenfoot.getRandomNumber(getHeight()/2);
            addObject(new Asteroid(), x, y);
            numberOfAsteroids = numberOfAsteroids + 4;
        }
    }

    private void createStars(int number) {
        GreenfootImage background = getBackground();
        for(int i = 0; i < number; i++) {
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
            int color = Greenfoot.getRandomNumber(256);
            background.setColor(new Color(color, color, color));
            background.fillOval(x, y, 2, 2);
        }
    }
}