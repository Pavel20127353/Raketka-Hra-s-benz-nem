import greenfoot.*;

public class Bomba extends Actor
{
    private int zivot = 600; // bomba vydrží 10 sekund (60 FPS × 10)

    public void act()
    {
        zivot--;

        // Po vypršení času bomba zmizí
        if (zivot <= 0)
        {
            getWorld().removeObject(this);
            return; // důležité - zabrání další práci s odstraněnou bombou
        }

        // Kontrola dotyku s raketou
        if (isTouching(Raketa.class))
        {
            konecHry();
        }
    }

    private void konecHry()
    {
        World svet = getWorld();

        if (svet != null)
        {
            svet.showText("Konec hry",
                          svet.getWidth() / 2,
                          svet.getHeight() / 2);
        }

        Greenfoot.stop();
    }
}