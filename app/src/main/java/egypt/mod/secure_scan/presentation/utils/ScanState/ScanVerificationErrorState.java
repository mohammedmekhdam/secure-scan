package egypt.mod.secure_scan.presentation.utils.ScanState;

public class ScanVerificationErrorState implements ScanVerificationState {

    private final String errorMessage;

    public String getErrorMessage() {
        return errorMessage;
    }

    public ScanVerificationErrorState(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
