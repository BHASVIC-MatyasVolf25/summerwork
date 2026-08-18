import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bomb here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bomb extends Actor
{
    /**
     * Act - do whatever the Bomb wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        moveDown();
    }
    public void moveDown()
    {
        Actor ship = getOneIntersectingObject(Ship.class);
        //same as the movement for bullet except moving down, removes it if thouches the player or y=600
        setLocation(getX(), getY() + 5);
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
