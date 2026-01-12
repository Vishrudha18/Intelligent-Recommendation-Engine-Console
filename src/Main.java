import services.*;
import java.util.Scanner;

public class Main {

    static int userId = -1;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Recommendation Engine ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Items");
            System.out.println("4. Get Recommendations");
            System.out.println("5. Rate Item");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            ch = sc.nextInt();

            switch(ch) {

                case 1:
                    userId = UserService.register();
                    if(userId != -1)
                        System.out.println("Registered successfully!");
                    break;

                case 2:
                    userId = UserService.login();
                    if(userId != -1)
                        System.out.println("Login successful!");
                    else
                        System.out.println("Invalid credentials");
                    break;

                case 3:
                    ItemService.showItems();
                    break;

                case 4:
                    if(userId == -1)
                        System.out.println("Please login first!");
                    else
                        RecommendationService.recommend(userId);
                    break;

                case 5:
                    if(userId == -1)
                        System.out.println("Please login first!");
                    else
                        RatingService.rateItem(userId);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(ch != 6);
    }
}
