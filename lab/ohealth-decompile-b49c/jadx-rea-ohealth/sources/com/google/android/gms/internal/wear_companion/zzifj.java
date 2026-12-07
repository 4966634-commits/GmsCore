package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.common.base.Optional;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzifj {
    final /* synthetic */ zziic zza;
    private final zzhyr zzb;

    public zzifj(zziic zziicVar, zzhyr watchFaceFavoriteInfo) {
        Intrinsics.checkNotNullParameter(watchFaceFavoriteInfo, "watchFaceFavoriteInfo");
        this.zza = zziicVar;
        this.zzb = watchFaceFavoriteInfo;
    }

    public final LiveWatchFaceEditor zza(zziff watchFace) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        zziic zziicVar = this.zza;
        zzhyr zzhyrVar = this.zzb;
        Optional optionalZzd = zzhyrVar.zzd();
        Optional optionalZzc = zzhyrVar.zzc();
        String str = zziicVar.zzf;
        zzidf zzidfVar = zziicVar.zzR;
        CoroutineDispatcher coroutineDispatcher = zziicVar.zzh;
        Resources resources = zziicVar.zzt;
        Intrinsics.checkNotNullExpressionValue(resources, "access$getResources$p(...)");
        List list = zziicVar.zzw;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("complicationProviders");
            list = null;
        }
        return new zzieq(watchFace, optionalZzd, optionalZzc, str, zzidfVar, coroutineDispatcher, resources, list, zziicVar.zzV, zziicVar.zzb(), zziicVar.zzn, zziicVar.zzr);
    }
}
