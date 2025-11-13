public class ex1 {
    public static void main(String[] args) {
        StringBuffer ch1=new StringBuffer("j");
        StringBuffer ch2=new StringBuffer();
        ch2=ch2.append("l");
        System.out.println("ch2= "+ch2);
        StringBuffer ch_sb=ch1;
        ch1=ch1.append("ava");
        ch_sb=ch_sb.append("est senssible ala case");
        System.out.println("le contenue de ch_sb: "+ch_sb);
        System.out.println("le contenue de ch1: "+ch1);
        boolean test=(ch_sb==ch1);
        if(test){
            System.out.println("ch_sb et ch1 pointent sur le meme objet !");
        }
else{
                System.out.println("ch_sb et ch1 pointent sur des objets différents !");

}
ch2=ch2.append("angage");
System.out.println("ch2 = "+ch2);


    }
}