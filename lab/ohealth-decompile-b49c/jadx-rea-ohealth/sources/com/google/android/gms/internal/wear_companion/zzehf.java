package com.google.android.gms.internal.wear_companion;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzehf {
    private final Context zza;
    private final ISdkConfiguration zzb;
    private final Lazy zzc;
    private final zzeng zzd;

    public zzehf(Context context, zzeng mediaRoutesFactory, ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaRoutesFactory, "mediaRoutesFactory");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        this.zza = context;
        this.zzd = mediaRoutesFactory;
        this.zzb = sdkConfiguration;
        this.zzc = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzehe
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzehf.zzb(this.zza);
            }
        });
    }

    public static /* synthetic */ AppOpsManager zzb(zzehf zzehfVar) {
        return (AppOpsManager) zzehfVar.zza.getSystemService(AppOpsManager.class);
    }

    public final zzehd zza(String clientPackageName, Function0 onInstanceInvalidatedListener) {
        String strPermissionToOp;
        Intrinsics.checkNotNullParameter(clientPackageName, "clientPackageName");
        Intrinsics.checkNotNullParameter(onInstanceInvalidatedListener, "onInstanceInvalidatedListener");
        if (Build.VERSION.SDK_INT >= 35 && this.zzb.getMediaRoutingConfiguration().isRemoteMediaRoutingEnabled() && (strPermissionToOp = AppOpsManager.permissionToOp("android.permission.MEDIA_ROUTING_CONTROL")) != null) {
            if (((AppOpsManager) this.zzc.getValue()).noteOpNoThrow(strPermissionToOp, Process.myUid(), this.zza.getPackageName(), null, null) == 0) {
                return new zzehm(this.zzd.zzb(clientPackageName, onInstanceInvalidatedListener));
            }
        }
        return new zzehn();
    }
}
