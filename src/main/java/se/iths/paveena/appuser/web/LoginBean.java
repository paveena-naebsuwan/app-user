package se.iths.paveena.appuser.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import se.iths.paveena.appuser.model.AppUser;
import se.iths.paveena.appuser.service.AppUserService;

import java.io.Serializable;

@Named
@SessionScoped
@Getter
@Setter
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private AppUserService appUserService;

    private String username;
    private String password;
    private AppUser loggedInUser;
    private String errorMessage;

    public String login() {
        AppUser user = appUserService.login(username, password);

        if (user != null) {
            loggedInUser = user;
            return "chat.xhtml?faces-redirect=true";
        }

        errorMessage = "Fel användarnamn eller lösenord!";
        return null;
    }

    public String logout() {
        loggedInUser = null;
        return "login.xhtml?faces-redirect=true";
    }
}