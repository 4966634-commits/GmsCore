package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.twa;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class uwa {
    @NonNull
    public static <L> twa<L> a(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        ise.m(l, "Listener must not be null");
        ise.m(looper, "Looper must not be null");
        ise.m(str, "Listener type must not be null");
        return new twa<>(looper, l, str);
    }

    @NonNull
    public static <L> twa<L> b(@NonNull L l, @NonNull Executor executor, @NonNull String str) {
        ise.m(l, "Listener must not be null");
        ise.m(executor, "Executor must not be null");
        ise.m(str, "Listener type must not be null");
        return new twa<>(executor, l, str);
    }

    @NonNull
    public static <L> twa.a<L> c(@NonNull L l, @NonNull String str) {
        ise.m(l, "Listener must not be null");
        ise.m(str, "Listener type must not be null");
        ise.g(str, "Listener type must not be empty");
        return new twa.a<>(l, str);
    }
}
