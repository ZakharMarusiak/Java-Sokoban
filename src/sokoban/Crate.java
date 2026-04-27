package sokoban;

public class Crate extends MapElement {
	public Crate(int x, int y ) {
		setXPos(x);
		setYPos(y);
		
		setElementRef('C');
		setImgFile("crate.png");
		setIsMovable(true);
		setIsObstacle(true);
		setIsDiamond(false);
		setElementBeneath(new Floor(x, y));
	}
}
