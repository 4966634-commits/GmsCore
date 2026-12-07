package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;

/* loaded from: classes12.dex */
public interface FusionWakeupParamsOrBuilder extends MessageOrBuilder {
    ActivityConfig getActivityConfig();

    ActivityConfigOrBuilder getActivityConfigOrBuilder();

    BroadcastConfig getBroadcastConfig();

    BroadcastConfigOrBuilder getBroadcastConfigOrBuilder();

    FusionWakeupParams.ComponentConfigCase getComponentConfigCase();

    ContentProviderConfig getCpConfig();

    ContentProviderConfigOrBuilder getCpConfigOrBuilder();

    PullUpStrategyType getPullUpStrategy();

    int getPullUpStrategyValue();

    ServiceConfig getServiceConfig();

    ServiceConfigOrBuilder getServiceConfigOrBuilder();

    String getTraceId();

    ByteString getTraceIdBytes();

    boolean hasActivityConfig();

    boolean hasBroadcastConfig();

    boolean hasCpConfig();

    boolean hasServiceConfig();
}
