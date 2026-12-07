package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes3.dex */
public final class zzesa implements zzeqp {
    private final zzbgf zza;
    private final zzbjd zzb;
    private final zzbji zzc;
    private final zzerw zzd;
    private final zzbhg zze;

    public zzesa(zzbgf notificationDebugLogger, zzbjd dataClientReader, zzbji dataClientWriter, zzbhg clock) {
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = notificationDebugLogger;
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
        this.zze = clock;
        this.zzd = new zzerw();
    }

    public static final /* synthetic */ void zzf(zzesa zzesaVar, String str, zzerv zzervVar, DataItem dataItem, long j) throws InterruptedException {
        DataMap dataMapZzh = zzesaVar.zzb.zzh(dataItem);
        zzacj zzacjVarZzb = zzack.zzb();
        zzacjVarZzb.zzb(dataMapZzh);
        zzack zzackVarZza = zzacjVarZzb.zza();
        Intrinsics.checkNotNull(zzackVarZza);
        List listZzj = zzesaVar.zzj(zzackVarZza, j);
        zzaci zzaciVarZzk = zzesaVar.zzk(zzervVar, j);
        Intrinsics.checkNotNullExpressionValue(zzaciVarZzk, "getDismissalDataItem(...)");
        listZzj.add(zzaciVarZzk);
        zzesaVar.zzi(str, listZzj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(String str, List list) throws InterruptedException {
        zzacj zzacjVarZzb = zzack.zzb();
        zzacjVarZzb.zzc(list);
        BuildersKt__BuildersKt.runBlocking$default(null, new zzerz(this, str, zzacjVarZzb.zza(), null), 1, null);
    }

    private final List zzj(zzack zzackVar, long j) {
        List listZzc = zzackVar.zzc();
        Intrinsics.checkNotNullExpressionValue(listZzc, "getDismissalsList(...)");
        Iterator it = listZzc.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            long jZzc = ((zzaci) it.next()).zzc();
            Duration.Companion companion = Duration.INSTANCE;
            if (jZzc > j - Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(7, DurationUnit.DAYS))) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return new ArrayList();
        }
        List listZzc2 = zzackVar.zzc();
        Intrinsics.checkNotNullExpressionValue(listZzc2, "getDismissalsList(...)");
        return CollectionsKt.toMutableList((Collection) CollectionsKt.takeLast(CollectionsKt.drop(listZzc2, i), 99));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzaci zzk(zzerv zzervVar, long j) {
        zzach zzachVarZza = zzaci.zza();
        zzachVarZza.zzb(zzervVar.zza());
        zzachVarZza.zzc(j);
        return zzachVarZza.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqp
    public final void zza(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String dismissalId = new NotificationCompat.WearableExtender(sbn.getNotification()).getDismissalId();
        if (dismissalId == null) {
            return;
        }
        zzerw zzerwVar = this.zzd;
        String key = sbn.getKey();
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        zzerwVar.put(key, new zzerv(dismissalId, packageName));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqp
    public final void zzb(StatusBarNotification sbn) throws InterruptedException {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        zzerv zzervVar = (zzerv) this.zzd.remove(sbn.getKey());
        if (zzervVar != null) {
            BuildersKt__BuildersKt.runBlocking$default(null, new zzery(zzervVar, this, null), 1, null);
            return;
        }
        String str = zzesb.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("No dismissal id information available.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzciw.zzb(zzciw.zza, this.zza, zzezs.zzj, sbn, null, null, 12, null);
    }
}
