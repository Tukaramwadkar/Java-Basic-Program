public class CalMarks
{
	public static void main(String[] x)
	{
		int a=Integer.parseInt(x[0]);
		int b=Integer.parseInt(x[1]);
		int c=Integer.parseInt(x[2]);
		int d=Integer.parseInt(x[3]);
		int e=Integer.parseInt(x[4]); 
		int total=a+b+c+d+e;
		float percentage=(float) total/500*100;
	    System.out.println("Total marks are :"+ total);
		System.out.println("Percentage are:" +percentage);
	}
}
		
//output
C:\Program Files\Java\jdk-21\bin>java CalMarks 45 55 33 22 66
Total marks are :221
Percentage are:44.2
