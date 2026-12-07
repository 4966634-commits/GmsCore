package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SettingSpec;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbut extends zzbur {
    private final zzct zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbut(SettingSpec setting) {
        super(null);
        Intrinsics.checkNotNullParameter(setting, "setting");
        zzcs builder = zzct.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        String value = setting.getFeatureName();
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zza(value);
        String value2 = setting.getName();
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zzb(value2);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        this.zza = (zzct) zzjjoVarZzR;
    }

    public final zzct zza() {
        return this.zza;
    }
}
