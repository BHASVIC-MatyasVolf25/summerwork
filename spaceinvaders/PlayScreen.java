import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class PlayScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PlayScreen extends World
{
    private static int score = 0;
    private static int highScore = 0;
    /**
     * Constructor for objects of class PlayScreen.
     * 
     */
    public PlayScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1);
        score = 0;
        updateScore();
        prepare();
    }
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
        if(Greenfoot.getRandomNumber(60)<1)
        {
            addObject(new Enemy(), Greenfoot.getRandomNumber(600), 0);
        }
    }
    public void addScore()
    {
        score++;
        if (score > highScore)
        {
            highScore = score;
        }
        updateScore();
    }
    public void updateScore()
    {
        showText("score: "+score,60,60);
    }
    public static int getScore()
    {
        return score;
    }
    public static int getHighScore()
    {
        return highScore;
    }
}

