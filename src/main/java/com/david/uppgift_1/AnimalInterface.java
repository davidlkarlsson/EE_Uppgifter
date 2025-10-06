package com.david.uppgift_1;

public sealed interface AnimalInterface permits Dog, Cat{

    public  void sleep();

}
