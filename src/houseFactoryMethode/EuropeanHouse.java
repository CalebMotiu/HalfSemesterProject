package houseFactoryMethode;

public class EuropeanHouse extends AbstractHouse{


	public EuropeanHouse(int x, int y, int width, int lenght) {
		super(x, y, width, lenght);
	}

	@Override
	public String build() {
		return "Casa de beton";
	}
	
	

}
