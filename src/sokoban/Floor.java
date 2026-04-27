package sokoban;

public class Floor extends MapElement {
	public Floor(int x, int y ) {
		setXPos(x);
		setYPos(y);
		
		setElementRef('F');
		setImgFile("floor.png");
		setIsMovable(false);
		setIsObstacle(false);
		setIsDiamond(false);
		setElementBeneath(null);
	}
}