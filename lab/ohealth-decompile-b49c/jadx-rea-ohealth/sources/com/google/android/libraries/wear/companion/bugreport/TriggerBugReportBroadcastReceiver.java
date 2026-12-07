package com.google.android.libraries.wear.companion.bugreport;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/bugreport/TriggerBugReportBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/google/android/libraries/wear/companion/bugreport/BugReportApi;", "bugReportApi", "Lcom/google/android/libraries/wear/companion/bugreport/BugReportApi;", "getBugReportApi", "()Lcom/google/android/libraries/wear/companion/bugreport/BugReportApi;", "setBugReportApi", "(Lcom/google/android/libraries/wear/companion/bugreport/BugReportApi;)V", "ReceiverSubcomponent", "Companion", "java.com.google.android.libraries.wear.companion.bugreport_bugreport"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TriggerBugReportBroadcastReceiver extends BroadcastReceiver {
    public static final zzb zza = new zzb(null);
    private static final String zzc;
    public BugReportApi zzb;

    static {
        String strZzb = zzbne.zzb("TriggerBugReportBR");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        Bundle extras;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(TriggerBugReportBroadcastReceiver.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("TriggerBugReportBroadcastReceiver onReceive.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BugReportApi bugReportApi = null;
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("EXTRA_PEER_ID");
        if (string == null) {
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Tried to take a bug report on watch, but no current watch was set.", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
                return;
            }
            return;
        }
        BugReportApi bugReportApi2 = this.zzb;
        if (bugReportApi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bugReportApi");
        } else {
            bugReportApi = bugReportApi2;
        }
        bugReportApi.requestBugReport(string);
    }
}
