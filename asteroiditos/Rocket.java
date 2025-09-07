import greenfoot.*;

public class Rocket extends SmoothMover {
    private static final int gunReloadTime = 5;
    private int reloadDelayCount;
    private GreenfootImage rocket = new GreenfootImage("rocket.png");
    private GreenfootImage rocketWithThrust = new GreenfootImage("rocketWithThrust.png");

    public Rocket() { 
        reloadDelayCount = 5; 
        addForce(new Vector(13, 0.3)); 
    }

    public void act() {
        checkKeys();
        reloadDelayCount++;
        move();
    }

    private void checkKeys() { 
        if (Greenfoot.isKeyDown("space")) {
            fire();
        }
        if (Greenfoot.isKeyDown("left")) { 
            setRotation(getRotation() - 5); 
        }
        if (Greenfoot.isKeyDown("right")) { 
            setRotation(getRotation() + 5); 
        }
        ignite(Greenfoot.isKeyDown("up"));
    }

    private void fire() { 
        if (reloadDelayCount >= gunReloadTime) {
            Bullet bullet = new Bullet(getMovement().copy(), getRotation());
            getWorld().addObject(bullet, getX(), getY());
            bullet.move();
            reloadDelayCount = 0;
        }
    }

    public void ignite(boolean boosterOn) { 
        if (boosterOn) {
            setImage(rocketWithThrust);
            addForce(new Vector(getRotation(), 0.3));
        } else {
            setImage(rocket);
        }
    }
}