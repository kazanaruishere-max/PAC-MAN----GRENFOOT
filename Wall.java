import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Wall extends Actor
{
    public Wall()
    {
        // 25x25 block
        GreenfootImage image = new GreenfootImage(25, 25);
        image.setColor(Color.DARK_GRAY);
        image.fillRect(0, 0, 25, 25);
        image.setColor(Color.BLACK);
        image.drawRect(0, 0, 24, 24); // Border
        setImage(image);
    }
    
    public void act()
    {
        // Wall does nothing
    }
}
