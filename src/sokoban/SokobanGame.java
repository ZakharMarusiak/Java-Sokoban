package sokoban;

public class SokobanGame {
    private Map map;

    public SokobanGame(int levelNum) {
        if (levelNum == 6) {
            System.exit(1);
        }
        loadMap(levelNum);
    }

    public Map getMap() {
        return this.map;
    }

    public void loadMap(int levelNum) {
        Map nextMap = new Map();
        nextMap.loadLevel(levelNum);
        this.map = nextMap;
    }
}