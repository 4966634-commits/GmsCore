package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$DeviceInfoRequesterDataOrBuilder extends MessageLiteOrBuilder {
    String getBTVersion();

    ByteString getBTVersionBytes();

    int getColorOsVersion();

    String getDeviceBtMac();

    ByteString getDeviceBtMacBytes();

    String getDeviceImei();

    ByteString getDeviceImeiBytes();

    String getDeviceModel();

    ByteString getDeviceModelBytes();

    String getDeviceName();

    ByteString getDeviceNameBytes();

    String getDeviceNode();

    ByteString getDeviceNodeBytes();

    String getDeviceOpensourceVersion();

    ByteString getDeviceOpensourceVersionBytes();

    String getDevicePhoneNumber();

    ByteString getDevicePhoneNumberBytes();

    String getDeviceSn();

    ByteString getDeviceSnBytes();

    String getDeviceSoftVersion();

    ByteString getDeviceSoftVersionBytes();

    int getDeviceType();

    String getDeviceVersion();

    ByteString getDeviceVersionBytes();

    int getLinkagePhone();
}
