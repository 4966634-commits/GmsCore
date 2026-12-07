package com.heytap.databaseengine.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class UserBoundDevice implements Parcelable {
    public static final Parcelable.Creator<UserBoundDevice> CREATOR = new Parcelable.Creator<UserBoundDevice>() { // from class: com.heytap.databaseengine.model.UserBoundDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserBoundDevice createFromParcel(Parcel parcel) {
            return new UserBoundDevice(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserBoundDevice[] newArray(int i) {
            return new UserBoundDevice[i];
        }
    };
    private String androidVersion;
    private String appTerminalId;
    private String basebandVersion;
    private long bindTime;
    private String bluetoothAddress;
    private String boardId;
    private long createTime;
    private String deviceMarketName;
    private String deviceName;
    private String deviceUniqueId;
    private String eid;
    private String guid;
    private String kernelVersion;
    private String model;
    private String nodeId;
    private String operator;
    private String osVersion;
    private String otaVersion;
    private String projectId;
    private String rm;
    private String rom;
    private String serialNumber;
    private String skuMarketName;
    private String ssoid;
    private String vaid;
    private String versionNumber;
    private String wirelessLanAddress;

    public UserBoundDevice() {
    }

    public static Parcelable.Creator<UserBoundDevice> getCREATOR() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAndroidVersion() {
        return this.androidVersion;
    }

    public String getAppTerminalId() {
        return this.appTerminalId;
    }

    public String getBasebandVersion() {
        return this.basebandVersion;
    }

    public long getBindTime() {
        return this.bindTime;
    }

    public String getBluetoothAddress() {
        return this.bluetoothAddress;
    }

    public String getBoardId() {
        return this.boardId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDeviceMarketName() {
        return this.deviceMarketName;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public String getEid() {
        return this.eid;
    }

    public String getGuid() {
        return this.guid;
    }

    public String getKernelVersion() {
        return this.kernelVersion;
    }

    public String getModel() {
        return this.model;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getOtaVersion() {
        return this.otaVersion;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getRm() {
        return this.rm;
    }

    public String getRom() {
        return this.rom;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public String getSkuMarketName() {
        return this.skuMarketName;
    }

    public String getSsoid() {
        return this.ssoid;
    }

    public String getVaid() {
        return this.vaid;
    }

    public String getVersionNumber() {
        return this.versionNumber;
    }

    public String getWirelessLanAddress() {
        return this.wirelessLanAddress;
    }

    public void setAndroidVersion(String str) {
        this.androidVersion = str;
    }

    public void setAppTerminalId(String str) {
        this.appTerminalId = str;
    }

    public void setBasebandVersion(String str) {
        this.basebandVersion = str;
    }

    public void setBindTime(long j) {
        this.bindTime = j;
    }

    public void setBluetoothAddress(String str) {
        this.bluetoothAddress = str;
    }

    public void setBoardId(String str) {
        this.boardId = str;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDeviceMarketName(String str) {
        this.deviceMarketName = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setEid(String str) {
        this.eid = str;
    }

    public void setGuid(String str) {
        this.guid = str;
    }

    public void setKernelVersion(String str) {
        this.kernelVersion = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNodeId(String str) {
        this.nodeId = str;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setOtaVersion(String str) {
        this.otaVersion = str;
    }

    public void setProjectId(String str) {
        this.projectId = str;
    }

    public void setRm(String str) {
        this.rm = str;
    }

    public void setRom(String str) {
        this.rom = str;
    }

    public void setSerialNumber(String str) {
        this.serialNumber = str;
    }

    public void setSkuMarketName(String str) {
        this.skuMarketName = str;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setVaid(String str) {
        this.vaid = str;
    }

    public void setVersionNumber(String str) {
        this.versionNumber = str;
    }

    public void setWirelessLanAddress(String str) {
        this.wirelessLanAddress = str;
    }

    public String toString() {
        return "UserBoundDevice{ssoid='" + this.ssoid + "', deviceUniqueId='" + this.deviceUniqueId + "', deviceName='" + this.deviceName + "', model='" + this.model + "', osVersion='" + this.osVersion + "', versionNumber='" + this.versionNumber + "', kernelVersion='" + this.kernelVersion + "', androidVersion='" + this.androidVersion + "', basebandVersion='" + this.basebandVersion + "', rom='" + this.rom + "', operator='" + this.operator + "', rm='" + this.rm + "', eid='" + this.eid + "', serialNumber='" + this.serialNumber + "', wirelessLanAddress='" + this.wirelessLanAddress + "', bluetoothAddress='" + this.bluetoothAddress + "', nodeId='" + this.nodeId + "', projectId='" + this.projectId + "', boardId='" + this.boardId + "', deviceMarketName='" + this.deviceMarketName + "', skuMarketName='" + this.skuMarketName + "', vaid='" + this.vaid + "', otaVersion='" + this.otaVersion + "', appTerminalId='" + this.appTerminalId + "', bindTime=" + this.bindTime + ", createTime=" + this.createTime + ", guid=" + this.guid + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ssoid);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.deviceName);
        parcel.writeString(this.model);
        parcel.writeString(this.osVersion);
        parcel.writeString(this.versionNumber);
        parcel.writeString(this.kernelVersion);
        parcel.writeString(this.androidVersion);
        parcel.writeString(this.basebandVersion);
        parcel.writeString(this.rom);
        parcel.writeString(this.operator);
        parcel.writeString(this.rm);
        parcel.writeString(this.serialNumber);
        parcel.writeString(this.wirelessLanAddress);
        parcel.writeString(this.bluetoothAddress);
        parcel.writeString(this.nodeId);
        parcel.writeString(this.projectId);
        parcel.writeString(this.boardId);
        parcel.writeString(this.deviceMarketName);
        parcel.writeString(this.skuMarketName);
        parcel.writeString(this.vaid);
        parcel.writeString(this.otaVersion);
        parcel.writeString(this.appTerminalId);
        parcel.writeLong(this.bindTime);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.guid);
        parcel.writeString(this.eid);
    }

    public UserBoundDevice(Parcel parcel) {
        this.ssoid = parcel.readString();
        this.deviceUniqueId = parcel.readString();
        this.deviceName = parcel.readString();
        this.model = parcel.readString();
        this.osVersion = parcel.readString();
        this.versionNumber = parcel.readString();
        this.kernelVersion = parcel.readString();
        this.androidVersion = parcel.readString();
        this.basebandVersion = parcel.readString();
        this.rom = parcel.readString();
        this.operator = parcel.readString();
        this.rm = parcel.readString();
        this.serialNumber = parcel.readString();
        this.wirelessLanAddress = parcel.readString();
        this.bluetoothAddress = parcel.readString();
        this.nodeId = parcel.readString();
        this.projectId = parcel.readString();
        this.boardId = parcel.readString();
        this.deviceMarketName = parcel.readString();
        this.skuMarketName = parcel.readString();
        this.vaid = parcel.readString();
        this.otaVersion = parcel.readString();
        this.appTerminalId = parcel.readString();
        this.bindTime = parcel.readLong();
        this.createTime = parcel.readLong();
        this.guid = parcel.readString();
        this.eid = parcel.readString();
    }
}
