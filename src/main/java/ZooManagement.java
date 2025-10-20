
public class ZooManagement {
    public static void main(String[] args) {
        /* Instruction 5
        Animal lion =new Animal();
        lion.age=5;
        lion.family="Félidé";
        lion.isMammal=true;
        lion.name="lion";
        Zoo myZoo=new Zoo();
        myZoo.city="Tunis";
        myZoo.name="Parc Animalier";
        myZoo.nbrCages=20;*/
        //Instruction 7
        Animal lion1 =new Animal("Félidé","lion",5,true);
        Animal lion2 =new Animal("Félidé","Chien",7,false);
        Zoo myZoo1=new Zoo("Parc Animalier","Tunis",20);
        Zoo myZoo2=new Zoo("Parc Animalier","Paris",50);
        //myZoo1.displayZoo();
        //myZoo2.displayZoo();
        System.out.println(myZoo1) ;
        System.out.println(myZoo1.toString()) ;
        System.out.println(lion1.toString()) ;






    }}

