package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public abstract class x2h<R extends p2h, S extends p2h> {
    @NonNull
    public Status a(@NonNull Status status) {
        return status;
    }

    @Nullable
    @WorkerThread
    public abstract hbe<S> b(@NonNull R r);
}
