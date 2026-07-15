package me.vyashemang.auth;

public class AuthenticationService {

    private Authentication authenticationStrategy;
    private static AuthenticationService authenticationService;

    private AuthenticationService() {}

    public AuthenticationService getAuthenticationService() {
        if (authenticationService == null) {
            synchronized (AuthenticationService.class) {
                if (authenticationService == null) {
                    authenticationService = new AuthenticationService();
                }
            }
        }
        return authenticationService;
    }

    public void setAuthenticationStrategy(Authentication authenticationStrategy) {
        this.authenticationStrategy = authenticationStrategy;
    }

    public boolean authenticate(String input, String real) {
        return authenticationStrategy.authenticate(input, real);
    }
}
