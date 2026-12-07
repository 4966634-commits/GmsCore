package com.heytap.health.device.tab.push;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.d7b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/device/tab/push/PushBean;", "", "messageType", "", "packageObject", "Lcom/heytap/health/device/tab/push/PushBean$PackageObject;", "<init>", "(ILcom/heytap/health/device/tab/push/PushBean$PackageObject;)V", "getMessageType", "()I", "getPackageObject", "()Lcom/heytap/health/device/tab/push/PushBean$PackageObject;", "isDevicePush", "", "toString", "", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "PackageObject", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PushBean {
    public static final int $stable = 0;
    private final int messageType;

    @NotNull
    private final PackageObject packageObject;

    @StabilityInferred(parameters = 1)
    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/device/tab/push/PushBean$PackageObject;", "", "deviceType", "", "deviceUniqueId", "", "model", "operationType", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getDeviceType", "()I", "getDeviceUniqueId", "()Ljava/lang/String;", "getModel", "getOperationType", "toString", "isBind", "", "isUserUnBind", "isAdminUnBind", "isUnBind", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PackageObject {
        public static final int $stable = 0;
        private final int deviceType;

        @NotNull
        private final String deviceUniqueId;

        @NotNull
        private final String model;
        private final int operationType;

        public PackageObject(int i, @NotNull String deviceUniqueId, @NotNull String model, int i2) {
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            Intrinsics.checkNotNullParameter(model, "model");
            this.deviceType = i;
            this.deviceUniqueId = deviceUniqueId;
            this.model = model;
            this.operationType = i2;
        }

        public static /* synthetic */ PackageObject copy$default(PackageObject packageObject, int i, String str, String str2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = packageObject.deviceType;
            }
            if ((i3 & 2) != 0) {
                str = packageObject.deviceUniqueId;
            }
            if ((i3 & 4) != 0) {
                str2 = packageObject.model;
            }
            if ((i3 & 8) != 0) {
                i2 = packageObject.operationType;
            }
            return packageObject.copy(i, str, str2, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDeviceType() {
            return this.deviceType;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getDeviceUniqueId() {
            return this.deviceUniqueId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* renamed from: component4, reason: from getter */
        public final int getOperationType() {
            return this.operationType;
        }

        @NotNull
        public final PackageObject copy(int deviceType, @NotNull String deviceUniqueId, @NotNull String model, int operationType) {
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            Intrinsics.checkNotNullParameter(model, "model");
            return new PackageObject(deviceType, deviceUniqueId, model, operationType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageObject)) {
                return false;
            }
            PackageObject packageObject = (PackageObject) other;
            return this.deviceType == packageObject.deviceType && Intrinsics.areEqual(this.deviceUniqueId, packageObject.deviceUniqueId) && Intrinsics.areEqual(this.model, packageObject.model) && this.operationType == packageObject.operationType;
        }

        public final int getDeviceType() {
            return this.deviceType;
        }

        @NotNull
        public final String getDeviceUniqueId() {
            return this.deviceUniqueId;
        }

        @NotNull
        public final String getModel() {
            return this.model;
        }

        public final int getOperationType() {
            return this.operationType;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.deviceType) * 31) + this.deviceUniqueId.hashCode()) * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.operationType);
        }

        public final boolean isAdminUnBind() {
            return this.operationType == 3;
        }

        public final boolean isBind() {
            return this.operationType == 1;
        }

        public final boolean isUnBind() {
            return isUserUnBind() || isAdminUnBind();
        }

        public final boolean isUserUnBind() {
            return this.operationType == 2;
        }

        @NotNull
        public String toString() {
            return "PackageObject(deviceType=" + this.deviceType + ", deviceUniqueId='" + d7b.a(this.deviceUniqueId) + "', model='" + this.model + "', operationType=" + this.operationType + ")";
        }
    }

    public PushBean(int i, @NotNull PackageObject packageObject) {
        Intrinsics.checkNotNullParameter(packageObject, "packageObject");
        this.messageType = i;
        this.packageObject = packageObject;
    }

    public static /* synthetic */ PushBean copy$default(PushBean pushBean, int i, PackageObject packageObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pushBean.messageType;
        }
        if ((i2 & 2) != 0) {
            packageObject = pushBean.packageObject;
        }
        return pushBean.copy(i, packageObject);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PackageObject getPackageObject() {
        return this.packageObject;
    }

    @NotNull
    public final PushBean copy(int messageType, @NotNull PackageObject packageObject) {
        Intrinsics.checkNotNullParameter(packageObject, "packageObject");
        return new PushBean(messageType, packageObject);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushBean)) {
            return false;
        }
        PushBean pushBean = (PushBean) other;
        return this.messageType == pushBean.messageType && Intrinsics.areEqual(this.packageObject, pushBean.packageObject);
    }

    public final int getMessageType() {
        return this.messageType;
    }

    @NotNull
    public final PackageObject getPackageObject() {
        return this.packageObject;
    }

    public int hashCode() {
        return (Integer.hashCode(this.messageType) * 31) + this.packageObject.hashCode();
    }

    public final boolean isDevicePush() {
        return this.messageType == 100;
    }

    @NotNull
    public String toString() {
        return "PushBean(messageType=" + this.messageType + ", packageObject=" + this.packageObject + ")";
    }
}
