package com.david.uppgift_1;

public class AnimalUtil {

    public void checkAnimalType(IAnimal animal) {


        if (animal instanceof IMammal) {
            System.out.println("Animal is a Mammal");
        }

        if (animal instanceof IReptile) {
            System.out.println("Animal is a Reptile");
        }
    }


}
