package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.telecom.TelecomManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@TargetApi(23)
/* loaded from: classes3.dex */
public final class zzdsb implements zzdrq {
    private final zzcrp zza;
    private final TelecomManager zzb;
    private final zzbmi zzc;
    private final CoroutineScope zzd;

    public zzdsb(zzcrp telephonyClient, TelecomManager telecomManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(telephonyClient, "telephonyClient");
        Intrinsics.checkNotNullParameter(telecomManager, "telecomManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = telephonyClient;
        this.zzb = telecomManager;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrq
    public final void zza() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = TelecomManager.class.getMethod("endCall", null);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            method.invoke(this.zzb, null);
            String str = zzdsc.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("endCall success", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
        } catch (Exception e) {
            String str2 = zzdsc.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("endCall: exception during processing", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrq
    public final void zzb() {
        String str = zzdsc.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("silenceRinger", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzdsa(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrq
    public final void zzc() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str = zzdsc.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("acceptRingingCall", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        try {
            Method method = TelecomManager.class.getMethod("acceptRingingCall", null);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            method.invoke(this.zzb, null);
            String str2 = zzdsc.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Accept call success", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
        } catch (Exception e) {
            String str3 = zzdsc.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("acceptRingingCall: exception during processing", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next(), e);
                }
            }
        }
    }
}
