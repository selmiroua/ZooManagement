import java.lang.Override;
public class Zoo {
    Animal[]animals=new Animal[25];
    String name;
     String city;
     int nbrCages;
     //Instruction 6
    public Zoo(String n,String c,int nbc){
        this.name=n;
        this.city=c;
        this.nbrCages=nbc;
    }
    //Instruction 8
    public void displayZoo(){
        System.out.println("le nom du zoo:"+name);
        System.out.println("la city :"+city);
        System.out.println("le nombre de cages:"+nbrCages);
    }
    public String toString(){
        return"nom="+name+" city="+city+" nbrCages"+nbrCages;
    }
}

