package se.iths.paveena.appuser.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import se.iths.paveena.appuser.model.AppUser;
import se.iths.paveena.appuser.repository.AppUserRepository;

import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
@NoArgsConstructor
public class AppUserService {
    private static final Logger LOG = Logger.getLogger(AppUserService.class.getName());
    private AppUserRepository appUserRepository;

    @Inject
    public AppUserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Transactional
    public AppUser saveUser(AppUser user) {
        LOG.info("Sparar användare: " + user.getUsername());
        return appUserRepository.save(user);
    }

    @Transactional
    public List<AppUser> getAllUsers() {
        LOG.info("Hämtar alla användare");
        return appUserRepository.findAll();
    }

    @Transactional
    public AppUser login(String username, String password) {
        LOG.info("Inloggningsförsök för: " + username);
        AppUser user = appUserRepository.findByUserName(username);

        if (user == null) {
            LOG.warning("Användaren hittades inte: " + username);
            return null;
        }
        if (user.getPassword().equals(password)) {
            LOG.info("Inloggning lyckades: " + username);
            return user;
        }

        LOG.warning("Fel lösenord för: " + username);
        return null;
    }
}