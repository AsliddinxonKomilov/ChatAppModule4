import model.Message;
import model.User;
import service.ChatService;
import service.UserService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        UserService userService = new UserService();
        ChatService chatService = new ChatService();
        Scanner scanner = new Scanner(System.in);
        User currentUser = null;
        while (true){
            System.out.println("""
                    1 - register
                    2 - Login
                    3 - History
                    4 - exit
                    """);
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1 -> {
                    System.out.println("Ismingizni kiriting : ");
                    String fullName = scanner.next();
                    System.out.println("Yoshingizni kiriting : ");
                    int age = scanner.nextInt();
                    System.out.println("Emailingizni kiriting : ");
                    String email = scanner.next();
                    System.out.println("Parol kiriting : ");
                    String password = scanner.next();

                    System.out.println(userService.register(fullName,age,email,password));
                }
                case 2 -> {
                    System.out.println("Email ni kiriting : ");
                    String email = scanner.next();
                    System.out.println("Parol ni kiriting : ");
                    String password = scanner.next();
                    userService.login(email, password);

                    currentUser = userService.login(email, password);
                    if (currentUser != null){
                        System.out.println("Xush kelibsiz, " + currentUser.getFullName());
                    } else {
                        System.out.println("email yoki parol xato berildi!");
                    }
                }
                case 3 -> {
                    if (currentUser == null){
                        System.out.println("Avval login qiling!");
                    } else {
                        System.out.println("Xabarlar tarixi : ");
                        List<Message> allMessages = chatService.getMessages();
                        if (allMessages.isEmpty()){
                            System.out.println("Hali xabar yo'q.");
                        } else {
                            for (Message message : allMessages){
                                System.out.println(message.getContent());
                            }
                        }
                        System.out.println("Yangi xabar : ");
                        String text = scanner.nextLine();
                        chatService.sendMessage(String.valueOf(currentUser),text);
                    }
                }
                case 4 -> {
                    return;
                }
            }
        }
    }
}
