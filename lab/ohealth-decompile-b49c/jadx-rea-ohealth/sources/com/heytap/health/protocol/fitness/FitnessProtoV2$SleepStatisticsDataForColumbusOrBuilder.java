package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$SleepStatisticsDataForColumbusOrBuilder extends MessageLiteOrBuilder {
    FitnessProtoV2$SleepStatisticsItemDataV2 getData(int i);

    int getDataCount();

    List<FitnessProtoV2$SleepStatisticsItemDataV2> getDataList();

    int getEndTime();

    boolean getHasMore();

    int getStartTime();
}
