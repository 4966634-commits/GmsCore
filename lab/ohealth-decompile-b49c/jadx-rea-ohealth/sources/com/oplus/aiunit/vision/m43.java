package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;

/* loaded from: classes4.dex */
public final class m43 {
    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new ql0(appendable);
    }

    public static long b(Readable readable, Appendable appendable) throws IOException {
        if (readable instanceof Reader) {
            return appendable instanceof StringBuilder ? c((Reader) readable, (StringBuilder) appendable) : d((Reader) readable, a(appendable));
        }
        jse.s(readable);
        jse.s(appendable);
        CharBuffer charBufferE = e();
        long jRemaining = 0;
        while (readable.read(charBufferE) != -1) {
            mha.b(charBufferE);
            appendable.append(charBufferE);
            jRemaining += charBufferE.remaining();
            mha.a(charBufferE);
        }
        return jRemaining;
    }

    public static long c(Reader reader, StringBuilder sb) throws IOException {
        jse.s(reader);
        jse.s(sb);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = reader.read(cArr);
            if (i == -1) {
                return j;
            }
            sb.append(cArr, 0, i);
            j += i;
        }
    }

    public static long d(Reader reader, Writer writer) throws IOException {
        jse.s(reader);
        jse.s(writer);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = reader.read(cArr);
            if (i == -1) {
                return j;
            }
            writer.write(cArr, 0, i);
            j += i;
        }
    }

    public static CharBuffer e() {
        return CharBuffer.allocate(2048);
    }
}
