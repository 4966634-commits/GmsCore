package com.heytap.health.wallet.utils;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/wallet/utils/WalletDevInfo;", "", IDeviceEvent.FLAG_MAC, "", "model", "firmwareVersion", "deviceSn", "deviceMarketName", ServiceNodeBundleKeys.DEVICE_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "getModel", "getFirmwareVersion", "getDeviceSn", "getDeviceMarketName", "getDeviceName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "commonlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class WalletDevInfo {

    @Nullable
    private final String deviceMarketName;

    @Nullable
    private final String deviceName;

    @Nullable
    private final String deviceSn;

    @Nullable
    private final String firmwareVersion;

    @Nullable
    private final String mac;

    @Nullable
    private final String model;

    public WalletDevInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ WalletDevInfo copy$default(WalletDevInfo walletDevInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = walletDevInfo.mac;
        }
        if ((i & 2) != 0) {
            str2 = walletDevInfo.model;
        }
        if ((i & 4) != 0) {
            str3 = walletDevInfo.firmwareVersion;
        }
        if ((i & 8) != 0) {
            str4 = walletDevInfo.deviceSn;
        }
        if ((i & 16) != 0) {
            str5 = walletDevInfo.deviceMarketName;
        }
        if ((i & 32) != 0) {
            str6 = walletDevInfo.deviceName;
        }
        String str7 = str5;
        String str8 = str6;
        return walletDevInfo.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getDeviceSn() {
        return this.deviceSn;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getDeviceMarketName() {
        return this.deviceMarketName;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final WalletDevInfo copy(@Nullable String mac, @Nullable String model, @Nullable String firmwareVersion, @Nullable String deviceSn, @Nullable String deviceMarketName, @Nullable String deviceName) {
        return new WalletDevInfo(mac, model, firmwareVersion, deviceSn, deviceMarketName, deviceName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletDevInfo)) {
            return false;
        }
        WalletDevInfo walletDevInfo = (WalletDevInfo) other;
        return Intrinsics.areEqual(this.mac, walletDevInfo.mac) && Intrinsics.areEqual(this.model, walletDevInfo.model) && Intrinsics.areEqual(this.firmwareVersion, walletDevInfo.firmwareVersion) && Intrinsics.areEqual(this.deviceSn, walletDevInfo.deviceSn) && Intrinsics.areEqual(this.deviceMarketName, walletDevInfo.deviceMarketName) && Intrinsics.areEqual(this.deviceName, walletDevInfo.deviceName);
    }

    @Nullable
    public final String getDeviceMarketName() {
        return this.deviceMarketName;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getDeviceSn() {
        return this.deviceSn;
    }

    @Nullable
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        String str = this.mac;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.model;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firmwareVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceSn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceMarketName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceName;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WalletDevInfo(mac=" + this.mac + ", model=" + this.model + ", firmwareVersion=" + this.firmwareVersion + ", deviceSn=" + this.deviceSn + ", deviceMarketName=" + this.deviceMarketName + ", deviceName=" + this.deviceName + ")";
    }

    public WalletDevInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.mac = str;
        this.model = str2;
        this.firmwareVersion = str3;
        this.deviceSn = str4;
        this.deviceMarketName = str5;
        this.deviceName = str6;
    }

    public /* synthetic */ WalletDevInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AbstractJsonLexerKt.NULL : str, (i & 2) != 0 ? AbstractJsonLexerKt.NULL : str2, (i & 4) != 0 ? AbstractJsonLexerKt.NULL : str3, (i & 8) != 0 ? AbstractJsonLexerKt.NULL : str4, (i & 16) != 0 ? AbstractJsonLexerKt.NULL : str5, (i & 32) != 0 ? AbstractJsonLexerKt.NULL : str6);
    }
}
