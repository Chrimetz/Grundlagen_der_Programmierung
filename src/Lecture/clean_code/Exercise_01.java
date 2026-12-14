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

    /***
     * Calculate the total price based on price, quantity, and membership status
     * @param price
     * @param quantity
     * @param isMemeber
     * @return
     */
    public double calculatePrice(double price, int quantity, boolean isMemeber)
    { // Calculate the total price based on price, quantity, and membership status

        // Calculate the total price based on price and quantity
        double totalPrice = price * quantity;

        // Check if the customer is a member and apply the member discount
        if (isMemeber){ // Check if the customer is a member and apply the member discount
            // Apply the member discount
            totalPrice = totalPrice * this.MEMBER_DISCOUNT;
        } // End of member discount check

        // Check if the total price exceeds 100 and apply the bulk discount
        if (totalPrice > 100){ // Check if the total price exceeds 100 and apply the bulk discount
            // Apply the bulk discount
            totalPrice = totalPrice * this.BULK_DISCOUNT;
        } // End of bulk discount check

        // Return the final total price
        return totalPrice;
    } // Calculate the total price based on price, quantity, and membership status
}
