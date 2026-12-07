package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.google.android.libraries.wear.companion.calendar.receiver.CalendarSyncBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzbp implements com.google.android.libraries.wear.companion.calendar.receiver.zzb {
    private final zzbg zza;
    private final zzbp zzb = this;

    public zzbp(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        CalendarSyncBroadcastReceiver calendarSyncBroadcastReceiver = (CalendarSyncBroadcastReceiver) obj;
        calendarSyncBroadcastReceiver.zza = (zzcdk) this.zza.zzeO.zzb();
        calendarSyncBroadcastReceiver.zzb = zzbmr.zzd(zzbmq.zzc());
    }
}
