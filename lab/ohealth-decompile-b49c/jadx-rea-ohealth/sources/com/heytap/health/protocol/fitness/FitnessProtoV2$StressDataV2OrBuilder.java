package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$StressDataV2OrBuilder extends MessageLiteOrBuilder {
    FitnessProto$StressItem getData(int i);

    int getDataCount();

    List<FitnessProto$StressItem> getDataList();

    int getEndTime();

    boolean getHasMore();

    int getStartTime();
}
