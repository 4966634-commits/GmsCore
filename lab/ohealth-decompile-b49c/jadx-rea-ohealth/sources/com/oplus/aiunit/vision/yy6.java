package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.env.ApiEnv;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\t\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/yy6;", "", "Lcom/heytap/httpdns/env/ApiEnv;", "apiEnv", "", "region", "<init>", "(Lcom/heytap/httpdns/env/ApiEnv;Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "isRegionCN", "b", "d", "isReleaseEnv", "Lcom/heytap/httpdns/env/ApiEnv;", "()Lcom/heytap/httpdns/env/ApiEnv;", "Ljava/lang/String;", "()Ljava/lang/String;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class yy6 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isRegionCN;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isReleaseEnv;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ApiEnv apiEnv;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String region;

    public yy6(@NotNull ApiEnv apiEnv, @NotNull String region) {
        Intrinsics.checkNotNullParameter(apiEnv, "apiEnv");
        Intrinsics.checkNotNullParameter(region, "region");
        this.apiEnv = apiEnv;
        this.region = region;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        if (region == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = region.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        this.isRegionCN = Intrinsics.areEqual(upperCase, "CN");
        this.isReleaseEnv = apiEnv == ApiEnv.RELEASE;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ApiEnv getApiEnv() {
        return this.apiEnv;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsRegionCN() {
        return this.isRegionCN;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsReleaseEnv() {
        return this.isReleaseEnv;
    }
}
