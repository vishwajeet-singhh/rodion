package com.rodion;

public class RodionException extends RuntimeException {

    public RodionException(String msg, Exception e) {
        super(msg, e);
    }

    public RodionException(Exception e) {
        super(e);
    }

    public RodionException(String msg) {
        super(msg);
    }


}
