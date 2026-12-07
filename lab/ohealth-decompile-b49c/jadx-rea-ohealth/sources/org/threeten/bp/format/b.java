package org.threeten.bp.format;

import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.qxe;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public abstract class b {
    public static final AtomicReference<b> a = new AtomicReference<>();

    public static class a {
        public static final b a = a();

        public static b a() {
            qxe.a(b.a, null, new c());
            return (b) b.a.get();
        }
    }

    public static b b() {
        return a.a;
    }

    public abstract String c(f5n f5nVar, long j, TextStyle textStyle, Locale locale);

    public abstract Iterator<Map.Entry<String, Long>> d(f5n f5nVar, TextStyle textStyle, Locale locale);
}
