package houseFactoryMethode;

public class EuropeanHouseCreator extends HouseCreator {

	@Override
	public AbstractHouse buildHouse(int x, int y, int width, int length) {
		return new EuropeanHouse(x, y, width, length);
	}

}
