import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // i want it as a square so made it 600px by 600px
        super(600, 600, 1); 
        prepare();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Ship ship = new Ship();
        addObject(ship,293,546);
    }
    public void act()
    {
        addEnemy();
    }
    public void addEnemy()
    {
        // random number generator to keep enemies spawning in at random intervals
        if(Greenfoot.getRandomNumber(120)<1)
        {
            addObject(new Enemy(), Greenfoot.getRandomNumber(600), 0);
        }
    }
}
