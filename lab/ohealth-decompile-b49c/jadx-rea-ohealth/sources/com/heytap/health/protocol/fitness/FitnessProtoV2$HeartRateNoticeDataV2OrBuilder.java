package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$HeartRateNoticeDataV2OrBuilder extends MessageLiteOrBuilder {
    FitnessProto$HeartRateContent getData(int i);

    int getDataCount();

    List<FitnessProto$HeartRateContent> getDataList();

    int getEndTime();

    boolean getHasMore();

    int getStartTime();
}
