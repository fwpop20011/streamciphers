package com.streamciphers;

public interface Coder {
    /**
     * Encodes the input
     * @param input plain text
     * @return cypher text
     */
    byte[] encode(byte[] input);

    /**
     * Decodes the input
     * @param input cipher text
     * @return plain text
     */
    byte[] decode(byte[] input);
}
