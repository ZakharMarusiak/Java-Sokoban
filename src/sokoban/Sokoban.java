package sokoban;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

@SuppressWarnings("serial")
public class Sokoban extends JFrame implements ActionListener, KeyListener {

	JLabel[][] gameGrid;
	JLabel stepsLabel;
	JLabel levelLabel;
	JPanel gamePanel; 
	JPanel stepsPanel;
	
	SokobanGame game; 
	Coord playerLocation;
	Map currentMap;

	
	int gameGridWidth;
	int gameGridHeight;
	boolean isLevelComplete;
	HashMap<String, ImageIcon> sprites; 
	int direction; 
	int level = 1;
	

	private String getSpritePath(String imgFile) {
		String spriteDir = "./Res/IMG/sprite/";
		return new StringBuilder().append(spriteDir).append(imgFile).toString();
	}
	

	public Sokoban() {
		game = new SokobanGame(level);
		sprites = new HashMap<String, ImageIcon>();
		gameGrid = new JLabel[12][12];
		gameGridWidth = gameGrid[0].length;
		gameGridHeight = gameGrid.length;

		gamePanel = new JPanel();
		stepsPanel = new JPanel();

		levelLabel = new JLabel("Level: " + level);
		stepsLabel = new JLabel(
			new StringBuilder()
				.append("Steps taken: ")
				.append(game.getMap().getStepCount())
				.toString()
		);
		
		addKeyListener(this);
		gamePanel.setLayout(new GridLayout(gameGridHeight, gameGridWidth));
		stepsPanel.setLayout(new GridLayout(1, 1));
		stepsPanel.add(stepsLabel);
		stepsPanel.add(levelLabel);

		for (int y = 0; y < gameGridHeight; y++) { 
			for (int x = 0; x < gameGridWidth; x++) { 
				// generate grid of empty labels 
				gameGrid[y][x] = new JLabel();
				gamePanel.add(gameGrid[y][x]);
			}	
		}
		
		drawMap();
		
		add(gamePanel, BorderLayout.CENTER);
		add(stepsPanel, BorderLayout.SOUTH);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	
	public void drawMap() { 
		char tempLetter;
		MapElement tempElement;
		String imgName;
		ImageIcon sprite = new ImageIcon();
		
		currentMap = game.getMap();
	
		for (int y = 0; y < gameGridHeight; y++) { 
		    for (int x = 0; x < gameGridWidth; x++) { 
		        tempElement = currentMap.getElement(x, y);
		        if (tempElement != null) {
		            tempLetter = tempElement.getElementRef();
		            boolean pushing = game.getMap().pushing;
				
				switch (tempLetter) {
				case 'C':
					if (tempElement.getElementBeneath().getIsDiamond()) { 
						tempElement.setImgFile(getSpritePath("crateD.png"));
					} else {
						tempElement.setImgFile(getSpritePath("crate.png"));
					}
					break;
					
				case 'S':
					if (pushing) {
						switch (direction) {
						case 1:
							tempElement.setImgFile(getSpritePath("ppu2.png"));
							break;
						case 2:
							tempElement.setImgFile(getSpritePath("ppr2.png"));
							break;
						case 3:
							tempElement.setImgFile(getSpritePath("ppd2.png"));
							break;
						case 4:
							tempElement.setImgFile(getSpritePath("ppl2.png"));
							break;
						}
					}else {
						switch (direction) {
						case 1:
							tempElement.setImgFile(getSpritePath("pu2.png"));
							break;
						case 2:
							tempElement.setImgFile(getSpritePath("pr2.png"));
							break;
						case 3:
							tempElement.setImgFile(getSpritePath("pd2.png"));
							break;
						case 4:
							tempElement.setImgFile(getSpritePath("pl2.png"));
							break;
						default:
							tempElement.setImgFile(getSpritePath("pu2.png"));
						}
					}
					break;

					case 'D':
						tempElement.setImgFile(getSpritePath("diamond.png"));
						break;
					case 'F':
						tempElement.setImgFile(getSpritePath("floor.png"));
						break;
					case 'W':
						tempElement.setImgFile(getSpritePath("wall.png"));
						break;
						
				}
				
				imgName = currentMap.getElement(x, y).getImgFile();
				sprite = getImage(imgName);
				gameGrid [y][x].setIcon(sprite);	
			}	
		}}	
	}
	
    // overrides 
	@Override
    public void actionPerformed (ActionEvent e) {} 
	@Override
    public void keyReleased (KeyEvent e) {} 
	@Override
    public void keyTyped (KeyEvent e) {}
	@Override
	public void keyPressed(KeyEvent e) {
		
	    direction = -1;

	    switch (e.getKeyChar()) {
	        case 'w':
	        case 'W':
	            direction = 1; // up
	            break;
	        case 'd':
	        case 'D':
	            direction = 2; // right
	            break;
	        case 's':
	        case 'S':
	            direction = 3; // down
	            break;
	        case 'a':
	        case 'A':
	            direction = 4; // left
	            break;
	        case 'r':
	        case 'R':// reset
	            game.getMap().resetStepCount();
	            game.loadMap(level);
	            stepsLabel.setText(
	                new StringBuilder()
	                        .append("Steps: ")
	                        .append(currentMap.getStepCount())
	                        .toString()
	            );
	            drawMap();
	            break;
	    }

	    if (direction != -1) {
	    	boolean playerMoved = game.getMap().movePlayer(direction);
	        drawMap();

	        // only increment if move successful
	        if (playerMoved) {
	            currentMap.incStepCount();
	            stepsLabel.setText(
	                    new StringBuilder()
	                            .append("Steps: ")
	                            .append(currentMap.getStepCount())
	                            .toString()
	            );

	            // Check if the level is complete
	            isLevelComplete = game.getMap().getIsCompleted();

	            if (isLevelComplete) {
	                level++; // set next level
					levelLabel.setText("Level: " + level);

	                // If not the last level, show level completion message
	                if (level < 7) {
	                    JOptionPane.showMessageDialog(null, "Level completed");
	                    game.loadMap(level);
	                    currentMap.resetStepCount();
	                    drawMap();
	                    stepsLabel.setText(
	                        new StringBuilder()
	                                .append("Steps taken: ")
	                                .append(currentMap.getStepCount())
	                                .toString()
	                    );
	                } else {
	                    // Last level completed, show game completion message and close the window
	                    JOptionPane.showMessageDialog(null, "Game completed");
	                    this.dispose(); // close the window, exiting the app
	                }
	            }
	        }
	    }
	}
	
	public ImageIcon getImage(String imgFile) {
		Image tempSprite;
		ImageIcon newSprite;
		Toolkit toolkit;	
		
		if (sprites.containsKey(imgFile)) { 
			return sprites.get(imgFile);
			} else {
				toolkit = Toolkit.getDefaultToolkit();
				tempSprite = toolkit.getImage(imgFile); 
				newSprite = new ImageIcon (tempSprite); 
				sprites.put(imgFile, newSprite);
		
				return newSprite;
		}
	}
	
	
	public static void main(String[] args) { 
		Sokoban sokoban = new Sokoban();
		sokoban.setSize(395,435); 
		sokoban.setTitle("Sokoban"); 
		sokoban.setVisible(true);
		
	}
} 