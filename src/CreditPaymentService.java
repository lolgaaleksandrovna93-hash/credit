public class CreditPaymentService {

    /**
     * Рассчитывает ежемесячный аннуитетный платеж.
     *
     * @param principal Сумма кредита (тело долга)
     * @param annualRate Годовая процентная ставка в процентах (например, 9.99)
     * @param years Срок кредита в годах
     * @return Размер ежемесячного платежа
     */
    public double calculate(double principal, double annualRate, int years) {
        // 1. Переводим годовую ставку в месячную десятичную дробь
        // r = (ставка / 100) / 12
        double monthlyRate = (annualRate / 100.0) / 12.0;

        // 2. Вычисляем общее количество месяцев
        int totalMonths = years * 12;

        // 3. Применяем формулу аннуитета:
        // A = S * (r * (1 + r)^n) / ((1 + r)^n - 1)

        // Используем Math.pow для возведения в степень
        double powerFactor = Math.pow(1 + monthlyRate, totalMonths);

        double numerator = monthlyRate * powerFactor;
        double denominator = powerFactor - 1;

        // Защита от деления на ноль (если ставка 0%)
        if (denominator == 0) {
            return principal / totalMonths;
        }

        return principal * (numerator / denominator);
    }
}