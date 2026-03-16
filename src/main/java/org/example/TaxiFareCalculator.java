package org.example;

public class TaxiFareCalculator {

    // ===== HẰNG SỐ GIÁ =====
    private static final int PRICE_TIER1 = 15000; // 1-10 km
    private static final int PRICE_TIER2 = 12000; // 11-50 km
    private static final int PRICE_TIER3 = 10000; // 51-100 km

    private static final double ADDITIONAL_PERSON_RATE = 0.15; // 15%

    // ===== GIỚI HẠN =====
    private static final double MIN_KM = 1;
    private static final double MAX_KM = 100;

    private static final int MIN_PEOPLE = 1;
    private static final int MAX_PEOPLE = 5;

    /**
     * Tính tổng tiền taxi
     *
     * @param km     số km di chuyển
     * @param people số người đi taxi
     * @return tổng tiền phải trả
     * @throws IllegalArgumentException nếu tham số không hợp lệ
     */
    public static int calculateFare(double km, int people) throws IllegalArgumentException {

        // ===== KIỂM TRA INPUT =====
        if (km < MIN_KM || km > MAX_KM) {
            throw new IllegalArgumentException(
                    "Số km không hợp lệ! Phải từ " + MIN_KM + " đến " + MAX_KM);
        }

        if (people < MIN_PEOPLE || people > MAX_PEOPLE) {
            throw new IllegalArgumentException(
                    "Số người không hợp lệ! Phải từ " + MIN_PEOPLE + " đến " + MAX_PEOPLE);
        }

        // ===== TÍNH GIÁ CƠ BẢN =====
        double baseFare = 0;

        // 1-10 km
        if (km <= 10) {
            baseFare = km * PRICE_TIER1;
        }

        // 11-50 km
        else if (km <= 50) {
            baseFare = 10 * PRICE_TIER1;
            baseFare += (km - 10) * PRICE_TIER2;
        }

        // 51-100 km
        else {
            baseFare = 10 * PRICE_TIER1;
            baseFare += 40 * PRICE_TIER2;
            baseFare += (km - 50) * PRICE_TIER3;
        }

        // ===== PHỤ PHÍ THEO SỐ NGƯỜI =====
        double totalFare;

        if (people == 1) {
            totalFare = baseFare;
        } else {
            double multiplier = 1 + (people - 1) * ADDITIONAL_PERSON_RATE;
            totalFare = baseFare * multiplier;
        }

        return (int) Math.round(totalFare);
    }
}