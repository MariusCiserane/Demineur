package demineur.models;

import java.util.Arrays;
import java.util.Observable;



@SuppressWarnings("deprecation")
public class Case extends Observable
{
	public enum Value {
		VIDE, N1, N2, N3, N4, N5, N6, N7, N8,
		BOMB, CROSSED_BOMB, RED_BOMB, QUESTION
	}
	public enum Cover {
		BASIC, FLAG, QUESTION
	}

	private static Value[] nums = {Value.VIDE, Value.N1, Value.N2, Value.N3, Value.N4, Value.N5, Value.N6, Value.N7, Value.N8};

	private Value value;
	private Cover cover;

	public Case() {
		this.value = Value.VIDE;
		this.cover = Cover.BASIC;
	}
	public Case(Value value, Cover cover) {
		this.value = value;
		this.cover = cover;
	}

	public Value getValue() { return this.value; }
	public Cover getCover() { return this.cover; }

	public void setValue(Value v) { this.value = v; setChanged(); notifyObservers(); }
	public void setCover(Cover v) { this.cover = v; setChanged(); notifyObservers(); }

	public void decouvrirCase() {setCover(null);}
	public boolean estVisible() {return getCover() == null;}

	public int getNbBombes() {
		for (int i = 0; i < nums.length; i++) if (nums[i] == value) return i;
		return -100;
	}

	public void incrementValue(int valMax) throws Exception {
		this.value = switch( this.value ) {
			case VIDE -> Value.N1;
			case N1 -> Value.N2;
			case N2 -> Value.N3;
			case N3 -> Value.N4;
			case N4 -> Value.N5;
			case N5 -> Value.N6;
			case N6 -> Value.N7;
			case N7 -> Value.N8;
			default -> this.value;
		};
		if( valMax < nums.length && this.value.equals(nums[valMax]) || valMax >= nums.length && !Arrays.asList(nums).contains(value) )
			throw new Exception("Cell with more than %d neighboors".formatted(valMax));
	}
}
