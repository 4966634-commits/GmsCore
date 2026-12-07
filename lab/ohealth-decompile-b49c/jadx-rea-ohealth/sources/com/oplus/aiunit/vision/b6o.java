package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/wearable/linkservice/sdk/Node;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/oplus/wearable/linkservice/sdk/Node;", "device_manager_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b6o {
    @NotNull
    public static final Node a(@NotNull UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "<this>");
        if (TextUtils.isEmpty(userDeviceInfo.getBleMac())) {
            Node nodeA = nvc.a(userDeviceInfo.getModel(), userDeviceInfo.getDeviceUniqueId(), null);
            Intrinsics.checkNotNull(nodeA);
            return nodeA;
        }
        Node nodeA2 = nvc.a(userDeviceInfo.getModel(), userDeviceInfo.getDeviceUniqueId(), userDeviceInfo.getBleMac());
        Intrinsics.checkNotNull(nodeA2);
        return nodeA2;
    }
}
