package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class epd<T> {
    public static final b<Object> e = new a();
    public final T a;
    public final b<T> b;
    public final String c;
    public volatile byte[] d;

    public class a implements b<Object> {
        @Override // com.oplus.aiunit.vision.epd.b
        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    public epd(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        this.c = pse.b(str);
        this.a = t;
        this.b = (b) pse.d(bVar);
    }

    @NonNull
    public static <T> epd<T> a(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        return new epd<>(str, t, bVar);
    }

    @NonNull
    public static <T> b<T> b() {
        return (b<T>) e;
    }

    @NonNull
    public static <T> epd<T> e(@NonNull String str) {
        return new epd<>(str, null, b());
    }

    @NonNull
    public static <T> epd<T> f(@NonNull String str, @NonNull T t) {
        return new epd<>(str, t, b());
    }

    @Nullable
    public T c() {
        return this.a;
    }

    @NonNull
    public final byte[] d() {
        if (this.d == null) {
            this.d = this.c.getBytes(nka.a);
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof epd) {
            return this.c.equals(((epd) obj).c);
        }
        return false;
    }

    public void g(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.b.a(d(), t, messageDigest);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
