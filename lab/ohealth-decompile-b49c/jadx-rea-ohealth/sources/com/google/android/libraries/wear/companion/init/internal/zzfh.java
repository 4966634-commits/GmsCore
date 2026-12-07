package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzcdk;
import com.google.android.libraries.wear.companion.calendar.scheduler.CalendarSyncWorker;

/* loaded from: classes4.dex */
final class zzfh implements com.google.android.libraries.wear.companion.calendar.scheduler.zzi {
    private final zzhv zza;
    private final zzfh zzb = this;

    public zzfh(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        CalendarSyncWorker calendarSyncWorker = (CalendarSyncWorker) obj;
        calendarSyncWorker.zza = zzbmr.zzd(zzbmq.zzc());
        calendarSyncWorker.zzb = (zzcdk) this.zza.zzcX.zzb();
    }
}
