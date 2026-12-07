package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class NodeClient extends b<Wearable.WearableOptions> {

    @NonNull
    public static final String ACTION_NODE_MIGRATED = "com.google.android.gms.wearable.NODE_MIGRATED";

    @zzv
    @Deprecated
    public interface NodeListener extends zzt {
        @Override // com.google.android.gms.wearable.zzt
        @zzv
        @Deprecated
        void onPeerConnected(@NonNull Node node);

        @Override // com.google.android.gms.wearable.zzt
        @zzv
        @Deprecated
        void onPeerDisconnected(@NonNull Node node);
    }

    @zzv
    @Deprecated
    public interface OnConnectedNodesListener extends zzs {
        @Override // com.google.android.gms.wearable.zzs
        @zzv
        @Deprecated
        void onConnectedNodes(@NonNull List<Node> list);
    }

    public interface OnNodeMigratedListener {
        void onNodeMigrated(@NonNull String str, @NonNull DataItemBuffer dataItemBuffer);
    }

    public NodeClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    @Deprecated
    public abstract nkm<Void> addConnectedNodesListener(@NonNull OnConnectedNodesListener onConnectedNodesListener);

    @NonNull
    @zzv
    @Deprecated
    public abstract nkm<Void> addListener(@NonNull NodeListener nodeListener);

    @NonNull
    public abstract nkm<String> getCompanionPackageForNode(@NonNull String str);

    @NonNull
    public abstract nkm<List<Node>> getConnectedNodes();

    @NonNull
    public abstract nkm<Node> getLocalNode();

    @NonNull
    public abstract nkm<String> getNodeId(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> isNodeActiveNetworkMetered(@NonNull String str);

    @NonNull
    @zzv
    @Deprecated
    public abstract nkm<Boolean> removeConnectedNodesListener(@NonNull OnConnectedNodesListener onConnectedNodesListener);

    @NonNull
    @zzv
    @Deprecated
    public abstract nkm<Boolean> removeListener(@NonNull NodeListener nodeListener);

    public NodeClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
