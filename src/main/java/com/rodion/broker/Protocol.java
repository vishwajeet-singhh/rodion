package com.rodion.broker;

import java.nio.ByteBuffer;

/**
 * Foundation of Rodion. Defines how client and broker communicate over the network.
 *
 * <p>Uses a binary protocol. Each request starts with a unique byte code, followed by the payload.
 */
public class Protocol {

    /**
     * Encodes a request to produce (write) a message to a specific topic partition.
     *
     * <pre>
     *   first 1 byte contains the request type (0x01)
     *   next 2 bytes contain the topic name length
     *   next N bytes contain the topic name
     *   next 4 bytes contain the partition id
     *   next 4 bytes contain the message length
     *   remaining bytes contain the message
     * </pre>
     *
     * @param topicName   target topic
     * @param partitionId target partition
     * @param msgContent  message bytes
     * @return encoded request
     */
    public static ByteBuffer encodeProduceRequest(String topicName, int partitionId, byte[] msgContent) {

        return null;
    }


    /**
     * Encodes a request to fetch (read) messages from a specific topic, partition, starting from a given offset
     *
     * @param topicName
     * @param partitionId
     * @param offset
     * @param maxByte
     * @return null
     */
    public static ByteBuffer encodeFetchRequest(String topicName, int partitionId, long offset, int maxByte) {

    }

    /**
     * Encodes a request to retrieve metadata about brokers and topics in the cluster
     *
     * @return null
     */
    public static ByteBuffer encodeMetadataRequest() {

    }


    /**
     * Encode a request to create a new topic with specified partitions and replication
     * @param topicName
     * @param numPartitions
     * @param reicationFactor
     * @return null
     */

    public static ByteBuffer encodeCreateTopicRequest(String topicName, int numPartitions, short reicationFactor) {


    }








}