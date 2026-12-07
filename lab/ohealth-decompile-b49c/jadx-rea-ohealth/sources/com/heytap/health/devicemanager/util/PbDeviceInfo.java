package com.heytap.health.devicemanager.util;

import android.text.TextUtils;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfo;
import com.heytap.health.protocol.dm.DMOverseaProto$OverseaWatch1ExtraDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.cbe;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class PbDeviceInfo implements Serializable {
    public static final String TAG = "PbDeviceInfo";
    DMProto$ConnectDeviceInfo mConnectInfo;
    DMOverseaProto$OverseaBand1ExtraDeviceInfo mOverseaBand1Info;
    DMOverseaProto$OverseaWatch1ExtraDeviceInfo mOverseaWatch1Info;

    private PbDeviceInfo() {
    }

    private static void fixDeviceInfo(PbDeviceInfo pbDeviceInfo) {
        String str = (String) ur5.a(pbDeviceInfo.getDeviceModel() + " 0000").a(new cbe());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        pbDeviceInfo.setDeviceModel(str);
    }

    public static PbDeviceInfo parse(byte[] bArr) throws InvalidProtocolBufferException {
        PbDeviceInfo pbDeviceInfo = new PbDeviceInfo();
        DMProto$ConnectDeviceInfo from = DMProto$ConnectDeviceInfo.parseFrom(bArr);
        pbDeviceInfo.mConnectInfo = from;
        if (from.getDeviceType() == 1) {
            pbDeviceInfo.mOverseaWatch1Info = DMOverseaProto$OverseaWatch1ExtraDeviceInfo.parseFrom(bArr);
        }
        fixDeviceInfo(pbDeviceInfo);
        gp4.a(TAG, "parse:" + pbDeviceInfo.toString());
        return pbDeviceInfo;
    }

    public String getBoardId() {
        DMOverseaProto$OverseaBand1ExtraDeviceInfo dMOverseaProto$OverseaBand1ExtraDeviceInfo = this.mOverseaBand1Info;
        return dMOverseaProto$OverseaBand1ExtraDeviceInfo != null ? dMOverseaProto$OverseaBand1ExtraDeviceInfo.getBoardId() : "";
    }

    public String getBtName() {
        return this.mConnectInfo.getBtName();
    }

    public DMProto$ConnectDeviceInfo getConnectInfo() {
        return this.mConnectInfo;
    }

    public String getDeviceBleMac() {
        return this.mConnectInfo.getDeviceBleMac();
    }

    public String getDeviceBtMac() {
        return this.mConnectInfo.getDeviceBtMac();
    }

    public String getDeviceHardVersion() {
        return this.mConnectInfo.getDeviceHardVersion();
    }

    public String getDeviceImei() {
        return this.mConnectInfo.getDeviceImei();
    }

    public String getDeviceModel() {
        return this.mConnectInfo.getDeviceModel();
    }

    public String getDeviceName() {
        return this.mConnectInfo.getDeviceName();
    }

    public String getDeviceNode() {
        DMOverseaProto$OverseaWatch1ExtraDeviceInfo dMOverseaProto$OverseaWatch1ExtraDeviceInfo = this.mOverseaWatch1Info;
        if (dMOverseaProto$OverseaWatch1ExtraDeviceInfo == null) {
            return "";
        }
        String deviceNode = dMOverseaProto$OverseaWatch1ExtraDeviceInfo.getDeviceNode();
        return TextUtils.isEmpty(deviceNode) ? this.mConnectInfo.getDeviceBtMac() : deviceNode;
    }

    public String getDeviceSku() {
        return this.mConnectInfo.getDeviceSku();
    }

    public String getDeviceSn() {
        return this.mConnectInfo.getDeviceSn();
    }

    public String getDeviceSoftVersion() {
        return this.mConnectInfo.getDeviceSoftVersion();
    }

    public int getDeviceType() {
        return this.mConnectInfo.getDeviceType();
    }

    public String getManufacturer() {
        return this.mConnectInfo.getManufacturer();
    }

    public String getOsVersion() {
        return this.mConnectInfo.getOsVersion();
    }

    public String getOtaVersion() {
        return this.mConnectInfo.getDeviceOtaVersion();
    }

    public String getProjectId() {
        DMOverseaProto$OverseaBand1ExtraDeviceInfo dMOverseaProto$OverseaBand1ExtraDeviceInfo = this.mOverseaBand1Info;
        return dMOverseaProto$OverseaBand1ExtraDeviceInfo != null ? dMOverseaProto$OverseaBand1ExtraDeviceInfo.getProjectId() : "";
    }

    public void setDeviceModel(String str) {
        this.mConnectInfo = this.mConnectInfo.toBuilder().setDeviceModel(str).build();
    }

    public void setDeviceName(String str) {
        this.mConnectInfo = this.mConnectInfo.toBuilder().setDeviceName(str).build();
    }

    public String toString() {
        return "PbDeviceInfo{mBand1Info=" + this.mOverseaBand1Info + "mWatch1Info=" + this.mOverseaWatch1Info + ", mConnectInfo=" + this.mConnectInfo + AbstractJsonLexerKt.END_OBJ;
    }
}
