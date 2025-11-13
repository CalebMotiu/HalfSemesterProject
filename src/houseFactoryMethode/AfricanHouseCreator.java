package houseFactoryMethode;

public class AfricanHouseCreator extends HouseCreator {

	@Override
	public AbstractHouse buildHouse(int x, int y, int width, int length) {
		return new AfricanHouse(x, y, width, length);
	}

}
