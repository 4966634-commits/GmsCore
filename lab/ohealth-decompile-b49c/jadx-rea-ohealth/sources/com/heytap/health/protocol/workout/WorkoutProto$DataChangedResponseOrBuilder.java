package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$DataChangedResponseOrBuilder extends MessageLiteOrBuilder {
    int getErrorCode();

    String getExtra();

    ByteString getExtraBytes();
}
