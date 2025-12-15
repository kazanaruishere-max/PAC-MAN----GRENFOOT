import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * GameOverGUI - Professional Game Over overlay with restart functionality.
 * Displays when the ghost (red) catches Pac-Man (yellow).
 */
public class GameOverGUI extends Actor
{
    private int finalScore;
    private int pulseCounter = 0;
    private boolean pulseDirection = true;
    
    /**
     * Create a Game Over GUI with the player's final score.
     * @param score The final score to display
     */
    public GameOverGUI(int score)
    {
        this.finalScore = score;
        createImage();
    }
    
    private void createImage()
    {
        // Create main panel (400x280)
        GreenfootImage panel = new GreenfootImage(400, 280);
        
        // Semi-transparent dark background with rounded effect
        panel.setColor(new Color(0, 0, 0, 220));
        panel.fillRect(0, 0, 400, 280);
        
        // Red gradient border effect
        for (int i = 0; i < 5; i++) {
            int alpha = 255 - (i * 40);
            panel.setColor(new Color(255, 0, 0, alpha));
            panel.drawRect(i, i, 399 - (i * 2), 279 - (i * 2));
        }
        
        // Header bar with gradient red
        for (int y = 10; y < 60; y++) {
            int redVal = 200 - ((y - 10) * 2);
            panel.setColor(new Color(redVal, 0, 0, 200));
            panel.drawLine(10, y, 389, y);
        }
        
        // "GAME OVER" Title
        GreenfootImage title = new GreenfootImage("GAME OVER", 48, Color.WHITE, new Color(0, 0, 0, 0));
        panel.drawImage(title, (400 - title.getWidth()) / 2, 15);
        
        // Draw Ghost catching Pac-Man scene
        drawGhostScene(panel, 200, 110);
        
        // Score display
        GreenfootImage scoreLabel = new GreenfootImage("FINAL SCORE", 18, Color.GRAY, new Color(0, 0, 0, 0));
        panel.drawImage(scoreLabel, (400 - scoreLabel.getWidth()) / 2, 150);
        
        GreenfootImage scoreValue = new GreenfootImage(String.valueOf(finalScore), 42, Color.YELLOW, new Color(0, 0, 0, 0));
        panel.drawImage(scoreValue, (400 - scoreValue.getWidth()) / 2, 170);
        
        // Restart instruction
        GreenfootImage restart = new GreenfootImage("PRESS SPACE TO RESTART", 20, new Color(100, 255, 100), new Color(0, 0, 0, 0));
        panel.drawImage(restart, (400 - restart.getWidth()) / 2, 235);
        
        setImage(panel);
    }
    
    /**
     * Draw the ghost catching pac-man scene
     */
    private void drawGhostScene(GreenfootImage panel, int centerX, int centerY)
    {
        // Draw Pac-Man (being caught - smaller, fading)
        int pacX = centerX - 35;
        panel.setColor(new Color(255, 255, 0, 180));
        panel.fillOval(pacX - 15, centerY - 15, 30, 30);
        
        // Pac-Man scared eye
        panel.setColor(Color.BLACK);
        panel.fillOval(pacX - 3, centerY - 8, 6, 6);
        
        // "X" eyes for dead pac-man
        panel.drawLine(pacX - 8, centerY - 10, pacX - 2, centerY - 4);
        panel.drawLine(pacX - 8, centerY - 4, pacX - 2, centerY - 10);
        
        // Draw Ghost (victorious - larger)
        int ghostX = centerX + 25;
        
        // Ghost body
        panel.setColor(Color.RED);
        panel.fillOval(ghostX - 20, centerY - 20, 40, 40);
        panel.fillRect(ghostX - 20, centerY, 40, 20);
        
        // Ghost wavy bottom
        for (int i = 0; i < 4; i++) {
            panel.fillOval(ghostX - 20 + (i * 10), centerY + 12, 12, 12);
        }
        
        // Ghost eyes (looking at pac-man)
        panel.setColor(Color.WHITE);
        panel.fillOval(ghostX - 12, centerY - 10, 12, 14);
        panel.fillOval(ghostX + 2, centerY - 10, 12, 14);
        
        // Pupils looking left (at pac-man)
        panel.setColor(Color.BLUE);
        panel.fillOval(ghostX - 12, centerY - 6, 6, 8);
        panel.fillOval(ghostX + 2, centerY - 6, 6, 8);
        
        // Evil grin
        panel.setColor(Color.WHITE);
        panel.fillOval(ghostX - 8, centerY + 5, 16, 8);
        
        // Impact effect lines
        panel.setColor(new Color(255, 100, 100));
        for (int i = 0; i < 6; i++) {
            double angle = i * Math.PI / 3;
            int startX = centerX - 5 + (int)(Math.cos(angle) * 50);
            int startY = centerY + (int)(Math.sin(angle) * 35);
            int endX = centerX - 5 + (int)(Math.cos(angle) * 60);
            int endY = centerY + (int)(Math.sin(angle) * 45);
            panel.drawLine(startX, startY, endX, endY);
        }
    }
    
    public void act()
    {
        // Pulsing border effect
        pulseCounter++;
        if (pulseCounter % 5 == 0) {
            updatePulse();
        }
        
        // Check for restart
        if (Greenfoot.isKeyDown("space")) {
            restartGame();
        }
    }
    
    private void updatePulse()
    {
        // Recreate image with pulsing effect on border
        GreenfootImage img = getImage();
        
        int pulseVal = pulseDirection ? (pulseCounter % 50) * 5 : 250 - ((pulseCounter % 50) * 5);
        if (pulseCounter % 50 == 0) {
            pulseDirection = !pulseDirection;
        }
        
        // Redraw border with pulse
        for (int i = 0; i < 3; i++) {
            img.setColor(new Color(255, pulseVal / 2, pulseVal / 2, 255 - (i * 50)));
            img.drawRect(i, i, 399 - (i * 2), 279 - (i * 2));
        }
    }
    
    private void restartGame()
    {
        // Create a new world to restart the game
        Greenfoot.setWorld(new MyWorld());
    }
}
