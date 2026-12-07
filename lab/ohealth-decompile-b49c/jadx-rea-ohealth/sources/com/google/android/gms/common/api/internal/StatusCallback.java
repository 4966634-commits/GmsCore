package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
public class StatusCallback extends IStatusCallback.Stub {
    private final ea1<Status> resultHolder;

    public StatusCallback(@NonNull ea1<Status> ea1Var) {
        this.resultHolder = ea1Var;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public void onResult(@NonNull Status status) {
        this.resultHolder.setResult(status);
    }
}
