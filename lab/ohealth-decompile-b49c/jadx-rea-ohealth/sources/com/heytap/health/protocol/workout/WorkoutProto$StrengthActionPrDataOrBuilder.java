package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$StrengthActionPrDataOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$StrengthActionPrRecord getRecords(int i);

    int getRecordsCount();

    List<WorkoutProto$StrengthActionPrRecord> getRecordsList();
}
