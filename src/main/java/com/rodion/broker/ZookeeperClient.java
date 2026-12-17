package com.rodion.broker;

import com.rodion.broker.util.RodionBrokerException;
import org.apache.zookeeper.CreateMode;
import org.apache.zookeeper.WatchedEvent;
import org.apache.zookeeper.Watcher;
import org.apache.zookeeper.ZooDefs;
import org.apache.zookeeper.ZooKeeper;
import org.apache.zookeeper.data.Stat;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;


public class ZookeeperClient implements Watcher {
    private static final Logger log = Logger.getLogger(ZookeeperClient.class.getName());
    private static final int SESSION_TIMEOUT = 30000;

    private final String host;
    private final int port;
    private ZooKeeper zooKeeper;
    private CountDownLatch connectedSignal = new CountDownLatch(1);

    public ZookeeperClient(String host, int port) {
        this.host = host;
        this.port = port;
    }


    public void connect() {
        try {
            String connString = host + ":" + port;
            zooKeeper = new ZooKeeper(connString, SESSION_TIMEOUT, this);
            connectedSignal.await();
        } catch (IOException ioe) {
            throw new RodionBrokerException("IO Exception occurred during connect ", ioe);
        } catch (InterruptedException ie) {
            throw new RodionBrokerException("Interrupted Exception occurred during connect ", ie);
        } catch (Exception e) {
            throw new RodionBrokerException("Exception occurred during connect ", e);
        }

    }

    public void close() {
        try {
            if (!Objects.isNull(zooKeeper)) {
                zooKeeper.close();
            }
        } catch (Exception e) {
            throw new RodionBrokerException("Error in closing the zookeeper", e);
        }
    }

    private void createPath(String path) {

        try {
            if (path.equals("/")) return;

            int lastStashIndex = path.lastIndexOf('/');
            if (lastStashIndex > 0) {
                String parentPath = path.substring(0, lastStashIndex);
                createPath(parentPath);
            }

            if (zooKeeper.exists(path, false) == null) {
                zooKeeper.create(path, new byte[0], ZooDefs.Ids.OPEN_ACL_UNSAFE, CreateMode.PERSISTENT);
                log.info("Created Zookeeper Path: " + path);
            }
        } catch (Exception e) {
            throw new RodionBrokerException("Failed to create path: " + path, e);

        }
    }

    @Override
    public void process(WatchedEvent watchedEvent) {

    }


    // ------Node Management-------


    /**
     * This func will used for
     * <pre>
     *     - storing topic config
     *     - saving partition assignment
     *     - persisting consumer group offset
     *
     * </pre>
     *
     * @param path
     * @param data
     */
    public void createPersistentNode(String path, String data) {
        try {
            Stat stat = zooKeeper.exists(path, false);
            if (Objects.isNull(stat)) {
                zooKeeper.create(path, data.getBytes(), ZooDefs.Ids.OPEN_ACL_UNSAFE, CreateMode.PERSISTENT);
                log.info("Created persistent Node: " + path);
            } else {
                zooKeeper.setData(path, data.getBytes(), -1);
                log.info("Updated persistent Node: " + path);
            }
        } catch (Exception e) {
            throw new RodionBrokerException(e.getMessage());
        }


    }
}
