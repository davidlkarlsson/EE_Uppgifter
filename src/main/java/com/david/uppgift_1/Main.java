package com.david.uppgift_1;


public class Main {
    public static void main(String[] args) {

        SwitchTest e = new SwitchTest();
        e.test();

        Test test = new Test("David");

        System.out.println(test.name());
        /* Records have built-in support for getters, but you call them using variableName.fieldName()
           (for example: person.name() instead of person.getName
           Records don’t have setters because they are immutable – the fields are final
           which means their values cannot be changed after the object is created
        */

        AnimalInterface dog = new Dog();
        AnimalInterface cat = new Cat();

        dog.sleep();
        cat.sleep();

        AnimalUtil animalUtil = new AnimalUtil();
        IAnimal mammal = new IMammal() {};
        IAnimal reptile = new IReptile() {};

        animalUtil.checkAnimalType(mammal);
        animalUtil.checkAnimalType(reptile);



        }
    }
