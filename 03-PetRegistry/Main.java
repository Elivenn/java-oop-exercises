public class Main {
    public static void main(String[] args) {
        int max = -1;
        int index = -1;
        Pet[] pets = {
            new Pet("Luna",3),
            new Pet("Max"),
            new Pet(),
            new Pet("Bella",5),
        };
        System.out.println("Total pets: " + Pet.getTotalPets());
        for(Pet pet:pets){
            System.out.println(pet.toString());
        }
        System.out.println("Luna older than Bella? " + pets[0].olderThan(pets[3]));
        System.out.println("Bella older than Luna? " + pets[3].olderThan(pets[0]));
        pets[1].birthday().birthday();
        System.out.println(pets[1].toString());
        pets[2].setAge(-2);
        pets[2].setAge(4);
        System.out.println(pets[2].toString());
        for(int i  =0 ; i<pets.length;i++){
            if(pets[i].getAge()>max){
                max=pets[i].getAge();
                index = i;
            }
        }
        System.out.println("Oldest pet: " + pets[index].getName());
    }
    
}
