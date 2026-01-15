


abstract class Animal
{
	abstract void sound();
	
	void sleep()
	{
		System.out.println("animal is sleeping");
	}
}
class Dog extends Animal
{
	void sound()
	{
		System.out.println("Dog Bark");
	}
}
public class Main
{
	public static void main(String [] x)
	{
		Animal a=new Dog();
		a.sound();
		a.sleep();
	}
}

/* 	
C:\Program Files\Java\jdk-21\bin>javac Main.java

C:\Program Files\Java\jdk-21\bin>java Main
Dog Bark
animal is sleeping */