public class ex1{
public static void deux(int x){
x=x+1;

}
public static void un(int x){
    x=x+1;
    deux(x);
}
public static void main(String[] args) {
    int a=10,b=3;
    deux(a);
    deux(a);
    un(a);
    un(b);
un(b);
deux(b);
System.out.println("A="+a+" B="+b);
}



}