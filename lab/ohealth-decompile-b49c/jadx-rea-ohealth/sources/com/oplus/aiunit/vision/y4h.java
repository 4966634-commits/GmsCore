package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SnoreAnalysis;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\u000e\u000f\nB\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/y4h;", "", "", "isRisk", "", "state", "<init>", "(ZLjava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "d", "Lcom/oplus/aiunit/vision/y4h$a;", "Lcom/oplus/aiunit/vision/y4h$b;", "Lcom/oplus/aiunit/vision/y4h$c;", "Lcom/oplus/aiunit/vision/y4h$d;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class y4h {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isRisk;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Integer state;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/y4h$a;", "Lcom/oplus/aiunit/vision/y4h;", "", "isRisk", "", "state", "<init>", "(ZI)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends y4h {
        public a(boolean z, int i) {
            super(z, Integer.valueOf(i), null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/y4h$b;", "Lcom/oplus/aiunit/vision/y4h;", "", "isRisk", "", "state", "Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;", "weekSnoreAnalysis", "Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;", "singleOsa", "<init>", "(ZLjava/lang/Integer;Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;)V", "c", "Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;", "d", "()Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;", "Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;", "()Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends y4h {

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final SnoreAnalysis weekSnoreAnalysis;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final SingleOsaInfo singleOsa;

        public b(boolean z, @Nullable Integer num, @Nullable SnoreAnalysis snoreAnalysis, @Nullable SingleOsaInfo singleOsaInfo) {
            super(z, num, null);
            this.weekSnoreAnalysis = snoreAnalysis;
            this.singleOsa = singleOsaInfo;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final SingleOsaInfo getSingleOsa() {
            return this.singleOsa;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final SnoreAnalysis getWeekSnoreAnalysis() {
            return this.weekSnoreAnalysis;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/y4h$c;", "Lcom/oplus/aiunit/vision/y4h;", "", "isRisk", "", "state", "<init>", "(ZLjava/lang/Integer;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends y4h {
        public c(boolean z, @Nullable Integer num) {
            super(z, num, null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/y4h$d;", "Lcom/oplus/aiunit/vision/y4h;", "", "isRisk", "", "state", "Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "analysis", "Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;", "singleWristInfo", "<init>", "(ZLjava/lang/Integer;Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;)V", "c", "Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "()Lcom/heytap/health/cardiovascular/model/TempCrossAnalysis;", "d", "Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;", "()Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends y4h {

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final TempCrossAnalysis analysis;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final WristTemperatureInfo singleWristInfo;

        public d(boolean z, @Nullable Integer num, @Nullable TempCrossAnalysis tempCrossAnalysis, @Nullable WristTemperatureInfo wristTemperatureInfo) {
            super(z, num, null);
            this.analysis = tempCrossAnalysis;
            this.singleWristInfo = wristTemperatureInfo;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final TempCrossAnalysis getAnalysis() {
            return this.analysis;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final WristTemperatureInfo getSingleWristInfo() {
            return this.singleWristInfo;
        }
    }

    public /* synthetic */ y4h(boolean z, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, num);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsRisk() {
        return this.isRisk;
    }

    public y4h(boolean z, Integer num) {
        this.isRisk = z;
        this.state = num;
    }
}
