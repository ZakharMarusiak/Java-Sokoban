package sokoban;

public class Wall extends MapElement {
	public Wall(int x, int y ) {
		setXPos(x);
		setYPos(y);
		
		setElementRef('W');
		setImgFile("wall.png");
		setIsMovable(false);
		setIsObstacle(true);
		setIsDiamond(false);
		setElementBeneath(null);
	}
}