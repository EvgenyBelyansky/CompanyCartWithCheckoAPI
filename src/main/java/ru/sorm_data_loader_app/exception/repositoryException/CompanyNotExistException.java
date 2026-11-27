package ru.sorm_data_loader_app.exception.repositoryException;

import org.springframework.http.HttpStatus;
import ru.sorm_data_loader_app.exception.SormDataLoaderErrorCode;
import ru.sorm_data_loader_app.exception.SormDataLoaderException;

public class CompanyNotExistException extends SormDataLoaderException {
    public CompanyNotExistException(String inn) {
        super(SormDataLoaderErrorCode.COMPANY_NOT_EXIST,
                "Компания с ИНН [%s] отсутствует в репозитории!".formatted(inn),
                HttpStatus.BAD_REQUEST
        );
    }
}
