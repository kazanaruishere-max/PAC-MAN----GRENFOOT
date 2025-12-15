import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Player extends Actor
{
    private int speed = 2;
    private int score = 0;
    
    public Player()
    {
        updateImage(0); // Initial direction right
    }
    
    public void act()
    {
        checkKeys();
        checkFood();
    }
    
    private void updateImage(int rotation)
    {
        GreenfootImage image = new GreenfootImage(20, 20);
        image.setColor(new Color(0, 0, 0, 0)); // Transparent bg
        image.fill();
        
        image.setColor(Color.YELLOW);
        image.fillOval(0, 0, 20, 20);
        
        // Draw Eyes/Mouth based on direction if we wanted complex art
        // For now simple circle with a line for "mouth" direction
        image.setColor(Color.BLACK);
        // Draw a line indicating front
        if (rotation == 0) image.drawLine(10, 10, 20, 10); // Right
        if (rotation == 180) image.drawLine(10, 10, 0, 10); // Left
        if (rotation == 90) image.drawLine(10, 10, 10, 20); // Down
        if (rotation == 270) image.drawLine(10, 10, 10, 0); // Up
        
        setImage(image);
    }
    
    private void checkKeys()
    {
        int dx = 0;
        int dy = 0;
        
        if (Greenfoot.isKeyDown("right")) {
            dx = speed;
            updateImage(0);
        }
        if (Greenfoot.isKeyDown("left")) {
            dx = -speed;
            updateImage(180);
        }
        if (Greenfoot.isKeyDown("down")) {
            dy = speed;
            updateImage(90);
        }
        if (Greenfoot.isKeyDown("up")) {
            dy = -speed;
            updateImage(270);
        }
        
        // Move horizontally
        setLocation(getX() + dx, getY());
        if (isTouching(Wall.class)) {
            setLocation(getX() - dx, getY());
        }
        
        // Move vertically
        setLocation(getX(), getY() + dy);
        if (isTouching(Wall.class)) {
            setLocation(getX(), getY() - dy);
        }
    }
    
    private void checkFood()
    {
        Actor food = getOneIntersectingObject(Food.class);
        if (food != null) {
            getWorld().removeObject(food);
            score++;
            // We could display score on screen here or in World
            // Simple way: World.showText
            getWorld().showText("Score: " + score, 50, 20);
            
            // Win condition check?
            if (getWorld().getObjects(Food.class).isEmpty()) {
                getWorld().showText("YOU WIN!", getWorld().getWidth()/2, getWorld().getHeight()/2);
                Greenfoot.stop();
            }
        }
    }
    
    /**
     * Get the current score.
     * @return The player's current score
     */
    public int getScore()
    {
        return score;
    }
}
