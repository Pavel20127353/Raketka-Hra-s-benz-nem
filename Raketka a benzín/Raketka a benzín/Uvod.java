import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Uvod extends World
{

    
    public Uvod()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 600, 1); 
        Greenfoot.start();
        addObject(new textuvod(), 574, 308);
    }
    
    public void act ()
    {
        
        if (Greenfoot.isKeyDown("enter"))
          {
            Greenfoot.setWorld(new HraciPole());
          }
    }
    }