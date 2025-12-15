import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class MyWorld extends World
{
    private static final int CELL = 25;

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);
        
        // Set background to black
        GreenfootImage bg = getBackground();
        bg.setColor(Color.BLACK);
        bg.fill();
        
        prepare();
    }
    
    private void prepare()
    {
        String[] map = {
            "########################",
            "#P.....................#",
            "#.####.#######.#######.#",
            "#.#..................#.#",
            "#.#.###.#####.###.##.#.#",
            "#.#.#.......#...#....#.#",
            "#...#.#####.###.#.####.#",
            "#####.#...#...#.#.#....#",
            "#.....#.###.#.#.#.#.####",
            "#.#####.....#...#......#",
            "#.......#######.######.#",
            "#.#####.#.....#.#......#",
            "#.#...#.#.###.#.#.####.#",
            "#.#.#.#...#...#...#..E.#",
            "#...#...###.#####.####.#",
            "########################"
        };
        
        for (int r = 0; r < map.length; r++) {
            String rowStr = map[r];
            for (int c = 0; c < rowStr.length(); c++) {
                char ch = rowStr.charAt(c);
                int x = c * CELL + CELL/2;
                int y = r * CELL + CELL/2;
                
                if (ch == '#') {
                    addObject(new Wall(), x, y);
                } else if (ch == '.') {
                    addObject(new Food(), x, y);
                } else if (ch == 'P') {
                    addObject(new Player(), x, y);
                } else if (ch == 'E') {
                    addObject(new Enemy(), x, y);
                    // Also add food under enemy start? Optional. 
                    // Let's not add food under start positions.
                }
            }
        }
        
        // Ensure proper render order (GameOverGUI on top)
        setPaintOrder(GameOverGUI.class, Player.class, Enemy.class, Wall.class, Food.class);
        
        showText("Score: 0", 50, 20);
    }
}
