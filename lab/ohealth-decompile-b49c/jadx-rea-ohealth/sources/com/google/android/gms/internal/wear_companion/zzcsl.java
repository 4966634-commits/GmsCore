package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableJob;

/* loaded from: classes3.dex */
public final class zzcsl implements LifecycleEventObserver {
    final /* synthetic */ Ref.BooleanRef zza;
    final /* synthetic */ CompletableJob zzb;
    final /* synthetic */ ComponentActivity zzc;
    final /* synthetic */ zzbpe zzd;

    public zzcsl(Ref.BooleanRef booleanRef, CompletableJob completableJob, zzbpe zzbpeVar, ComponentActivity componentActivity) {
        this.zza = booleanRef;
        this.zzb = completableJob;
        this.zzd = zzbpeVar;
        this.zzc = componentActivity;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            String[] strArr = zzcsw.zzj;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("CDM discovery dialog dismissed", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzcsw.zzs(this.zza, this.zzb, this.zzd, this.zzc);
        }
    }
}
