package com.heytap.health.devicemanager.processor.bean;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.ExtraInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.z5o;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.io.Serializable;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class UserDeviceInfo implements Comparable<UserDeviceInfo>, Parcelable, Serializable, Cloneable {
    public static final int BATTERY_NULL = -1;
    public static final int CLOUD_BINDSECONDARY = 1;
    public static final int CLOUD_ROLE_NONE = -1;
    public static final int CLOUD_ROLE_PRIMARY = 0;
    public static final int CLOUD_ROLE_SECONDARY = 1;
    public static final Parcelable.Creator<UserDeviceInfo> CREATOR = new a();
    public static final int DEVICE_DISCONNECTED = 103;
    public static final int DEVICE_LINKED = 102;
    public static final int DEVICE_LINKED_BALANCE = 105;
    public static final int DEVICE_LINKED_BLE = 104;
    public static final int DEVICE_LINKING = 101;
    public static final int DEVICE_UNLINK = 100;
    private static final int STATE_MAKE = 1000;
    public static final int STATE_UNKNOWN = 0;
    public static final String TAG = "UserDeviceInfo";
    public static final int WEAROS_CONNECT_BLUETOOTH = 2000;
    public static final int WEAROS_CONNECT_CLOUD = 3000;
    public static final int WEAROS_DISCONNECT = 1000;

    @SerializedName("appTerminalId")
    private String appTerminalId;

    @SerializedName("bindSecondary")
    private int bindSecondary;

    @SerializedName("bindingTime")
    private long bindingTime;

    @SerializedName("microMac")
    private String bleMac;

    @SerializedName("bleSecretMetadata")
    private String bleSecretMetadata;

    @SerializedName("boardId")
    private String boardId;

    @SerializedName("capacityPercent")
    private int capacityPercent;

    @SerializedName("chargeStatus")
    private int chargeStatus;
    private boolean clickable;

    @SerializedName("connectionState")
    private int connectionState;

    @SerializedName("deviceIcon")
    private Bitmap deviceIcon;

    @SerializedName("deviceIconPath")
    private String deviceIconPath;

    @SerializedName("deviceManageIdImage")
    private String deviceManageIdImage;

    @SerializedName("deviceMarketName")
    private String deviceMarketName;

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String deviceName;

    @SerializedName("deviceOsVersion")
    private String deviceOsVersion;

    @SerializedName("deviceSn")
    private String deviceSn;

    @SerializedName("deviceType")
    private int deviceType;

    @SerializedName("deviceUniqueId")
    private String deviceUniqueId;

    @SerializedName("firmwareVersion")
    private String firmwareVersion;

    @SerializedName(DBTableConstants.UserBoundDeviceTable.guid)
    private String guid;

    @SerializedName("hardwareVersion")
    private String hardwareVersion;

    @SerializedName(DBTableConstants.UserBoundDeviceTable.IMEI)
    private String imei;
    private boolean isShowRedDot;

    @SerializedName("iwatchKey")
    private String iwatchKey;

    @SerializedName("iwatchRandom")
    private String iwatchRandom;

    @SerializedName(IDeviceEvent.FLAG_MAC)
    private String mac;

    @SerializedName(DBTableConstants.BloodPressure.MANUFACTURER)
    private String manufacturer;

    @SerializedName("marketMode")
    private int marketMode;

    @SerializedName("marketModeTimestamp")
    private long marketModeTimestamp;

    @SerializedName("model")
    private String model;

    @SerializedName("nodeId")
    private String nodeId;

    @SerializedName("otaVersion")
    private String otaVersion;

    @SerializedName("pictureIdImage")
    private String pictureIdImage;

    @SerializedName("projectId")
    private String projectId;

    @SerializedName("region")
    private String region;

    @SerializedName("secondary")
    private int secondary;

    @SerializedName("sku")
    private String sku;

    @SerializedName("skuCode")
    private String skuCode;

    @SerializedName("skuMarketName")
    private String skuMarketName;

    @SerializedName("subDeviceType")
    private int subDeviceType;

    @SerializedName("virtualAccountData")
    private VirtualAccountData virtualAccountData;

    public class a implements Parcelable.Creator<UserDeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserDeviceInfo createFromParcel(Parcel parcel) {
            return new UserDeviceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserDeviceInfo[] newArray(int i) {
            return new UserDeviceInfo[i];
        }
    }

    public UserDeviceInfo(Parcel parcel) {
        this.secondary = -1;
        this.capacityPercent = -1;
        this.clickable = true;
        this.deviceName = parcel.readString();
        this.deviceIcon = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.deviceIconPath = parcel.readString();
        this.deviceType = parcel.readInt();
        this.deviceUniqueId = parcel.readString();
        this.firmwareVersion = parcel.readString();
        this.hardwareVersion = parcel.readString();
        this.otaVersion = parcel.readString();
        this.manufacturer = parcel.readString();
        this.model = parcel.readString();
        this.deviceSn = parcel.readString();
        this.imei = parcel.readString();
        this.mac = parcel.readString();
        this.bleMac = parcel.readString();
        this.bleSecretMetadata = parcel.readString();
        this.appTerminalId = parcel.readString();
        this.bindingTime = parcel.readLong();
        this.sku = parcel.readString();
        this.skuCode = parcel.readString();
        this.deviceManageIdImage = parcel.readString();
        this.marketMode = parcel.readInt();
        this.marketModeTimestamp = parcel.readLong();
        this.projectId = parcel.readString();
        this.boardId = parcel.readString();
        this.subDeviceType = parcel.readInt();
        this.deviceOsVersion = parcel.readString();
        this.deviceMarketName = parcel.readString();
        this.skuMarketName = parcel.readString();
        this.virtualAccountData = (VirtualAccountData) parcel.readParcelable(VirtualAccountData.class.getClassLoader());
        this.connectionState = parcel.readInt();
        this.capacityPercent = parcel.readInt();
        this.guid = parcel.readString();
        this.pictureIdImage = parcel.readString();
        this.secondary = parcel.readInt();
        this.bindSecondary = parcel.readInt();
        this.iwatchKey = parcel.readString();
        this.iwatchRandom = parcel.readString();
        this.region = parcel.readString();
    }

    private static boolean MacEquals(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return TextUtils.equals(str, str2);
    }

    public static ExtraInfo getExtraInfo(String str) {
        return (ExtraInfo) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.a6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((DeviceModel) obj).g7();
            }
        });
    }

    private static int getOafConnectState(int i) {
        return i % 1000;
    }

    public static int getWearosConnectState(int i) {
        return (i / 1000) * 1000;
    }

    public static boolean isConnected(int i) {
        return isConnectedByOppo(i) || isConnectedByWearos(i);
    }

    public static boolean isConnectedBLE(int i) {
        return getOafConnectState(i) == 104;
    }

    public static boolean isConnectedBT(int i) {
        int wearosConnectState = getWearosConnectState(i);
        int oafConnectState = getOafConnectState(i);
        return oafConnectState == 102 || 105 == oafConnectState || wearosConnectState == 2000;
    }

    public static boolean isConnectedBalance(int i) {
        return i == 105;
    }

    public static boolean isConnectedByOppo(int i) {
        int oafConnectState = getOafConnectState(i);
        return oafConnectState == 102 || oafConnectState == 104 || oafConnectState == 105;
    }

    public static boolean isConnecteding(int i) {
        return getOafConnectState(i) == 101;
    }

    public static boolean isSameDevice(UserDeviceInfo userDeviceInfo, UserDeviceInfo userDeviceInfo2) {
        if (userDeviceInfo == null || userDeviceInfo2 == null) {
            return false;
        }
        return MacEquals(userDeviceInfo.getMac(), userDeviceInfo2.getMac()) || MacEquals(userDeviceInfo.getDeviceUniqueId(), userDeviceInfo2.getDeviceUniqueId()) || MacEquals(userDeviceInfo.getBleMac(), userDeviceInfo2.getBleMac());
    }

    public boolean checkConnectEqual(int i) {
        int wearosConnectState = getWearosConnectState(i);
        int oafConnectState = getOafConnectState(i);
        int wearosConnectState2 = getWearosConnectState(this.connectionState);
        int oafConnectState2 = getOafConnectState(this.connectionState);
        if (wearosConnectState == 0) {
            wearosConnectState += wearosConnectState2;
        }
        if (oafConnectState == 0) {
            oafConnectState += oafConnectState2;
        }
        gp4.d(TAG, "checkConnectEqual curr:" + this.connectionState + " check:" + i);
        return oafConnectState == oafConnectState2 && wearosConnectState == wearosConnectState2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void fixConnectStateToOnlyOafConnectState() {
        if (((Boolean) ur5.b(this).a(new z5o())).booleanValue()) {
            int connectionState = getConnectionState();
            if (!isConnect()) {
                this.connectionState = 103;
            } else if (isConnectBLE()) {
                this.connectionState = 104;
            } else {
                this.connectionState = 105;
            }
            gp4.d(TAG, "fixConnectStateToOnlyOafConnectState " + connectionState + " to " + this.connectionState);
        }
    }

    public String getAppTerminalId() {
        return this.appTerminalId;
    }

    public long getBindingTime() {
        return this.bindingTime;
    }

    public String getBleMac() {
        return this.bleMac;
    }

    @Nullable
    public String getBleSecretMetadata() {
        return this.bleSecretMetadata;
    }

    public String getBoardId() {
        return this.boardId;
    }

    public int getCapacityPercent() {
        return this.capacityPercent;
    }

    public int getChargeStatus() {
        return this.chargeStatus;
    }

    public int getConnectionState() {
        int i = this.connectionState;
        if (i == 0) {
            return 103;
        }
        return i;
    }

    public Bitmap getDeviceIcon() {
        return this.deviceIcon;
    }

    public String getDeviceIconPath() {
        return this.deviceIconPath;
    }

    public String getDeviceManageIdImage() {
        return this.deviceManageIdImage;
    }

    public String getDeviceMarketName() {
        return this.deviceMarketName;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    public tq5.c getDeviceRole() {
        return isSecondary() ? tq5.c.C0566c.d : tq5.c.b.d;
    }

    public String getDeviceSn() {
        return this.deviceSn;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getGuid() {
        return this.guid;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public String getImei() {
        return this.imei;
    }

    public String getIwatchKey() {
        return this.iwatchKey;
    }

    public String getIwatchRandom() {
        return this.iwatchRandom;
    }

    public String getMac() {
        return this.mac;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public int getMarketMode() {
        return this.marketMode;
    }

    public long getMarketModeTimestamp() {
        return this.marketModeTimestamp;
    }

    public String getModel() {
        return this.model;
    }

    public String getName() {
        String deviceMarketName = getDeviceMarketName();
        return !TextUtils.isEmpty(deviceMarketName) ? deviceMarketName : getDeviceName();
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public String getOtaVersion() {
        return this.otaVersion;
    }

    public String getPictureIdImage() {
        return this.pictureIdImage;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getRegion() {
        return this.region;
    }

    public String getRm() {
        return this.imei;
    }

    public int getSecondary() {
        return this.secondary;
    }

    public String getSku() {
        return this.sku;
    }

    public String getSkuCode() {
        return this.skuCode;
    }

    public String getSkuMarketName() {
        return this.skuMarketName;
    }

    public int getSubDeviceType() {
        return this.subDeviceType;
    }

    public VirtualAccountData getVirtualAccountData() {
        return this.virtualAccountData;
    }

    public boolean isBindSecondary() {
        return this.bindSecondary == 1 || isSecondary();
    }

    @JvmName(name = "isCharge")
    public boolean isCharge() {
        return this.chargeStatus == 1;
    }

    public boolean isClickable() {
        return this.clickable;
    }

    public boolean isConnect() {
        return isConnected(this.connectionState);
    }

    public boolean isConnectBLE() {
        return isConnectedBLE(this.connectionState);
    }

    public boolean isConnectBT() {
        return isConnectedBT(this.connectionState);
    }

    public boolean isConnectByOppo() {
        return isConnectedByOppo(this.connectionState);
    }

    public boolean isConnectedByWearos() {
        return isConnectedByWearos(this.connectionState);
    }

    public boolean isConnectedByWearosBT() {
        return isConnectedByWearosBT(this.connectionState);
    }

    public boolean isConnectedByWearosCloud() {
        return isConnectedByWearosCloud(this.connectionState);
    }

    public boolean isConnecting() {
        return isConnecteding(this.connectionState);
    }

    public boolean isCurrTerminal() {
        return true;
    }

    public boolean isDisconnected() {
        return isDisconnected(this.connectionState);
    }

    public boolean isDisconnectedByOppo() {
        return isDisconnectedByOppo(this.connectionState);
    }

    public boolean isDisconnectedByWearos() {
        return isDisconnectedByWearos(this.connectionState);
    }

    public boolean isSecondary() {
        return this.secondary == 1;
    }

    public boolean isShowRedDot() {
        return this.isShowRedDot;
    }

    public void readFromParcel(Parcel parcel) {
        this.deviceName = parcel.readString();
        this.deviceIcon = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.deviceIconPath = parcel.readString();
        this.deviceType = parcel.readInt();
        this.deviceUniqueId = parcel.readString();
        this.firmwareVersion = parcel.readString();
        this.hardwareVersion = parcel.readString();
        this.otaVersion = parcel.readString();
        this.manufacturer = parcel.readString();
        this.model = parcel.readString();
        this.deviceSn = parcel.readString();
        this.imei = parcel.readString();
        this.mac = parcel.readString();
        this.bleMac = parcel.readString();
        this.bleSecretMetadata = parcel.readString();
        this.appTerminalId = parcel.readString();
        this.bindingTime = parcel.readLong();
        this.sku = parcel.readString();
        this.skuCode = parcel.readString();
        this.deviceManageIdImage = parcel.readString();
        this.marketMode = parcel.readInt();
        this.marketModeTimestamp = parcel.readLong();
        this.projectId = parcel.readString();
        this.boardId = parcel.readString();
        this.subDeviceType = parcel.readInt();
        this.deviceOsVersion = parcel.readString();
        this.deviceMarketName = parcel.readString();
        this.skuMarketName = parcel.readString();
        this.virtualAccountData = (VirtualAccountData) parcel.readParcelable(VirtualAccountData.class.getClassLoader());
        this.connectionState = parcel.readInt();
        this.capacityPercent = parcel.readInt();
        this.guid = parcel.readString();
        this.pictureIdImage = parcel.readString();
        this.secondary = parcel.readInt();
        this.bindSecondary = parcel.readInt();
        this.iwatchKey = parcel.readString();
        this.iwatchRandom = parcel.readString();
        this.region = parcel.readString();
    }

    public void setAppTerminalId(String str) {
        this.appTerminalId = str;
    }

    public void setBindSecondary(int i) {
        this.bindSecondary = i;
    }

    public void setBindingTime(long j) {
        this.bindingTime = j;
    }

    public void setBleMac(String str) {
        this.bleMac = str;
    }

    public void setBleSecretMetadata(String str) {
        this.bleSecretMetadata = str;
    }

    public void setBoardId(String str) {
        this.boardId = str;
    }

    public void setCapacityPercent(int i) {
        this.capacityPercent = i;
    }

    public void setChargeStatus(int i) {
        this.chargeStatus = i;
    }

    public void setClickable(boolean z) {
        this.clickable = z;
    }

    public void setConnectionState(int i) {
        int wearosConnectState = getWearosConnectState(i);
        int oafConnectState = getOafConnectState(i);
        int wearosConnectState2 = getWearosConnectState(this.connectionState);
        int oafConnectState2 = getOafConnectState(this.connectionState);
        gp4.d(TAG, "setConnectionState curr:" + this.connectionState + " new:" + i);
        if (wearosConnectState != 0 && oafConnectState != 0) {
            this.connectionState = wearosConnectState + oafConnectState;
        } else if (wearosConnectState != 0) {
            this.connectionState = wearosConnectState + oafConnectState2;
        } else if (oafConnectState != 0) {
            this.connectionState = oafConnectState + wearosConnectState2;
        } else {
            this.connectionState = i;
        }
        gp4.d(TAG, "setConnectionState done:" + this.connectionState);
    }

    public void setDeviceIcon(Bitmap bitmap) {
        this.deviceIcon = bitmap;
    }

    public void setDeviceIconPath(String str) {
        this.deviceIconPath = str;
    }

    public void setDeviceManageIdImage(String str) {
        this.deviceManageIdImage = str;
    }

    public void setDeviceMarketName(String str) {
        this.deviceMarketName = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceOsVersion(String str) {
        this.deviceOsVersion = str;
    }

    public void setDeviceSn(String str) {
        this.deviceSn = str;
    }

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setGuid(String str) {
        this.guid = str;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setIwatchKey(String str) {
        this.iwatchKey = str;
    }

    public void setIwatchRandom(String str) {
        this.iwatchRandom = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNodeId(String str) {
        this.nodeId = str;
    }

    public void setOtaVersion(String str) {
        this.otaVersion = str;
    }

    public void setPictureIdImage(String str) {
        this.pictureIdImage = str;
    }

    public void setProjectId(String str) {
        this.projectId = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSecondary(int i) {
        this.secondary = i;
    }

    public void setShowRedDot(boolean z) {
        this.isShowRedDot = z;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setSkuCode(String str) {
        this.skuCode = str;
    }

    public void setSkuMarketName(String str) {
        this.skuMarketName = str;
    }

    public void setSubDeviceType(int i) {
        this.subDeviceType = i;
    }

    public void setVirtualAccountData(VirtualAccountData virtualAccountData) {
        this.virtualAccountData = virtualAccountData;
    }

    public String toString() {
        return "UserDeviceInfo{deviceName='" + this.deviceName + "', deviceIcon=" + this.deviceIcon + ", deviceIconPath='" + this.deviceIconPath + "', deviceType=" + this.deviceType + ", deviceUniqueId='" + d7b.a(this.deviceUniqueId) + "', firmwareVersion='" + this.firmwareVersion + "', hardwareVersion='" + this.hardwareVersion + "', otaVersion='" + this.otaVersion + "', manufacturer='" + this.manufacturer + "', model='" + this.model + "', key='" + this.iwatchKey + "', R1='" + this.iwatchRandom + "', imei='" + d7b.a(this.imei) + "', guid='" + this.guid + "', deviceSn='" + d7b.a(this.deviceSn) + "', mac='" + d7b.a(this.mac) + "', bleMac='" + d7b.a(this.bleMac) + "', bleSecretMetadata='" + this.bleSecretMetadata + "', appTerminalId='" + this.appTerminalId + "', bindingTime=" + this.bindingTime + ", sku='" + this.sku + "', skuCode='" + this.skuCode + "', deviceManageIdImage='" + this.deviceManageIdImage + "', marketMode=" + this.marketMode + ", marketModeTimestamp=" + this.marketModeTimestamp + ", projectId='" + this.projectId + "', boardId='" + this.boardId + "', subDeviceType=" + this.subDeviceType + ", deviceOsVersion='" + this.deviceOsVersion + "', deviceMarketName='" + this.deviceMarketName + "', skuMarketName='" + this.skuMarketName + "', virtualAccountData=" + this.virtualAccountData + ", connectionState=" + this.connectionState + ", capacityPercent=" + this.capacityPercent + ", clickable=" + this.clickable + ", pictureIdImage=" + this.pictureIdImage + ", region=" + this.region + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.deviceName);
        parcel.writeParcelable(this.deviceIcon, i);
        parcel.writeString(this.deviceIconPath);
        parcel.writeInt(this.deviceType);
        parcel.writeString(this.deviceUniqueId);
        parcel.writeString(this.firmwareVersion);
        parcel.writeString(this.hardwareVersion);
        parcel.writeString(this.otaVersion);
        parcel.writeString(this.manufacturer);
        parcel.writeString(this.model);
        parcel.writeString(this.deviceSn);
        parcel.writeString(this.imei);
        parcel.writeString(this.mac);
        parcel.writeString(this.bleMac);
        parcel.writeString(this.bleSecretMetadata);
        parcel.writeString(this.appTerminalId);
        parcel.writeLong(this.bindingTime);
        parcel.writeString(this.sku);
        parcel.writeString(this.skuCode);
        parcel.writeString(this.deviceManageIdImage);
        parcel.writeInt(this.marketMode);
        parcel.writeLong(this.marketModeTimestamp);
        parcel.writeString(this.projectId);
        parcel.writeString(this.boardId);
        parcel.writeInt(this.subDeviceType);
        parcel.writeString(this.deviceOsVersion);
        parcel.writeString(this.deviceMarketName);
        parcel.writeString(this.skuMarketName);
        parcel.writeParcelable(this.virtualAccountData, i);
        parcel.writeInt(this.connectionState);
        parcel.writeInt(this.capacityPercent);
        parcel.writeString(this.guid);
        parcel.writeString(this.pictureIdImage);
        parcel.writeInt(this.secondary);
        parcel.writeInt(this.bindSecondary);
        parcel.writeString(this.iwatchKey);
        parcel.writeString(this.iwatchRandom);
        parcel.writeString(this.region);
    }

    public static boolean isConnectedByWearos(int i) {
        return isConnectedByWearosBT(i) || isConnectedByWearosCloud(i);
    }

    public static boolean isConnectedByWearosBT(int i) {
        return getWearosConnectState(i) == 2000;
    }

    public static boolean isConnectedByWearosCloud(int i) {
        return getWearosConnectState(i) == 3000;
    }

    public static boolean isDisconnected(int i) {
        return isDisconnectedByOppo(i) && isDisconnectedByWearos(i);
    }

    public static boolean isDisconnectedByOppo(int i) {
        return getOafConnectState(i) == 103;
    }

    public static boolean isDisconnectedByWearos(int i) {
        return getWearosConnectState(i) == 1000;
    }

    @NonNull
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public UserDeviceInfo m4841clone() {
        try {
            UserDeviceInfo userDeviceInfo = (UserDeviceInfo) super.clone();
            VirtualAccountData virtualAccountData = this.virtualAccountData;
            if (virtualAccountData != null) {
                userDeviceInfo.virtualAccountData = virtualAccountData.m4842clone();
            }
            return userDeviceInfo;
        } catch (CloneNotSupportedException unused) {
            return this;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(UserDeviceInfo userDeviceInfo) {
        long bindingTime = userDeviceInfo.getBindingTime() - getBindingTime();
        if (bindingTime > 0) {
            return 1;
        }
        return bindingTime < 0 ? -1 : 0;
    }

    public ExtraInfo getExtraInfo() {
        return getExtraInfo(this.model);
    }

    public boolean isConnectedBalance() {
        return isConnectedBalance(this.connectionState);
    }

    public static boolean isSameDevice(UserDeviceInfo userDeviceInfo, String str) {
        if (userDeviceInfo == null) {
            return false;
        }
        return MacEquals(str, userDeviceInfo.getMac()) || MacEquals(str, userDeviceInfo.getDeviceUniqueId()) || MacEquals(str, userDeviceInfo.getBleMac());
    }

    public UserDeviceInfo() {
        this.secondary = -1;
        this.capacityPercent = -1;
        this.clickable = true;
    }

    public UserDeviceInfo(String str) {
        this.secondary = -1;
        this.capacityPercent = -1;
        this.clickable = true;
        this.mac = str;
    }

    public UserDeviceInfo(String str, String str2) {
        this.secondary = -1;
        this.capacityPercent = -1;
        this.clickable = true;
        this.model = str2;
        this.mac = str;
    }
}
