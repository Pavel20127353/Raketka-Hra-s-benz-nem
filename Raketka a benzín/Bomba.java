import greenfoot.*;

public class Bomba extends Actor
{
    private int zivot = 600; // 10 sekund (60 fps * 10)

    public void act()
    {
        zivot--;

        if (zivot <= 0)
        {
            getWorld().removeObject(this); // bomba zmizí
        }
        
         // kontrola dotyku s raketou
        if(isTouching(Raketa.class))
        {
            konecHry();
        }
    }
    
    private void konecHry()
    {
          World svet = getWorld();

        svet.showText("Konec hry", 
                      svet.getWidth() / 2, 
                      svet.getHeight() / 2);

        Greenfoot.stop();
    }
}