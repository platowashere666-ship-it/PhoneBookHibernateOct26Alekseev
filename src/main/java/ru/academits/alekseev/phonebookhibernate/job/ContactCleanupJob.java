package ru.academits.alekseev.phonebookhibernate.job;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.academits.alekseev.phonebookhibernate.service.ContactsService;

@Slf4j
@Component
public class ContactCleanupJob {
    private final ContactsService contactsService;

    public ContactCleanupJob(ContactsService contactsService) {
        this.contactsService = contactsService;
    }

    // @Scheduled(fixedRate = 10000)
    // job пока что отключен
    public void cleanup() {
        contactsService.deleteRandomContact();
    }
}
