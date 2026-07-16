import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Raketa extends Actor
{
    private int rychlost = 5;
    public int Body = 0;
    public void act()
    {
        pohyb();
       getWorld().showText("Body:"+Body, 600, 50);
        if (Greenfoot.isKeyDown("space"))
        {
          rychlost = 10;
        }
        else
       {
          rychlost = 5;
       }
        
       Oil oil = (Oil)getOneIntersectingObject(Oil.class);

       if(oil != null)
       {
         getWorld().removeObject(oil);
         Body++;
         
         TimeBar bar = getWorld().getObjects(TimeBar.class).get(0);
         bar.addFuel();
       } 
    }
    
    private void pohyb() 
    {
        if (Greenfoot.isKeyDown("w"))
        {
          move (rychlost);
        }
        if (Greenfoot.isKeyDown("s"))
        {
          move (-rychlost);
        }
        if (Greenfoot.isKeyDown("a"))
        {
          turn (-5);
        }
        if (Greenfoot.isKeyDown("d"))
        {
          turn (5);
        }
        int sirka = getWorld().getWidth();
        int vyska = getWorld().getHeight();
        
        if (getX() <= 10)
        {
            setLocation(sirka - 15, getY());
        }
        
        if (getX() >= sirka - 10)
        {
            setLocation(15, getY());
        }
        
        if (getY() < 20)
      {
       setLocation(getX(), getWorld().getHeight() - 20);
      }
      else if (getY() > getWorld().getHeight() - 20)
      {
       setLocation(getX(), 20);
      }
    }
    
    
        
    
}
