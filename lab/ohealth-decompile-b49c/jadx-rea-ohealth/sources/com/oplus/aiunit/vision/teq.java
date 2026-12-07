package com.oplus.aiunit.vision;

import android.os.DeadObjectException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class teq extends gfq {
    public final com.google.android.gms.common.api.internal.a b;

    public teq(int i, com.google.android.gms.common.api.internal.a aVar) {
        super(i);
        this.b = (com.google.android.gms.common.api.internal.a) ise.m(aVar, "Null methods are not runnable.");
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void a(@NonNull Status status) {
        try {
            this.b.setFailedResult(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void b(@NonNull Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        try {
            this.b.setFailedResult(new Status(10, sb.toString()));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void c(@NonNull ybq ybqVar, boolean z) {
        ybqVar.a(this.b, z);
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void d(vcq vcqVar) throws DeadObjectException {
        try {
            this.b.run(vcqVar.t());
        } catch (RuntimeException e) {
            b(e);
        }
    }
}
