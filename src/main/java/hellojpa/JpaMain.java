package hellojpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;

public class JpaMain {
	static void main() {
		PersistenceConfiguration configuration = JpaConfig.createConfiguration();
		EntityManagerFactory emf = configuration.createEntityManagerFactory();
		EntityManager em = emf.createEntityManager();

		// 여기에 실제 동작하는 코드를 작성

		em.close();
		emf.close();
	}
}
