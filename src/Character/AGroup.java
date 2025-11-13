package Character;

import java.util.ArrayList;

public abstract class AGroup {
	private ArrayList<ACharacter> group = new ArrayList<>();
	private int x,y;

	

	public AGroup(ArrayList<ACharacter> group, int x, int y) {
		this.group = group;
		this.x = x;
		this.y = y;
	}



	public ArrayList<ACharacter> getGroup() {
		return group;
	}



	public int getX() {
		return x;
	}



	public void setX(int x) {
		this.x = x;
	}



	public int getY() {
		return y;
	}



	public void setY(int y) {
		this.y = y;
	}



	public void setGroup(ArrayList<ACharacter> group) {
		this.group = group;
	}
	
	
}
