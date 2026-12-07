package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Timeline;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzefv implements zzejr {
    private final boolean zza;
    private final boolean zzb;
    private final zzejp zzc;

    public zzefv(Timeline.Window window, zzegc zzegcVar) {
        this.zza = window.isSeekable;
        this.zzb = window.isPlaceholder;
        MediaItem mediaItem = window.mediaItem;
        Intrinsics.checkNotNullExpressionValue(mediaItem, "mediaItem");
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        Intrinsics.checkNotNullExpressionValue(mediaMetadata, "mediaMetadata");
        this.zzc = new zzefc(mediaMetadata, mediaItem.requestMetadata, null, null, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final Boolean zza() {
        return Boolean.valueOf(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final Boolean zzb() {
        return Boolean.valueOf(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejr
    public final zzejp zzc() {
        return this.zzc;
    }
}
