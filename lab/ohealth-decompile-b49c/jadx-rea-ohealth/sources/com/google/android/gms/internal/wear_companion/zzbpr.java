package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbpr {
    private final Context zza;
    private final PackageManager zzb;
    private final Lazy zzc;

    public zzbpr(Context context, PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zza = context;
        this.zzb = packageManager;
        this.zzc = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbpq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbpr.zzb(this.zza);
            }
        });
    }

    public static /* synthetic */ zziys zzb(zzbpr zzbprVar) {
        ApplicationInfo applicationInfo = zzbprVar.zza.getApplicationInfo();
        zzizp zzizpVarZza = zzizp.zza.zza(zziys.zzc());
        zziul builder = zzium.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        String value = zzbprVar.zzb.getApplicationLabel(applicationInfo).toString();
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zza(value);
        String value2 = applicationInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(value2, "packageName");
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zzb(value2);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzizpVarZza.zzf((zzium) zzjjoVarZzR);
        return zzizpVarZza.zza();
    }

    public final zziys zza() {
        return (zziys) this.zzc.getValue();
    }
}
