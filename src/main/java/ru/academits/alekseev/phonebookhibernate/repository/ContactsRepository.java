package ru.academits.alekseev.phonebookhibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.academits.alekseev.phonebookhibernate.entity.Contact;
import ru.academits.alekseev.phonebookhibernate.security.entity.ApplicationUser;

import java.util.List;
import java.util.Optional;

public interface ContactsRepository extends JpaRepository<Contact, Integer> {
    List<Contact> findByUser(ApplicationUser user);

    @Query("""
            SELECT c FROM Contact c
            WHERE c.user = :user
              AND (
                   LOWER(c.surname) LIKE LOWER(CONCAT('%', :term, '%'))
                OR LOWER(c.name)    LIKE LOWER(CONCAT('%', :term, '%'))
                OR LOWER(c.phone)   LIKE LOWER(CONCAT('%', :term, '%'))
              )
            """)
    List<Contact> findByUserAndTerm(@Param("user") ApplicationUser user,
                                      @Param("term") String term);

    boolean existsByIdAndUser(Integer id, ApplicationUser user);

    Optional<Contact> findByIdAndUser(Integer id, ApplicationUser user);

    boolean existsByPhoneAndUser(String phone, ApplicationUser user);

    @Query(value = "SELECT * FROM contacts ORDER BY random() LIMIT 1", nativeQuery = true)
    Optional<Contact> findRandomContact();
}
