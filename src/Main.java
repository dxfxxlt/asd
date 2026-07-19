interface Pressable {
    void activateEngine();
}
class Car {
    private String model;
    private int year;

    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    void activeEngine(){
        System.out.println("engine running");
    }



}
void main() {
    Car newCar = new Car("Toyota", 2025){};
    Pressable pressable = () -> System.out.println("Двигатели запущены! Мы летим к звёздам!");
    pressable.activateEngine();
}