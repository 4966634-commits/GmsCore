package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.sports.record.vo2max.Vo2MaxService;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/cpo;", "Lcom/oplus/aiunit/vision/up4$a;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class cpo implements up4.a {

    @NotNull
    public static final cpo i = new cpo();

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Context contextA = jf8.a();
            Intent intent = new Intent(contextA, (Class<?>) Vo2MaxService.class);
            intent.setPackage(contextA.getPackageName());
            intent.putExtra("VO2MAX_SERVICE_COMMAND", "command_device_connected");
            intent.putExtra("device_mac", node.getNodeId());
            contextA.startService(intent);
        } catch (Exception unused) {
            f2b.o("Vo2MaxNodeListener", "start service exception");
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }
}
