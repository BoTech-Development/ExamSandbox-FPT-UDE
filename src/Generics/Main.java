package Generics;

import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args){
        Main m = new Main();
        List<Object> objects = new ArrayList<>();
        m.addSomeDogsTo(objects); // geht das super es egal ist welchen typ die Liste hat, er muss sich aber in der vererbungshierarchie von Dog befinden.


        List<Dog>  dogs = new ArrayList<>();
        m.addSomeDogsTo(dogs);
        m.letAllAnimalsMakeNoise(dogs);

    }
    public Main(){

    }
    // Extends bietet garantie, dass sich in der Liste mind. Animals befinden, bzw. die Liste vom Typ Animal oder niedriger ist.
    // Garantie, dass Objekte immer Animal erweitern / implementieren
    public void letAllAnimalsMakeNoise(List<? extends Animal> animals){
        for (Animal animal : animals){
            animal.makeNoise();
        }
    }
    // super sagt aus liste kann vom Typ Dog oder höher sein (Animal, Object).
    // keine garantie welcher typ wirklich drin ist außer Objects.
    public void addSomeDogsTo(List<? super Dog> superAnimals)
    {
        superAnimals.add(new Dog());
        superAnimals.add(new Dackel());
    }
}
