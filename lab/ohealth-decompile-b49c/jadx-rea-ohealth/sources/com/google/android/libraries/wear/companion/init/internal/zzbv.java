package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.google.android.libraries.wear.companion.calendar.scheduler.CalendarSyncWorker;

/* loaded from: classes4.dex */
final class zzbv implements com.google.android.libraries.wear.companion.calendar.scheduler.zzi {
    private final zzbg zza;
    private final zzbv zzb = this;

    public zzbv(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        CalendarSyncWorker calendarSyncWorker = (CalendarSyncWorker) obj;
        calendarSyncWorker.zza = zzbmr.zzd(zzbmq.zzc());
        calendarSyncWorker.zzb = (zzcdk) this.zza.zzeO.zzb();
    }
}
