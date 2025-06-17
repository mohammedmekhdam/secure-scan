package egypt.mod.secure_scan.presentation.utils.LoginState;

public class LoginErrorState implements LoginState {
    private final String errorMessage;

    public LoginErrorState(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
