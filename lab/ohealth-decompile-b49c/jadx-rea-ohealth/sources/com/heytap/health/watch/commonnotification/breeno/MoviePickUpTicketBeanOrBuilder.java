package com.heytap.health.watch.commonnotification.breeno;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes2.dex */
public interface MoviePickUpTicketBeanOrBuilder extends MessageLiteOrBuilder {
    String getDateTime();

    ByteString getDateTimeBytes();

    String getMovieName();

    ByteString getMovieNameBytes();

    String getPickCode();

    ByteString getPickCodeBytes();

    String getVerification();

    ByteString getVerificationBytes();
}
