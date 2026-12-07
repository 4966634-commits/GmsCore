package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProto$SleepStatisticsDataOrBuilder extends MessageLiteOrBuilder {
    FitnessProto$SleepStatisticsDetailData getData(int i);

    int getDataCount();

    List<FitnessProto$SleepStatisticsDetailData> getDataList();

    int getIndex();
}
