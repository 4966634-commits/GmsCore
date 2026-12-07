package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzeye implements zzbgf {
    public static final zzeyd zza = new zzeyd(null);
    private static final String zzg;
    private final Context zzb;
    private final zzbgf zzc;
    private final zzjxg zzd;
    private final CoroutineScope zze;
    private volatile zzbgf zzf;
    private final zzdrl zzh;

    static {
        String strZzb = zzbne.zzb("RuntimeSwitchableLogger");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    public zzeye(Context context, zzdrl featureFlags, WatchApi watchApi, CoroutineDispatcher dispatcher, zzbgf noopLogger, zzjxg crossStackLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(noopLogger, "noopLogger");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzb = context;
        this.zzh = featureFlags;
        this.zzc = noopLogger;
        this.zzd = crossStackLogger;
        this.zze = CoroutineScopeKt.CoroutineScope(dispatcher);
        this.zzf = noopLogger;
        if (Intrinsics.areEqual(this.zzf, noopLogger)) {
            return;
        }
        this.zzf = noopLogger;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zza(zzbgt timelineEvent, String nonHashKeySection, String additionalData) {
        Intrinsics.checkNotNullParameter(timelineEvent, "timelineEvent");
        Intrinsics.checkNotNullParameter(nonHashKeySection, "nonHashKeySection");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        this.zzf.zza(timelineEvent, nonHashKeySection, additionalData);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzb(zzbgt timelineEvent, String nonHashKeySection) {
        Intrinsics.checkNotNullParameter(timelineEvent, "timelineEvent");
        Intrinsics.checkNotNullParameter(nonHashKeySection, "nonHashKeySection");
        this.zzf.zzb(timelineEvent, nonHashKeySection);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzc(zzbgt timelineEvent, zzbgh timelineEventKey, String additionalData) {
        Intrinsics.checkNotNullParameter(timelineEvent, "timelineEvent");
        Intrinsics.checkNotNullParameter(timelineEventKey, "timelineEventKey");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        this.zzf.zzc(timelineEvent, timelineEventKey, additionalData);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzd(zzbgt timelineEvent, zzbgh timelineEventKey) {
        Intrinsics.checkNotNullParameter(timelineEvent, "timelineEvent");
        Intrinsics.checkNotNullParameter(timelineEventKey, "timelineEventKey");
        this.zzf.zzd(timelineEvent, timelineEventKey);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zze(String keySectionToBeHashed) {
        Intrinsics.checkNotNullParameter(keySectionToBeHashed, "keySectionToBeHashed");
        this.zzf.zze(keySectionToBeHashed);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final Optional zzf() {
        Optional optionalZzf = this.zzf.zzf();
        Intrinsics.checkNotNullExpressionValue(optionalZzf, "getInMemoryCacheForDumpState(...)");
        return optionalZzf;
    }
}
