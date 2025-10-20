import java.util.Scanner;
public class ZooManagement {
    public static void main(String[] args){
        /* Instruction 1
    int nbrCages = 20;
    String zooName = "my zoo";
    System.out.println(zooName+" comporte"+nbrCages+" Cages");
}*/
        //Instruction 2  et 3
        Scanner myObj = new Scanner(System.in);
        String zooName;
        int nbCages;
        do {
            System.out.println("Enter zooName");
            zooName = myObj.nextLine();

            if (zooName.isEmpty()) {
                System.out.println("Erreur: le nom du zoo ne peut pas etre vide");
            }
        }while(zooName.isEmpty());
        do{
            System.out.println("Enter le nombre du cages ");
            nbCages = myObj.nextInt();
            if(nbCages<=0){
                System.out.println("erreur:le nombre du cage doit etre positif");
            }
        }while(nbCages<=0);

        System.out.println(zooName+" comporte "+nbCages+" cages");

    }}

