package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$SportRecordForIWatchOrBuilder extends MessageLiteOrBuilder {
    FitnessProtoV2$SportRecordDetailData getDetailData();

    FitnessProtoV2$SportRecordGpsData getGpsData();

    FitnessProto$SportRecordReport getReport();

    boolean hasDetailData();

    boolean hasGpsData();

    boolean hasReport();
}
