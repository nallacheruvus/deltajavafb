package com.sat.inte;

import com.sat.mods.MyPerCons;
import com.sat.mods.PersonA;

@FunctionalInterface
public interface IFacePerson {
	public MyPerCons retPer(String name, String email);
}
