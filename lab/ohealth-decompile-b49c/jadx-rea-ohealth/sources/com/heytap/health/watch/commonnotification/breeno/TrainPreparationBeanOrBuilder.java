package com.heytap.health.watch.commonnotification.breeno;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes2.dex */
public interface TrainPreparationBeanOrBuilder extends MessageLiteOrBuilder {
    String getEndPlace();

    ByteString getEndPlaceBytes();

    String getStartPlace();

    ByteString getStartPlaceBytes();

    String getTakeOffDate();

    ByteString getTakeOffDateBytes();

    String getTakeOffTime();

    ByteString getTakeOffTimeBytes();

    String getTrainNumber();

    ByteString getTrainNumberBytes();
}
