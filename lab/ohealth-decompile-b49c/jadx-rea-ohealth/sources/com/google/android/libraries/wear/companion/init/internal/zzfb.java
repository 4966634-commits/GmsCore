package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.google.android.libraries.wear.companion.calendar.receiver.CalendarSyncBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzfb implements com.google.android.libraries.wear.companion.calendar.receiver.zzb {
    private final zzhv zza;
    private final zzfb zzb = this;

    public zzfb(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        CalendarSyncBroadcastReceiver calendarSyncBroadcastReceiver = (CalendarSyncBroadcastReceiver) obj;
        calendarSyncBroadcastReceiver.zza = (zzcdk) this.zza.zzcX.zzb();
        calendarSyncBroadcastReceiver.zzb = zzbmr.zzd(zzbmq.zzc());
    }
}
