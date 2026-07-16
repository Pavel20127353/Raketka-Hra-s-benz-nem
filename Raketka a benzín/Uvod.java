import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Uvod extends World
{

    
    public Uvod()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1200, 600, 1); 
        showText("Pro vstup do hry ENTER", 600, 300);
        showText("Pohyb W S A D + Zbirej bareli na palivo abys přežil ve vesmíru.", 600, 350);
        Greenfoot.start();
        
    }
    
    public void act ()
    {
        
        if (Greenfoot.isKeyDown("enter"))
          {
            Greenfoot.setWorld(new HraciPole());
          }
    }
    }