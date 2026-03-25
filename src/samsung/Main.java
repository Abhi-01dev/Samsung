package samsung;

import java.util.Scanner;


public class Main {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Samsunggg s=null;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the choice");
        System.out.println("P---------");
        System.out.println("1.Mobile");
        System.out.println("2.Service");
        System.out.println("3.Factory");
        
        int ch=sc.nextInt();
        switch(ch) {
        case 1-> s=new Mobile();
        case 2-> s=new Service();
        case 3-> s=new Factory ();
        
        
        }
       
        s.component();
	}

}
