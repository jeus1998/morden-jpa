package hellojpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceConfiguration;

public class JpaMain {
	static void main() {
		PersistenceConfiguration configuration = JpaConfig.createConfiguration();
		EntityManagerFactory emf = configuration.createEntityManagerFactory();
		EntityManager em = emf.createEntityManager();

		EntityTransaction tx = em.getTransaction(); // 트랜잭션 획득
		tx.begin(); // 트랜잭션 시작
		try {
			Member member = new Member();
			member.setId(2L);
			member.setName("배제우2");

			em.persist(member);

			tx.commit(); // 트랜잭션 커밋
		}
		catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		}
		finally {
			em.close();
		}
		emf.close();
	}
}
