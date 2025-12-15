import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
import java.util.ArrayList;

public class Enemy extends Actor
{
    private static final int CELL = 25;
    private static final int OFFSET = CELL / 2; // 12
    private int speed = 1; // Must be 1 to hit center exactly
    private int direction = -1; // 0=Right, 1=Down, 2=Left, 3=Up
    
    public Enemy()
    {
        // 20x20 Ghost
        GreenfootImage image = new GreenfootImage(20, 20);
        image.setColor(new Color(0, 0, 0, 0));
        image.fill();
        
        image.setColor(Color.RED);
        // Head
        image.fillOval(0, 0, 20, 20);
        // Base
        image.fillRect(0, 10, 20, 10);
        
        // Eyes
        image.setColor(Color.WHITE);
        image.fillOval(5, 5, 4, 4);
        image.fillOval(11, 5, 4, 4);
        image.setColor(Color.BLUE);
        image.fillOval(6, 6, 2, 2);
        image.fillOval(12, 6, 2, 2);
        
        setImage(image);
    }
    
    public void act()
    {
        // Check if centered in a cell
        if ((getX() % CELL == OFFSET) && (getY() % CELL == OFFSET)) {
            chooseDirection();
        }
        
        moveForward();
        checkCollision();
    }
    
    private void chooseDirection()
    {
        List<Player> players = getWorld().getObjects(Player.class);
        if (players.isEmpty()) {
            direction = -1;
            return;
        }
        Player p = players.get(0);
        
        // 0=Right, 1=Down, 2=Left, 3=Up
        int[] dx = {CELL, 0, -CELL, 0};
        int[] dy = {0, CELL, 0, -CELL};
        
        int bestDir = -1;
        double minDst = Double.MAX_VALUE;
        
        // Check all 4 neighbors
        for (int i = 0; i < 4; i++) {
            // Cannot reverse immediately to prevent jitter, unless dead end
            // But for simple chasing, allowing reverse is sometimes needed if player jumped over.
            // Let's penalize reverse slightly instead of banning it.
            
            // Look ahead at neighbor cell
            int nextX = getX() + dx[i];
            int nextY = getY() + dy[i];
            
            // Check wall at that CENTER point
            List<Wall> walls = getWorld().getObjectsAt(nextX, nextY, Wall.class);
            if (walls.isEmpty()) {
                // Calculate distance to player from that neighbor
                double d = Math.hypot(nextX - p.getX(), nextY - p.getY());
                
                // Penalize U-Turn (opposite of current direction)
                // Opposites: 0<->2, 1<->3. (i + 2) % 4 == direction
                if (direction != -1 && (i + 2) % 4 == direction) {
                    d += 500; // Only take U-turn if no other option
                }
                
                if (d < minDst) {
                    minDst = d;
                    bestDir = i;
                }
            }
        }
        
        direction = bestDir;
    }
    
    private void moveForward()
    {
        if (direction == 0) setLocation(getX() + speed, getY());
        if (direction == 1) setLocation(getX(), getY() + speed);
        if (direction == 2) setLocation(getX() - speed, getY());
        if (direction == 3) setLocation(getX(), getY() - speed);
    }
    
    private void checkCollision()
    {
        if (isTouching(Player.class)) {
            // Get the player's score before removing
            Player player = (Player) getOneIntersectingObject(Player.class);
            int finalScore = 0;
            if (player != null) {
                finalScore = player.getScore();
            }
            
            // Remove the player
            removeTouching(Player.class);
            
            // Spawn the Game Over GUI with final score
            GameOverGUI gameOverGUI = new GameOverGUI(finalScore);
            getWorld().addObject(gameOverGUI, getWorld().getWidth() / 2, getWorld().getHeight() / 2);
        }
    }
}
