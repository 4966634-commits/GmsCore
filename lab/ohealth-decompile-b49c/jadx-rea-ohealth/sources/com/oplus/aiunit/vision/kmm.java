package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public class kmm {
    public static void a(@NonNull Status status, @NonNull nlm<Void> nlmVar) {
        b(status, null, nlmVar);
    }

    public static <ResultT> void b(@NonNull Status status, @Nullable ResultT resultt, @NonNull nlm<ResultT> nlmVar) {
        if (status.isSuccess()) {
            nlmVar.c(resultt);
        } else {
            nlmVar.b(tf0.a(status));
        }
    }

    public static <ResultT> boolean c(@NonNull Status status, @Nullable ResultT resultt, @NonNull nlm<ResultT> nlmVar) {
        return status.isSuccess() ? nlmVar.e(resultt) : nlmVar.d(tf0.a(status));
    }
}
