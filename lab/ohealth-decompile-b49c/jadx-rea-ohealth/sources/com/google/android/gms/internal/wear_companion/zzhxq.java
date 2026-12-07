package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.NodeClient;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzhxq implements zzdsr {
    private final NodeClient zza;
    private final com.google.android.libraries.wear.companion.watch.impl.zzbr zzb;
    private final zzdbp zzc;
    private final CoroutineScope zzd;
    private Job zze;

    public zzhxq(CoroutineDispatcher mainDispatcher, NodeClient nodeClient, com.google.android.libraries.wear.companion.watch.impl.zzbr watchApiImpl) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(watchApiImpl, "watchApiImpl");
        this.zza = nodeClient;
        this.zzb = watchApiImpl;
        this.zzc = zzdsm.zza().zzb("[WatchStartupListener]:".concat(String.valueOf(zzdtv.zza.zza())));
        this.zzd = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    public static /* synthetic */ void zzd(zzhxq zzhxqVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zzhxqVar.zzc.zzg(zzhxl.zza);
        Job job = zzhxqVar.zze;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        zzhxqVar.zze = BuildersKt__Builders_commonKt.launch$default(zzhxqVar.zzd, null, null, new zzhxp(zzhxqVar, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzhxo(this, null), 3, null);
        this.zza.addConnectedNodesListener(new NodeClient.OnConnectedNodesListener() { // from class: com.google.android.gms.internal.wear_companion.zzhxm
            @Override // com.google.android.gms.wearable.NodeClient.OnConnectedNodesListener, com.google.android.gms.wearable.zzs
            public final /* synthetic */ void onConnectedNodes(List list) {
                zzhxq.zzd(this.zza, list);
            }
        });
    }
}
