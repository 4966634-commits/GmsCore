package com.google.android.libraries.wear.companion.deviceusagemetrics;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015J*\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t0\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel;", "", "deviceUsageMetricsSyncAvailability", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", "getDeviceUsageMetricsSyncAvailability", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "getOnOffBodyMetrics", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse;", "", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$OnOffBodyMetrics;", "startTimestampSec", "", "endTimestampSec", "getDiskUsageMetrics", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$DiskUsage;", "MetricsResponse", "OnOffBodyMetrics", "DiskUsage", "AppDiskUsage", "FailureReason", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface DeviceUsageMetricsModel {

    @PublicApi
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$AppDiskUsage;", "", zzfjs.zzaA, "Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "appSizeBytes", "", "appDataBytes", "<init>", "(Lcom/google/android/libraries/wear/companion/settings/notifications/App;JJ)V", "getApp", "()Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "getAppSizeBytes", "()J", "getAppDataBytes", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppDiskUsage {

        /* renamed from: zza, reason: from toString */
        private final App app;

        /* renamed from: zzb, reason: from toString */
        private final long appSizeBytes;

        /* renamed from: zzc, reason: from toString */
        private final long appDataBytes;

        public AppDiskUsage(App app, long j, long j2) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
            this.appSizeBytes = j;
            this.appDataBytes = j2;
        }

        public static /* synthetic */ AppDiskUsage copy$default(AppDiskUsage appDiskUsage, App app, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                app = appDiskUsage.app;
            }
            if ((i & 2) != 0) {
                j = appDiskUsage.appSizeBytes;
            }
            if ((i & 4) != 0) {
                j2 = appDiskUsage.appDataBytes;
            }
            return appDiskUsage.copy(app, j, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final App getApp() {
            return this.app;
        }

        /* renamed from: component2, reason: from getter */
        public final long getAppSizeBytes() {
            return this.appSizeBytes;
        }

        /* renamed from: component3, reason: from getter */
        public final long getAppDataBytes() {
            return this.appDataBytes;
        }

        public final AppDiskUsage copy(App app, long appSizeBytes, long appDataBytes) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new AppDiskUsage(app, appSizeBytes, appDataBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppDiskUsage)) {
                return false;
            }
            AppDiskUsage appDiskUsage = (AppDiskUsage) other;
            return Intrinsics.areEqual(this.app, appDiskUsage.app) && this.appSizeBytes == appDiskUsage.appSizeBytes && this.appDataBytes == appDiskUsage.appDataBytes;
        }

        public final App getApp() {
            return this.app;
        }

        public final long getAppDataBytes() {
            return this.appDataBytes;
        }

        public final long getAppSizeBytes() {
            return this.appSizeBytes;
        }

        public int hashCode() {
            return (((this.app.hashCode() * 31) + Long.hashCode(this.appSizeBytes)) * 31) + Long.hashCode(this.appDataBytes);
        }

        public String toString() {
            App app = this.app;
            int length = String.valueOf(app).length();
            long j = this.appSizeBytes;
            int length2 = String.valueOf(j).length();
            long j2 = this.appDataBytes;
            StringBuilder sb = new StringBuilder(length + 32 + length2 + 15 + String.valueOf(j2).length() + 1);
            sb.append("AppDiskUsage(app=");
            sb.append(app);
            sb.append(", appSizeBytes=");
            sb.append(j);
            sb.append(", appDataBytes=");
            sb.append(j2);
            sb.append(")");
            return sb.toString();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$DiskUsage;", "", "totalSpace", "", "totalSpaceAvailable", "appDiskUsage", "", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$AppDiskUsage;", "<init>", "(JJLjava/util/List;)V", "getTotalSpace", "()J", "getTotalSpaceAvailable", "getAppDiskUsage", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DiskUsage {

        /* renamed from: zza, reason: from toString */
        private final long totalSpace;

        /* renamed from: zzb, reason: from toString */
        private final long totalSpaceAvailable;

        /* renamed from: zzc, reason: from toString */
        private final List appDiskUsage;

        public DiskUsage(long j, long j2, List<AppDiskUsage> appDiskUsage) {
            Intrinsics.checkNotNullParameter(appDiskUsage, "appDiskUsage");
            this.totalSpace = j;
            this.totalSpaceAvailable = j2;
            this.appDiskUsage = appDiskUsage;
        }

        public static /* synthetic */ DiskUsage copy$default(DiskUsage diskUsage, long j, long j2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = diskUsage.totalSpace;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = diskUsage.totalSpaceAvailable;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                list = diskUsage.appDiskUsage;
            }
            return diskUsage.copy(j3, j4, list);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTotalSpace() {
            return this.totalSpace;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTotalSpaceAvailable() {
            return this.totalSpaceAvailable;
        }

        public final List<AppDiskUsage> component3() {
            return this.appDiskUsage;
        }

        public final DiskUsage copy(long totalSpace, long totalSpaceAvailable, List<AppDiskUsage> appDiskUsage) {
            Intrinsics.checkNotNullParameter(appDiskUsage, "appDiskUsage");
            return new DiskUsage(totalSpace, totalSpaceAvailable, appDiskUsage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiskUsage)) {
                return false;
            }
            DiskUsage diskUsage = (DiskUsage) other;
            return this.totalSpace == diskUsage.totalSpace && this.totalSpaceAvailable == diskUsage.totalSpaceAvailable && Intrinsics.areEqual(this.appDiskUsage, diskUsage.appDiskUsage);
        }

        public final List<AppDiskUsage> getAppDiskUsage() {
            return this.appDiskUsage;
        }

        public final long getTotalSpace() {
            return this.totalSpace;
        }

        public final long getTotalSpaceAvailable() {
            return this.totalSpaceAvailable;
        }

        public int hashCode() {
            return (((Long.hashCode(this.totalSpace) * 31) + Long.hashCode(this.totalSpaceAvailable)) * 31) + this.appDiskUsage.hashCode();
        }

        public String toString() {
            long j = this.totalSpace;
            int length = String.valueOf(j).length();
            long j2 = this.totalSpaceAvailable;
            int length2 = String.valueOf(j2).length();
            List list = this.appDiskUsage;
            StringBuilder sb = new StringBuilder(length + 43 + length2 + 15 + String.valueOf(list).length() + 1);
            sb.append("DiskUsage(totalSpace=");
            sb.append(j);
            sb.append(", totalSpaceAvailable=");
            sb.append(j2);
            sb.append(", appDiskUsage=");
            sb.append(list);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$FailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "UNAVAILABLE", "NO_CACHED_DATA", "SYNC_FAILED", "PROCESSING_FAILED", "INVALID_INPUT", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class FailureReason {
        public static final FailureReason INVALID_INPUT;
        public static final FailureReason NO_CACHED_DATA;
        public static final FailureReason PROCESSING_FAILED;
        public static final FailureReason SYNC_FAILED;
        public static final FailureReason UNAVAILABLE;
        private static final /* synthetic */ FailureReason[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            FailureReason failureReason = new FailureReason("UNAVAILABLE", 0);
            UNAVAILABLE = failureReason;
            FailureReason failureReason2 = new FailureReason("NO_CACHED_DATA", 1);
            NO_CACHED_DATA = failureReason2;
            FailureReason failureReason3 = new FailureReason("SYNC_FAILED", 2);
            SYNC_FAILED = failureReason3;
            FailureReason failureReason4 = new FailureReason("PROCESSING_FAILED", 3);
            PROCESSING_FAILED = failureReason4;
            FailureReason failureReason5 = new FailureReason("INVALID_INPUT", 4);
            INVALID_INPUT = failureReason5;
            FailureReason[] failureReasonArr = {failureReason, failureReason2, failureReason3, failureReason4, failureReason5};
            zza = failureReasonArr;
            zzb = EnumEntriesKt.enumEntries(failureReasonArr);
        }

        private FailureReason(String str, int i) {
        }

        public static EnumEntries<FailureReason> getEntries() {
            return zzb;
        }

        public static FailureReason valueOf(String str) {
            return (FailureReason) Enum.valueOf(FailureReason.class, str);
        }

        public static FailureReason[] values() {
            return (FailureReason[]) zza.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "status", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "data", "<init>", "(Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;Ljava/lang/Object;)V", "getStatus", "()Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "Status", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class MetricsResponse<T> {
        private final Status zza;
        private final Object zzb;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "", "<init>", "()V", "Cached", "Success", "Failure", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Cached;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Failure;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Success;", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @PublicApi
        public static abstract class Status {

            @PublicApi
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Cached;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "isFinal", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Cached extends Status {

                /* renamed from: zza, reason: from toString */
                private final boolean isFinal;

                public Cached(boolean z) {
                    super(null);
                    this.isFinal = z;
                }

                public static /* synthetic */ Cached copy$default(Cached cached, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        z = cached.isFinal;
                    }
                    return cached.copy(z);
                }

                /* renamed from: component1, reason: from getter */
                public final boolean getIsFinal() {
                    return this.isFinal;
                }

                public final Cached copy(boolean isFinal) {
                    return new Cached(isFinal);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Cached) && this.isFinal == ((Cached) other).isFinal;
                }

                public int hashCode() {
                    return Boolean.hashCode(this.isFinal);
                }

                public final boolean isFinal() {
                    return this.isFinal;
                }

                public String toString() {
                    boolean z = this.isFinal;
                    StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 16);
                    sb.append("Cached(isFinal=");
                    sb.append(z);
                    sb.append(")");
                    return sb.toString();
                }
            }

            @PublicApi
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Failure;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "failureReason", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$FailureReason;", "<init>", "(Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$FailureReason;)V", "getFailureReason", "()Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$FailureReason;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Failure extends Status {

                /* renamed from: zza, reason: from toString */
                private final FailureReason failureReason;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Failure(FailureReason failureReason) {
                    super(null);
                    Intrinsics.checkNotNullParameter(failureReason, "failureReason");
                    this.failureReason = failureReason;
                }

                public static /* synthetic */ Failure copy$default(Failure failure, FailureReason failureReason, int i, Object obj) {
                    if ((i & 1) != 0) {
                        failureReason = failure.failureReason;
                    }
                    return failure.copy(failureReason);
                }

                /* renamed from: component1, reason: from getter */
                public final FailureReason getFailureReason() {
                    return this.failureReason;
                }

                public final Failure copy(FailureReason failureReason) {
                    Intrinsics.checkNotNullParameter(failureReason, "failureReason");
                    return new Failure(failureReason);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Failure) && this.failureReason == ((Failure) other).failureReason;
                }

                public final FailureReason getFailureReason() {
                    return this.failureReason;
                }

                public int hashCode() {
                    return this.failureReason.hashCode();
                }

                public String toString() {
                    FailureReason failureReason = this.failureReason;
                    StringBuilder sb = new StringBuilder(String.valueOf(failureReason).length() + 23);
                    sb.append("Failure(failureReason=");
                    sb.append(failureReason);
                    sb.append(")");
                    return sb.toString();
                }
            }

            @PublicApi
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status$Success;", "Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$MetricsResponse$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Success extends Status {
                public static final Success INSTANCE = new Success();

                private Success() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof Success);
                }

                public int hashCode() {
                    return 818238831;
                }

                public String toString() {
                    return "Success";
                }
            }

            private Status() {
                throw null;
            }

            public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public MetricsResponse(Status status, T t) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.zza = status;
            this.zzb = t;
        }

        public final T getData() {
            return (T) this.zzb;
        }

        /* renamed from: getStatus, reason: from getter */
        public final Status getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/DeviceUsageMetricsModel$OnOffBodyMetrics;", "", "bucketStartTimestampSec", "", "bucketEndTimestampSec", "onDurationSec", "", "<init>", "(JJI)V", "getBucketStartTimestampSec", "()J", "getBucketEndTimestampSec", "getOnDurationSec", "()I", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.deviceusagemetrics_deviceusagemetrics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnOffBodyMetrics {

        /* renamed from: zza, reason: from toString */
        private final long bucketStartTimestampSec;

        /* renamed from: zzb, reason: from toString */
        private final long bucketEndTimestampSec;

        /* renamed from: zzc, reason: from toString */
        private final int onDurationSec;

        public OnOffBodyMetrics(long j, long j2, int i) {
            this.bucketStartTimestampSec = j;
            this.bucketEndTimestampSec = j2;
            this.onDurationSec = i;
        }

        public static /* synthetic */ OnOffBodyMetrics copy$default(OnOffBodyMetrics onOffBodyMetrics, long j, long j2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = onOffBodyMetrics.bucketStartTimestampSec;
            }
            long j3 = j;
            if ((i2 & 2) != 0) {
                j2 = onOffBodyMetrics.bucketEndTimestampSec;
            }
            long j4 = j2;
            if ((i2 & 4) != 0) {
                i = onOffBodyMetrics.onDurationSec;
            }
            return onOffBodyMetrics.copy(j3, j4, i);
        }

        /* renamed from: component1, reason: from getter */
        public final long getBucketStartTimestampSec() {
            return this.bucketStartTimestampSec;
        }

        /* renamed from: component2, reason: from getter */
        public final long getBucketEndTimestampSec() {
            return this.bucketEndTimestampSec;
        }

        /* renamed from: component3, reason: from getter */
        public final int getOnDurationSec() {
            return this.onDurationSec;
        }

        public final OnOffBodyMetrics copy(long bucketStartTimestampSec, long bucketEndTimestampSec, int onDurationSec) {
            return new OnOffBodyMetrics(bucketStartTimestampSec, bucketEndTimestampSec, onDurationSec);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnOffBodyMetrics)) {
                return false;
            }
            OnOffBodyMetrics onOffBodyMetrics = (OnOffBodyMetrics) other;
            return this.bucketStartTimestampSec == onOffBodyMetrics.bucketStartTimestampSec && this.bucketEndTimestampSec == onOffBodyMetrics.bucketEndTimestampSec && this.onDurationSec == onOffBodyMetrics.onDurationSec;
        }

        public final long getBucketEndTimestampSec() {
            return this.bucketEndTimestampSec;
        }

        public final long getBucketStartTimestampSec() {
            return this.bucketStartTimestampSec;
        }

        public final int getOnDurationSec() {
            return this.onDurationSec;
        }

        public int hashCode() {
            return (((Long.hashCode(this.bucketStartTimestampSec) * 31) + Long.hashCode(this.bucketEndTimestampSec)) * 31) + Integer.hashCode(this.onDurationSec);
        }

        public String toString() {
            long j = this.bucketStartTimestampSec;
            int length = String.valueOf(j).length();
            long j2 = this.bucketEndTimestampSec;
            int length2 = String.valueOf(j2).length();
            int i = this.onDurationSec;
            StringBuilder sb = new StringBuilder(length + 65 + length2 + 16 + String.valueOf(i).length() + 1);
            sb.append("OnOffBodyMetrics(bucketStartTimestampSec=");
            sb.append(j);
            sb.append(", bucketEndTimestampSec=");
            sb.append(j2);
            sb.append(", onDurationSec=");
            sb.append(i);
            sb.append(")");
            return sb.toString();
        }
    }

    SingleValueStream<Boolean> getDeviceUsageMetricsSyncAvailability();

    ValueStream<MetricsResponse<DiskUsage>> getDiskUsageMetrics();

    ValueStream<MetricsResponse<List<OnOffBodyMetrics>>> getOnOffBodyMetrics(long startTimestampSec, long endTimestampSec);
}
