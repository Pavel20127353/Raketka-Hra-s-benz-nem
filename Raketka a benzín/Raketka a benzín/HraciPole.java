import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class HraciPole extends World
{

    
    public HraciPole()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 600, 1); 
        addObject(new Raketa(), 600, 300);
        addObject(new TimeBar(), getWidth() - 15, getHeight() / 2);
        addObject(new Raketa2(),700, 500);
        
    }
    
    public void act()
    {
        if(getObjects(Oil.class).size() < 6)
        {
          if(Greenfoot.getRandomNumber(200) == 0)
          {
          int x = Greenfoot.getRandomNumber(getWidth() - 100) + 50;
          int y = Greenfoot.getRandomNumber(getHeight() - 100) + 50;
        
          addObject(new Oil(), x, y);
          }
        }
        
        if(getObjects(Oil.class).size() < 2)
        {
          if(Greenfoot.getRandomNumber(1000) == 0)
          {
          int x = Greenfoot.getRandomNumber(getWidth() - 100) + 50;
          int y = Greenfoot.getRandomNumber(getHeight() - 100) + 50;
        
          addObject(new Bomba(), x, y);
          }
        }
    }
    }
