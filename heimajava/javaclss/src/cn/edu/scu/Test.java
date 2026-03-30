package cn.edu.scu;

public class Test {

	public Test() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Manager o = new Manager("Chengdu", "Speed", 100.0, "YOUTUBE");
		Person o = new Manager("Chengdu", "Speed", 100.0, "YOUTUBE");
		//Polymorphism,多态
		//RunTimeType Identification,RTTI
		//o's RTTI is Manager class , not Person
		System.out.println(o);
	}

}
