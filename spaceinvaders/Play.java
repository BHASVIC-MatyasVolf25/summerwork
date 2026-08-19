import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Play here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Play extends Actor
{
    /**
     * Act - do whatever the Play wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Play()
    {
       //resizing the text i made in ms paint and set as the image of this actor 
       getImage().scale(getImage().getWidth() / 2, getImage().getHeight() / 2);
    }
    public void act()
    {
        play();
    }
    public void play()
    {
        //checks if the play button has been clicked
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (Greenfoot.mouseClicked(this))
        {
            //if has been, loads the play screen
            PlayScreen play = new PlayScreen();
            Greenfoot.setWorld(play);
        }
    }
}
