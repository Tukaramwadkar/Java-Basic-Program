public class TriangleAngle
{
	public static void main(String []x)
	{
		int A=Integer.parseInt(x[0]);
		int B=Integer.parseInt(x[1]);
		int angle=180-(A+B);
		
		System.out.println("Third angle are:" + angle);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac TriangleAngle.java

C:\Program Files\Java\jdk-21\bin>java TriangleAngle 50 60
Third angle are:70