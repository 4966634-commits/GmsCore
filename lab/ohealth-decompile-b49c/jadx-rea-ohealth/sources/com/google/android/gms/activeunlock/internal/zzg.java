package com.google.android.gms.activeunlock.internal;

import com.google.android.gms.activeunlock.SettingsTileState;
import com.google.android.gms.activeunlock.internal.ISettingsCallbacks;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/google/android/gms/activeunlock/internal/InternalSettingsClient$getSettingsTileState$1$callback$1", "Lcom/google/android/gms/activeunlock/internal/ISettingsCallbacks$Stub;", "onGetSettingsTileState", "", "status", "Lcom/google/android/gms/common/api/Status;", "result", "Lcom/google/android/gms/activeunlock/SettingsTileState;", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class zzg extends ISettingsCallbacks.Stub {
    final /* synthetic */ nlm zza;

    public zzg(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.activeunlock.internal.ISettingsCallbacks
    public final void onGetSettingsTileState(@NotNull Status status, @Nullable SettingsTileState result) {
        Intrinsics.checkNotNullParameter(status, "status");
        kmm.b(status, result, this.zza);
    }
}
