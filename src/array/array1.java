package array;

import java.util.Arrays;

public class array1
{
void meth1()
{
	System.out.println("Implementing Array \n");
	int arr1[];
	arr1 = new int[5];
	int arr2[] = new int[4];
	int arr3[] = {11,22,33};
	int arr4[] = new int[]{100,200,300,400,500,600};
	String s = "Java";
	
	System.out.println("arr 1 length :" + arr1.length);
	System.out.println("arr 2 length :" + arr2.length);
	System.out.println("arr 3 length :" + arr3.length);
	System.out.println("arr 4 length :" + arr4.length);
	System.out.println("arr 5 length :" + s.length()); 
	// yaha hammna length method ka use kia kyo ki hama yaha string ki value find karni the
	
	
//	Arrays.toString(arr) method Java ki utility class java.util.Arrays ka part
//	hai, jo array ke elements ko properly human-readable format mein convert karta hai:
	System.out.println("\n arr1 :" + Arrays.toString(arr1)); // [0,0,0,0,0]
	System.out.println("\n arr2 :" + Arrays.toString(arr2)); // [0,0,0,0]
	System.out.println("\n arr3 :" + Arrays.toString(arr3)); // [11,22,33]
	System.out.println("\n arr4 :" + Arrays.toString(arr4)); // [100,200,300,400,500,600]

	int[] arr = {10, 20, 30};
	System.out.println(arr); 
//	agar apna array ko direct print karya to output es tarh milta hai [I@1ddc4ec2]

	
	
	arr1[1] = 20;
	arr1[3] = 40;
//	arr1[5] = 50;   // Generate AIOB exception.
//	arr1[index is 5] but they didn't exit so show c.e 

	System.out.println("\n arr1: " + Arrays.toString(arr1)); // [0,20,0,40,0]

//	 Index position of an array is used to pass the value into an array
//     and reterieve the values from the array.

	System.out.println("          --------------------");
	
//	System.out.println(arr1[23]);  // bec eya out of bound hai 
//	System.out.println(arr1[arr1.length]);
	

	System.out.println(arr3[arr3.length-1]);
	System.out.println(arr1[arr4.length/2]);
	System.out.println(arr3[arr1.length - arr2.length]);
	System.out.println(arr4[(arr2.length/2)+2]);

    System.out.println("\nReteriving the data in both direction bu using for loop");
    
    for(int i =0; i<=arr4.length-1;i++)
    {
    	System.out.print(arr4[i] + " ");
    }
    
    System.out.println("\n-----------------------------");
    
    for(int i = arr4.length-1;i>=0;i--)
    {
    	System.out.print(arr4[i]+ " ");
    }
    System.out.println();
    
    System.out.println("\n Reteriving the data by using for each loop");
    
    for(int x :arr4)
    {
    	System.out.print(x + " ");
    } 
}
public static void main(String[] args)
{
	new array1().meth1();
}	
}
