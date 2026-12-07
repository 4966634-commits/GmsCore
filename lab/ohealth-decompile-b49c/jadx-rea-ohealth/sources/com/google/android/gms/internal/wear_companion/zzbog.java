package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
public final class zzbog implements ServiceConnection {
    final /* synthetic */ zzbok zza;

    public zzbog(zzbok zzbokVar) {
        this.zza = zzbokVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        String str = zzbok.zzm;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Service Binding Died", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzbok zzbokVar = this.zza;
        synchronized (zzbokVar.zzd) {
            zzbokVar.zzp();
            zzbokVar.zzc(null);
            zzbokVar.zzd(false);
            CompletableDeferred completableDeferred = zzbokVar.zzk;
            if (completableDeferred != null) {
                completableDeferred.complete(null);
            }
        }
        zzbok zzbokVar2 = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzbokVar2.zzg, null, null, new zzbof(zzbokVar2, null), 3, null);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        String str = zzbok.zzm;
        if (Log.isLoggable(str, 5)) {
            new StringBuilder(String.valueOf(componentName).length() + 18);
            Objects.toString(componentName);
            Iterator<String> it = StringsKt.chunked("onNullBinding for ".concat(String.valueOf(componentName)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(iBinder, "iBinder");
        zzbok zzbokVar = this.zza;
        synchronized (zzbokVar.zzd) {
            try {
                String str = zzbok.zzm;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("onServiceConnected", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                zzbokVar.zzc(zze.zzb(iBinder));
                CompletableDeferred completableDeferred = zzbokVar.zzk;
                if (completableDeferred != null) {
                    completableDeferred.complete(zzbokVar.zzb());
                }
                zzbokVar.zzd(true);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        String str = zzbok.zzm;
        if (Log.isLoggable(str, 5)) {
            new StringBuilder(String.valueOf(componentName).length() + 22);
            Objects.toString(componentName);
            Iterator<String> it = StringsKt.chunked("onServiceDisconnected ".concat(String.valueOf(componentName)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzbok zzbokVar = this.zza;
        synchronized (zzbokVar.zzd) {
            zzbokVar.zzp();
            zzbokVar.zzc(null);
            zzbokVar.zzd(false);
            CompletableDeferred completableDeferred = zzbokVar.zzk;
            if (completableDeferred != null) {
                completableDeferred.complete(null);
            }
        }
    }
}
