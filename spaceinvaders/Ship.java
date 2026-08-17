import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ship here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ship extends Actor
{
    /**
     * Act - do whatever the Ship wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    boolean canFire = true;
    // cant find an image of a cannon so using this ship instead
    public Ship()
    {
        //constructor so that the ship faces up when start is clicked
        setRotation(-90);
    }
    public void act()
    {
        moveAround();
        fireBullet();
    }
    public void moveAround()
    {
        //using setLocation rather than the move method so the ship stays facing towards the top of the arena
        if (Greenfoot.isKeyDown("a"))
        {
            setLocation(getX() - 5, getY());
        }
        if (Greenfoot.isKeyDown("d"))
        {
            setLocation(getX() + 5, getY());
        }
    }
        public void fireBullet()
    {
        // this is so you cant rapid fire and have to click the space bar down every time you want to shoot rather than just holding it down to shoot a lot of bullets
        if(Greenfoot.isKeyDown("space") && canFire == true)
        {
            getWorld().addObject(new Bullet(),getX(), getY() - 50);
            canFire = false;
        }
        else if(!Greenfoot.isKeyDown("space"))
        {
            canFire = true;
        }
    }
}
