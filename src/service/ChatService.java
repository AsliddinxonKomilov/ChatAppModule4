package service;

import model.Message;
import repository.FileRepository;
import util.LoggerConfig;

import java.io.IOException;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public class ChatService {
    private final FileRepository fileRepository = new FileRepository();
    private List<Message> messages;

    public ChatService() throws IOException, ClassNotFoundException {
        this.messages = fileRepository.loadMessages();
    }
    public void  sendMessage(String senderEmail, String text) throws IOException {
        Message message = new Message(UUID.randomUUID(),senderEmail,text, LocalTime.now());
        messages.add(message);
        fileRepository.saveMessages(messages);
        LoggerConfig.logger.info("Xabar yuborildi: " + senderEmail);
    }
    public List<Message> getMessages(){
        return messages;
    }
}
