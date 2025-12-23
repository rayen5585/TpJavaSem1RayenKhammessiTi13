import java.util.Scanner;
public class app2 {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int l , c , s=0, prod=1 ;
        double moy=0;

do { 
    System.out.println("donner nombre de ligne ");
l=sc.nextInt();
    System.out.println("donner nombre de colonne ");
c=sc.nextInt();

} 

while (l>30 || c>30);
int[][] M =new int [l][c];
for (int i = 0; i < l; i++) {
    for (int j = 0; j < c; j++){
System.out.println("donner le element de m");
M[i][j]=sc.nextInt();
    }
}
for (int i = 0; i < l; i++) {
    for (int j = 0; j < c; j++){
s=s+M[i][j];
moy=moy+s/l*c;
prod=prod*M[i][j];

    }}

System.out.println("la somme de M="+s);
System.out.println("la moyenne de M="+moy);
System.out.println("le produit de M="+prod);

    }
}
