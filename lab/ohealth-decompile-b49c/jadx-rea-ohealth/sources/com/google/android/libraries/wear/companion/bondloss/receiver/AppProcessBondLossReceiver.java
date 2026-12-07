package com.google.android.libraries.wear.companion.bondloss.receiver;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import androidx.core.content.IntentCompat;
import androidx.work.impl.utils.ForceStopRunnable;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcnx;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzhxi;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/google/android/libraries/wear/companion/bondloss/receiver/AppProcessBondLossReceiver;", "Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getDispatcher$annotations", "Lcom/google/android/libraries/wear/companion/bondloss/BondLossListenerManager;", "bondLossListenerManager", "Lcom/google/android/libraries/wear/companion/bondloss/BondLossListenerManager;", "getBondLossListenerManager", "()Lcom/google/android/libraries/wear/companion/bondloss/BondLossListenerManager;", "setBondLossListenerManager", "(Lcom/google/android/libraries/wear/companion/bondloss/BondLossListenerManager;)V", "Lcom/google/android/libraries/wear/companion/watch/internal/WatchApiInternal;", "watchApiInternal", "Lcom/google/android/libraries/wear/companion/watch/internal/WatchApiInternal;", "getWatchApiInternal", "()Lcom/google/android/libraries/wear/companion/watch/internal/WatchApiInternal;", "setWatchApiInternal", "(Lcom/google/android/libraries/wear/companion/watch/internal/WatchApiInternal;)V", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "eventLogger", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "getEventLogger", "()Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "setEventLogger", "(Lcom/google/android/libraries/wear/common/telemetry/EventLogger;)V", "Companion", "AppProcessBondLossReceiverSubcomponent", "java.com.google.android.libraries.wear.companion.bondloss.receiver_receiver"}, k = 1, mv = {2, 1, 0}, xi = 48)
@OpenForTesting
/* loaded from: classes4.dex */
public class AppProcessBondLossReceiver extends ForceStopRunnable.BroadcastReceiver {
    private static final zzc zze = new zzc(null);
    private static final String zzf;
    public CoroutineDispatcher zza;
    public com.google.android.libraries.wear.companion.bondloss.zzb zzb;
    public zzhxi zzc;
    public zzbpj zzd;

    static {
        String strZzb = zzbne.zzb("AppBondLossReceiver");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    @Override // androidx.work.impl.utils.ForceStopRunnable.BroadcastReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(context, "context");
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(AppProcessBondLossReceiver.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        if (intent == null) {
            String str = zzf;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("onReceive got null intent", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        BondLossEvent bondLossEvent = (BondLossEvent) IntentCompat.getParcelableExtra(intent, "com.google.android.libraries.wear.companion.bondloss.BOND_LOSS_EVENT_EXTRA", BondLossEvent.class);
        if (bondLossEvent == null) {
            String str2 = zzf;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("No bond loss event extra, dropping", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
                return;
            }
            return;
        }
        if (bondLossEvent.getBondRecovered()) {
            zzbpj.zzb(zza(), zzcnx.zzb, null, 0L, 6, null);
        } else {
            zzbpj.zzb(zza(), zzcnx.zza, null, 0L, 6, null);
        }
        String address = bondLossEvent.getBluetoothDevice().getAddress();
        String str3 = zzf;
        if (Log.isLoggable(str3, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Main Process - bond loss event for ".concat(String.valueOf(address)), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str3, it3.next());
            }
        }
        CoroutineDispatcher coroutineDispatcher = this.zza;
        if (coroutineDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
            coroutineDispatcher = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zzd(this, address, bondLossEvent, null), 3, null);
    }

    public final zzbpj zza() {
        zzbpj zzbpjVar = this.zzd;
        if (zzbpjVar != null) {
            return zzbpjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
        return null;
    }
}
