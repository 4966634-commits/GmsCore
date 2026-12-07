package com.google.android.libraries.wear.companion.timesync.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/google/android/libraries/wear/companion/timesync/impl/TimeSyncBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "timeSyncManager", "Lcom/google/android/libraries/wear/companion/timesync/TimeSyncManager;", "getTimeSyncManager", "()Lcom/google/android/libraries/wear/companion/timesync/TimeSyncManager;", "setTimeSyncManager", "(Lcom/google/android/libraries/wear/companion/timesync/TimeSyncManager;)V", "featureFlags", "Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "getFeatureFlags", "()Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "setFeatureFlags", "(Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;)V", "mainCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getMainCoroutineDispatcher$annotations", "getMainCoroutineDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setMainCoroutineDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "job", "Lkotlinx/coroutines/Job;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "ReceiverSubcomponent", "java.com.google.android.libraries.wear.companion.timesync.impl_impl"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TimeSyncBroadcastReceiver extends BroadcastReceiver {
    public zzhwh zza;
    public CoroutineDispatcher zzb;
    public zzdrl zzc;
    private Job zzd;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(TimeSyncBroadcastReceiver.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            String str = zzg.zza;
            if (Log.isLoggable(str, 4)) {
                new StringBuilder(String.valueOf(intent).length() + 20);
                Objects.toString(intent);
                Iterator<String> it = StringsKt.chunked("Broadcast received: ".concat(String.valueOf(intent)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            if (this.zzc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureFlags");
            }
            if (!Intrinsics.areEqual(intent.getAction(), "android.intent.action.TIME_SET") && !Intrinsics.areEqual(intent.getAction(), "android.intent.action.TIMEZONE_CHANGED")) {
                String str2 = zzg.zza;
                if (Log.isLoggable(str2, 5)) {
                    new StringBuilder(String.valueOf(intent).length() + 31);
                    intent.toString();
                    Iterator<String> it2 = StringsKt.chunked("Received unexpected broadcast: ".concat(String.valueOf(intent)), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str2, it2.next());
                    }
                    return;
                }
                return;
            }
            zzhwh zzhwhVar = this.zza;
            if (zzhwhVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeSyncManager");
                zzhwhVar = null;
            }
            this.zzd = zzhwhVar.zzb();
        } catch (IllegalStateException unused) {
        }
    }
}
