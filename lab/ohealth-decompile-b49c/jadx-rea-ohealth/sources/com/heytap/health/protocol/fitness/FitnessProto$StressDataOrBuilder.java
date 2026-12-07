package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProto$StressDataOrBuilder extends MessageLiteOrBuilder {
    FitnessProto$StressItem getData(int i);

    int getDataCount();

    List<FitnessProto$StressItem> getDataList();

    int getIndex();

    int getStartTime();
}
