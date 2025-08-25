package mypac1;

import java.util.*;
public class float00000{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    float f1 = sc.nextFloat();
    float f2 = sc.nextFloat();
    float f3 = f1 * f2;
    double d = f1 * f2;
    System.out.println("Product in float: "+String.format("%.6f",f3));
    System.out.println("Product in double: "+String.format("%.6f",d));
    
  }
}
