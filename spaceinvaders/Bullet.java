import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends Actor
{
    public Bullet()
    {
        // constructor to resize the bullet so that its not too large
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() / 2);
    }
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        moveUp();
    }
    public void moveUp()
    {
        setLocation(getX(), getY() - 5);
        Actor enemy = getOneIntersectingObject(Enemy.class);
        if (enemy != null)
        {
            //adds score before removing the bullet and the enemy
            PlayScreen world = (PlayScreen) getWorld();
            world.addScore();
            getWorld().removeObject(enemy);
            getWorld().removeObject(this);
        }
        else if (getY() == 0)
        {
            getWorld().removeObject(this);
        }
    }
}
