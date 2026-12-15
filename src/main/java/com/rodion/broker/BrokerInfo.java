package com.rodion.broker;

import java.util.Objects;

public class BrokerInfo {
    private final int id;
    private final String host;
    private final int port;


    public BrokerInfo(String host, int id, int port) {
        this.id = id;
        this.port = port;
        this.host = host;
    }

    private int getId() {
        return id;
    }

    private int getPort() {
        return port;
    }

    private String getHost() {
        return host;
    }


    @Override
    public String toString() {
        return "BrokerInfo {id=" + id + ", host=" + host + ", port=" + port + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (Objects.isNull(obj) || getClass() != obj.getClass()) return false;

        BrokerInfo otherInfo = (BrokerInfo) obj;
        return otherInfo.id == id;
    }


    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }


}
