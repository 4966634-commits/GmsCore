package com.oplus.pantaconnect.sdk.discovery.fusion;

import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.fusionservice.FusionPublishParams;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import com.oplus.pantaconnect.sdk.Wakeup;
import com.oplus.pantaconnect.sdk.WakeupKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"FUSION_PUBLISH_INTERVAL_HIGH", "", "FUSION_PUBLISH_INTERVAL_LOW", "FUSION_PUBLISH_INTERVAL_MEDIUM", "FUSION_PUBLISH_INTERVAL_ULTRA_HIGH", "toParams", "Lcom/oplus/pantaconnect/fusionservice/FusionPublishParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionPublishOptions;", "client", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", ServiceNodeBundleKeys.SERVICE_INFO, "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceInfo;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class FusionPublishOptionsKt {
    public static final int FUSION_PUBLISH_INTERVAL_HIGH = 100;
    public static final int FUSION_PUBLISH_INTERVAL_LOW = 1000;
    public static final int FUSION_PUBLISH_INTERVAL_MEDIUM = 250;
    public static final int FUSION_PUBLISH_INTERVAL_ULTRA_HIGH = 20;

    @NotNull
    public static final FusionPublishParams toParams(@NotNull FusionPublishOptions fusionPublishOptions, @NotNull InternalAgentClient internalAgentClient, @NotNull ServiceInfo serviceInfo) {
        Wakeup wakeup = fusionPublishOptions.getWakeup();
        FusionWakeupParams fusionWakeupParams = wakeup != null ? WakeupKt.toFusionWakeupParams(wakeup) : null;
        FusionPublishParams.Builder distance = FusionPublishParams.newBuilder().setClient(internalAgentClient).setServiceInfo(ServiceNodeKt.toParam(serviceInfo)).setDiscoveryStrategy(fusionPublishOptions.getDiscoveryStrategy()).setDurationMillis(fusionPublishOptions.getDurationMillis()).setInterval(fusionPublishOptions.getInterval()).setScreenOffDiscoverable(fusionPublishOptions.getScreenOffDiscoverable()).setIncludeDeviceName(fusionPublishOptions.getIncludeDeviceName()).setDistance(fusionPublishOptions.getDistance());
        if (fusionWakeupParams != null) {
            distance.setWakeup(fusionWakeupParams);
        }
        return distance.build();
    }
}
