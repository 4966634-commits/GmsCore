package com.heytap.health.protocol.dm;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface DMProto$DeviceAppListOrBuilder extends MessageLiteOrBuilder {
    DMProto$AppItemData getData(int i);

    int getDataCount();

    List<DMProto$AppItemData> getDataList();
}
