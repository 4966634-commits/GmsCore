package com.heytap.health.bandface.data;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes8.dex */
public interface BandFace$watchfaceOrBuilder extends MessageLiteOrBuilder {
    BandFace$city getCity();

    String getFileName();

    ByteString getFileNameBytes();

    int getType();

    int getVersion();

    BandFace$visual getVisual();

    String getWatchDialId();

    ByteString getWatchDialIdBytes();

    boolean hasCity();

    boolean hasVisual();
}
