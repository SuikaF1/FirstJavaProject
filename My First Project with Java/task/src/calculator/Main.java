package calculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Earned amount:");
        System.out.println("Bubblegum: $202");
        System.out.println("Toffee: $118");
        System.out.println("Ice cream: $2250");
        System.out.println("Milk chocolate: $1680");
        System.out.println("Doughnut: $1075");
        System.out.println("Pancake: $80");
        System.out.println();

        System.out.println("Income: $5405");
        int income = 5405;

        System.out.println("Staff expenses: ");
        int staffExpenses = input.nextInt();

        System.out.println("Other expenses: ");
        int otherExpenses = input.nextInt();

        System.out.printf("Net income: $%d", (income - staffExpenses - otherExpenses));
    }
}