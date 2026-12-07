package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder;
import com.oplus.pantaconnect.agents.StrategyType;

/* loaded from: classes12.dex */
public interface FusionDiscoveryParamsOrBuilder extends MessageOrBuilder {
    boolean getAcceptStickyResult();

    ScanCallbackTypeParams getCallbackType();

    int getCallbackTypeValue();

    InternalAgentClient getClient();

    InternalAgentClientOrBuilder getClientOrBuilder();

    DiscoveryFilterParams getDiscoveryFilter();

    DiscoveryFilterParamsOrBuilder getDiscoveryFilterOrBuilder();

    StrategyType getDiscoveryStrategy();

    int getDiscoveryStrategyValue();

    long getDurationMillis();

    int getInterval();

    int getMinRssi();

    boolean getScreenOffDiscoverable();

    long getStickyTTL();

    FusionWakeupParams getWakeup();

    FusionWakeupParamsOrBuilder getWakeupOrBuilder();

    boolean hasCallbackType();

    boolean hasClient();

    boolean hasDiscoveryFilter();

    boolean hasMinRssi();

    boolean hasWakeup();
}
