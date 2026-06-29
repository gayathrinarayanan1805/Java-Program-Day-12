import java.util.*;
class railway{
public static void main(String[] args){
int seats = 5;
Scanner sc = new Scanner(System.in);
try{
System.out.println("Enter seats required:");
int req = sc.nextInt();
if(req>seats){
throw new Exception("Not enough seats available");
}
seats-=req;
System.out.println("Booking confirmed");
}
catch(Exception e){
System.out.println(e.getMessage());
}
finally{
System.out.println("Booking process completed");
}
}
}