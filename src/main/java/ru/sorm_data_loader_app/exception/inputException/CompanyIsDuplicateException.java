package ru.sorm_data_loader_app.exception.inputException;

import org.springframework.http.HttpStatus;
import ru.sorm_data_loader_app.exception.SormDataLoaderErrorCode;
import ru.sorm_data_loader_app.exception.SormDataLoaderException;

public class CompanyIsDuplicateException extends SormDataLoaderException {
    public CompanyIsDuplicateException(Class clazz, Object object) {
        super(SormDataLoaderErrorCode.COMPANY_IS_DUPLICATE,
                "Переданный ИНН %s [%s] уже есть в хранилище!".formatted(clazz.getSimpleName(), object),
                HttpStatus.BAD_REQUEST
        );
    }
}
