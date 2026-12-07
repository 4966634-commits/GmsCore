package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataClient;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.tfd;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzbkq implements zzbjj {
    public static final zzbkk zza = new zzbkk(null);
    private static final String zzd;
    private final DataClient zzb;
    private final zzbjd zzc;

    static {
        String strZzb = zzbne.zzb("LiveListenerData");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzbkq(DataClient dataClient, zzbjd dataClientReader) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        this.zzb = dataClient;
        this.zzc = dataClientReader;
    }

    private final nkm zzl(String str, final String str2, zzbir zzbirVar, boolean z) {
        nkm<Void> nkmVarD = this.zzb.addListener(zzbirVar.zzR(), zzbiz.zza.zza(str, str2), z ? 1 : 0).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzbkm
            @Override // com.oplus.aiunit.vision.tfd
            public final /* synthetic */ void onFailure(Exception exc) {
                zzbkq.zzm(str2, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(nkmVarD, "addOnFailureListener(...)");
        return nkmVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzm(String str, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        String str2 = zzd;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it = StringsKt.chunked("Unable to add listener for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next(), ex);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzn(String str, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        String str2 = zzd;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it = StringsKt.chunked("Unable to remove listener for path ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next(), ex);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zza(String node, String pathPrefix, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return zzl(node, pathPrefix, listener, true);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zzc(String node, String path, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return zzl(node, path, listener, false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final Flow zze(String node, String path) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        return FlowKt.callbackFlow(new zzbkp(this, node, path, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjj
    public final nkm zzf(String node, final String pathOrPrefix, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathOrPrefix, "pathOrPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        nkm<Boolean> nkmVarD = this.zzb.removeListener(listener.zzR()).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzbkl
            @Override // com.oplus.aiunit.vision.tfd
            public final /* synthetic */ void onFailure(Exception exc) {
                zzbkq.zzn(pathOrPrefix, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(nkmVarD, "addOnFailureListener(...)");
        return nkmVarD;
    }
}
