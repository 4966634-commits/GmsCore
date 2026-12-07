package com.heytap.wearable.lpa.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes7.dex */
public interface LPASyncProto$GetEsimInfoOrBuilder extends MessageLiteOrBuilder {
    int getDeviceBattery();

    String getDeviceImei();

    ByteString getDeviceImeiBytes();

    String getDeviceModel();

    ByteString getDeviceModelBytes();

    String getDeviceSn();

    ByteString getDeviceSnBytes();

    int getDeviceType();

    String getEsimEid();

    ByteString getEsimEidBytes();

    int getNetworkStatus();

    LPASyncProto$LPAProfile getProfileData(int i);

    int getProfileDataCount();

    List<LPASyncProto$LPAProfile> getProfileDataList();

    int getResultCode();
}
