package Character;

public class Elf extends ACharacter{
	private Ability ability;

	public Elf(int x, int y, int size, Ability ability) {
		super(x, y, size);
		this.ability = ability;
	}

	@Override
	public void ability() {
		ability.useAbility(Abilities.revive);
	}

}
