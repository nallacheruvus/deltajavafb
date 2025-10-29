package com.sat.inte;

import java.util.function.Consumer;

import com.sat.mods.PersonA;

public class MyConsumer implements Consumer<PersonA> {
	@Override
	public void accept(PersonA t) {
		System.out.println(t.toString());
	}
}
