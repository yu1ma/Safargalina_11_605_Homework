public class TaxiCalc {
    public static void main(String[] args) {
        int distance = Integer.parseInt(args[0]);
        boolean isVip = Boolean.parseBoolean(args[1]);

        int pricePerKm = 50;
        double totalCost = 0;

        // Имитируем поездку километр за километром
        for (int km = 1; km <= distance; km++) {
            // Каждый 3-й километр бесплатный, за остальные берем 50 рублей
            if (km % 3 != 0) {
                totalCost += pricePerKm;
            }
        }

        if (isVip && distance > 5) {
            totalCost = totalCost * 0.8; // Применяем скидку 20%
        }

        System.out.println("Итоговая стоимость поездки: " + totalCost + " руб.");
    }
}
