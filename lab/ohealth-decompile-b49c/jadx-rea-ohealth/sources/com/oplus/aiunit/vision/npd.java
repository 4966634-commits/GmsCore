package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class npd implements nka {
    public final ArrayMap<epd<?>, Object> b = new CachedHashCodeArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void g(@NonNull epd<T> epdVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        epdVar.g(obj, messageDigest);
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.b.getSize(); i++) {
            g(this.b.keyAt(i), this.b.valueAt(i), messageDigest);
        }
    }

    @Nullable
    public <T> T c(@NonNull epd<T> epdVar) {
        return this.b.containsKey(epdVar) ? (T) this.b.get(epdVar) : epdVar.c();
    }

    public void d(@NonNull npd npdVar) {
        this.b.putAll((SimpleArrayMap<? extends epd<?>, ? extends Object>) npdVar.b);
    }

    public npd e(@NonNull epd<?> epdVar) {
        this.b.remove(epdVar);
        return this;
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof npd) {
            return this.b.equals(((npd) obj).b);
        }
        return false;
    }

    @NonNull
    public <T> npd f(@NonNull epd<T> epdVar, @NonNull T t) {
        this.b.put(epdVar, t);
        return this;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
