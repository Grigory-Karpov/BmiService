public class BmiService {
    // Метод принимает дробные числа, но возвращает ЦЕЛОЕ число, как в задании
    public int calculate(double weightInKg, double heightInM) {
        // Сначала считаем точный ИМТ
        double bmi = weightInKg / (heightInM * heightInM);
        // Затем преобразуем его в целое число (дробная часть отбросится)
        return (int) bmi;
    }
}
