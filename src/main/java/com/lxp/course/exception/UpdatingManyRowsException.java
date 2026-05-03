package com.lxp.course.exception;

import java.io.Serial;

public class UpdatingManyRowsException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -8632613513894161234L;

    public UpdatingManyRowsException(String message) {
        super(message);
    }
}
