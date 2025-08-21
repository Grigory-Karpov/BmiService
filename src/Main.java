public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        // Пример из задания: вес 98 кг, рост 1.87 м
        double weight = 98;
        double height = 1.87;
        int bmiIndex = service.calculate(weight, height);
        System.out.println(bmiIndex); // Должно вывести 28
    }
}