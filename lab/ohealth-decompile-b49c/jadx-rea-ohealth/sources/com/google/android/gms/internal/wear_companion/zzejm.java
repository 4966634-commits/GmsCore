package com.google.android.gms.internal.wear_companion;

import android.media.session.PlaybackState;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzejm {
    public static final zzeiy zza = new zzeiy(null);
    private static final String zzd;
    private final zzekr zzb;
    private final Flow zzc;

    static {
        String strZzb = zzbne.zzb("PlatformContrRepo");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzejm(zzekr mediaSessionManagerWrapper) {
        Intrinsics.checkNotNullParameter(mediaSessionManagerWrapper, "mediaSessionManagerWrapper");
        this.zzb = mediaSessionManagerWrapper;
        this.zzc = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.transformLatest(FlowKt.callbackFlow(new zzejd(this, null)), new zzejl(null, this))));
    }

    public static final /* synthetic */ boolean zzb(zzejm zzejmVar, zzekp zzekpVar) {
        if (!zzejmVar.zzg(zzekpVar)) {
            return false;
        }
        PlaybackState playbackStateZzd = zzekpVar.zzd();
        return playbackStateZzd == null || !((playbackStateZzd.getState() == 1 || playbackStateZzd.getState() == 7) && (playbackStateZzd.getActions() & 4) == 0 && (playbackStateZzd.getActions() & 512) == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(List list, List list2) {
        String str = zzd;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Rejecting sessions from packages: ".concat(String.valueOf(CollectionsKt.joinToString$default(list, null, null, null, 0, null, zzeja.zza, 31, null))), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Accepting sessions from packages: ".concat(String.valueOf(CollectionsKt.joinToString$default(list2, null, null, null, 0, null, zzeiz.zza, 31, null))), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzg(zzekp zzekpVar) {
        return (Intrinsics.areEqual(zzekpVar.zza(), "com.google.android.googlequicksearchbox") && Build.VERSION.SDK_INT >= 30 && Intrinsics.areEqual(zzekpVar.zzb(), "AssistantMediaPlayer: AMP-auto-session-identifier")) ? false : true;
    }

    public final Flow zza() {
        return this.zzc;
    }
}
