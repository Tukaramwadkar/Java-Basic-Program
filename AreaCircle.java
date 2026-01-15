public class AreaCircle
{
	public static void main(String [] x)
	{
		float radius =Float.parseFloat (x[0]);
		
		float diameter = 2 * radius;
		float circumference = 2 * 3.14f * radius;
        float area = 3.14f * radius * radius;
		
		System.out.println("Diameter of Circle="+ diameter);
		System.out.println("Circumference of Circle="+ circumference);
		
		System.out.println("Area  of Circle="+ area);
	}
	

}




//output
C:\Program Files\Java\jdk-21\bin>javac AreaCircle.java

C:\Program Files\Java\jdk-21\bin> java AreaCircle 5
Diameter of Circle=10.0
Circumference of Circle=31.400002
Area  of Circle=78.5