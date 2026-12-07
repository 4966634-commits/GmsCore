package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.heytap.health.ntf.proto.NotificationStyleProto;

/* loaded from: classes10.dex */
public interface NotificationStyleProtoOrBuilder extends MessageLiteOrBuilder {
    BigPictureStyleProto getBigPictureStyle();

    BigTextStyleProto getBigTextStyle();

    CustomStyleProto getCustom();

    NotificationStyleProto.DataCase getDataCase();

    InboxStyleProto getInboxStyle();

    MessagingStyleProto getMessagingStyle();

    RedPackageStyleProto getRedPackage();

    SeedingCardStyleProto getSeedingCard();

    StandardStyleProto getStandardStyle();

    String getStyleType();

    ByteString getStyleTypeBytes();

    VerifyCodeStyleProto getVerifyCode();

    boolean hasBigPictureStyle();

    boolean hasBigTextStyle();

    boolean hasCustom();

    boolean hasInboxStyle();

    boolean hasMessagingStyle();

    boolean hasRedPackage();

    boolean hasSeedingCard();

    boolean hasStandardStyle();

    boolean hasVerifyCode();
}
