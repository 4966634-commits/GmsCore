package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class UserDeviceListQueryRsp {

    @SerializedName("appTerminalId")
    private String appTerminalId;

    @SerializedName("bindingTime")
    private long bindingTime;

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String deviceName;

    @SerializedName("deviceSn")
    private String deviceSn;

    @SerializedName("deviceType")
    private String deviceType;

    @SerializedName("deviceUniqueId")
    private String deviceUniqueId;

    @SerializedName("firmwareVersion")
    private String firmwareVersion;

    @SerializedName("hardwareVersion")
    private String hardwareVersion;

    @SerializedName(IDeviceEvent.FLAG_MAC)
    private String mac;

    @SerializedName(DBTableConstants.BloodPressure.MANUFACTURER)
    private String manufacturer;

    @SerializedName("model")
    private String model;

    public String toString() {
        return "UserDeviceListQueryRsp{deviceName='" + this.deviceName + "', deviceType='" + this.deviceType + "', deviceUniqueId='" + this.deviceUniqueId + "', firmwareVersion='" + this.firmwareVersion + "', hardwareVersion='" + this.hardwareVersion + "', manufacturer='" + this.manufacturer + "', model='" + this.model + "', deviceSn='" + this.deviceSn + "', mac='" + this.mac + "', appTerminalId='" + this.appTerminalId + "', bindingTime=" + this.bindingTime + AbstractJsonLexerKt.END_OBJ;
    }
}
