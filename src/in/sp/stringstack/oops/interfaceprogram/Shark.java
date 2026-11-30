package in.sp.stringstack.oops.interfaceprogram;

public class Shark implements SeaAnimal{
    @Override
    public void swim() {
        System.out.println("Shark Swim fast");
    }

    @Override
    public void communicate(){
        System.out.println("Sea Animals Communication Done");
    }
}
