import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Enemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Enemy extends Actor
{
    /**
     * Act - do whatever the Enemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Enemy()
    {
        //constructor to make the enemy smaller and to make it face down
        setRotation(90);
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() / 2);
    }
    public void act()
    {
        fireBulletEnemy();
        moveDown();
    }
    public void fireBulletEnemy()
    {
        //rng for if the enemy shoots
        if(Greenfoot.getRandomNumber(180) == 1)
        {
            getWorld().addObject(new Bomb(),getX(), getY() - 50);
        }
    }
    public void moveDown()
    {
        setLocation(getX(), getY() + 3);
        Actor ship = getOneIntersectingObject(Ship.class);
        if (getY() == 599)
        {
            getWorld().removeObject(this);
        }
        else if (ship != null)
        {
            getWorld().removeObject(this);
        }
    }
}
