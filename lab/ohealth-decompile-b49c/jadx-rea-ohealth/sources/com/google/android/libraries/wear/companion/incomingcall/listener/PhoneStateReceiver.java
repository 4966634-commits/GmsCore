package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcjn;
import com.google.android.gms.internal.wear_companion.zzdrp;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.incomingcall.service.IncomingCallService;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/incomingcall/listener/PhoneStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "callBridgingConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "getCallBridgingConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;", "setCallBridgingConfiguration", "(Lcom/google/android/libraries/wear/companion/init/configuration/CallBridgingConfiguration;)V", "Lcom/google/android/libraries/wear/companion/common/servicestarter/SafeServiceStarter;", "serviceStarter", "Lcom/google/android/libraries/wear/companion/common/servicestarter/SafeServiceStarter;", "getServiceStarter", "()Lcom/google/android/libraries/wear/companion/common/servicestarter/SafeServiceStarter;", "setServiceStarter", "(Lcom/google/android/libraries/wear/companion/common/servicestarter/SafeServiceStarter;)V", "ReceiverSubcomponent", "Companion", "java.com.google.android.libraries.wear.companion.incomingcall.listener_listener"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PhoneStateReceiver extends BroadcastReceiver {
    private static final zzr zzc = new zzr(null);
    private static final String zzd;
    public CallBridgingConfiguration zza;
    public zzcjn zzb;

    static {
        String strZzb = zzbne.zzb("PhoneStateReceiver");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(PhoneStateReceiver.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            CallBridgingConfiguration callBridgingConfiguration = this.zza;
            zzcjn zzcjnVar = null;
            if (callBridgingConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callBridgingConfiguration");
                callBridgingConfiguration = null;
            }
            if (callBridgingConfiguration.getCallBridgingEnabled()) {
                String str = zzd;
                if (Log.isLoggable(str, 4)) {
                    Bundle extras = intent.getExtras();
                    String strZza = extras != null ? zzdrp.zza(extras) : null;
                    StringBuilder sb = new StringBuilder(String.valueOf(intent).length() + 38 + String.valueOf(strZza).length());
                    sb.append("Broadcast received, intent: ");
                    sb.append(intent);
                    sb.append(", extras: ");
                    sb.append(strZza);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                Intent intent2 = new Intent(context, (Class<?>) IncomingCallService.class);
                String action = intent.getAction();
                if (action != null && action.length() != 0) {
                    intent2.setAction(action);
                }
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    intent2.putExtras(extras2);
                }
                zzcjn zzcjnVar2 = this.zzb;
                if (zzcjnVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("serviceStarter");
                } else {
                    zzcjnVar = zzcjnVar2;
                }
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzcjnVar.zza(intent2));
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    if (Log.isLoggable(str, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("Failed to start service", 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str, it2.next(), exc);
                        }
                    }
                }
            }
        } catch (IllegalStateException unused) {
        }
    }
}
