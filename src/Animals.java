public class Animals {
    String name;
    int age;

    public Animals(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void presentation() {
        System.out.println("El nombre del animal es: " + name + ", tiene " + age + " años");
    }

    public static void main(String[] args) {
    Animals animal1 = new Animals("Mike", 18);
    animal1.presentation();
    gi}
}