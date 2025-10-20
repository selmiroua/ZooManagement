public class Animal {
    String family;
    String name;
    int age ;
    boolean isMammal;
    //Instruction 6
    public Animal(String f,String n,int a ,boolean m){
        this.family=f;
        this.name=n;
        this.age=a;
        this.isMammal=m;
    }
    //Instruction 9
    public String toString(){
        return "Animal [Famille=" + family + ", Nom=" + name + ", Âge=" + age + ", Mammifère=" + isMammal + "]";
    }

}
