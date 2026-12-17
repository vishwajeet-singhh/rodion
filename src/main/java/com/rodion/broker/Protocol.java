package com.rodion.broker;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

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
     *
     * @param topicName
     * @param numPartitions
     * @param reicationFactor
     * @return null
     */
    public static ByteBuffer encodeCreateTopicRequest(String topicName, int numPartitions, short reicationFactor) {


    }

    /**
     * decode the response from a produce Request
     *
     * @param buffer
     * @return ProduceResult -. offset where the msg is was written and error info
     *
     * <pre>
     *     check if res type matches PRODUCE_RESPONSE
     *     extract offset and status information
     *     handle error response
     * </pre>
     */
    public static ProduceResult decodeProduceResponse(ByteBuffer buffer) {

    }

    /**
     * Decode a response from a fetch request
     *
     * @param buffer
     * @return FetchResult - Array os message in byte Array and Error Info(if any)
     * <pre>
     *     verifies correct response type
     *     extract msg count
     *     process each msg with its offset and size
     * </pre>
     */
    public static FetchResult decodeFetchResponse(ByteBuffer buffer) {

    }


    /**
     * Decode a reponse containing cluster metadata
     * @param buffer
     * @return MetadataResult - List of broker,List of topic metadata with partition info, Erro Info
     *          <pre>
     *              Processes broker info(id, host,port)
     *              processes topic metadata(partitions, leader, replica)
     *          </pre>
     */
    public static MetadataResult decodeMetadataResponse(ByteBuffer buffer) {

    }


    // replication and internal communication

    /**
     * support broker to broker communication for replciation and topic updates
     * s
     */
    public static ByteBuffer encodeReplicationRequest(String topic, int partitionId, long offset, byte[] msg) {

    }


    public static ByteBuffer encodeTopicNotification(String topic) {

    }


    ///  erroe handling
    public static void sendErrorResponse(SocketChannel channel, String errMsg) {

    }


}
// why kafka use the binary protocol instead of json/xml/rest
/**
 * 1. very compact and less CPU ovehead for encoding and decoding
 * 2. precise type conteol - binary protocol maintain exact data types without ambiguities that can occur in text formats
 * 3. since kafka is jvm based system so workig with raw bytes recudes object creation and garbage collection
 *
 *
 */
