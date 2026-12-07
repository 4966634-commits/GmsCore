package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;

/* loaded from: classes2.dex */
public class dyn {
    public static String a(String str) {
        return c(str) ? str : b(str);
    }

    public static String b(String str) {
        Charset charset = StandardCharsets.UTF_8;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
        charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes(charset));
        CharBuffer charBufferAllocate = CharBuffer.allocate(str.length());
        charsetDecoderNewDecoder.decode(byteBufferWrap, charBufferAllocate, true);
        charsetDecoderNewDecoder.flush(charBufferAllocate);
        return charBufferAllocate.flip().toString();
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        CharBuffer charBufferAllocate = CharBuffer.allocate(bytes.length);
        while (byteBufferWrap.hasRemaining()) {
            try {
                charBufferAllocate.put((char) byteBufferWrap.get());
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }
}
