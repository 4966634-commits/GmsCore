package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$ActivityDataV2OrBuilder extends MessageLiteOrBuilder {
    FitnessProto$ActivityItem getData(int i);

    int getDataCount();

    List<FitnessProto$ActivityItem> getDataList();

    int getEndTime();

    boolean getHasMore();

    int getStartTime();
}
