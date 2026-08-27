import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class YouDied here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class YouDied extends World
{
    /**
     * Constructor for objects of class YouDied.
     * 
     */
    public YouDied()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1);
        showText("high score: " + PlayScreen.getHighScore(), 300, 200);
        prepare();
    }
    public void prepare()
    {
        Play play = new Play();
        addObject(play, 150, 300);
        Exit exit = new Exit();
        addObject(exit, 450, 300);
    }
}
