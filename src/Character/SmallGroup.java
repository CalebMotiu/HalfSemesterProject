package Character;

import java.util.ArrayList;

public class SmallGroup extends AGroup{
	private ACharacter c1;
	private ACharacter c2;
	private ACharacter c3;
	public SmallGroup(ArrayList<ACharacter> group, int x, int y, ACharacter c1, ACharacter c2, ACharacter c3) {
		super(group, x, y);
		this.c1 = c1;
		this.c2 = c2;
		this.c3 = c3;
		
		group.add(c1);
		group.add(c2);
		group.add(c3);
	}
	
	
	

}
