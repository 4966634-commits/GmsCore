package com.google.android.gms.activeunlock;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.nkm;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/google/android/gms/activeunlock/SettingsClient;", "Lcom/google/android/gms/common/api/d;", "Lcom/google/android/gms/common/api/a$d$c;", "Lcom/google/android/gms/activeunlock/DeviceIdentifier;", "deviceIdentifier", "Lcom/oplus/aiunit/vision/nkm;", "Lcom/google/android/gms/activeunlock/SettingsTileState;", "getSettingsTileState", "(Lcom/google/android/gms/activeunlock/DeviceIdentifier;)Lcom/oplus/aiunit/vision/nkm;", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
@ShowOemVariant
/* loaded from: classes3.dex */
public interface SettingsClient extends d<a.d.c> {
    @Override // com.google.android.gms.common.api.d
    @NonNull
    /* synthetic */ bg0 getApiKey();

    @ShowOemVariant
    @NotNull
    nkm<SettingsTileState> getSettingsTileState(@NonNull DeviceIdentifier deviceIdentifier);
}
