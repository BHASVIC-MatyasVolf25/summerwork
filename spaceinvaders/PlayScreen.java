import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class PlayScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PlayScreen extends World
{
    /**
     * Constructor for objects of class PlayScreen.
     * 
     */
    public PlayScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1);
        prepare();
    }
    private void prepare()
    {
        Ship ship = new Ship();
        addObject(ship,293,546);
        Scoreboard scoreboard = new Scoreboard();
        addObject(scoreboard, 200, 100);
    }
    public void act()
    {
        addEnemy();
    }
    public void addEnemy()
    {
        // random number generator to keep enemies spawning in at random intervals
        if(Greenfoot.getRandomNumber(60)<1)
        {
            addObject(new Enemy(), Greenfoot.getRandomNumber(600), 0);
        }
    }
}
