/* Q. WAP to input quantity and rate from keyboard and calculate bill with 18% GST

START
input Quantity from keyboard
input Rate from keyboard
calculate total bill
calculate gst using 18% formula peform sum
between total bill and GST amount
print with GST Amount

*/

public class GSTAMTAPP
{
	public static void main(String[] x)
	{
		int qty=Integer.parseInt(x[0]);
		int rate=Integer.parseInt(x[1]);
		int total=qty*rate;
		int gstAmt=(total*18)/100;
		int gstBill=total+gstAmt;
		System.out.printf("Bill Without GST %d\n", total);
		System.out.printf("Bill with GST  %d\n",gstBill);
	}
	
}