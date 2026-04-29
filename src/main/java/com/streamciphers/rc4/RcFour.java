package com.streamciphers.rc4;

import com.streamciphers.Coder;

public class RcFour implements Coder {
    private final byte[] s;

    public RcFour(byte[] key) throws IllegalArgumentException {
        if(key == null) throw new IllegalArgumentException("Key must not be null");
        if(key.length == 0) throw new IllegalArgumentException("Key must not be empty");
        if(key.length > 256) throw new IllegalArgumentException("Key must not be longer than 256 bytes");

        byte[] k = new byte[256];
        s = new byte[256];

        for(int i = 0; i < 256; i++) {
            k[i] = key[i % key.length];
        }

        for(int i = 0; i < s.length; i++) s[i] = (byte)i;

        int j = 0;
        for(int i = 0; i < s.length; i++) {
            j = (j + Byte.toUnsignedInt(s[i]) + Byte.toUnsignedInt(k[i])) % 256;

            byte si_old = s[i];
            s[i] = s[j];
            s[j] = si_old;
        }
    }

    @Override
    public byte[] encode(byte[] input) {
        int i = 0;
        int j = 0;
        int k = 0;

        byte[] localS = this.s.clone();
        byte[] out = new byte[input.length];

        for (byte b : input) {
            i = (i + 1) % 256;
            j = (j + Byte.toUnsignedInt(localS[i])) % 256;
            byte si_old = localS[i];
            localS[i] = localS[j];
            localS[j] = si_old;
            b ^= localS[(Byte.toUnsignedInt(localS[i]) + Byte.toUnsignedInt(localS[j])) % 256];
            out[k++] = b;
        }

        return out;
    }

    @Override
    public byte[] decode(byte[] input) {
        throw new UnsupportedOperationException();
    }

}