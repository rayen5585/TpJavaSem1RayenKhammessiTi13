import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
float t;
System.out.println("Enter temperature =");
t=sc.nextFloat();
if(t<0){
    System.out.println("galce");
}
else if(t>0 && t<100){
    System.out.println("eau");}
else{
    System.out.println("vapeur");}

    }
}