package com.streamciphers.rc4;

import com.streamciphers.Coder;

public class RcFour implements Coder {
    private final byte[] k;
    private byte[] s;

    public RcFour(byte[] key) throws IllegalArgumentException {
        if(key == null) throw new IllegalArgumentException("Key must not be null");
        if(key.length == 0) throw new IllegalArgumentException("Key must not be empty");
        if(key.length > 256) throw new IllegalArgumentException("Key must not be longer than 256 bytes");

        k = new byte[256];
        s = new byte[256];

        final byte[] k_seq = key;

        for(int i = 0; i < 256; i++) {
            k[i] = k_seq[i % key.length];
        }

        for(int i = 0; i < s.length; i++) s[i] = (byte)i;

        int j = 0;
        for(int i = 0; i < s.length; i++) {
            j = (j + s[i] + k[i]) % 255;

            byte si_old = s[i];
            s[i] = s[j];
            s[j] = si_old;

        }
    }

    @Override
    public byte[] encode(byte[] input) {
        throw new UnsupportedOperationException();
    }

    @Override
    public byte[] decode(byte[] input) {
        throw new UnsupportedOperationException();
    }
}
