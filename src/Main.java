interface Pressable {
    void activateEngine();
}
void main() {
    Pressable pressable = () -> System.out.println("Двигатели запущены! Мы летим к звёздам!");
    pressable.activateEngine();
}