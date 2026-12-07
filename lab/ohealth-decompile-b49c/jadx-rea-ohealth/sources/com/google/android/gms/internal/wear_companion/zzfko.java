package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfko implements zzfkk {
    public static final zzfkl zza = new zzfkl(null);
    private static final String zze;
    public zzbpe zzb;
    private final Context zzc;
    private final zzdsw zzd;

    static {
        String strZzb = zzbne.zzb("DisableBatteryOptMngr");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzfko(Context appContext, zzdsw invisibleActivityProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        this.zzc = appContext;
        this.zzd = invisibleActivityProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zze(zzfko zzfkoVar, ComponentActivity componentActivity, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int resultCode = it.getResultCode();
        String str = zze;
        boolean zIsLoggable = Log.isLoggable(str, zzbne.zza() ? 3 : 4);
        boolean z = resultCode == -1;
        if (zIsLoggable) {
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 45);
            sb.append("Ignore battery optimization request success: ");
            sb.append(z);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str, it2.next());
            }
        }
        zzfkoVar.zzc().zzb(Boolean.valueOf(z));
        componentActivity.finish();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final boolean zza() {
        Context context = this.zzc;
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        boolean zIsIgnoringBatteryOptimizations = ((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName());
        String str = zze;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zIsIgnoringBatteryOptimizations).length() + 67);
            sb.append("Checking whether app is opted in to ignoring battery optimization: ");
            sb.append(zIsIgnoringBatteryOptimizations);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zIsIgnoringBatteryOptimizations;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final SingleValueStream zzb() {
        zzbpe zzbpeVar = new zzbpe(null);
        Intrinsics.checkNotNullParameter(zzbpeVar, "<set-?>");
        this.zzb = zzbpeVar;
        String str = zze;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Requesting to ignore optimizations.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final Intent intent = new Intent();
        intent.setAction("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:".concat(String.valueOf(this.zzc.getPackageName()))));
        this.zzd.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfkn
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(registry, "registry");
                ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
                final zzfko zzfkoVar = this;
                registry.zza("IGNORE_BATTERY_OPTIMIZATIONS_KEY", activity, startActivityForResult, new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzfkm
                    @Override // androidx.activity.result.ActivityResultCallback
                    public final /* synthetic */ void onActivityResult(Object obj) {
                        zzfko.zze(zzfkoVar, activity, (ActivityResult) obj);
                    }
                }).launch(intent);
            }
        });
        return zzc().zzc();
    }

    public final zzbpe zzc() {
        zzbpe zzbpeVar = this.zzb;
        if (zzbpeVar != null) {
            return zzbpeVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestGrantedStreamSource");
        return null;
    }
}
