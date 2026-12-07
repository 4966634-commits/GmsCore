package com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÒ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\f2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0007HÖ\u0001J\t\u0010N\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b(\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0013\u00102\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b3\u0010 R\u0011\u00104\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006O"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "", "shareId", "", "shareCode", "", "shareStatus", "", "createTimemillis", "expireTimemillis", "coverUrl", "compatible", "", "incompatibleReason", "resourceUrl", "appId", "templateId", "configUrl", "wfType", "dialName", "userName", ServiceNodeBundleKeys.DEVICE_NAME, "jumpUrl", "<init>", "(JLjava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShareId", "()J", "getShareCode", "()Ljava/lang/String;", "getShareStatus", "()I", "getCreateTimemillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpireTimemillis", "getCoverUrl", "getCompatible", "()Z", "getIncompatibleReason", "getResourceUrl", "getAppId", "getTemplateId", "getConfigUrl", "getWfType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDialName", "getUserName", "getDeviceName", "getJumpUrl", "expireTimeMillis", "getExpireTimeMillis", "resourceSource", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;", "getResourceSource", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(JLjava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemResourceResp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemResourceResp.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
/* loaded from: classes2.dex */
public final /* data */ class RedeemResourceResp {
    public static final int $stable = 0;

    @Nullable
    private final Long appId;
    private final boolean compatible;

    @Nullable
    private final String configUrl;

    @Nullable
    private final String coverUrl;

    @Nullable
    private final Long createTimemillis;

    @Nullable
    private final String deviceName;

    @Nullable
    private final String dialName;

    @Nullable
    private final Long expireTimemillis;

    @Nullable
    private final String incompatibleReason;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String resourceUrl;

    @NotNull
    private final String shareCode;
    private final long shareId;
    private final int shareStatus;

    @Nullable
    private final String templateId;

    @Nullable
    private final String userName;

    @Nullable
    private final Integer wfType;

    public RedeemResourceResp() {
        this(0L, null, 0, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ RedeemResourceResp copy$default(RedeemResourceResp redeemResourceResp, long j, String str, int i, Long l, Long l2, String str2, boolean z, String str3, String str4, Long l3, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, int i2, Object obj) {
        String str11;
        String str12;
        long j2 = (i2 & 1) != 0 ? redeemResourceResp.shareId : j;
        String str13 = (i2 & 2) != 0 ? redeemResourceResp.shareCode : str;
        int i3 = (i2 & 4) != 0 ? redeemResourceResp.shareStatus : i;
        Long l4 = (i2 & 8) != 0 ? redeemResourceResp.createTimemillis : l;
        Long l5 = (i2 & 16) != 0 ? redeemResourceResp.expireTimemillis : l2;
        String str14 = (i2 & 32) != 0 ? redeemResourceResp.coverUrl : str2;
        boolean z2 = (i2 & 64) != 0 ? redeemResourceResp.compatible : z;
        String str15 = (i2 & 128) != 0 ? redeemResourceResp.incompatibleReason : str3;
        String str16 = (i2 & 256) != 0 ? redeemResourceResp.resourceUrl : str4;
        Long l6 = (i2 & 512) != 0 ? redeemResourceResp.appId : l3;
        String str17 = (i2 & 1024) != 0 ? redeemResourceResp.templateId : str5;
        String str18 = (i2 & 2048) != 0 ? redeemResourceResp.configUrl : str6;
        Integer num2 = (i2 & 4096) != 0 ? redeemResourceResp.wfType : num;
        long j3 = j2;
        String str19 = (i2 & 8192) != 0 ? redeemResourceResp.dialName : str7;
        String str20 = (i2 & 16384) != 0 ? redeemResourceResp.userName : str8;
        String str21 = (i2 & 32768) != 0 ? redeemResourceResp.deviceName : str9;
        if ((i2 & 65536) != 0) {
            str12 = str21;
            str11 = redeemResourceResp.jumpUrl;
        } else {
            str11 = str10;
            str12 = str21;
        }
        return redeemResourceResp.copy(j3, str13, i3, l4, l5, str14, z2, str15, str16, l6, str17, str18, num2, str19, str20, str12, str11);
    }

    /* renamed from: component1, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Long getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getConfigUrl() {
        return this.configUrl;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getWfType() {
        return this.wfType;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    /* renamed from: component3, reason: from getter */
    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Long getExpireTimemillis() {
        return this.expireTimemillis;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCompatible() {
        return this.compatible;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getIncompatibleReason() {
        return this.incompatibleReason;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @NotNull
    public final RedeemResourceResp copy(long shareId, @NotNull String shareCode, int shareStatus, @Nullable Long createTimemillis, @Nullable Long expireTimemillis, @Nullable String coverUrl, boolean compatible, @Nullable String incompatibleReason, @Nullable String resourceUrl, @Nullable Long appId, @Nullable String templateId, @Nullable String configUrl, @Nullable Integer wfType, @Nullable String dialName, @Nullable String userName, @Nullable String deviceName, @Nullable String jumpUrl) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        return new RedeemResourceResp(shareId, shareCode, shareStatus, createTimemillis, expireTimemillis, coverUrl, compatible, incompatibleReason, resourceUrl, appId, templateId, configUrl, wfType, dialName, userName, deviceName, jumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemResourceResp)) {
            return false;
        }
        RedeemResourceResp redeemResourceResp = (RedeemResourceResp) other;
        return this.shareId == redeemResourceResp.shareId && Intrinsics.areEqual(this.shareCode, redeemResourceResp.shareCode) && this.shareStatus == redeemResourceResp.shareStatus && Intrinsics.areEqual(this.createTimemillis, redeemResourceResp.createTimemillis) && Intrinsics.areEqual(this.expireTimemillis, redeemResourceResp.expireTimemillis) && Intrinsics.areEqual(this.coverUrl, redeemResourceResp.coverUrl) && this.compatible == redeemResourceResp.compatible && Intrinsics.areEqual(this.incompatibleReason, redeemResourceResp.incompatibleReason) && Intrinsics.areEqual(this.resourceUrl, redeemResourceResp.resourceUrl) && Intrinsics.areEqual(this.appId, redeemResourceResp.appId) && Intrinsics.areEqual(this.templateId, redeemResourceResp.templateId) && Intrinsics.areEqual(this.configUrl, redeemResourceResp.configUrl) && Intrinsics.areEqual(this.wfType, redeemResourceResp.wfType) && Intrinsics.areEqual(this.dialName, redeemResourceResp.dialName) && Intrinsics.areEqual(this.userName, redeemResourceResp.userName) && Intrinsics.areEqual(this.deviceName, redeemResourceResp.deviceName) && Intrinsics.areEqual(this.jumpUrl, redeemResourceResp.jumpUrl);
    }

    @Nullable
    public final Long getAppId() {
        return this.appId;
    }

    public final boolean getCompatible() {
        return this.compatible;
    }

    @Nullable
    public final String getConfigUrl() {
        return this.configUrl;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final Long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    public final Long getExpireTimeMillis() {
        Long l = this.expireTimemillis;
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    @Nullable
    public final Long getExpireTimemillis() {
        return this.expireTimemillis;
    }

    @Nullable
    public final String getIncompatibleReason() {
        return this.incompatibleReason;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final ResourceSource getResourceSource() {
        Integer num = this.wfType;
        if (num != null && num.intValue() == 10) {
            return ResourceSource.CREATION;
        }
        Integer num2 = this.wfType;
        return (num2 != null && num2.intValue() == 0) ? ResourceSource.STORE : ResourceSource.CREATION;
    }

    @Nullable
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @NotNull
    public final String getShareCode() {
        return this.shareCode;
    }

    public final long getShareId() {
        return this.shareId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    public final Integer getWfType() {
        return this.wfType;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.shareId) * 31) + this.shareCode.hashCode()) * 31) + Integer.hashCode(this.shareStatus)) * 31;
        Long l = this.createTimemillis;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.expireTimemillis;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.coverUrl;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.compatible)) * 31;
        String str2 = this.incompatibleReason;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resourceUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.appId;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.templateId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.configUrl;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.wfType;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.dialName;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.userName;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deviceName;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.jumpUrl;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RedeemResourceResp(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ", createTimemillis=" + this.createTimemillis + ", expireTimemillis=" + this.expireTimemillis + ", coverUrl=" + this.coverUrl + ", compatible=" + this.compatible + ", incompatibleReason=" + this.incompatibleReason + ", resourceUrl=" + this.resourceUrl + ", appId=" + this.appId + ", templateId=" + this.templateId + ", configUrl=" + this.configUrl + ", wfType=" + this.wfType + ", dialName=" + this.dialName + ", userName=" + this.userName + ", deviceName=" + this.deviceName + ", jumpUrl=" + this.jumpUrl + ")";
    }

    public RedeemResourceResp(long j, @NotNull String shareCode, int i, @Nullable Long l, @Nullable Long l2, @Nullable String str, boolean z, @Nullable String str2, @Nullable String str3, @Nullable Long l3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        this.shareId = j;
        this.shareCode = shareCode;
        this.shareStatus = i;
        this.createTimemillis = l;
        this.expireTimemillis = l2;
        this.coverUrl = str;
        this.compatible = z;
        this.incompatibleReason = str2;
        this.resourceUrl = str3;
        this.appId = l3;
        this.templateId = str4;
        this.configUrl = str5;
        this.wfType = num;
        this.dialName = str6;
        this.userName = str7;
        this.deviceName = str8;
        this.jumpUrl = str9;
    }

    public /* synthetic */ RedeemResourceResp(long j, String str, int i, Long l, Long l2, String str2, boolean z, String str3, String str4, Long l3, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? null : l2, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? true : z, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : l3, (i2 & 1024) != 0 ? null : str5, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? null : num, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (32768 & i2) != 0 ? null : str9, (i2 & 65536) != 0 ? null : str10);
    }
}
