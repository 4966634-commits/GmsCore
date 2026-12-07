package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzbkv implements zzbjj {
    private final zzbin zza;
    private final zzbjd zzb;

    public zzbkv(zzbin listenerDispatcher, zzbjd dataClientReader) {
        Intrinsics.checkNotNullParameter(listenerDispatcher, "listenerDispatcher");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        this.zza = listenerDispatcher;
        this.zzb = dataClientReader;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zza(String node, String pathPrefix, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zza.zza(node, pathPrefix, listener);
        nkm nkmVarF = mmm.f(null);
        Intrinsics.checkNotNullExpressionValue(nkmVarF, "forResult(...)");
        return nkmVarF;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zzc(String node, String path, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zza.zzb(node, path, listener);
        nkm nkmVarF = mmm.f(null);
        Intrinsics.checkNotNullExpressionValue(nkmVarF, "forResult(...)");
        return nkmVarF;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final Flow zze(String node, String path) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        return FlowKt.callbackFlow(new zzbku(this, node, path, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zzf(String node, String pathOrPrefix, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathOrPrefix, "pathOrPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        zzbin zzbinVar = this.zza;
        nkm nkmVarF = mmm.f(Boolean.valueOf(zzbinVar.zzc(node, pathOrPrefix, listener) | zzbinVar.zzd(node, pathOrPrefix, listener)));
        Intrinsics.checkNotNullExpressionValue(nkmVarF, "forResult(...)");
        return nkmVarF;
    }
}
