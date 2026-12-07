package com.heytap.health.watch.watchapp.proto;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes2.dex */
public interface WatchAppProto$MsgBodyOrBuilder extends MessageLiteOrBuilder {
    WatchAppProto$ActiveAppStatusListInfo getActiveAppListInfo();

    WatchAppProto$AppChangeEvent getAppChangeEvent();

    WatchAppProto$ActiveAppStatusInfo getAppInstallStatusInfo();

    WatchAppProto$AppListInfo getAppListInfo();

    WatchAppProto$InstallCheckRequest getCheckRequest();

    WatchAppProto$InstallCheckResult getCheckResult();

    WatchAppProto$DownloadNewApp getDownloadNewApp();

    WatchAppProto$DownloadSpecialApp getDownloadSpecialApp();

    WatchAppProto$PrivacyAgreement getPrivacyAgreement();

    WatchAppProto$UpdateAppInfo getUpdateAppInfo();

    WatchAppProto$WatchDeviceInfo getWatchDeviceInfo();

    boolean hasActiveAppListInfo();

    boolean hasAppChangeEvent();

    boolean hasAppInstallStatusInfo();

    boolean hasAppListInfo();

    boolean hasCheckRequest();

    boolean hasCheckResult();

    boolean hasDownloadNewApp();

    boolean hasDownloadSpecialApp();

    boolean hasPrivacyAgreement();

    boolean hasUpdateAppInfo();

    boolean hasWatchDeviceInfo();
}
