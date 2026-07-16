import greenfoot.*;

public class TimeBar extends Actor
{
    private int maxHeight = 300;
    private int currentHeight = maxHeight;
    private int timer = 0;

    public TimeBar()
    {
        updateImage();
    }

    public void act()
    {
        timer++;

        
        if(timer >= 5)
        {
            timer = 0;
            currentHeight--;

            if(currentHeight < 0)
            {
                currentHeight = 0;
            }

            updateImage();

            if(currentHeight == 0)
            {
                getWorld().showText("KONEC HRY",
                        getWorld().getWidth()/2,
                        getWorld().getHeight()/2);
                Greenfoot.stop();
            }
        }
    }

    
    public void addFuel()
    {
        currentHeight += maxHeight / 4;

        if(currentHeight > maxHeight)
        {
            currentHeight = maxHeight;
        }

        updateImage();
    }

    private void updateImage()
    {
        GreenfootImage image = new GreenfootImage(25, maxHeight);

        
        image.setColor(Color.BLACK);
        image.fill();

        
        image.setColor(Color.GREEN);
        image.fillRect(0, maxHeight - currentHeight, 25, currentHeight);

        
        image.setColor(Color.WHITE);
        image.drawRect(0, 0, 24, maxHeight - 1);

        setImage(image);
    }
}