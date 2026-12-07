package com.heytap.health.ntf.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface DismissNotificationProtoOrBuilder extends MessageLiteOrBuilder {
    boolean getIsRemoveAll();

    SimpleNotificationProto getNtfs(int i);

    int getNtfsCount();

    List<SimpleNotificationProto> getNtfsList();
}
