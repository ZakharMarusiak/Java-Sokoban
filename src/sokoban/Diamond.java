package sokoban;

public class Diamond extends MapElement {
	public Diamond(int x, int y) {
		setXPos(x);
		setYPos(y);
		
		setElementRef('D');
		setImgFile("diamond.png");
		setIsMovable(false);
		setIsObstacle(false);
		setIsDiamond(true);
		setElementBeneath(null);
	}
}