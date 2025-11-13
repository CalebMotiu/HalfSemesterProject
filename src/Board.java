import Character.ACharacter;
import Character.AGroup;
import houseFactoryMethode.AbstractHouse;

public class Board {
    private static Board instance;
    private Object[][] grid;
    private int rows;
    private int cols;

    private Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Object[rows][cols];
    }

    public static Board getInstance(int rows, int cols) {
        if (instance == null) {
            instance = new Board(rows, cols);
        }
        return instance;
    }


    public void setCell(int row, int col, Object value) {
        grid[row][col] = value;
    }

    public void placeHouse(AbstractHouse house) {
        int startX = house.getX();
        int startY = house.getY();;

        for (int i = startX; i < startX + house.getWidth() && i < grid.length; i++) {
            for (int j = startY; j < startY + house.getLength() && j < grid[i].length; j++) {
            	if(grid[i][j]==null)
            		grid[i][j] = house;
            	else 
            		System.out.println("this block has already been occupied");
            }
        }
    }
    public boolean checkForSpace(ACharacter c,int x, int y) {
    	boolean freeSpace = true;
    	for (int i = x; i < x + c.getSize() && i < grid.length; i++) {
        	if(grid[i][y]!=null) {
        		freeSpace = false;
        		System.out.println("The solider doesn't have space on x" + i + "|y" + y);
        		return freeSpace;
        	}	
        }
    	if (freeSpace)
    		for (int i = x; i < x + c.getSize(); i++)
    			grid[i][y] = c;
    	return freeSpace;
    }
    
    public void addCharacter(ACharacter c) {
    	checkForSpace(c,c.getX(),c.getY());
    }
    
    public void moveCharacter(ACharacter c,int x, int y) {
    	if (checkForSpace(c,x,y)) {
	    	for (int i = c.getX(); i < c.getX() + c.getSize(); i++)
	    		if(grid[i][c.getY()] == c)
	    			grid[i][c.getY()] = null;
	    	c.setX(x);
	    	c.setY(y);
    	}
    }
    
    public boolean checkSpaceForGroup(AGroup g,int x,int y) {
    	boolean freeSpace = true;
    	for (int i = 0;i < g.getGroup().size() ;i++) {
    		for (int j = x; j < x + g.getGroup().get(i).getSize() && j < grid.length; j++) {
    			System.out.println(y + " " + i);
	        	if(grid[j][y+i]!=null) {
	        		freeSpace = false;
	        		System.out.println("The solider doesn't have space on x" + j + "|y" + (y+i));
	        		return freeSpace;
	        	}
    		}
    	}
    	if (freeSpace) {
    		for (int i = 0;i < g.getGroup().size() ;i++)
        		for (int j = x; j < x + g.getGroup().get(i).getSize(); j++) {
        			grid[j][y+i] = g.getGroup().get(i);
        		}
    	}
    	return freeSpace;
    }
    
    public void addGroup(AGroup g) {
    	checkSpaceForGroup(g,g.getX(),g.getY());
    }
    
    public void moveGroup(AGroup g,int x,int y) {
    	int oldX = g.getX();
    	int oldY = g.getY();
    	for (int i = 0;i < g.getGroup().size() ;i++)
    		for (int j = oldX; j < oldX + g.getGroup().get(i).getSize(); j++) {
    			if(grid[j][oldY+i] == g.getGroup().get(i))
    				grid[j][oldY+i] = null;	
    		}
    	if (checkSpaceForGroup(g,x,y)) {
			g.setX(x);	
			g.setY(y);
    	}
    	else
    		checkSpaceForGroup(g,oldX,oldY);
    }
    	

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                Object cell = grid[i][j];
                if (cell == null) {
                    sb.append("0  ");
                } else {
                    String name = cell.getClass().getSimpleName();
                    sb.append(name.substring(0, Math.min(2, name.length()))).append(" ");
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
