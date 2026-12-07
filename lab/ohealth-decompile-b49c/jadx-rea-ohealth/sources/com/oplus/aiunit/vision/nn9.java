package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.manager.ApkInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u0001\u0016JM\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJY\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010$\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001c\u0010#R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010%R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u0016\u00104¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/nn9;", "", "", "isSuccess", "", "path", "host", "region", DomainUnitEntity.COLUMN_ADG, DomainUnitEntity.COLUMN_AUG, StravaActivity.ERROR, "", "d", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "e", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "eventId", "map", "f", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/oplus/aiunit/vision/s6l;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/s6l;", "getStatisticSdkCaller", "()Lcom/oplus/aiunit/vision/s6l;", "statisticSdkCaller", "Lcom/oplus/aiunit/vision/n2b;", "b", "Lcom/oplus/aiunit/vision/n2b;", "c", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "Z", "isStatisticV1", "isStatisticV2", "isStatisticV3", "Lcom/oplus/aiunit/vision/o5l;", "g", "Lcom/oplus/aiunit/vision/o5l;", "getStatRateHelper", "()Lcom/oplus/aiunit/vision/o5l;", "setStatRateHelper", "(Lcom/oplus/aiunit/vision/o5l;)V", "statRateHelper", "Lcom/heytap/common/manager/ApkInfo;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/Lazy;", "()Lcom/heytap/common/manager/ApkInfo;", "apkInfo", "j", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class nn9 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final s6l statisticSdkCaller;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final n2b logger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isStatisticV1;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isStatisticV2;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isStatisticV3;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public o5l statRateHelper;

    /* renamed from: h, reason: from kotlin metadata */
    public final Lazy apkInfo;

    @JvmField
    public static final int i = 20214;

    public final ApkInfo a() {
        return (ApkInfo) this.apkInfo.getValue();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    public final void d(boolean isSuccess, @NotNull String path, @NotNull String host, @Nullable String region, @Nullable String adg, @Nullable String aug, @Nullable String error) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.statRateHelper.b()) {
            f("10011", e(isSuccess, path, host, region, adg, aug, error));
        }
    }

    @NotNull
    public final Map<String, String> e(boolean isSuccess, @NotNull String path, @NotNull String host, @Nullable String region, @Nullable String adg, @Nullable String aug, @Nullable String error) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(host, "host");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isSuccess", String.valueOf(isSuccess));
        linkedHashMap.put("path", path);
        linkedHashMap.put("host", host);
        linkedHashMap.put("region", y85.c(region));
        linkedHashMap.put(DomainUnitEntity.COLUMN_ADG, y85.c(adg));
        linkedHashMap.put(DomainUnitEntity.COLUMN_AUG, y85.c(aug));
        linkedHashMap.put("error_message", y85.c(error));
        linkedHashMap.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, a().a());
        linkedHashMap.put("client_version", "3.12.12.236");
        return linkedHashMap;
    }

    public final void f(String eventId, Map<String, String> map) {
        s6l s6lVar = this.statisticSdkCaller;
        if (s6lVar != null) {
            Context context = this.context;
            int i2 = i;
            s6lVar.a(context, i2, "10000", eventId, map);
            n2b.l(this.logger, "Statistics-Helper", "app code is " + i2 + " http request:" + this, null, null, 12, null);
        } else if (this.isStatisticV1 || this.isStatisticV2 || this.isStatisticV3) {
            if (this.isStatisticV3) {
                this.isStatisticV3 = w6l.a.a(this.logger, "10000", map, eventId);
            }
            if (!this.isStatisticV3 && this.isStatisticV2) {
                this.isStatisticV2 = v6l.a.a(this.logger, map, eventId);
            }
            if (!this.isStatisticV3 && !this.isStatisticV2 && this.isStatisticV1) {
                this.isStatisticV1 = u6l.a.a(this.context, this.logger, map, eventId);
            }
        }
        this.statRateHelper.e();
    }
}
