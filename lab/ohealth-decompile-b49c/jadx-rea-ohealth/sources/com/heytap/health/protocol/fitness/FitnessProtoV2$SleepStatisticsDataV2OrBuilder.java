package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$SleepStatisticsDataV2OrBuilder extends MessageLiteOrBuilder {
    FitnessProto$SleepStatisticsDetailData getData(int i);

    int getDataCount();

    List<FitnessProto$SleepStatisticsDetailData> getDataList();

    int getEndTime();

    boolean getHasMore();

    int getStartTime();
}
