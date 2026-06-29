import java.util.*;
public class banknested{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int balance = 5000;
try{
System.out.println("Bank system started");
try{
System.out.println("Enter deposit:");
int deposit = sc.nextInt();
if(deposit<1000){
throw new Exception("Minimum deposit required is 1000");
}
balance+=deposit;
System.out.println("Deposit Successful");
}
catch(Exception e){
System.out.println("Inner catch:"+e.getMessage());
}
try{
System.out.println("Enter withdraw:");
int withdraw = sc.nextInt();
if(withdraw>balance){
throw new ArithmeticException("Insufficient balance");
}
balance-=withdraw;
System.out.println("Withdrawal Successful");
}
catch(ArithmeticException e){
System.out.println("Inner catch:"+e.getMessage());
}
}
catch(Exception e){
System.out.println("Outer catch:System error");
}
System.out.println("Final balance:"+balance);
System.out.println("Banking process completed");
}
}

