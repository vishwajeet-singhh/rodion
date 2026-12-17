package com.rodion.broker.util;

public class RodionBrokerException extends RuntimeException {

    public RodionBrokerException(String msg, Exception e) {
        super(msg, e);
    }

    public RodionBrokerException(Exception e) {
        super(e);
    }

    public RodionBrokerException(String msg) {
        super(msg);
    }


}
