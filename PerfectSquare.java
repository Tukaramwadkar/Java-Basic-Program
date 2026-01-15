import java.util.*;
public class PerfectSquare
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here:");
		int num =sc.nextInt();
		
		int sq=num*num;
		int ps=sq/num;
		
		String result=(ps==num)? "number is perfect square"
				       : "number is not perfect square";
	}
}