package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder;
import com.oplus.pantaconnect.agents.StrategyType;

/* loaded from: classes12.dex */
public interface FusionPublishParamsOrBuilder extends MessageOrBuilder {
    InternalAgentClient getClient();

    InternalAgentClientOrBuilder getClientOrBuilder();

    StrategyType getDiscoveryStrategy();

    int getDiscoveryStrategyValue();

    long getDistance();

    long getDurationMillis();

    boolean getIncludeDeviceName();

    int getInterval();

    boolean getScreenOffDiscoverable();

    ServiceInfoParams getServiceInfo();

    ServiceInfoParamsOrBuilder getServiceInfoOrBuilder();

    FusionWakeupParams getWakeup();

    FusionWakeupParamsOrBuilder getWakeupOrBuilder();

    boolean hasClient();

    boolean hasServiceInfo();

    boolean hasWakeup();
}
