// Student ID: 2026-702

import java.util.Scanner;

public class CampusFee_2026_702 {
    public static void main(String[] args) {
        final int A = 3;
        final int B = 6;

        final int BASE_FEE_PER_SESSION = A * 10; 
        final int PLUS_DISCOUNT = B;
        final int SUPERVISION_FEE = 15;
        final int CARD_PROCESSING_FEE = 5;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String studentId = input.nextLine().trim();

        System.out.print("Enter number of sessions (1-3): ");
        int sessions = input.nextInt();

        System.out.print("Enter membership tier (basic/plus): ");
        String tier = input.next().trim();

        System.out.print("Enter participant age: ");
        int age = input.nextInt();

        System.out.print("Enter payment method (1 = cash, 2 = card): ");
        int paymentMethod = input.nextInt();

        if (sessions < 1 || sessions > 3) {
            System.out.println("Invalid input: Number of sessions must be between 1 and 3.");
            input.close();
            return;
        }

        if (!tier.equalsIgnoreCase("basic") && !tier.equalsIgnoreCase("plus")) {
            System.out.println("Invalid input: Membership tier must be 'basic' or 'plus'.");
            input.close();
            return;
        }

        if (age < 0) {
            System.out.println("Invalid input: Age cannot be negative.");
            input.close();
            return;
        }

        if (paymentMethod != 1 && paymentMethod != 2) {
            System.out.println("Invalid input: Payment method must be 1 (cash) or 2 (card).");
            input.close();
            return;
        }

        int subtotal = sessions * BASE_FEE_PER_SESSION;

        int discount = 0;
        if (tier.equalsIgnoreCase("plus")) {
            discount = PLUS_DISCOUNT;
        }

        int discountedSubtotal = subtotal - discount;
        if (discountedSubtotal < 0) {
            discountedSubtotal = 0;
        }

        int supervisionFee = 0;
        if (age < 18) {
            supervisionFee = SUPERVISION_FEE;
        }

        int processingFee = 0;
        switch (paymentMethod) {
            case 1:
                processingFee = 0;
                break;
            case 2:
                processingFee = CARD_PROCESSING_FEE;
                break;
        }

        int finalAmount = discountedSubtotal + supervisionFee + processingFee;

        System.out.println("Event Registration Fee Breakdown");
        System.out.println("Student ID: " + studentId + " | Personalized Parameters: A=" + A + ", B=" + B);
        System.out.println("Sessions: " + sessions + " x " + BASE_FEE_PER_SESSION + " = " + subtotal);
        System.out.println("Membership Tier (" + tier.toLowerCase() + ") Discount: -" + discount);
        System.out.println("Discounted Subtotal (capped >= 0): " + discountedSubtotal);
        System.out.println("Supervision Fee (age " + age + "): +" + supervisionFee);
        System.out.println("Payment Processing Fee: +" + processingFee);
        System.out.println("Final Amount Payable: " + finalAmount + " currency units");

        input.close();
    }
}