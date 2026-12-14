package Lecture.clean_code;

public class Exercise_01 {

    double MEMBER_DISCOUNT = 0.9;
    double BULK_DISCOUNT = 0.95;

    public void main(){
        Exercise_01 exercise01 = new Exercise_01();

        double totalPrice = exercise01.calculatePrice(10, 10, true);
        System.out.println("Total Price: " + totalPrice) ;

        double totalPrice2 = exercise01.calculatePrice(10, 10, false);
        System.out.println("Total Price: " + totalPrice2) ;

        double totalPrice3 = exercise01.calculatePrice(10, 11, true);
        System.out.println("Total Price: " + totalPrice3) ;

        double totalPrice4 = exercise01.calculatePrice(10, 12, true);
        System.out.println("Total Price: " + totalPrice4) ;



    }

    public double calculatePrice(double price, int quantity, boolean isMemeber){
        double totalPrice = price * quantity;

        if (isMemeber){
            totalPrice = totalPrice * this.MEMBER_DISCOUNT;
        }

        if (totalPrice > 100){
            totalPrice = totalPrice * this.BULK_DISCOUNT;
        }

        return totalPrice;
    }
}
