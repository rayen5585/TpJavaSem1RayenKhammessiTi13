
import java.util.Scanner;

public class app2tab_methode {
    static Scanner sc=new Scanner(System.in);
    public static int lectureN(){
        int n;
do { 
    System.out.println("donner la taille n");
    n=sc.nextInt();
} while (n<=0);
return n;
    }
//remplissage
public static void remplirTab(int[]T ,int n){
System.out.println("saisir"+n+"entier positif");
for(int i=0;i<n;i++){
do { 
    System.out.println("donner T["+i+"]");
    T[i]=sc.nextInt();
} while (T[i]<=0);

}
}
public static void creerTpair(int T[],int T1[],int n){
for (int i = 0; i < n; i++) {
    if(T[i]%2==0){
        T1[i]=T[i];
    }


}


}
public static void creerTimpair(int T[],int T1[],int n){
for (int i = 0; i < n; i++) {
    if(T[i]%2!=0){
        T1[i]=T[i];
    }


}


}
public static void afficheTAB(int T[],int n){
    for (int i = 0; i < n; i++) {
        System.out.print("|"+T[i]+"|");
    }
}
public static void main(String[] args) {
    int n=lectureN();
    int[]T=new int[n];
remplirTab(T,n);
int T1[]=new int [n];
creerTpair(T,T1,n);
int T2[]=new int [n];
creerTpair(T,T2,n);
afficheTAB(T,n);
afficheTAB(T1,n);
afficheTAB(T2,n);


}




}
