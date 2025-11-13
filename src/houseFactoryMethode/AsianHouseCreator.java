package houseFactoryMethode;

public class AsianHouseCreator extends HouseCreator {

	@Override
	public AbstractHouse buildHouse(int x, int y, int width, int length) {
		return new AsianHouse(x, y, width, length);
	}

}
