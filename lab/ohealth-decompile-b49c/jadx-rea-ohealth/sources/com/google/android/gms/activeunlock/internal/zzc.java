package com.google.android.gms.activeunlock.internal;

import com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/google/android/gms/activeunlock/internal/InternalEnrollmentClient$isEnrolledAsAssociatedDevice$1$callback$1", "Lcom/google/android/gms/activeunlock/internal/IEnrollmentCallbacks$Stub;", "onIsEnrolledAsAssociatedDevice", "", "status", "Lcom/google/android/gms/common/api/Status;", "result", "", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class zzc extends IEnrollmentCallbacks.Stub {
    final /* synthetic */ nlm zza;

    public zzc(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks
    public final void onIsEnrolledAsAssociatedDevice(@NotNull Status status, boolean result) {
        Intrinsics.checkNotNullParameter(status, "status");
        kmm.b(status, Boolean.valueOf(result), this.zza);
    }
}
