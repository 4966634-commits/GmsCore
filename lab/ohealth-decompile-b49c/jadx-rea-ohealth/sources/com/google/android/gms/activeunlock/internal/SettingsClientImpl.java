package com.google.android.gms.activeunlock.internal;

import android.os.RemoteException;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.yug;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/google/android/gms/activeunlock/internal/SettingsClientImpl;", "kotlin.jvm.PlatformType", "clientImpl", "Lcom/oplus/aiunit/vision/nlm;", "Lcom/google/android/gms/activeunlock/SettingsTileState;", "completionSource", "", "accept", "(Lcom/google/android/gms/activeunlock/internal/SettingsClientImpl;Lcom/oplus/aiunit/vision/nlm;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* renamed from: com.google.android.gms.activeunlock.internal.zzh, reason: from Kotlin metadata */
/* loaded from: classes3.dex */
final class SettingsClientImpl implements yug {
    final /* synthetic */ DeviceIdentifier zza;

    public SettingsClientImpl(DeviceIdentifier deviceIdentifier) {
        this.zza = deviceIdentifier;
    }

    @Override // com.oplus.aiunit.vision.yug
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        ((ISettingsService) ((C1129zzl) obj).getService()).getSettingsTileState(new zzg((nlm) obj2), this.zza);
    }
}
