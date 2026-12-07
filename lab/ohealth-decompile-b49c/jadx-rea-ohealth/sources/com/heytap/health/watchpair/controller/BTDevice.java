package com.heytap.health.watchpair.controller;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.jf8;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class BTDevice implements Serializable {
    private static final String OOBE_NODE_ID = "oobe_node_id";
    private String bleMac;
    private String deviceModel;
    private boolean isAddFail;
    private boolean isAdding;
    private boolean isBleDevice;
    private boolean isClickble = true;
    private boolean isErrorState;
    private String mMac;
    private String name;
    private int rssi;
    private int runningMode;
    public String sku;

    public BTDevice(String str, String str2) {
        this.mMac = str;
        this.deviceModel = str2;
    }

    public static boolean illegal(BTDevice bTDevice) {
        if (bTDevice == null) {
            return true;
        }
        return TextUtils.isEmpty(bTDevice.getMac());
    }

    public static BTDevice spInstanceGet() {
        return (BTDevice) new Gson().fromJson(ifi.c(jf8.a(), OOBE_NODE_ID), BTDevice.class);
    }

    public boolean equals(@Nullable Object obj) {
        return obj instanceof BTDevice ? TextUtils.equals(((BTDevice) obj).getMac(), getMac()) : super.equals(obj);
    }

    public String getBleMac() {
        return this.bleMac;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getMac() {
        return this.mMac;
    }

    public String getName() {
        return this.name;
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getRunningMode() {
        return this.runningMode;
    }

    public String getSku() {
        return this.sku;
    }

    public boolean isAddFail() {
        return this.isAddFail;
    }

    public boolean isAdding() {
        return this.isAdding;
    }

    public boolean isBleDevice() {
        return this.isBleDevice;
    }

    public boolean isClickble() {
        return this.isClickble;
    }

    public boolean isErrorState() {
        return this.isErrorState;
    }

    public void setAddFail(boolean z) {
        this.isAddFail = z;
    }

    public void setAdding(boolean z) {
        this.isAdding = z;
    }

    public void setBleDevice(boolean z) {
        this.isBleDevice = z;
    }

    public void setBleMac(String str) {
        this.bleMac = str;
    }

    public void setClickble(boolean z) {
        this.isClickble = z;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setErrorState(boolean z) {
        this.isErrorState = z;
    }

    public void setMac(String str) {
        this.mMac = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRssi(int i) {
        this.rssi = i;
    }

    public void setRunningMode(int i) {
        this.runningMode = i;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public String toString() {
        return "BTDevice{mMac='" + this.mMac + "', isBleDevice=" + this.isBleDevice + ", deviceModel=" + this.deviceModel + ", name='" + this.name + "', rssi=" + this.rssi + ", isAdding=" + this.isAdding + ", isAddFail=" + this.isAddFail + ", isClickble=" + this.isClickble + ", runningMode=" + this.runningMode + AbstractJsonLexerKt.END_OBJ;
    }

    public BTDevice(String str) {
        this.mMac = str;
    }

    public BTDevice() {
    }
}
