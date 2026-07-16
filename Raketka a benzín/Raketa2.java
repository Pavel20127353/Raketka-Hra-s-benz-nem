import greenfoot.*;

public class Raketa2 extends Actor
{
    private int speed = 3;
    private int otaceni = 5;

    public void act()
    {
        hledejBarel();
        let();
        seberBarel();
    }

    public void let()
    {
        move(speed);
    }


    public void hledejBarel()
    {
        Actor barel = nejblizsiBarel();

        if (barel != null)
        {
            int smer = getRotation();

            int cil = (int)Math.toDegrees(
                Math.atan2(
                    barel.getY() - getY(),
                    barel.getX() - getX()
                )
            );

            int rozdil = cil - smer;

            while(rozdil > 180)
                rozdil -= 360;

            while(rozdil < -180)
                rozdil += 360;


            if(rozdil > 0)
            {
                turn(otaceni);
            }
            else if(rozdil < 0)
            {
                turn(-otaceni);
            }
        }
    }


    public Actor nejblizsiBarel()
    {
        java.util.List barely = getWorld().getObjects(Oil.class);

        if(barely.size() == 0)
            return null;


        Actor nej = null;
        double min = 99999;


        for(Object o : barely)
        {
            Actor b = (Actor)o;

            double dx = b.getX() - getX();
            double dy = b.getY() - getY();

            double vzd = Math.sqrt(dx*dx + dy*dy);


            if(vzd < min)
            {
                min = vzd;
                nej = b;
            }
        }

        return nej;
    }


    public void seberBarel()
    {
        Actor barel = getOneIntersectingObject(Oil.class);

        if(barel != null)
        {
            getWorld().removeObject(barel);
            
            // sem dej svoje pridani bodu/paliva
        }
    }
}