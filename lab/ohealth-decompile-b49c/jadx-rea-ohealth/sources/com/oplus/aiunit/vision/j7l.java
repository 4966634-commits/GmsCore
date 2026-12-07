package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes3.dex */
public class j7l extends BasePendingResult<Status> {
    public j7l(@NonNull com.google.android.gms.common.api.c cVar) {
        super(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    @NonNull
    public final /* bridge */ /* synthetic */ p2h createFailedResult(@NonNull Status status) {
        return status;
    }
}
