package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.il7;
import com.oplus.aiunit.vision.jz3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b<\b\u0081\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0002\u0010\u0013J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007HÆ\u0001J\u0013\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0005HÖ\u0001J\t\u0010G\u001a\u00020\fHÖ\u0001R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001e\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017¨\u0006H"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "", "uploadIntervalTime", "", "uploadIntervalCount", "", "enableFlush", "", "balanceIntervalTime", "balanceSwitch", "balanceFlushIntervalTime", "testDeviceList", "", "balanceHeadSwitch", "hashTimeFrom", "hashTimeUntil", "hashUploadIntervalCount", "disableNetConnectedFlush", "enableHLog", "(JIZJZJLjava/lang/String;JJJIZZ)V", "getBalanceFlushIntervalTime", "()J", "setBalanceFlushIntervalTime", "(J)V", "getBalanceHeadSwitch", "setBalanceHeadSwitch", "getBalanceIntervalTime", "setBalanceIntervalTime", "getBalanceSwitch", "()Z", "setBalanceSwitch", "(Z)V", "getDisableNetConnectedFlush", "setDisableNetConnectedFlush", "getEnableFlush", "setEnableFlush", "getEnableHLog", "setEnableHLog", "getHashTimeFrom", "setHashTimeFrom", "getHashTimeUntil", "setHashTimeUntil", "getHashUploadIntervalCount", "()I", "setHashUploadIntervalCount", "(I)V", "getTestDeviceList", "()Ljava/lang/String;", "setTestDeviceList", "(Ljava/lang/String;)V", "getUploadIntervalCount", "setUploadIntervalCount", "getUploadIntervalTime", "setUploadIntervalTime", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final /* data */ class AppConfigEntity {

    @il7(index = 8)
    private long balanceFlushIntervalTime;

    @il7(index = 10)
    private long balanceHeadSwitch;

    @il7(index = 6)
    private long balanceIntervalTime;

    @il7(index = 7)
    private boolean balanceSwitch;

    @il7(index = 14)
    private boolean disableNetConnectedFlush;

    @il7(index = 5)
    private boolean enableFlush;

    @il7(index = 15)
    private boolean enableHLog;

    @il7(index = 11)
    private long hashTimeFrom;

    @il7(index = 12)
    private long hashTimeUntil;

    @il7(index = 13)
    private int hashUploadIntervalCount;

    @il7(index = 9)
    @NotNull
    private String testDeviceList;

    @il7(index = 2)
    private int uploadIntervalCount;

    @il7(index = 1)
    private long uploadIntervalTime;

    public AppConfigEntity() {
        this(0L, 0, false, 0L, false, 0L, null, 0L, 0L, 0L, 0, false, false, 8191, null);
    }

    /* renamed from: component1, reason: from getter */
    public final long getUploadIntervalTime() {
        return this.uploadIntervalTime;
    }

    /* renamed from: component10, reason: from getter */
    public final long getHashTimeUntil() {
        return this.hashTimeUntil;
    }

    /* renamed from: component11, reason: from getter */
    public final int getHashUploadIntervalCount() {
        return this.hashUploadIntervalCount;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getDisableNetConnectedFlush() {
        return this.disableNetConnectedFlush;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getEnableHLog() {
        return this.enableHLog;
    }

    /* renamed from: component2, reason: from getter */
    public final int getUploadIntervalCount() {
        return this.uploadIntervalCount;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnableFlush() {
        return this.enableFlush;
    }

    /* renamed from: component4, reason: from getter */
    public final long getBalanceIntervalTime() {
        return this.balanceIntervalTime;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getBalanceSwitch() {
        return this.balanceSwitch;
    }

    /* renamed from: component6, reason: from getter */
    public final long getBalanceFlushIntervalTime() {
        return this.balanceFlushIntervalTime;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTestDeviceList() {
        return this.testDeviceList;
    }

    /* renamed from: component8, reason: from getter */
    public final long getBalanceHeadSwitch() {
        return this.balanceHeadSwitch;
    }

    /* renamed from: component9, reason: from getter */
    public final long getHashTimeFrom() {
        return this.hashTimeFrom;
    }

    @NotNull
    public final AppConfigEntity copy(long uploadIntervalTime, int uploadIntervalCount, boolean enableFlush, long balanceIntervalTime, boolean balanceSwitch, long balanceFlushIntervalTime, @NotNull String testDeviceList, long balanceHeadSwitch, long hashTimeFrom, long hashTimeUntil, int hashUploadIntervalCount, boolean disableNetConnectedFlush, boolean enableHLog) {
        Intrinsics.checkParameterIsNotNull(testDeviceList, "testDeviceList");
        return new AppConfigEntity(uploadIntervalTime, uploadIntervalCount, enableFlush, balanceIntervalTime, balanceSwitch, balanceFlushIntervalTime, testDeviceList, balanceHeadSwitch, hashTimeFrom, hashTimeUntil, hashUploadIntervalCount, disableNetConnectedFlush, enableHLog);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppConfigEntity)) {
            return false;
        }
        AppConfigEntity appConfigEntity = (AppConfigEntity) other;
        return this.uploadIntervalTime == appConfigEntity.uploadIntervalTime && this.uploadIntervalCount == appConfigEntity.uploadIntervalCount && this.enableFlush == appConfigEntity.enableFlush && this.balanceIntervalTime == appConfigEntity.balanceIntervalTime && this.balanceSwitch == appConfigEntity.balanceSwitch && this.balanceFlushIntervalTime == appConfigEntity.balanceFlushIntervalTime && Intrinsics.areEqual(this.testDeviceList, appConfigEntity.testDeviceList) && this.balanceHeadSwitch == appConfigEntity.balanceHeadSwitch && this.hashTimeFrom == appConfigEntity.hashTimeFrom && this.hashTimeUntil == appConfigEntity.hashTimeUntil && this.hashUploadIntervalCount == appConfigEntity.hashUploadIntervalCount && this.disableNetConnectedFlush == appConfigEntity.disableNetConnectedFlush && this.enableHLog == appConfigEntity.enableHLog;
    }

    public final long getBalanceFlushIntervalTime() {
        return this.balanceFlushIntervalTime;
    }

    public final long getBalanceHeadSwitch() {
        return this.balanceHeadSwitch;
    }

    public final long getBalanceIntervalTime() {
        return this.balanceIntervalTime;
    }

    public final boolean getBalanceSwitch() {
        return this.balanceSwitch;
    }

    public final boolean getDisableNetConnectedFlush() {
        return this.disableNetConnectedFlush;
    }

    public final boolean getEnableFlush() {
        return this.enableFlush;
    }

    public final boolean getEnableHLog() {
        return this.enableHLog;
    }

    public final long getHashTimeFrom() {
        return this.hashTimeFrom;
    }

    public final long getHashTimeUntil() {
        return this.hashTimeUntil;
    }

    public final int getHashUploadIntervalCount() {
        return this.hashUploadIntervalCount;
    }

    @NotNull
    public final String getTestDeviceList() {
        return this.testDeviceList;
    }

    public final int getUploadIntervalCount() {
        return this.uploadIntervalCount;
    }

    public final long getUploadIntervalTime() {
        return this.uploadIntervalTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.uploadIntervalTime) * 31) + Integer.hashCode(this.uploadIntervalCount)) * 31;
        boolean z = this.enableFlush;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((iHashCode + i) * 31) + Long.hashCode(this.balanceIntervalTime)) * 31;
        boolean z2 = this.balanceSwitch;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int iHashCode3 = (((iHashCode2 + i2) * 31) + Long.hashCode(this.balanceFlushIntervalTime)) * 31;
        String str = this.testDeviceList;
        int iHashCode4 = (((((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.balanceHeadSwitch)) * 31) + Long.hashCode(this.hashTimeFrom)) * 31) + Long.hashCode(this.hashTimeUntil)) * 31) + Integer.hashCode(this.hashUploadIntervalCount)) * 31;
        boolean z3 = this.disableNetConnectedFlush;
        int i3 = z3;
        if (z3 != 0) {
            i3 = 1;
        }
        int i4 = (iHashCode4 + i3) * 31;
        boolean z4 = this.enableHLog;
        return i4 + (z4 ? 1 : z4 ? 1 : 0);
    }

    public final void setBalanceFlushIntervalTime(long j) {
        this.balanceFlushIntervalTime = j;
    }

    public final void setBalanceHeadSwitch(long j) {
        this.balanceHeadSwitch = j;
    }

    public final void setBalanceIntervalTime(long j) {
        this.balanceIntervalTime = j;
    }

    public final void setBalanceSwitch(boolean z) {
        this.balanceSwitch = z;
    }

    public final void setDisableNetConnectedFlush(boolean z) {
        this.disableNetConnectedFlush = z;
    }

    public final void setEnableFlush(boolean z) {
        this.enableFlush = z;
    }

    public final void setEnableHLog(boolean z) {
        this.enableHLog = z;
    }

    public final void setHashTimeFrom(long j) {
        this.hashTimeFrom = j;
    }

    public final void setHashTimeUntil(long j) {
        this.hashTimeUntil = j;
    }

    public final void setHashUploadIntervalCount(int i) {
        this.hashUploadIntervalCount = i;
    }

    public final void setTestDeviceList(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.testDeviceList = str;
    }

    public final void setUploadIntervalCount(int i) {
        this.uploadIntervalCount = i;
    }

    public final void setUploadIntervalTime(long j) {
        this.uploadIntervalTime = j;
    }

    @NotNull
    public String toString() {
        return "AppConfigEntity(uploadIntervalTime=" + this.uploadIntervalTime + ", uploadIntervalCount=" + this.uploadIntervalCount + ", enableFlush=" + this.enableFlush + ", balanceIntervalTime=" + this.balanceIntervalTime + ", balanceSwitch=" + this.balanceSwitch + ", balanceFlushIntervalTime=" + this.balanceFlushIntervalTime + ", testDeviceList=" + this.testDeviceList + ", balanceHeadSwitch=" + this.balanceHeadSwitch + ", hashTimeFrom=" + this.hashTimeFrom + ", hashTimeUntil=" + this.hashTimeUntil + ", hashUploadIntervalCount=" + this.hashUploadIntervalCount + ", disableNetConnectedFlush=" + this.disableNetConnectedFlush + ", enableHLog=" + this.enableHLog + ")";
    }

    public AppConfigEntity(long j, int i, boolean z, long j2, boolean z2, long j3, @NotNull String testDeviceList, long j4, long j5, long j6, int i2, boolean z3, boolean z4) {
        Intrinsics.checkParameterIsNotNull(testDeviceList, "testDeviceList");
        this.uploadIntervalTime = j;
        this.uploadIntervalCount = i;
        this.enableFlush = z;
        this.balanceIntervalTime = j2;
        this.balanceSwitch = z2;
        this.balanceFlushIntervalTime = j3;
        this.testDeviceList = testDeviceList;
        this.balanceHeadSwitch = j4;
        this.hashTimeFrom = j5;
        this.hashTimeUntil = j6;
        this.hashUploadIntervalCount = i2;
        this.disableNetConnectedFlush = z3;
        this.enableHLog = z4;
    }

    public /* synthetic */ AppConfigEntity(long j, int i, boolean z, long j2, boolean z2, long j3, String str, long j4, long j5, long j6, int i2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? jz3.A.w() : j, (i3 & 2) != 0 ? jz3.A.t() : i, (i3 & 4) != 0 ? jz3.A.j() : z, (i3 & 8) != 0 ? jz3.A.e() : j2, (i3 & 16) != 0 ? jz3.A.h() : z2, (i3 & 32) != 0 ? jz3.A.a() : j3, (i3 & 64) != 0 ? "" : str, (i3 & 128) != 0 ? jz3.A.d() : j4, (i3 & 256) != 0 ? jz3.A.p() : j5, (i3 & 512) != 0 ? jz3.A.s() : j6, (i3 & 1024) != 0 ? jz3.A.m() : i2, (i3 & 2048) != 0 ? jz3.A.i() : z3, (i3 & 4096) != 0 ? jz3.A.k() : z4);
    }
}
