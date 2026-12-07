package com.google.android.libraries.wear.companion.calendar.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbmh;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/calendar/receiver/CalendarSyncBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "calendarSyncer", "Lcom/google/android/libraries/wear/companion/calendar/internal/CalendarSyncer;", "getCalendarSyncer", "()Lcom/google/android/libraries/wear/companion/calendar/internal/CalendarSyncer;", "setCalendarSyncer", "(Lcom/google/android/libraries/wear/companion/calendar/internal/CalendarSyncer;)V", "ioCoroutineDispatcher", "Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;", "getIoCoroutineDispatcher", "()Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;", "setIoCoroutineDispatcher", "(Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "ReceiverSubcomponent", "java.com.google.android.libraries.wear.companion.calendar.receiver_receiver"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CalendarSyncBroadcastReceiver extends BroadcastReceiver {
    public zzcdk zza;
    public zzbmh zzb;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(CalendarSyncBroadcastReceiver.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            String str = zzd.zza;
            if (Log.isLoggable(str, 4)) {
                String action = intent.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(intent).length() + 47 + String.valueOf(action).length());
                sb.append("onReceive: ");
                sb.append(intent);
                sb.append(". Refreshing data caused by action: ");
                sb.append(action);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbmh zzbmhVar = this.zzb;
            if (zzbmhVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ioCoroutineDispatcher");
                zzbmhVar = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmhVar.zza()), null, null, new zzc(this, null), 3, null);
        } catch (IllegalStateException unused) {
        }
    }
}
