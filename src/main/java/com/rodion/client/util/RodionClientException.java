package com.rodion.client.util;

public class RodionClientException extends RuntimeException {

    public RodionClientException(String msg, Exception e) {
        super(msg, e);
    }

    public RodionClientException(Exception e) {
        super(e);
    }

    public RodionClientException(String msg) {
        super(msg);
    }
}
