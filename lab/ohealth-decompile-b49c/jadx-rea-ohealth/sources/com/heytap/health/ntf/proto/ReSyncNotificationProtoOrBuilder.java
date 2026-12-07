package com.heytap.health.ntf.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface ReSyncNotificationProtoOrBuilder extends MessageLiteOrBuilder {
    SimpleNotificationProto getDismiss(int i);

    int getDismissCount();

    List<SimpleNotificationProto> getDismissList();

    SimpleNotificationProto getHave(int i);

    int getHaveCount();

    List<SimpleNotificationProto> getHaveList();
}
