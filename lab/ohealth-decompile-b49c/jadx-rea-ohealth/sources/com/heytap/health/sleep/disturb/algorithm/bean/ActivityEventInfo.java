package com.heytap.health.sleep.disturb.algorithm.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import com.oplus.aiunit.vision.wv8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/sleep/disturb/algorithm/bean/ActivityEventInfo;", "", "packageName", "", "activityName", "timeStamp", "", DownloadService.KEY_FOREGROUND, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JI)V", "getPackageName", "()Ljava/lang/String;", "getActivityName", "getTimeStamp", "()J", "getForeground", "()I", "setForeground", "(I)V", "toString", "getStr", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ActivityEventInfo {
    public static final int $stable = 8;

    @NotNull
    private final String activityName;
    private int foreground;

    @NotNull
    private final String packageName;
    private final long timeStamp;

    public ActivityEventInfo(@NotNull String packageName, @NotNull String activityName, long j, int i) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.packageName = packageName;
        this.activityName = activityName;
        this.timeStamp = j;
        this.foreground = i;
    }

    public static /* synthetic */ ActivityEventInfo copy$default(ActivityEventInfo activityEventInfo, String str, String str2, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = activityEventInfo.packageName;
        }
        if ((i2 & 2) != 0) {
            str2 = activityEventInfo.activityName;
        }
        if ((i2 & 4) != 0) {
            j = activityEventInfo.timeStamp;
        }
        if ((i2 & 8) != 0) {
            i = activityEventInfo.foreground;
        }
        int i3 = i;
        return activityEventInfo.copy(str, str2, j, i3);
    }

    private final String getStr(int foreground) {
        return foreground != 1 ? foreground != 2 ? foreground != 23 ? String.valueOf(foreground) : "stop" : "paused" : "resumed";
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getActivityName() {
        return this.activityName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* renamed from: component4, reason: from getter */
    public final int getForeground() {
        return this.foreground;
    }

    @NotNull
    public final ActivityEventInfo copy(@NotNull String packageName, @NotNull String activityName, long timeStamp, int foreground) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        return new ActivityEventInfo(packageName, activityName, timeStamp, foreground);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityEventInfo)) {
            return false;
        }
        ActivityEventInfo activityEventInfo = (ActivityEventInfo) other;
        return Intrinsics.areEqual(this.packageName, activityEventInfo.packageName) && Intrinsics.areEqual(this.activityName, activityEventInfo.activityName) && this.timeStamp == activityEventInfo.timeStamp && this.foreground == activityEventInfo.foreground;
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    public final int getForeground() {
        return this.foreground;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return (((((this.packageName.hashCode() * 31) + this.activityName.hashCode()) * 31) + Long.hashCode(this.timeStamp)) * 31) + Integer.hashCode(this.foreground);
    }

    public final void setForeground(int i) {
        this.foreground = i;
    }

    @NotNull
    public String toString() {
        return "ActivityEventInfo{packageName='" + this.packageName + "', activityName='" + this.activityName + "', timeStamp=" + wv8.a.x(this.timeStamp, "yyyy-MM-dd HH:mm:ss") + "，" + this.timeStamp + ", foreground=" + getStr(this.foreground) + "}";
    }
}
