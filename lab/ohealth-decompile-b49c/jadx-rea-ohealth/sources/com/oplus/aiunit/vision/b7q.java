package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes12.dex */
public class b7q {

    @Deprecated
    public static final Charset a;

    @Deprecated
    public static final Charset b;

    @Deprecated
    public static final Charset c;

    @Deprecated
    public static final Charset d;

    static {
        Charset.forName(CharEncoding.ISO_8859_1);
        Charset.forName(CharEncoding.US_ASCII);
        a = Charset.forName(CharEncoding.UTF_16);
        b = Charset.forName(CharEncoding.UTF_16BE);
        c = Charset.forName(CharEncoding.UTF_16LE);
        d = Charset.forName("UTF-8");
    }

    public static Charset a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
