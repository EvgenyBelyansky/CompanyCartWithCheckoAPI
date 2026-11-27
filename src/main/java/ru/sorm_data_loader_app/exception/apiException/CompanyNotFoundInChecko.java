package ru.sorm_data_loader_app.exception.apiException;

import org.springframework.http.HttpStatus;
import ru.sorm_data_loader_app.exception.SormDataLoaderErrorCode;
import ru.sorm_data_loader_app.exception.SormDataLoaderException;

public class CompanyNotFoundInChecko extends SormDataLoaderException {
    public CompanyNotFoundInChecko(String inn) {
        super(SormDataLoaderErrorCode.COMPANY_IS_DUPLICATE,
                "Компания с ИНН [%s] не найдена в Checko!!".formatted(inn),
                HttpStatus.BAD_REQUEST
        );
    }
}
