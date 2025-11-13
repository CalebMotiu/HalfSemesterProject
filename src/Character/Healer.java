package Character;

public class Healer extends ACharacter {
	private Ability ability;

	public Healer(int x, int y, int size, Ability ability) {
		super(x, y, size);
		this.ability = ability;
	}

	@Override
	public void ability() {
		ability.useAbility(Abilities.heal);
	}
}
