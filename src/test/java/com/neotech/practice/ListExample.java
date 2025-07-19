package com.neotech.practice;

import java.util.ArrayList;
import java.util.List;

public class ListExample {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("Monisha");
		list.add("Alaric");
		list.add("Nurettin");

		System.out.println(list);

		for (String item : list) {
			System.out.println(item);
		}

	}

}
