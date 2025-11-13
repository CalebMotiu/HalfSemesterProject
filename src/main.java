import Character.AGroup;
import Character.Ability;
import Character.Elf;
import Character.Healer;
import Character.SmallGroup;
import Character.Solider;

import java.util.ArrayList;

import Character.ACharacter;
import houseFactoryMethode.AfricanHouseCreator;
import houseFactoryMethode.AsianHouseCreator;
import houseFactoryMethode.EuropeanHouseCreator;
import houseFactoryMethode.HouseCreator;

public class main {

	public static void main(String[] args) {

		Board board = Board.getInstance(12, 12);
		var europeanHouse = new EuropeanHouseCreator();
		var asianHouse = new AsianHouseCreator();
		var africanHouse = new AfricanHouseCreator();

		var ehouse1 = europeanHouse.buildHouse(1, 1, 2, 2);
        var ahouse1 = asianHouse.buildHouse(5, 8, 3, 2);
        var afhouse1 = africanHouse.buildHouse(9, 2, 2, 3);
        
        Ability a = new Ability();

        
        ACharacter sg1 = new Solider(0, 0, 3, a);
        ACharacter sg2 = new Elf(0, 0, 2, a);
        ACharacter sg3 = new Healer(0, 0, 2, a);
        ACharacter s3 = new Solider(0, 0, 2, a);


        
        AGroup g1 = new SmallGroup(new ArrayList<>(),0,8,sg1,sg2,sg3);
        
        
        board.placeHouse(ehouse1);
        board.placeHouse(ahouse1);
        board.placeHouse(afhouse1);
        
        board.addCharacter(s3);
        board.moveCharacter(s3, 7, 1);
        
        board.addGroup(g1);
        board.moveGroup(g1, 0, 6);
        
        		
		System.out.println(board);
	}

}
