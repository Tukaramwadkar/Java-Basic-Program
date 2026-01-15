public class AreaEqu
{
	public static void main(String[] x)
	{
		float side=Float.parseFloat(x[0]);
		float Area=(float)(1.5/4)*(side*side);
		System.out.println("Area of Equilateral Traingle is "+ Area);
	}
}




//output
C:\Program Files\Java\jdk-21\bin>javac AreaEqu.java

C:\Program Files\Java\jdk-21\bin>java AreaEqu 5
Area of Equilateral Traingle is 9.375
