import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Food extends Actor
{
    public Food()
    {
        // 25x25 container, smaller circle
        GreenfootImage image = new GreenfootImage(25, 25);
        // Transparent background
        image.setColor(new Color(0, 0, 0, 0)); 
        image.fill();
        
        // Draw food
        image.setColor(Color.ORANGE);
        image.fillOval(7, 7, 10, 10); // Centered approx
        setImage(image);
    }
    
    public void act()
    {
        // Food waits to be eaten
    }
}
