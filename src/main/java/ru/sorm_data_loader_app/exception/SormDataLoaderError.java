package ru.sorm_data_loader_app.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class SormDataLoaderError {

    private final SormDataLoaderErrorCode code;

    private final String message;

}
