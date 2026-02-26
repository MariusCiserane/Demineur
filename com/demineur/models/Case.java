package com.demineur.models;

import java.util.Observable;

public class Case extends Observable
{
	public enum Value {
		VIDE, N1, N2, N3, N4, N5, N6, N7, N8,
		BOMB, CROSSED_BOMB, RED_BOMB, QUESTION
	}
	public enum Cover {
		BASIC, FLAG, QUESTION
	}

	private Value value;
	private Cover cover;
	private int x, y;

	public Case(int x, int y) {
		this.x = x; this.y = y;
		this.value = Value.VIDE;
		this.cover = Cover.BASIC;
	}
	public Case(int x, int y, Value value, Cover cover) {
		this.x = x; this.y = y;
		this.value = value;
		this.cover = cover;
	}

	public Value getValue() { return this.value; }
	public Cover getCover() { return this.cover; }
	public int getX() { return this.x; }
	public int getY() { return this.y; }

	public void setValue(Value v) { this.value = v; setChanged(); notifyObservers(); }
	public void setCover(Cover v) { this.cover = v; setChanged(); notifyObservers(); }

	public void decouvrirCase() {setCover(null);}
	public boolean estVisible() {return getCover() == null;}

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
