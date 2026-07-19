interface Pressable {
    void activateEngine();
}
class Carwe {
    private String model;
    private int year;

    public Carwe(String model, int year) {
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
    Carwe newCar = new Carwe("Toyota", 2025){};
    Pressable pressable = () -> System.out.println("Двигатели запущены! Мы летим к звёздам!");
    pressable.activateEngine();
}