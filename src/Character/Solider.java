package Character;

public class Solider extends ACharacter{
	private Ability ability;

	public Solider(int x, int y, int size, Ability ability) {
		super(x, y, size);
		this.ability = ability;
	}

	@Override
	public void ability() {
		ability.useAbility(Abilities.attack);
	}

}
