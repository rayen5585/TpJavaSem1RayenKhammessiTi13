import java.util.Scanner;

public class app3 {
    public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   int nl,nc,sl=0 ,max,min;
    do { 
    System.out.println("donner nombre de ligne ");
nl=sc.nextInt();
    System.out.println("donner nombre de colonne ");
nc=sc.nextInt();
} 
while (nl>20 || nc>30);
int[][] M =new int [nl][nc];
int t[]=new int[nc];
for (int i = 0; i < nl; i++) {
    for (int j = 0; j < nc; j++){
System.out.println("donner le element de m");
M[i][j]=sc.nextInt();
    }
}
int j=0;
for (int i = 0; i < nl; i++) {
    sl=sl+M[i][j];
    t[i]=sl;
    for ( j = 0; j < nc; j++){
    }}
max=t[0];
for (int i = 1; i < nc; i++) {
if (t[i]>max){
    max=t[i];
}
}
min=t[0];
for (int i = 1; i < nc; i++) {
if (t[i]<min){
    min=t[i];
}
}

    }
}
