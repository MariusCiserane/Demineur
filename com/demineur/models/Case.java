package com.demineur.models;

import javax.swing.JLabel;

public class Case
{
	public enum Value {
		VIDE, N1, N2, N3, N4, N5, N6, N7, N8,
		BOMB, CROSSED_BOMB, RED_BOMB, QUESTION
	}
	public enum Cover {
		BASIC, FLAG, QUESTION
	}

	public Value value;
	public Cover cover;
	public int x, y;

	public Case(int x, int y, Value value, Cover cover) {
		this.x = x; this.y = y;
		this.value = value;
		this.cover = cover;
	}

	public void incrementValue() {
		if( this.value.equals(Value.N8) )
			assert false : "Cell with more than 8 neighboors";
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
	}
}
