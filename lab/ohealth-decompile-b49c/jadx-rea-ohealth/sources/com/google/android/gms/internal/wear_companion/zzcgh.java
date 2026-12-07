package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcgh implements zzcgg {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();
    private Set zzb;

    public zzcgh() {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.zzb = keySetViewNewKeySet;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final List zza() {
        return CollectionsKt.toList(new CopyOnWriteArrayList(this.zza.values()));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final Object zzb(String str) {
        if (str != null && !StringsKt.isBlank(str) && zzc(str)) {
            return this.zza.get(str);
        }
        String str2 = zzcgi.zza;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20);
            sb.append("callId[");
            sb.append(str);
            sb.append("] is invalid.");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next());
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final boolean zzc(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return this.zza.containsKey(callId);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final void zzd(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        ConcurrentHashMap concurrentHashMap = this.zza;
        if (concurrentHashMap.get(call.zza()) != null) {
            String str = zzcgi.zza;
            if (Log.isLoggable(str, 4)) {
                String strZza = call.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 57);
                sb.append("existing callId:");
                sb.append(strZza);
                sb.append(" will be override with new companion call");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
        }
        concurrentHashMap.put(call.zza(), call);
        Iterator it2 = this.zzb.iterator();
        while (it2.hasNext()) {
            ((zzceo) it2.next()).zza(call);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final SuccessOrFailure zze(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        ConcurrentHashMap concurrentHashMap = this.zza;
        if (concurrentHashMap.get(call.zza()) != null) {
            concurrentHashMap.put(call.zza(), call);
            return SuccessOrFailure.SUCCESS;
        }
        String str = zzcgi.zza;
        if (Log.isLoggable(str, 6)) {
            String strZza = call.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 41);
            sb.append("Can't update: no record of call with id ");
            sb.append(strZza);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return SuccessOrFailure.FAILURE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final Object zzf(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ConcurrentHashMap concurrentHashMap = this.zza;
        if (concurrentHashMap.get(callId) != null) {
            return (zzced) concurrentHashMap.remove(callId);
        }
        String str = zzcgi.zza;
        if (Log.isLoggable(str, 6)) {
            StringBuilder sb = new StringBuilder(String.valueOf(callId).length() + 41);
            sb.append("Can't remove: no record of call with id ");
            sb.append(callId);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final void zzg() {
        this.zza.clear();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final void zzh(boolean z) {
        zzcgi.zzb.set(z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final boolean zzi(boolean z) {
        return zzcgi.zzb.getAndSet(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final void zzj(zzceo trackedCallProviderListener) {
        Intrinsics.checkNotNullParameter(trackedCallProviderListener, "trackedCallProviderListener");
        this.zzb = SetsKt.plus((Set<? extends zzceo>) this.zzb, trackedCallProviderListener);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgg
    public final void zzk(zzceo trackedCallProviderListener) {
        Intrinsics.checkNotNullParameter(trackedCallProviderListener, "trackedCallProviderListener");
        this.zzb = SetsKt.minus((Set<? extends zzceo>) this.zzb, trackedCallProviderListener);
    }
}
