import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends Actor
{
    private int score = 0;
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
        //the following removes both the bullet and the enemy when they touch eachother
        Actor enemy = getOneIntersectingObject(Enemy.class);
        if (enemy != null)
        {
            getWorld().removeObject(enemy);
            getWorld().removeObject(this);
        }
        else if (getY() == 0)
        {
            getWorld().removeObject(this);
        }
    }
    public int getScore()
    {
        return score;
    }
    public void setScore(int score)
    {
        this.score = score;
    }
}
