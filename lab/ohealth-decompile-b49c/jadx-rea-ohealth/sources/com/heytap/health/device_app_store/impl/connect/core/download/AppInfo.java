package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006!"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "", "packageName", "", "version", "status", "", "deviceReason", "deviceFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "getPackageName", "()Ljava/lang/String;", "getVersion", "getStatus", "()I", "setStatus", "(I)V", "getDeviceReason", "setDeviceReason", "getDeviceFrom", "setDeviceFrom", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class AppInfo {
    private int deviceFrom;
    private int deviceReason;

    @NotNull
    private final String packageName;
    private int status;

    @NotNull
    private final String version;

    public AppInfo(@NotNull String packageName, @NotNull String version, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        this.packageName = packageName;
        this.version = version;
        this.status = i;
        this.deviceReason = i2;
        this.deviceFrom = i3;
    }

    public static /* synthetic */ AppInfo copy$default(AppInfo appInfo, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = appInfo.packageName;
        }
        if ((i4 & 2) != 0) {
            str2 = appInfo.version;
        }
        if ((i4 & 4) != 0) {
            i = appInfo.status;
        }
        if ((i4 & 8) != 0) {
            i2 = appInfo.deviceReason;
        }
        if ((i4 & 16) != 0) {
            i3 = appInfo.deviceFrom;
        }
        int i5 = i3;
        int i6 = i;
        return appInfo.copy(str, str2, i6, i2, i5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component4, reason: from getter */
    public final int getDeviceReason() {
        return this.deviceReason;
    }

    /* renamed from: component5, reason: from getter */
    public final int getDeviceFrom() {
        return this.deviceFrom;
    }

    @NotNull
    public final AppInfo copy(@NotNull String packageName, @NotNull String version, int status, int deviceReason, int deviceFrom) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        return new AppInfo(packageName, version, status, deviceReason, deviceFrom);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppInfo)) {
            return false;
        }
        AppInfo appInfo = (AppInfo) other;
        return Intrinsics.areEqual(this.packageName, appInfo.packageName) && Intrinsics.areEqual(this.version, appInfo.version) && this.status == appInfo.status && this.deviceReason == appInfo.deviceReason && this.deviceFrom == appInfo.deviceFrom;
    }

    public final int getDeviceFrom() {
        return this.deviceFrom;
    }

    public final int getDeviceReason() {
        return this.deviceReason;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((this.packageName.hashCode() * 31) + this.version.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.deviceReason)) * 31) + Integer.hashCode(this.deviceFrom);
    }

    public final void setDeviceFrom(int i) {
        this.deviceFrom = i;
    }

    public final void setDeviceReason(int i) {
        this.deviceReason = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @NotNull
    public String toString() {
        return "AppInfo(packageName=" + this.packageName + ", version=" + this.version + ", status=" + this.status + ", deviceReason=" + this.deviceReason + ", deviceFrom=" + this.deviceFrom + ")";
    }

    public /* synthetic */ AppInfo(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? -1 : i3);
    }
}
