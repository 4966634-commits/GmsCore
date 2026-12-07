package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$MedalBeanOrBuilder extends MessageLiteOrBuilder {
    int getBreakRecordTimes();

    String getCode();

    ByteString getCodeBytes();

    int getDisplay();

    int getLogicStatus();

    String getMedalResUrl();

    ByteString getMedalResUrlBytes();

    String getName();

    ByteString getNameBytes();

    int getObtainStatus();

    int getObtainTime();

    int getRecordDuration();

    String getRemark();

    ByteString getRemarkBytes();

    String getTarget();

    ByteString getTargetBytes();

    String getTypeCode();

    ByteString getTypeCodeBytes();
}
