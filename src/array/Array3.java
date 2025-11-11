package array;

import java.util.Scanner;

public class Array3
{
	Scanner sc = new Scanner(System.in);
	
	void ticket_booking()
	{
		System.out.println("Hii Welcome to E-Booking");
		System.out.println("Which movie do you want to Watch");
		String movie_name = sc.nextLine();
		
		System.out.println("How many tickets you need for : " + movie_name);
		
		String tickets[] = new String[Integer.parseInt(sc.nextLine())];
		System.out.println("Please enter " + tickets.length + "names");
		
		for(int i = 0; i < tickets.length-1; i++)
		{
			tickets[i] = sc.nextLine();
		}
	
	    System.out.println("Thankyou for your details");
	    System.out.println("PLJ enter any row b/w A to Z");
	    
	    String row = sc.nextLine();
	    System.out.println("PLJ Select Your Seat no b/w 1 to 30");
	    
	    int seatno = Integer.parseInt(sc.nextLine());  
	    System.out.println(tickets.length + "Ticket Were Booked For " + movie_name);
	    
	    for(String s : tickets)
	    {
	    	System.out.println(s + " : " + row + " : ");
	    	 seatno++;
	    } 
	}
	public static void main(String[] args)
	{
		new Array3().ticket_booking();
	}
}
