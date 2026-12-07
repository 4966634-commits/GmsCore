package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfnh implements LifecycleEventObserver {
    final /* synthetic */ Ref.BooleanRef zza;
    final /* synthetic */ ComponentActivity zzb;
    final /* synthetic */ zzfni zzc;

    public zzfnh(Ref.BooleanRef booleanRef, ComponentActivity componentActivity, zzfni zzfniVar) {
        this.zza = booleanRef;
        this.zzb = componentActivity;
        this.zzc = zzfniVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            String str = zzfni.zzi;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Permission request dialog dismissed", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzfni.zzm(this.zza, this.zzb, this.zzc, MapsKt.emptyMap());
        }
    }
}
