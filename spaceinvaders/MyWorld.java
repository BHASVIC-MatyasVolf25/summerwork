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
        //play and exit buttons which do as predicted when clicked on
        Actor play = new Play();
        addObject(play, 150, 300);
        Actor exit = new Exit();
        addObject(exit, 450, 300);
    }
    public void act()
    {
    }
}
