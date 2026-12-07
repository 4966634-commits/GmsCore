package com.google.android.libraries.wear.companion.init.boot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcom;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002!\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/boot/WearBootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager;", "cdmAssociationManager", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager;", "getCdmAssociationManager", "()Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager;", "setCdmAssociationManager", "(Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager;)V", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getMainDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setMainDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getMainDispatcher$annotations", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "eventLogger", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "getEventLogger", "()Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "setEventLogger", "(Lcom/google/android/libraries/wear/common/telemetry/EventLogger;)V", "WearBootReceiverSubcomponent", "Companion", "java.com.google.android.libraries.wear.companion.init.boot_boot"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WearBootReceiver extends BroadcastReceiver {
    private static final zza zzd = new zza(null);
    private static final String zze;
    public CdmAssociationManager zza;
    public CoroutineDispatcher zzb;
    public zzbpj zzc;

    static {
        String strZzb = zzbne.zzb("WearBootReceiver");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zze;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onReceive", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (!Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            String str2 = zze;
            if (Log.isLoggable(str2, 5)) {
                String action = intent.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 65);
                sb.append("Expected android.intent.action.BOOT_COMPLETED but was ");
                sb.append(action);
                sb.append(". Ignoring.");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
                return;
            }
            return;
        }
        try {
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(WearBootReceiver.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            String str3 = zze;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Starting WearProxyService", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str3, it3.next());
                }
            }
            com.google.android.libraries.wear.companion.proxy.service.zza zzaVar = WearProxyService.zza;
            zzbpj zzbpjVar = this.zzc;
            if (zzbpjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
                zzbpjVar = null;
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzaVar.zza(context, zzbpjVar, zzcom.zzc));
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it4 = StringsKt.chunked("Failed to start proxy service!", 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.w(str3, it4.next(), exc);
                    }
                }
            }
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it5 = StringsKt.chunked("Launching coroutine for cleaning obsolete associations", 4064 - str3.length()).iterator();
                while (it5.hasNext()) {
                    Log.d(str3, it5.next());
                }
            }
            CoroutineDispatcher coroutineDispatcher = this.zzb;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainDispatcher");
                coroutineDispatcher = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zzd(this, null), 3, null);
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it6 = StringsKt.chunked("Coroutine for cleaning obsolete associations launched.", 4064 - str3.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str3, it6.next());
                }
            }
        } catch (IllegalStateException e) {
            String str4 = zze;
            if (Log.isLoggable(str4, 5)) {
                Iterator<String> it7 = StringsKt.chunked("Cannot execute boot receiver; SDK is not initialized.", 4064 - str4.length()).iterator();
                while (it7.hasNext()) {
                    Log.w(str4, it7.next(), e);
                }
            }
        }
    }
}
