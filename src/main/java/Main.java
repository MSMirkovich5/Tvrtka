import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("Tvrtka");

        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Company company1 = new Company("Microsoft");
        Company company2 = new Company("Google");

        em.persist(company1);
        em.persist(company2);

        Person person1 = new Person("Marko");
        Person person2 = new Person("Ana");

        em.persist(person1);
        em.persist(person2);

        Contract contract1 =
                new Contract(
                        LocalDate.now(),
                        12,
                        new BigDecimal("2500"),
                        company1
                );

        Contract contract2 =
                new Contract(
                        LocalDate.now(),
                        24,
                        new BigDecimal("4000"),
                        company2
                );

        contract1.getLjudi().add(person1);
        contract1.getLjudi().add(person2);

        person1.getKontrakti().add(contract1);
        person2.getKontrakti().add(contract1);

        contract2.getLjudi().add(person2);
        person2.getKontrakti().add(contract2);

        em.persist(contract1);
        em.persist(contract2);

        // UPDATE
        person1.setName("Marko Horvat");

        // DELETE
        em.remove(company2);

        tx.commit();

        em.close();
        emf.close();
    }
}