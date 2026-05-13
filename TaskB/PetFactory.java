package TaskB;
public class PetFactory {
    public static Pet createPet(String petType, String name) {
        if (petType.equalsIgnoreCase("Dog")) {
            return new Dog(name);
        } else if (petType.equalsIgnoreCase("Cat")) {
            return new Cat(name);
        } else if (petType.equalsIgnoreCase("Bird")) {
            return new Bird(name);
        }
        return null;
    }
}