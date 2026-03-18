package se.iths.paveena.appuser.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import se.iths.paveena.appuser.model.AppUser;

import java.util.List;

@ApplicationScoped
public class AppUserJpaRepository implements AppUserRepository {

    @PersistenceContext(unitName = "neon_database")
    private EntityManager entityManager;

    @Override
    public AppUser save(AppUser user) {
        entityManager.persist(user);
        return user;
    }

    @Override
    public List<AppUser> findAll() {
        return entityManager
                .createQuery("SELECT m FROM AppUser m", AppUser.class)
                .getResultList();
    }

    @Override
    public AppUser findByUserName(String userName) {
        List<AppUser> users = entityManager.createQuery(
                        "SELECT m FROM AppUser m WHERE m.username = :username", AppUser.class)
                .setParameter("username", userName) // Sätter parametern "username".
                .getResultList();

        if (users.isEmpty()) {
            return null;
        }
        // Om listan inte är tom returneras den första användaren i listan.
        return users.get(0);
    }
}
