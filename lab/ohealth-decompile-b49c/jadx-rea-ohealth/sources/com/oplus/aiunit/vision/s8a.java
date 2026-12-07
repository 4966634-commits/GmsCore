package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.SignsChart;
import com.heytap.health.insight.net.DataType;
import com.heytap.health.insight.net.InsightNetConstant;
import com.heytap.health.insight.net.SignsChartType;
import com.heytap.health.insight.newChart.InsightChartHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000fJ!\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u000fR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/s8a;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "c", "(Lcom/heytap/health/health/insight/DevSignsData;)Lcom/heytap/health/health/insight/DevSignsData;", "", "type", "", "j", "(I)Z", "f", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/health/insight/DevSignsData;)Z", "k", "n", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.STREAMING_FORMAT_HLS, "o", "dataType", "isBaseLine", "e", "(IZ)Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/insight/newChart/InsightChartHelper;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "d", "()Lcom/heytap/health/insight/newChart/InsightChartHelper;", "chartHelper", "b", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightDataChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightDataChecker.kt\ncom/heytap/health/insight/net/dataChecker/InsightDataChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1563#2:277\n1634#2,3:278\n*S KotlinDebug\n*F\n+ 1 InsightDataChecker.kt\ncom/heytap/health/insight/net/dataChecker/InsightDataChecker\n*L\n232#1:277\n232#1:278,3\n*E\n"})
/* loaded from: classes10.dex */
public final class s8a {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy chartHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return s8a.b();
        }
    });

    public static final InsightChartHelper b() {
        return new InsightChartHelper();
    }

    @Nullable
    public final DevSignsData c(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.o("InsightDataChecker", "checkIsDataRight");
        if (l(devSignsData) || m(devSignsData)) {
            f2b.o("InsightDataChecker", "checkIsDataRight is normal or unbase data, do no check:" + devSignsData.getCode());
            return devSignsData;
        }
        if (new igi().j(devSignsData)) {
            return devSignsData;
        }
        f2b.g("InsightDataChecker", "checkIsDataRight chart content wrong:" + devSignsData.getSignsChartContent());
        return null;
    }

    public final InsightChartHelper d() {
        return (InsightChartHelper) this.chartHelper.getValue();
    }

    @Nullable
    public final Object e(int dataType, boolean isBaseLine) {
        if (dataType == DataType.STEP.getType() || dataType == DataType.SPORTS.getType() || dataType == DataType.SPORTS_HR.getType() || dataType == DataType.SLEEP_DURATION.getType() || dataType == DataType.WAKE_DURATION.getType() || dataType == DataType.WAKE_TIMES.getType()) {
            return IntCompanionObject.INSTANCE;
        }
        if (dataType == DataType.DEEP_SLEEP_RATE.getType()) {
            return FloatCompanionObject.INSTANCE;
        }
        if (dataType == DataType.SLEEP_HR.getType()) {
            return isBaseLine ? FloatCompanionObject.INSTANCE : IntCompanionObject.INSTANCE;
        }
        if (dataType == DataType.SCORE.getType()) {
            return isBaseLine ? FloatCompanionObject.INSTANCE : IntCompanionObject.INSTANCE;
        }
        if (dataType == DataType.WRIST_TEMPER.getType()) {
            return FloatCompanionObject.INSTANCE;
        }
        if (dataType == DataType.INSLEEP.getType()) {
            return isBaseLine ? IntCompanionObject.INSTANCE : LongCompanionObject.INSTANCE;
        }
        return null;
    }

    public final boolean f(int type) {
        return type >= 10;
    }

    public final boolean g(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        SignsChart signsChartContent = devSignsData.getSignsChartContent();
        if (signsChartContent != null) {
            return d().d(SignsChartType.HORIZON, signsChartContent.getChartType());
        }
        return false;
    }

    public final boolean h(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        SignsChart signsChartContent = devSignsData.getSignsChartContent();
        if (signsChartContent != null) {
            return d().d(SignsChartType.COLOR, signsChartContent.getChartType());
        }
        return false;
    }

    public final boolean i(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        SignsChart signsChartContent = devSignsData.getSignsChartContent();
        if (signsChartContent != null) {
            return d().d(SignsChartType.COMBINED_SIGN, signsChartContent.getChartType());
        }
        return false;
    }

    public final boolean j(int type) {
        return type < 10;
    }

    public final boolean k(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        return Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.SIGNS_CODE_FEVER_END.getKey());
    }

    public final boolean l(DevSignsData devSignsData) {
        return Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.SIGNS_CODE_FEVER_HEALTH.getKey());
    }

    public final boolean m(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        return Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.SIGNS_CODE_FEVER_UN_BASE.getKey());
    }

    public final boolean n(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        return m(devSignsData) || l(devSignsData);
    }

    public final boolean o(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        return Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.CROSS_CODE_SLEEP_HR_UP.getKey()) || Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.CROSS_CODE_SLEEP_HR_UPS.getKey());
    }
}
