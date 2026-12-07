package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/QueryResourceByCodeReq;", "", "shareCode", "", "deviceType", "", "deviceModel", "firmwareVersion", "healthAppVersion", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getShareCode", "()Ljava/lang/String;", "getDeviceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDeviceModel", "getFirmwareVersion", "getHealthAppVersion", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/watch/watchface/network/bean/share/QueryResourceByCodeReq;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class QueryResourceByCodeReq {
    public static final int $stable = 0;

    @Nullable
    private final String deviceModel;

    @Nullable
    private final Integer deviceType;

    @Nullable
    private final Integer firmwareVersion;

    @Nullable
    private final Integer healthAppVersion;

    @NotNull
    private final String shareCode;

    public QueryResourceByCodeReq() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ QueryResourceByCodeReq copy$default(QueryResourceByCodeReq queryResourceByCodeReq, String str, Integer num, String str2, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queryResourceByCodeReq.shareCode;
        }
        if ((i & 2) != 0) {
            num = queryResourceByCodeReq.deviceType;
        }
        if ((i & 4) != 0) {
            str2 = queryResourceByCodeReq.deviceModel;
        }
        if ((i & 8) != 0) {
            num2 = queryResourceByCodeReq.firmwareVersion;
        }
        if ((i & 16) != 0) {
            num3 = queryResourceByCodeReq.healthAppVersion;
        }
        Integer num4 = num3;
        String str3 = str2;
        return queryResourceByCodeReq.copy(str, num, str3, num2, num4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getHealthAppVersion() {
        return this.healthAppVersion;
    }

    @NotNull
    public final QueryResourceByCodeReq copy(@NotNull String shareCode, @Nullable Integer deviceType, @Nullable String deviceModel, @Nullable Integer firmwareVersion, @Nullable Integer healthAppVersion) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        return new QueryResourceByCodeReq(shareCode, deviceType, deviceModel, firmwareVersion, healthAppVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryResourceByCodeReq)) {
            return false;
        }
        QueryResourceByCodeReq queryResourceByCodeReq = (QueryResourceByCodeReq) other;
        return Intrinsics.areEqual(this.shareCode, queryResourceByCodeReq.shareCode) && Intrinsics.areEqual(this.deviceType, queryResourceByCodeReq.deviceType) && Intrinsics.areEqual(this.deviceModel, queryResourceByCodeReq.deviceModel) && Intrinsics.areEqual(this.firmwareVersion, queryResourceByCodeReq.firmwareVersion) && Intrinsics.areEqual(this.healthAppVersion, queryResourceByCodeReq.healthAppVersion);
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final Integer getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    public final Integer getHealthAppVersion() {
        return this.healthAppVersion;
    }

    @NotNull
    public final String getShareCode() {
        return this.shareCode;
    }

    public int hashCode() {
        int iHashCode = this.shareCode.hashCode() * 31;
        Integer num = this.deviceType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.deviceModel;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.firmwareVersion;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.healthAppVersion;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QueryResourceByCodeReq(shareCode=" + this.shareCode + ", deviceType=" + this.deviceType + ", deviceModel=" + this.deviceModel + ", firmwareVersion=" + this.firmwareVersion + ", healthAppVersion=" + this.healthAppVersion + ")";
    }

    public QueryResourceByCodeReq(@NotNull String shareCode, @Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        this.shareCode = shareCode;
        this.deviceType = num;
        this.deviceModel = str;
        this.firmwareVersion = num2;
        this.healthAppVersion = num3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ QueryResourceByCodeReq(java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.lang.Integer r5, java.lang.Integer r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lc
            r3 = r0
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L11
            r4 = r0
        L11:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            r5 = r0
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watch.watchface.network.bean.share.QueryResourceByCodeReq.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
