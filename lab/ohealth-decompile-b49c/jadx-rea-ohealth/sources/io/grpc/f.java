package io.grpc;

import com.google.common.io.BaseEncoding;
import io.grpc.g;
import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes12.dex */
public final class f {
    public static final Charset a = Charset.forName(CharEncoding.US_ASCII);
    public static final BaseEncoding b = g.f;

    public interface a<T> extends g.j<T> {
    }

    public static int a(g gVar) {
        return gVar.h();
    }

    public static <T> g.AbstractC0611g<T> b(String str, a<T> aVar) {
        boolean z = false;
        if (str != null && !str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        return g.AbstractC0611g.f(str, z, aVar);
    }

    public static g c(int i, Object[] objArr) {
        return new g(i, objArr);
    }

    public static <T> Object d(g.f<T> fVar, T t) {
        return new g.h(fVar, t);
    }

    public static Object[] e(g gVar) {
        return gVar.p();
    }
}
