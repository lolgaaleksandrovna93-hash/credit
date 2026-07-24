public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        double loanAmount = 1_000_000.0;
        double interestRate = 9.99;

        // Сценарий 1: 1 год
        int years1 = 1;
        double payment1 = service.calculate(loanAmount, interestRate, years1);
        System.out.printf("Кредит: %.0f руб., Срок: %d год(а), Ставка: %.2f%%%n",
                loanAmount, years1, interestRate);
        System.out.printf("Ежемесячный платёж: %.0f руб.%n%n", payment1);

        // Сценарий 2: 2 года
        int years2 = 2;
        double payment2 = service.calculate(loanAmount, interestRate, years2);
        System.out.printf("Кредит: %.0f руб., Срок: %d года, Ставка: %.2f%%%n",
                loanAmount, years2, interestRate);
        System.out.printf("Ежемесячный платёж: %.0f руб.%n%n", payment2);

        // Сценарий 3: 3 года
        int years3 = 3;
        double payment3 = service.calculate(loanAmount, interestRate, years3);
        System.out.printf("Кредит: %.0f руб., Срок: %d лет, Ставка: %.2f%%%n",
                loanAmount, years3, interestRate);
        System.out.printf("Ежемесячный платёж: %.0f руб.%n", payment3);
    }
}