package Character;

public abstract class ACharacter {
	private int x,y,size;
	

	public ACharacter(int x, int y, int size) {
		this.x = x;
		this.y = y;
		this.size = size;
	}
	
	public abstract void ability();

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

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	
}
