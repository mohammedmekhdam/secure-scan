package com.rnd.secure_scan.presentation.utils.UpdateState;

public class UpdateErrorState implements UpdateState {
    private final String errorMessage;

    public UpdateErrorState(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
