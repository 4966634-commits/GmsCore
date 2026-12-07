package com.google.android.gms.activeunlock.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.google.android.gms.activeunlock.SettingsClient;
import com.google.android.gms.activeunlock.SettingsTileState;
import com.google.android.gms.activeunlock.ShowOemVariant;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.okm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/gms/activeunlock/internal/InternalSettingsClient;", "Lcom/google/android/gms/common/api/b;", "Lcom/google/android/gms/common/api/a$d$c;", "Lcom/google/android/gms/activeunlock/SettingsClient;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/google/android/gms/activeunlock/DeviceIdentifier;", "deviceIdentifier", "Lcom/oplus/aiunit/vision/nkm;", "Lcom/google/android/gms/activeunlock/SettingsTileState;", "getSettingsTileState", "(Lcom/google/android/gms/activeunlock/DeviceIdentifier;)Lcom/oplus/aiunit/vision/nkm;", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
@ShowOemVariant
/* loaded from: classes3.dex */
public final class InternalSettingsClient extends b<a.d.c> implements SettingsClient {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalSettingsClient(@NonNull Context context) {
        super(context, (a<a.d.c>) zzj.zzc, a.d.J, b.a.c);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.gms.activeunlock.SettingsClient
    @NotNull
    public final nkm<SettingsTileState> getSettingsTileState(@NonNull DeviceIdentifier deviceIdentifier) {
        Intrinsics.checkNotNullParameter(deviceIdentifier, "deviceIdentifier");
        nkm nkmVarDoRead = doRead(okm.a().d(com.google.android.gms.activeunlock.zzb.zza).b(new SettingsClientImpl(deviceIdentifier)).e(32401).a());
        Intrinsics.checkNotNullExpressionValue(nkmVarDoRead, "deviceIdentifier: Device…Y)\n        .build()\n    )");
        return nkmVarDoRead;
    }
}
