package houseFactoryMethode;

public class AsianHouse extends AbstractHouse {

	public AsianHouse(int x, int y, int width, int lenght) {
		super(x, y, width, lenght);
	}

	@Override
	public String build() {
		return "Made of bamboo with a special roof";
	}

}
