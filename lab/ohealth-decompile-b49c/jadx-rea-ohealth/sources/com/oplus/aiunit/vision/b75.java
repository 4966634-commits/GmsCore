package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;

/* loaded from: classes10.dex */
public class b75 {
    public static UserDeviceInfo a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        UserDeviceInfo userDeviceInfo = new UserDeviceInfo();
        userDeviceInfo.setDeviceName(dMProto$ConnectDeviceInfo.getDeviceName());
        userDeviceInfo.setDeviceType(dMProto$ConnectDeviceInfo.getDeviceType());
        userDeviceInfo.setDeviceUniqueId(dMProto$ConnectDeviceInfo.getDeviceBtMac());
        userDeviceInfo.setDeviceSn(dMProto$ConnectDeviceInfo.getDeviceSn());
        userDeviceInfo.setFirmwareVersion(dMProto$ConnectDeviceInfo.getDeviceSoftVersion());
        userDeviceInfo.setHardwareVersion(dMProto$ConnectDeviceInfo.getDeviceSoftVersion());
        userDeviceInfo.setMac(dMProto$ConnectDeviceInfo.getDeviceBtMac());
        userDeviceInfo.setModel(dMProto$ConnectDeviceInfo.getDeviceModel());
        userDeviceInfo.setSkuCode(dMProto$ConnectDeviceInfo.getDeviceSku());
        userDeviceInfo.setManufacturer(dMProto$ConnectDeviceInfo.getManufacturer());
        userDeviceInfo.setBleMac(dMProto$ConnectDeviceInfo.getDeviceBleMac());
        userDeviceInfo.setDeviceOsVersion(dMProto$ConnectDeviceInfo.getOsVersion());
        return userDeviceInfo;
    }
}
