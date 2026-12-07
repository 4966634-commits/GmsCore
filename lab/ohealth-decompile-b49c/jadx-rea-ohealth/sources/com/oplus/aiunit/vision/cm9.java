package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u000e\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b\b\u0010\u0013¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/cm9;", "", "", "enableHttpDns", "", "region", "appVersion", "enableDnUnit", "isSyncUpdateDnsList", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "toString", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "isEnableDnUnitSet", "b", "Ljava/lang/String;", "getRegionUpper", "regionUpper", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "setInnerWhiteList", "(Ljava/util/List;)V", "innerWhiteList", "e", "getRegion", "f", "getAppVersion", "g", "getEnableDnUnit", CmcdData.STREAMING_FORMAT_HLS, "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class cm9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isEnableDnUnitSet;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String regionUpper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<String> innerWhiteList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean enable;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String region;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String appVersion;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean enableDnUnit;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isSyncUpdateDnsList;

    @JvmOverloads
    public cm9(boolean z, @NotNull String region, @NotNull String appVersion, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.enable = z;
        this.region = region;
        this.appVersion = appVersion;
        this.enableDnUnit = z2;
        this.isSyncUpdateDnsList = z3;
        this.isEnableDnUnitSet = z2;
        if (region == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = region.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
        this.regionUpper = upperCase;
        this.innerWhiteList = CollectionsKt.emptyList();
    }

    @NotNull
    public final String a() {
        return "";
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final List<String> c() {
        return this.innerWhiteList;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsEnableDnUnitSet() {
        return this.isEnableDnUnitSet;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof cm9)) {
            return super.equals(other);
        }
        cm9 cm9Var = (cm9) other;
        return cm9Var.enable == this.enable && Intrinsics.areEqual(cm9Var.region, this.region) && Intrinsics.areEqual(cm9Var.appVersion, this.appVersion) && cm9Var.enableDnUnit == this.enableDnUnit;
    }

    @NotNull
    public String toString() {
        return "(enable=" + this.enable + ",region=" + this.region + ",appVersion=" + this.appVersion + ",enableUnit=" + this.enableDnUnit + ",innerList=" + this.innerWhiteList + ')';
    }
}
