package sokoban;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Map {

    private MapElement[][] level;
    private int width;
    private int height;
    private int stepCount;
    private Coord playerLocation;
    private int lastMove;
    public boolean pushing = false;

    
    public Map() {
        this.width = 12;
        this.height = 12;
        this.stepCount = 0;
        this.level = new MapElement[height][width];
        this.playerLocation = new Coord();
    }

    
    
    public void loadLevel(int levelNum) {
        ArrayList<String> mapLines = new ArrayList<>();
        FileReader fileReader;
        BufferedReader mapReader;
        String nextLine = "";

        StringBuilder mapNameBuilder = new StringBuilder();
        mapNameBuilder
                .append("Map")
                .append(levelNum)
                .append(".map");

        String mapName = mapNameBuilder.toString();

        try {
            fileReader = new FileReader(
                    new StringBuilder()
                            .append("./Res/Maps/")
                            .append(mapName)
                            .toString()
            );
            mapReader = new BufferedReader(fileReader);
            nextLine = mapReader.readLine();

            while (nextLine != null) {
                mapLines.add(nextLine);
                nextLine = mapReader.readLine();
            }

            mapReader.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        processMap(mapLines);
    }

    

    private void processMap(ArrayList<String> mapLines) {
        for (int y = 0; y < mapLines.size(); y++) {
            String currentLine = mapLines.get(y);

            for (int x = 0; x < currentLine.length(); x++) {
                char elementRef = currentLine.charAt(x);

                switch (elementRef) {
                    case 'W':
                        level[y][x] = new Wall(x, y);
                        break;
                    case 'D':
                        level[y][x] = new Diamond(x, y);
                        break;
                    case 'F':
                        level[y][x] = new Floor(x, y);
                        break;
                    case 'S':
                        level[y][x] = new WarehouseKeeper(x, y);
                        setPlayerLocation(x, y);
                        break;
                    case 'C':
                        level[y][x] = new Crate(x, y);
                        break;
                }
            }
        }
    }
    
    
    
	public void move(int currentX, int currentY, int newX, int newY) {
		MapElement oldElementBeneath = level[currentY][currentX].getElementBeneath();
		
		level[currentY] [currentX].setElementBeneath (level[newY][newX]);
		level [newY] [newX] = level [currentY] [currentX];
		
		// !! PLAYER/CRATE MOVED TO NEW LOCATION !!
		// current now old, new now current
		int oldX = currentX;
		int oldY= currentY; 
		int nowX= newX;
		int nowY= newY;
		
		// set player/crate's coords to be the current player/crate location's coords 
		level[nowY][nowX].setXPos(nowX);
		level[nowY][nowX].setYPos(nowY);
		
		// set old location to be the MapElement which the player was previously standing on 
		level [oldY] [oldX] = oldElementBeneath;
		
	}
	
	public boolean movePlayer(int direction) {
        playerLocation = getPlayerLocation();

        int playerX = playerLocation.getX();
        int playerY = playerLocation.getY();
        int newX = 0;
        int newY = 0;
        boolean success = false;

        if (playerX > 0 && playerX < width - 1
            && playerY > 0 && playerY < height - 1) {
                switch (direction) {
                    case 1: // UP
                        newX = playerX;
                        newY = playerY - 1;
                        break;
                    case 2: // RIGHT
                        newX = playerX + 1;
                        newY = playerY;
                        break;
                    case 3: // DOWN
                        newX = playerX;
                        newY = playerY + 1;
                        break;
                    case 4: // LEFT
                        newX = playerX - 1;
                        newY = playerY;
                        break;
                }

                // collision logic
                if (direction >= 1 && direction <= 4) { // if valid direction
                    if (isMovableObject(newX, newY)) { // if the new coord is a crate
                    	pushing = true;
                        if (direction == 1 && newY > 1) { // if pushing crate UP and NOT into a PERIMETER wall
                            if (!isObstacleAhead(newX, newY - 1)) { // if coord above crate is NOT an INNER wall or another crate
                                success = true;
                                move(newX, newY, newX, newY - 1);
                                move(playerX, playerY, newX, newY);
                            } else {
                                success = false;
                            }
                        } else if (direction == 2 && newX < (width - 2)) { // if pushing crate RIGHT and NOT into a PERIMETER wall
                            if (!isObstacleAhead(newX + 1, newY)) { // if coord to the right of crate is NOT an INNER wall or another crate
                                success = true;
                                move(newX, newY, newX + 1, newY);
                                move(playerX, playerY, newX, newY);
                            } else {
                                success = false;
                            }
                        } else if (direction == 3 && newY < (height - 2)) { // if pushing crate DOWN and NOT into a PERIMETER wall
                            if (!isObstacleAhead(newX, newY + 1)) { // if coord below the crate is NOT an INNER wall or another crate
                                success = true;
                                move(newX, newY, newX, newY + 1);
                                move(playerX, playerY, newX, newY);
                            } else {
                                success = false;
                            }
                        } else if (direction == 4 && newX > 1) { // if pushing crate LEFT and NOT into a PERIMETER wall
                            if (!isObstacleAhead(newX - 1,newY)) { // if coord to the left of crate is NOT an INNER wall or another crate
                                success = true;
                                move(newX, newY, newX - 1, newY);
                                move(playerX, playerY, newX, newY);
                            } else {
                                success = false;
                            }
                        }
                    } else if (isObstacleAhead(newX, newY)) {
                    	pushing = false;
                        success = false;
                        // System.out.println("Cannot move in that direction");
                    } else {
                    	pushing = false;
                        success = true;
                        move(playerX, playerY, newX, newY);
                    }
                }
        }

        return success;
    }
	
	
	// Гетери та сетери
    public int getLastMove() {
        return lastMove;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getStepCount() {
        return stepCount;
    }

    public MapElement getElement(int x, int y) {
        return level[y][x];
    }

    public MapElement[][] getLevel() {
        return level;
    }

    public boolean isObstacleAhead(int x, int y) {
        return getElement(x, y).getIsObstacle();
    }

    public boolean isMovableObject(int x, int y) {
        return getElement(x, y).getIsMovable();
    }

    public boolean getPushing() {
        return pushing;
    }

    public Coord getPlayerLocation() {
        Coord playerCoord = new Coord();
        boolean foundPlayer = false;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (getElement(x, y).getElementRef() == 'S') {
                    playerCoord.setX(x);
                    playerCoord.setY(y);
                    foundPlayer = true;
                }
                if (!foundPlayer) {
                    playerCoord.setX(1000);
                    playerCoord.setY(1000);
                }
            }
        }

        return playerCoord;
    }
    
    public boolean getIsCompleted() {
    	MapElement mapElement;
    	char elementRef;
        int incompleteCrates = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                mapElement = getElement(x, y);
                elementRef = mapElement.getElementRef();

                if (elementRef == 'C') {
                    if (!mapElement.getElementBeneath().getIsDiamond()) {
                        incompleteCrates++;
                    }
                }
            }
        }

        if (incompleteCrates > 0) {
            return false;
        } else {
            return true;
        }
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void incStepCount() {
        this.stepCount++;
    }

    public void resetStepCount() {
        this.stepCount = 0;
    }

    public void setPlayerLocation(int x, int y) {
        this.playerLocation.setX(x);
        this.playerLocation.setY(y);
    }
}