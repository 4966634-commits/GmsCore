package com.heytap.httpdns.allnetHttpDns;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.aiunit.vision.i90;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/httpdns/allnetHttpDns/a;", "", "", XmlReader.VALUE_ENABLE, "", "region", "appId", "appSecret", "Lcom/oplus/aiunit/vision/i90;", "extDnsCallback", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/i90;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/lang/String;", "e", "d", "Lcom/oplus/aiunit/vision/i90;", "()Lcom/oplus/aiunit/vision/i90;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.heytap.httpdns.allnetHttpDns.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AllnetDnsConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String region;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appSecret;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final i90 extDnsCallback;

    public AllnetDnsConfig(boolean z, @NotNull String region, @NotNull String appId, @NotNull String appSecret, @Nullable i90 i90Var) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appSecret, "appSecret");
        this.enable = z;
        this.region = region;
        this.appId = appId;
        this.appSecret = appSecret;
        this.extDnsCallback = i90Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAppSecret() {
        return this.appSecret;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final i90 getExtDnsCallback() {
        return this.extDnsCallback;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllnetDnsConfig)) {
            return false;
        }
        AllnetDnsConfig allnetDnsConfig = (AllnetDnsConfig) other;
        return this.enable == allnetDnsConfig.enable && Intrinsics.areEqual(this.region, allnetDnsConfig.region) && Intrinsics.areEqual(this.appId, allnetDnsConfig.appId) && Intrinsics.areEqual(this.appSecret, allnetDnsConfig.appSecret) && Intrinsics.areEqual(this.extDnsCallback, allnetDnsConfig.extDnsCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.enable;
        ?? r02 = z;
        if (z) {
            r02 = 1;
        }
        int i = r02 * 31;
        String str = this.region;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.appId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appSecret;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        i90 i90Var = this.extDnsCallback;
        return iHashCode3 + (i90Var != null ? i90Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AllnetDnsConfig(enable=" + this.enable + ", region=" + this.region + ", appId=" + this.appId + ", appSecret=" + this.appSecret + ", extDnsCallback=" + this.extDnsCallback + ")";
    }

    public /* synthetic */ AllnetDnsConfig(boolean z, String str, String str2, String str3, i90 i90Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : i90Var);
    }
}
