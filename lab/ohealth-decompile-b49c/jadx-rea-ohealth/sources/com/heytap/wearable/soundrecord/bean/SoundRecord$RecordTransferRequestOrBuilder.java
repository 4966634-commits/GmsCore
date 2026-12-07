package com.heytap.wearable.soundrecord.bean;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes7.dex */
public interface SoundRecord$RecordTransferRequestOrBuilder extends MessageLiteOrBuilder {
    long getFileId();

    String getFileName();

    ByteString getFileNameBytes();
}
