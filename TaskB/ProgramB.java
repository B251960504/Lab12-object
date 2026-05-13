package TaskB;
public class ProgramB {
    public static void main(String[] args) {
        Pet myDog = PetFactory.createPet("Dog", "Banhar");
        Pet myCat = PetFactory.createPet("Cat", "Muujgai");

        System.out.println(myDog.getName() + ": " + myDog.speak());
        System.out.println(myCat.getName() + ": " + myCat.speak());
    }
}