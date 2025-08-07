package Muthayammal;

import java.util.Scanner;

public class Muthayammal {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int year=2000;
if(year%100==0){
System.out.println("Leap Year");
int first_two_digits=year/100;
if((first_two_digits%4)==0)
System.out.println("Leap year");
else
System.out.println("Not a leap year");
}
else if((year%4)==0){
System.out.println("Leap year");
}
else{
System.out.println("Not a Leap year");
	}
	}
}
