package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public abstract class s2h<R extends p2h> implements r2h<R> {
    @Override // com.oplus.aiunit.vision.r2h
    public final void a(@NonNull R r) {
        Status status = r.getStatus();
        if (status.isSuccess()) {
            c(r);
            return;
        }
        b(status);
        if (r instanceof sug) {
            try {
                ((sug) r).release();
            } catch (RuntimeException e) {
                Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(r)), e);
            }
        }
    }

    public abstract void b(@NonNull Status status);

    public abstract void c(@NonNull R r);
}
