package in.sp.stringstack.oops.interfaceprogram;

public class Dolphin implements SeaAnimal{
    @Override
    public void swim() {
        System.out.println("Dolphin Swin Normal");
    }

    @Override
    public void communicate() {
        System.out.println("Dolphin communication");
    }
}
