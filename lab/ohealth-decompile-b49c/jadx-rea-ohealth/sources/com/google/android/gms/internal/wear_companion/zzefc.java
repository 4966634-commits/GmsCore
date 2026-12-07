package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
final class zzefc implements zzejp {
    private final zzeeu zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzjiq zzf;
    private final String zzg;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ zzefc(MediaMetadata metadata, MediaItem.RequestMetadata requestMetadata, zzeeu zzeeuVar, Duration duration, DefaultConstructorMarker defaultConstructorMarker) {
        zzjiq zzjiqVarZzc;
        Long l;
        Uri uri;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.zza = zzeeuVar;
        CharSequence charSequence = metadata.title;
        String string = null;
        this.zzb = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = metadata.subtitle;
        this.zzc = charSequence2 != null ? charSequence2.toString() : null;
        CharSequence charSequence3 = metadata.description;
        this.zzd = charSequence3 != null ? charSequence3.toString() : null;
        CharSequence charSequence4 = metadata.artist;
        this.zze = charSequence4 != null ? charSequence4.toString() : null;
        if (duration == null || !zzjns.zza(Duration.m6227getInWholeSecondsimpl(duration.getRawValue()), 0)) {
            Long l2 = metadata.durationMs;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                Duration.Companion companion = Duration.INSTANCE;
                zzjiqVarZzc = (!zzjns.zza(Duration.m6227getInWholeSecondsimpl(DurationKt.toDuration(jLongValue, DurationUnit.MILLISECONDS)), 0) || (l = metadata.durationMs) == null) ? null : zzjns.zzc(l.longValue());
            }
        } else {
            zzjiqVarZzc = zzjns.zzc(Duration.m6224getInWholeMillisecondsimpl(duration.getRawValue()));
        }
        this.zzf = zzjiqVarZzc;
        if (requestMetadata != null && (uri = requestMetadata.mediaUri) != null) {
            string = uri.toString();
        }
        this.zzg = string;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final zzjiq zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final String zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final Object zzg(Continuation continuation) {
        zzeez zzeezVarZzb;
        zzeeu zzeeuVar = this.zza;
        if (zzeeuVar == null || (zzeezVarZzb = zzeeuVar.zzb()) == null) {
            return null;
        }
        return zzeezVarZzb.zza(continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejp
    public final Object zzh(Continuation continuation) {
        zzeez zzeezVarZzc;
        zzeeu zzeeuVar = this.zza;
        if (zzeeuVar == null || (zzeezVarZzc = zzeeuVar.zzc()) == null) {
            return null;
        }
        return zzeezVarZzc.zza(continuation);
    }
}
