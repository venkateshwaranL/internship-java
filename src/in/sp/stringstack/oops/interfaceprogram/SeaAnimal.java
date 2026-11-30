package in.sp.stringstack.oops.interfaceprogram;

public interface SeaAnimal {
    void swim();
    default void communicate(){
        System.out.println("Sea Animals Communication");
    }
}
