package com.heytap.health.ntf.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface QuickReplyListProtoOrBuilder extends MessageLiteOrBuilder {
    QuickReplyItemProto getItems(int i);

    int getItemsCount();

    List<QuickReplyItemProto> getItemsList();

    long getVersion();
}
