package se.iths.paveena.appuser.repository;

import se.iths.paveena.appuser.model.AppUser;

import java.util.List;

public interface AppUserRepository {
    AppUser save(AppUser user);

    List<AppUser> findAll();

    AppUser findByUserName(String userName);


}
