package Lecture.clean_code;

public class Exercise_02 {

    public void main() {
        Exercise_02 exercise02 = new Exercise_02();
        double totalPrice1 = exercise02.calculate("BOOK", 10, 5, true);
        System.out.println("Total Price for BOOK: " + totalPrice1);

        double totalPrice2 = exercise02.calculate("GAME", 20, 3, false);
        System.out.println("Total Price for GAME: " + totalPrice2);

        double totalPrice3 = exercise02.calculate("BOOK", 15, 4, true);
        System.out.println("Total Price for BOOK: " + totalPrice3);

        double totalPrice4 = exercise02.calculate("GAME", 25, 2, true);
        System.out.println("Total Price for GAME: " + totalPrice4);

        double totalPrice5 = exercise02.calculate("OTHER", 30, 1, false);
        System.out.println("Total Price for OTHER: " + totalPrice5);
    }

    public double calculate (String type, double price, int quantity, boolean member ) {
        double totalPrice = price * quantity;

        if (type.equals(" BOOK ")) {
            totalPrice = calculateDiscount(quantity, 5, member, totalPrice, 0.9, 0.95);
        } else if (type.equals(" GAME ")) {
            totalPrice = calculateDiscount(quantity, 3, member, totalPrice, 0.85, 0.9);
        }

        return totalPrice;
    }

    private static double calculateDiscount(int quantity, int quantityThreshold, boolean member, double result, double bulkDiscount, double discountMember) {
        if (quantity >= quantityThreshold) {
            result = result * bulkDiscount;
        }
        if (member) {
            result = result * discountMember;
        }
        return result;
    }
}
