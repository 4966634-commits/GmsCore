package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class kbe {
    public static final igq a = new ufq();

    public interface a<R extends p2h, T> {
        @Nullable
        T convert(@NonNull R r);
    }

    @NonNull
    public static <R extends p2h, T> nkm<T> a(@NonNull hbe<R> hbeVar, @NonNull a<R, T> aVar) {
        igq igqVar = a;
        nlm nlmVar = new nlm();
        hbeVar.addStatusListener(new zfq(hbeVar, nlmVar, aVar, igqVar));
        return nlmVar.a();
    }

    @NonNull
    public static <R extends p2h> nkm<Void> b(@NonNull hbe<R> hbeVar) {
        return a(hbeVar, new ggq());
    }
}
