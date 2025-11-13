
import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int x , i, f=1 ;

System.out.println("saisie x");
x=sc.nextInt();
while (x<0){
System.out.println("saisie x");
x=sc.nextInt();
}
if(x==0){System.out.println("le factoriel de 0 est 1");}
else{
for(i=1;i<=x;i++){
f=f*i;
}
System.out.println(x+"!="+f);
}


    }
}
