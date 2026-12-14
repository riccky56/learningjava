package Interfaces;

import java.util.*;

public class Student implements Comparable<Student> {
	String name;
	int marks;

	Student(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}

	@Override
	public int compareTo(Student other) {
		return Integer.compare(this.marks, other.marks); // sort by marks ascending
	}

	@Override
	public String toString() {
		return name + "(" + marks + ")";
	}

	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("Asha", 85));
		list.add(new Student("Ravi", 72));
		list.add(new Student("Meena", 90));

		Collections.sort(list);
		System.out.println(list); // [Ravi(72), Asha(85), Meena(90)]
	}
}
