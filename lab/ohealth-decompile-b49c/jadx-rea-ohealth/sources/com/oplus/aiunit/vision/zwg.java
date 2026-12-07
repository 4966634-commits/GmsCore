package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class zwg {

    @SerializedName("nodeId")
    private String a;

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String b;

    @SerializedName("deviceType")
    private String c;

    @SerializedName("deviceUniqueId")
    private String d;

    @SerializedName("firmwareVersion")
    private String e;

    @SerializedName("hardwareVersion")
    private String f;

    @SerializedName("otaVersion")
    private String g;

    @SerializedName(DBTableConstants.BloodPressure.MANUFACTURER)
    private String h;

    @SerializedName("model")
    private String i;

    @SerializedName("deviceSn")
    private String j;

    @SerializedName("bindKey")
    private String k;

    @SerializedName(IDeviceEvent.FLAG_MAC)
    private String l;

    @SerializedName("microMac")
    private String m;

    @SerializedName("bleSecretMetadata")
    private String n;

    @SerializedName("sku")
    private String o;

    @SerializedName("skuCode")
    private String p;

    @SerializedName("sign")
    private String q;

    @SerializedName("bluetoothName")
    private String r;

    @SerializedName("boardId")
    private String s;

    @SerializedName("projectId")
    private String t;

    @SerializedName("subDeviceType")
    private int u;

    @SerializedName("deviceOsVersion")
    private String v;

    @SerializedName("deviceMarketName")
    private String w;

    @SerializedName("skuMarketName")
    private String x;

    @SerializedName("iwatchKey")
    private String y = "";

    @SerializedName("iwatchRandom")
    private String z = "";

    public void A(String str) {
        this.l = str;
    }

    public void B(String str) {
        this.h = str;
    }

    public void C(String str) {
        this.i = str;
    }

    public void D(String str) {
        this.g = str;
    }

    public void E(String str) {
        this.t = str;
    }

    public void F(String str) {
        this.o = str;
    }

    public void G(String str) {
        this.p = str;
    }

    public void H(int i) {
        this.u = i;
    }

    public String a() {
        return this.m;
    }

    public String b() {
        return this.n;
    }

    public String c() {
        return this.s;
    }

    public String d() {
        return this.w;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.y;
    }

    public String h() {
        return this.z;
    }

    public String i() {
        return this.h;
    }

    public String j() {
        return this.t;
    }

    public String k() {
        return this.o;
    }

    public String l() {
        return this.p;
    }

    public String m() {
        return this.x;
    }

    public void n(String str) {
        this.m = str;
    }

    public void o(String str) {
        this.n = str;
    }

    public void p(String str) {
        this.r = str;
    }

    public void q(String str) {
        this.s = str;
    }

    public void r(String str) {
        this.b = str;
    }

    public void s(String str) {
        this.v = str;
    }

    public void t(String str) {
        this.j = str;
    }

    public String toString() {
        return "ReportDeviceInfoReq{nodeId='" + this.a + "', deviceName='" + this.b + "', deviceType='" + this.c + "', deviceUniqueId='" + this.d + "', firmwareVersion='" + this.e + "', hardwareVersion='" + this.f + "', otaVersion='" + this.g + "', manufacturer='" + this.h + "', model='" + this.i + "', deviceSn='" + this.j + "', mac='" + this.l + "', bleMac='" + this.m + "', bleSecretMetadata='" + this.n + "', sku='" + this.o + "', skuCode='" + this.p + "', bluetoothName='" + this.r + "', boardId='" + this.s + "', projectId='" + this.t + "', boardId='" + this.s + "', subDeviceType=" + this.u + ", deviceOsVersion='" + this.v + "', deviceMarketName='" + this.w + "', skuMarketName='" + this.x + "', bindKey='" + this.k + "', sign='" + this.q + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(String str) {
        this.c = str;
    }

    public void v(String str) {
        this.d = str;
    }

    public void w(String str) {
        this.e = str;
    }

    public void x(String str) {
        this.f = str;
    }

    public void y(String str) {
        this.y = str;
    }

    public void z(String str) {
        this.z = str;
    }
}
