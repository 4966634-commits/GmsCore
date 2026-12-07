package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProto$AFibDataOrBuilder extends MessageLiteOrBuilder {
    FitnessProto$AFibItem getData(int i);

    int getDataCount();

    List<FitnessProto$AFibItem> getDataList();

    int getIndex();

    int getStartTime();
}
