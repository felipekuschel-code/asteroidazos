import greenfoot.*;  

public class Asteroid extends SmoothMover {
    private int size;
    private int stability;

    public Asteroid() {
        this(50);
    }

    public Asteroid(int size) {
        super(new Vector(Greenfoot.getRandomNumber(360), 2));
        setSize(size);
    }

    // Este es el nuevo constructor que se ha agregado para solucionar el error.
    // Acepta un tamaño (int) y una velocidad (Vector).
    public Asteroid(int size, Vector speed) {
        super(speed); // Llama al constructor de la clase padre (SmoothMover) con la velocidad.
        setSize(size); // Establece el tamaño del asteroide.
    }
    
    public void act() {
        move();
        checkCollision();
    }

    private void setSize(int size) {
        stability = size;
        this.size = size;
        GreenfootImage image = getImage();
        image.scale(size, size);
    }

    public int getStability() {
        return stability;
    }

    private void checkCollision() {
        Actor a = getOneIntersectingObject(Rocket.class);
        if (a != null) {
            getWorld().addObject(new Explosion(), getX(), getY());
            getWorld().removeObject(this);
        }
    }

    public void hit(int damage) {
        stability = stability - damage;
        if(stability <= 0) {
            breakUp();
        }
    }

    private void breakUp() {
        Greenfoot.playSound("Explosion.wav");
        Space space = (Space) getWorld();
        if(size <= 16) {
            getWorld().removeObject(this);
            space.removeAsteroids();
        } else {
            int r = getMovement().getDirection() + Greenfoot.getRandomNumber(45);
            double l = getMovement().getLength();
            Vector speed1 = new Vector(r + 60, l * 1.2);
            Vector speed2 = new Vector(r - 60, l * 1.2);
            // Ahora, estas líneas funcionan porque el nuevo constructor está presente.
            Asteroid a1 = new Asteroid(size/2, speed1); 
            Asteroid a2 = new Asteroid(size/2, speed2);
            getWorld().addObject(a1, getX(), getY());
            getWorld().addObject(a2, getX(), getY());
            a1.move();
            a2.move();
            getWorld().removeObject(this);
        }
    }
}