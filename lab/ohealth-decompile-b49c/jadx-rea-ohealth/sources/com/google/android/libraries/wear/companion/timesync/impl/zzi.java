package com.google.android.libraries.wear.companion.timesync.impl;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

@SuppressLint({"RestrictedApi"})
@OpenForTesting
/* loaded from: classes4.dex */
public final class zzi implements NodeClient.NodeListener {
    private final zzhwh zza;
    private final NodeClient zzb;
    private final CoroutineDispatcher zzc;
    private final zzdrl zzd;

    public zzi(zzhwh timeSyncManager, NodeClient nodeClient, zzdrl featureFlags, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(timeSyncManager, "timeSyncManager");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = timeSyncManager;
        this.zzb = nodeClient;
        this.zzd = featureFlags;
        this.zzc = mainCoroutineDispatcher;
    }

    @Override // com.google.android.gms.wearable.NodeClient.NodeListener, com.google.android.gms.wearable.zzt
    @Deprecated(message = "Deprecated in NodeListener")
    public final void onPeerConnected(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String str = zzj.zza;
        if (Log.isLoggable(str, 4)) {
            String id = node.getId();
            StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 66);
            sb.append("onPeerConnected: send RPC to node ");
            sb.append(id);
            sb.append(" if time or timezone has changed");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzh(this, node, null), 3, null);
    }

    @Override // com.google.android.gms.wearable.NodeClient.NodeListener, com.google.android.gms.wearable.zzt
    @Deprecated(message = "Deprecated in NodeListener")
    public final void onPeerDisconnected(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }
}
