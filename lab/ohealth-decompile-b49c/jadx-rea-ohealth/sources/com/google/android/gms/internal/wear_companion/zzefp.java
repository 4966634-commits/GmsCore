package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzefp {
    final /* synthetic */ zzegc zza;
    private zzeeu zzb;

    public zzefp(zzegc zzegcVar) {
        this.zza = zzegcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzejp zza(MediaMetadata mediaMetadata, MediaItem.RequestMetadata requestMetadata, zzeee mediaArtwork, Duration duration) {
        zzeeu zzeeuVar;
        Intrinsics.checkNotNullParameter(mediaMetadata, "mediaMetadata");
        Intrinsics.checkNotNullParameter(mediaArtwork, "mediaArtwork");
        zzeeu zzeeuVar2 = this.zzb;
        if (zzeeuVar2 == null) {
            zzeeu zzeeuVar3 = new zzeeu(this.zza, mediaArtwork);
            this.zzb = zzeeuVar3;
            zzeeuVar = zzeeuVar3;
        } else {
            if (true != Intrinsics.areEqual(zzeeuVar2.zza(), mediaArtwork)) {
                zzeeuVar2 = null;
            }
            if (zzeeuVar2 != null) {
                zzeeuVar = zzeeuVar2;
            }
        }
        return new zzefc(mediaMetadata, requestMetadata, zzeeuVar, duration, null);
    }
}
