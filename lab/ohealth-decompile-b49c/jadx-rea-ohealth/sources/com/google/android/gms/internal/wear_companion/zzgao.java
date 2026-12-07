package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public abstract class zzgao implements zzgcx {
    public static final zzgai zza = new zzgai(null);
    private static final long zzi;
    private final Set zzb = new LinkedHashSet();
    private final Map zzc = new LinkedHashMap();
    private final Map zzd = new LinkedHashMap();
    private final Map zze = new LinkedHashMap();
    private final Map zzf = new LinkedHashMap();
    private final Set zzg = new LinkedHashSet();
    private final Lazy zzh = LazyKt.lazy(zzgah.zza);

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzi = DurationKt.toDuration(30, DurationUnit.DAYS);
    }

    public static /* synthetic */ long zzm() {
        return System.currentTimeMillis() - Duration.m6224getInWholeMillisecondsimpl(zzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final Set zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final boolean zzb(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return this.zzg.contains(appKey);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final void zzc(zzgab appKey, zzgct appData) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Set set = this.zzg;
        Object objZzi = zzi(appKey);
        set.add(appKey);
        Map map = this.zzc;
        map.put(objZzi, zzj(appData, map.get(objZzi)));
        Long lZzb = appData.zzb();
        if (lZzb != null) {
            long jLongValue = lZzb.longValue();
            if (jLongValue >= ((Number) this.zzh.getValue()).longValue()) {
                this.zzf.put(objZzi, Long.valueOf(jLongValue));
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final void zzd(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Map map = this.zzf;
        Object objZzi = zzi(appKey);
        map.remove(objZzi);
        this.zzc.remove(objZzi);
        this.zzg.remove(appKey);
    }

    public final void zze(Map apps) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        this.zzc.clear();
        this.zzf.clear();
        this.zzg.clear();
        for (Map.Entry entry : apps.entrySet()) {
            zzc((zzgab) entry.getKey(), (zzgct) entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final void zzf(zzgag stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        Object objZzi = zzi(stat.zza());
        Map map = this.zzd;
        Long l = (Long) map.get(objZzi);
        if (stat.zzb() > (l != null ? l.longValue() : Long.MIN_VALUE)) {
            map.put(objZzi, Long.valueOf(stat.zzb()));
            this.zze.put(objZzi, Integer.valueOf(stat.zzc()));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    public final void zzg(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Map map = this.zzd;
        Object objZzi = zzi(appKey);
        map.remove(objZzi);
        this.zze.remove(objZzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcx
    /* renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzgan zzl() {
        Map map = this.zzc;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), zzk(entry.getKey(), entry.getValue()));
        }
        return new zzgan(zzipa.zzb(linkedHashMap), zzipa.zzb(this.zzd), zzipa.zzb(this.zze), zzipa.zzb(this.zzf));
    }

    public abstract Object zzi(zzgab zzgabVar);

    public abstract Object zzj(zzgct zzgctVar, Object obj);

    public abstract NotificationMuteState zzk(Object obj, Object obj2);
}
