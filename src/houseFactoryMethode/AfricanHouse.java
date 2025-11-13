package houseFactoryMethode;

public class AfricanHouse extends AbstractHouse {

	public AfricanHouse(int x, int y, int width, int lenght) {
		super(x, y, width, lenght);
	}
	
	@Override
	public String build() {
		return "Made of dirt and cane";
	}

}
