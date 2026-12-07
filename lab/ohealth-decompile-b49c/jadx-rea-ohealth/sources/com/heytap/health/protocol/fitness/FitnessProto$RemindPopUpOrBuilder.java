package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;
import com.heytap.health.protocol.fitness.FitnessProto$RemindPopUp;

/* loaded from: classes11.dex */
public interface FitnessProto$RemindPopUpOrBuilder extends MessageLiteOrBuilder {
    int getBedTime();

    FitnessProto$RemindPopUp.PopUpType getPopUpType();

    int getPopUpTypeValue();

    int getWakeUpTime();
}
