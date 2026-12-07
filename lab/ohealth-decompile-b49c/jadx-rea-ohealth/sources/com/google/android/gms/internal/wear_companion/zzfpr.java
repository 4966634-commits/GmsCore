package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfpr implements PhoneAppsApi {
    private final Context zza;
    private final zzfpq zzb;
    private final zzboq zzc;
    private final ValueStream zzd;

    public zzfpr(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = context;
        this.zzb = new zzfpq(this);
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpp
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfpr.zzb(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpo
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfpr.zzc(this.zza);
            }
        }, null);
        this.zzc = zzboqVar;
        this.zzd = zzboqVar.zzc();
    }

    public static /* synthetic */ Unit zzb(zzfpr zzfprVar) {
        zzfprVar.zzd();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzc(zzfpr zzfprVar) {
        zzfprVar.zze();
        return Unit.INSTANCE;
    }

    @SuppressLint({"UnprotectedReceiver"})
    private final void zzd() {
        String str = zzfps.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Listening to app updates", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Context context = this.zza;
        zzfpq zzfpqVar = this.zzb;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        Unit unit = Unit.INSTANCE;
        context.registerReceiver(zzfpqVar, intentFilter);
    }

    private final void zze() {
        String str = zzfps.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Stopping listening to app updates", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zza.unregisterReceiver(this.zzb);
    }

    @Override // com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi
    public final ValueStream<com.google.android.libraries.wear.companion.phoneapps.zza> getAppUpdates() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi
    public final boolean isAppInstalled(String packageName) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            this.zza.getPackageManager().getPackageInfo(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
