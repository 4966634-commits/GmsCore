package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public interface NodeApi {

    @Deprecated
    public interface GetConnectedNodesResult extends p2h {
        @NonNull
        List<Node> getNodes();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Deprecated
    public interface GetLocalNodeResult extends p2h {
        @NonNull
        Node getNode();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @NonNull
    hbe<GetConnectedNodesResult> getConnectedNodes(@NonNull c cVar);

    @NonNull
    hbe<GetLocalNodeResult> getLocalNode(@NonNull c cVar);
}
