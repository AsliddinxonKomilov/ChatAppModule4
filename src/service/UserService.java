package service;

import model.User;
import repository.FileRepository;
import util.LoggerConfig;
import util.Validator;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserService {
    private final FileRepository repository = new FileRepository();
    private List<User> users = new ArrayList<>();

    public UserService() {
        this.users = repository.loadUsers();
    }

    public String register(String fullname, int age, String email, String password) throws IOException {
        if (!Validator.isValidEmail(email) || !Validator.myPassword(password)) {
            LoggerConfig.logger.warning("Ro'yxatdan o'tishda xato: Email yoki parol noto'g'ri!");
            return "Xato! Email yoki formatni tekshiring.";
        }
        User newUser = new User(UUID.randomUUID(), fullname, age, email, password, LocalDateTime.now());
        users.add(newUser);

        repository.saveUsers(users);
        LoggerConfig.logger.info("Yangi user saqlandi : " + email);
        return "Muvaffaqiyatli ro'yxatdan o'tdingiz!";
    }
    public User login(String email,String password){
        for (User user : users){
            if (user.getEmail().equals(email) && user.getPassword().equals(password))
                return user;
        }
        return null;
    }
}
