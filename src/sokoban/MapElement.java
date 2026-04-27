package sokoban;

public class MapElement {
	private int xPos;
	private int yPos;
	
	private char elementRef;
	private String imgFile;
	private boolean isMovable;
	private boolean isObstacle;
	private boolean isDiamond;
    private MapElement elementBeneath;
    

    public MapElement() {
    	//
    }


//Getters
	 public int getXPos() { 
		 return xPos; 
	 } 
	 public int getYPos() { 
		 return yPos;
	 }
	 public char getElementRef() { 
		 return elementRef;
	 }
	 public String getImgFile() { 
		 return imgFile;
	 }
	 public boolean getIsMovable() { 
		 return isMovable;
	 }
	 public boolean getIsObstacle() { 
		 return isObstacle; 
	 }
	 public boolean getIsDiamond() { 
		 return isDiamond;
	 }
	 public MapElement getElementBeneath() { 
		 return elementBeneath; 
	 }
	 
	 
//Setters
	 public void setXPos(int val) { 
		 this.xPos = val;
	 }
	 public void  setYPos(int val) { 
		 this.yPos = val;
	 }
	 public void setElementRef(char letter) {
		 this.elementRef = letter;
	 }
	 public void setImgFile(String filename) {
		 this.imgFile = filename;
	 }
	 public void setIsMovable (boolean m) {
		 this.isMovable = m;
	 }
	 public void setIsObstacle (boolean o) { 
		 this.isObstacle = o;
	 }
	 public void setIsDiamond (boolean d) { 
		 this.isDiamond = d;
	 }
	 public void setElementBeneath (MapElement el) {
		 this.elementBeneath = el;
	 }
 }