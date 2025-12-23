
import java.util.*;
public class app2list {
public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   int nl,nc;
    do { 
    System.out.println("donner nombre de ligne ");
nl=sc.nextInt();
    System.out.println("donner nombre de colonne ");
nc=sc.nextInt();
}
while (nl>30 || nc>30 || nl<=0 || nc<=0);
ArrayList <ArrayList<Integer>>M=new ArrayList<>();
for (int i = 0; i < nl; i++) {
    ArrayList<Integer>ligne=new ArrayList<>();
for (int j = 0; j < nc; j++) {
    System.out.println("donner les elemen de tableaux");
ligne.add(sc.nextInt());}
M.add(ligne);}
int somme=0 , taille=nl*nc;
long produit=1;
for (int i = 0; i < nl; i++) {
    for (int j = 0; j < nc; j++) {
        int val = M.get(i).get(j);
        somme = somme + val;
        produit = produit * val;
    }
}
double moyenne = 0.0;
if (taille > 0) {
    moyenne = (double) somme / taille;
}
System.out.println("somme=" + somme);
System.out.println("produit=" + produit);
System.out.println("moyenne=" + moyenne);
sc.close();
}   
}