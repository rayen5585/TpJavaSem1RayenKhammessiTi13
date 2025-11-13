
import java.util.Scanner;

public class ex3 {
    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int x ;int i;
do { 
  System.out.println("donner x");
  x=sc.nextInt();

} while (x<1 || x>10);
System.out.println("le table de multiplication"+x);
for(i=1;i<=10 ;i++){
System.out.println(x+"*"+i+"="+(x*i));
}
    }
}
