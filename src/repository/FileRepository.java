package repository;


import model.Message;
import model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {
    public void saveUsers(List<User> users) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("ChatApp/Users.txt"))) {
            oos.writeObject(users);
        }
    }
    public List<User> loadUsers() {
        File file = new File("ChatApp/Users.txt");
        if (!file.exists() || file.length() == 0) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    public void saveMessages(List<Message> messages) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("ChatApp/Chats.txt"))) {
            oos.writeObject(messages);
        }
    }
    public List<Message> loadMessages() {
        File file = new File("ChatApp/Chats.txt");
        if (!file.exists() || file.length() == 0) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Message>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}