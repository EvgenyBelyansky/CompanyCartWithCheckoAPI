package ru.sorm_data_loader_app.exception;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Getter
@Slf4j
public abstract class SormDataLoaderException extends RuntimeException {

    private final SormDataLoaderErrorCode code;
    private final HttpStatus httpStatus;

    public SormDataLoaderException(SormDataLoaderErrorCode code, String message, HttpStatus httpStatus) {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }

    public SormDataLoaderException(SormDataLoaderErrorCode code, String message) {
        super(message);
        this.code = code;
        this.httpStatus = HttpStatus.I_AM_A_TEAPOT;
    }
}

