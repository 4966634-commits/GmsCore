package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface FitnessProto$ECGActivationPicResponseOrBuilder extends MessageLiteOrBuilder {
    int getErrorCode();

    String getFileName(int i);

    ByteString getFileNameBytes(int i);

    int getFileNameCount();

    List<String> getFileNameList();

    String getPicName();

    ByteString getPicNameBytes();
}
