package sokoban;

public class WarehouseKeeper extends MapElement {
	public WarehouseKeeper(int x, int y ) {
		setXPos(x);
		setYPos(y);
		
		setElementRef('S');
		setImgFile("pu1.png");
		setIsMovable(false);
		setElementBeneath(new Floor(x, y));
	}
}