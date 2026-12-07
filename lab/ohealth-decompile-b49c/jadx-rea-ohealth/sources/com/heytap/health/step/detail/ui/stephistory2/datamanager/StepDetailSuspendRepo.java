package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.StepFrequency;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.adl;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u00020\u0001:\u0003/3-B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\fJM\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001c\u0010\fJ+\u0010 \u001a\u00020\u001f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\tH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b%\u0010\fJ\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J0\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b*\u0010\u001aJ5\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u0014H\u0002¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailSuspendRepo;", "", "", "mSsoid", "<init>", "(Ljava/lang/String;)V", "Ljava/time/LocalDate;", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/zdl;", "o", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengine/model/SportDataStat;", "statFromDaily", "Lcom/heytap/databaseengine/model/HeartRateDataStat;", "statFromHeart", "Lcom/heytap/databaseengine/model/StepFrequency;", "statFreq", "", "f", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "groupUnitType", CmcdData.STREAM_TYPE_LIVE, "(Ljava/time/LocalDate;Ljava/time/LocalDate;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "stepStat", "stepFreq", "", "g", "(Ljava/util/List;Ljava/util/List;)V", "heartRateStat", "d", "(Lcom/heytap/databaseengine/model/HeartRateDataStat;)I", "n", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "e", "(Lcom/heytap/databaseengine/model/CommonBackBean;)Ljava/util/List;", "j", "Lcom/heytap/databaseengine/model/SportDataDetail;", "sportDetails", "c", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMSsoid", "()Ljava/lang/String;", "b", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailSuspendRepo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String mSsoid;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailSuspendRepo$b;", "", "Ljava/time/LocalDateTime;", TtmlNode.START, TtmlNode.END, "", "mode", "step", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDateTime;", "getStart", "()Ljava/time/LocalDateTime;", "setStart", "(Ljava/time/LocalDateTime;)V", "b", "getEnd", "setEnd", "c", "I", "getMode", "setMode", "(I)V", "d", "getStep", "setStep", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo$b, reason: from toString */
    public static final /* data */ class SimpleDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public LocalDateTime start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public LocalDateTime end;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int mode;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int step;

        public SimpleDetail(@NotNull LocalDateTime start, @NotNull LocalDateTime end, int i, int i2) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.start = start;
            this.end = end;
            this.mode = i;
            this.step = i2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleDetail)) {
                return false;
            }
            SimpleDetail simpleDetail = (SimpleDetail) other;
            return Intrinsics.areEqual(this.start, simpleDetail.start) && Intrinsics.areEqual(this.end, simpleDetail.end) && this.mode == simpleDetail.mode && this.step == simpleDetail.step;
        }

        public int hashCode() {
            return (((((this.start.hashCode() * 31) + this.end.hashCode()) * 31) + Integer.hashCode(this.mode)) * 31) + Integer.hashCode(this.step);
        }

        @NotNull
        public String toString() {
            return "SimpleDetail(start=" + this.start + ", end=" + this.end + ", mode=" + this.mode + ", step=" + this.step + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailSuspendRepo$c;", "", "Ljava/time/LocalDateTime;", "localDate", "", "step", "stepGoal", "", "distance", "altitude", "", "duration", "<init>", "(Ljava/time/LocalDateTime;IIFIJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDateTime;", "getLocalDate", "()Ljava/time/LocalDateTime;", "b", "I", "getStep", "c", "getStepGoal", "d", UserInfo.SEX_FEMALE, "getDistance", "()F", "e", "getAltitude", "f", "J", "getDuration", "()J", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo$c, reason: from toString */
    public static final /* data */ class SimpleStepStat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDateTime localDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int step;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int stepGoal;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float distance;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int altitude;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final long duration;

        public SimpleStepStat(@NotNull LocalDateTime localDate, int i, int i2, float f, int i3, long j) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            this.localDate = localDate;
            this.step = i;
            this.stepGoal = i2;
            this.distance = f;
            this.altitude = i3;
            this.duration = j;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleStepStat)) {
                return false;
            }
            SimpleStepStat simpleStepStat = (SimpleStepStat) other;
            return Intrinsics.areEqual(this.localDate, simpleStepStat.localDate) && this.step == simpleStepStat.step && this.stepGoal == simpleStepStat.stepGoal && Float.compare(this.distance, simpleStepStat.distance) == 0 && this.altitude == simpleStepStat.altitude && this.duration == simpleStepStat.duration;
        }

        public int hashCode() {
            return (((((((((this.localDate.hashCode() * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.stepGoal)) * 31) + Float.hashCode(this.distance)) * 31) + Integer.hashCode(this.altitude)) * 31) + Long.hashCode(this.duration);
        }

        @NotNull
        public String toString() {
            return "SimpleStepStat(localDate=" + this.localDate + ", step=" + this.step + ", stepGoal=" + this.stepGoal + ", distance=" + this.distance + ", altitude=" + this.altitude + ", duration=" + this.duration + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StepDetailSuspendRepo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Object k(StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 4;
        }
        return stepDetailSuspendRepo.j(localDate, localDate2, i, continuation);
    }

    public static /* synthetic */ Object m(StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 4;
        }
        return stepDetailSuspendRepo.l(localDate, localDate2, i, continuation);
    }

    public final List<TimeStampedData> c(LocalDate startDate, LocalDate endDate, List<SportDataDetail> sportDetails) {
        ArrayList arrayList = new ArrayList();
        List<SportDataDetail> list = sportDetails;
        if (list == null || list.isEmpty()) {
            while (startDate.isBefore(endDate)) {
                arrayList.add(new TimeStampedData(a.INSTANCE.p(startDate), -1.0f));
                startDate = startDate.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(startDate, "plusDays(...)");
            }
        } else {
            SportDataDetail sportDataDetail = sportDetails.get(0);
            while (startDate.isBefore(endDate)) {
                Iterator<SportDataDetail> it = sportDetails.iterator();
                while (true) {
                    if (it.hasNext()) {
                        SportDataDetail next = it.next();
                        a.Companion companion = a.INSTANCE;
                        LocalDate localDateJ = companion.j(next.getStartTimestamp());
                        if (Intrinsics.areEqual(startDate, localDateJ)) {
                            arrayList.add(new TimeStampedData(next.getStartTimestamp(), next.getSteps()));
                            sportDataDetail = next;
                        } else if (localDateJ.isAfter(startDate) || next == CollectionsKt.last((List) sportDetails)) {
                            if (!Intrinsics.areEqual(companion.j(sportDataDetail.getStartTimestamp()), startDate)) {
                                arrayList.add(new TimeStampedData(companion.p(startDate), -1.0f));
                                break;
                            }
                        }
                    }
                }
                startDate = startDate.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(startDate, "plusDays(...)");
            }
        }
        return arrayList;
    }

    public final int d(HeartRateDataStat heartRateStat) {
        String metadata = heartRateStat.getMetadata();
        if (metadata == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(metadata);
            if (jSONObject.has(HeartRateDataStat.WALK_AVG_HR)) {
                return jSONObject.getInt(HeartRateDataStat.WALK_AVG_HR);
            }
            return 0;
        } catch (Exception e) {
            f2b.g("StepDetailRepository", "getWalkAvgHeartRate:" + e.getMessage());
            return 0;
        }
    }

    public final List<Object> e(CommonBackBean result) {
        if (result.getErrorCode() != 0 || !(result.getObj() instanceof List)) {
            return CollectionsKt.emptyList();
        }
        Object obj = result.getObj();
        List<Object> list = obj instanceof List ? (List) obj : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<StepStat> f(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<? extends SportDataStat> statFromDaily, @NotNull List<? extends HeartRateDataStat> statFromHeart, @NotNull List<StepFrequency> statFreq) {
        char c;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(statFromDaily, "statFromDaily");
        Intrinsics.checkNotNullParameter(statFromHeart, "statFromHeart");
        Intrinsics.checkNotNullParameter(statFreq, "statFreq");
        f2b.o("StepDetailRepository", "handleStat begin");
        ArrayList arrayList = new ArrayList();
        List<? extends SportDataStat> list = statFromDaily;
        if (list.isEmpty() && statFromHeart.isEmpty()) {
            arrayList.add(new StepStat(a.INSTANCE.p(endDate), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null));
        } else if (!list.isEmpty() || statFromHeart.isEmpty()) {
            int i = 1000;
            if (list.isEmpty() || !statFromHeart.isEmpty()) {
                Iterator<? extends SportDataStat> it = statFromDaily.iterator();
                while (it.hasNext()) {
                    SportDataStat next = it.next();
                    Iterator<? extends HeartRateDataStat> it2 = statFromHeart.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            HeartRateDataStat next2 = it2.next();
                            if (next.getDate() == next2.getDate()) {
                                SportDataStat sportDataStat = next;
                                arrayList.add(new StepStat(h55.a(next.getDate()), next.getTotalSteps(), next.getTotalSteps(), next.getTotalSteps(), 0, next.getCurrentDayStepsGoal(), (int) (next.getTotalCalories() / 1000), sportDataStat.getCurrentDayCaloriesGoal() / 1000, sportDataStat.getTotalDistance() / 1000, 0, sportDataStat.getTotalAltitudeOffset() / 30, 0, d(next2), sportDataStat.getTotalDuration() / 60000, null, 0, 0, 0, 245760, null));
                                break;
                            }
                            SportDataStat sportDataStat2 = next;
                            if (next2 == CollectionsKt.last((List) statFromHeart)) {
                                c = 60000;
                                arrayList.add(new StepStat(h55.a(sportDataStat2.getDate()), sportDataStat2.getTotalSteps(), sportDataStat2.getTotalSteps(), sportDataStat2.getTotalSteps(), 0, sportDataStat2.getCurrentDayStepsGoal(), (int) (sportDataStat2.getTotalCalories() / 1000), sportDataStat2.getCurrentDayCaloriesGoal() / 1000, sportDataStat2.getTotalDistance() / 1000, 0, sportDataStat2.getTotalAltitudeOffset() / 30, 0, -1, sportDataStat2.getTotalDuration() / 60000, null, 0, 0, 0, 245760, null));
                            } else {
                                c = 60000;
                            }
                            next = sportDataStat2;
                        }
                    }
                }
            } else {
                Iterator<? extends SportDataStat> it3 = statFromDaily.iterator();
                while (it3.hasNext()) {
                    SportDataStat next3 = it3.next();
                    arrayList.add(new StepStat(h55.a(next3.getDate()), next3.getTotalSteps(), 0, 0, 0, next3.getCurrentDayStepsGoal(), (int) (next3.getTotalCalories() / i), next3.getCurrentDayCaloriesGoal() / i, next3.getTotalDistance() / i, 0, next3.getTotalAltitudeOffset() / 30, 0, 0, next3.getTotalDuration() / 60000, null, 0, 0, 0, 252444, null));
                    it3 = it3;
                    i = 1000;
                }
            }
        } else {
            for (HeartRateDataStat heartRateDataStat : statFromHeart) {
                arrayList.add(new StepStat(h55.a(heartRateDataStat.getDate()), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, d(heartRateDataStat), 0L, null, 0, 0, 0, 258046, null));
            }
        }
        f2b.o("StepDetailRepository", "handleStat,startDate:" + startDate + ",endDate:" + endDate + ",stepStatSize:" + arrayList.size());
        g(arrayList, statFreq);
        return arrayList;
    }

    public final void g(List<StepStat> stepStat, List<StepFrequency> stepFreq) {
        List<StepFrequency> list;
        List<StepStat> list2 = stepStat;
        if (list2 == null || list2.isEmpty() || (list = stepFreq) == null || list.isEmpty()) {
            return;
        }
        for (StepStat stepStat2 : stepStat) {
            Iterator<StepFrequency> it = stepFreq.iterator();
            while (true) {
                if (it.hasNext()) {
                    StepFrequency next = it.next();
                    if (a.INSTANCE.x(h55.a(next.getDate()), stepStat2.getTimeStamp())) {
                        stepStat2.x(RangesKt.coerceAtMost(next.getMin(), next.getMax()));
                        stepStat2.w(RangesKt.coerceAtLeast(next.getMax(), next.getMin()));
                        break;
                    }
                }
            }
        }
    }

    @Nullable
    public final Object h(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull Continuation<? super List<StepStat>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new StepDetailSuspendRepo$queryDayStat$2(this, localDate, localDate2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull Continuation<? super List<? extends TimeStampedData>> continuation) {
        StepDetailSuspendRepo$queryDetail$1 stepDetailSuspendRepo$queryDetail$1;
        long j;
        LocalDate localDate3 = localDate;
        LocalDate localDate4 = localDate2;
        if (continuation instanceof StepDetailSuspendRepo$queryDetail$1) {
            stepDetailSuspendRepo$queryDetail$1 = (StepDetailSuspendRepo$queryDetail$1) continuation;
            int i = stepDetailSuspendRepo$queryDetail$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stepDetailSuspendRepo$queryDetail$1.label = i - Integer.MIN_VALUE;
            } else {
                stepDetailSuspendRepo$queryDetail$1 = new StepDetailSuspendRepo$queryDetail$1(this, continuation);
            }
        }
        Object objC = stepDetailSuspendRepo$queryDetail$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stepDetailSuspendRepo$queryDetail$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("StepDetailRepository", "queryDetail " + localDate3 + " - " + localDate4 + Consistents.SPLIT_DOS + jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            a.Companion companion = a.INSTANCE;
            dataReadOption.setStartTime(companion.p(localDate3));
            LocalDate localDatePlusDays = localDate4.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            dataReadOption.setEndTime(companion.p(localDatePlusDays));
            dataReadOption.setDataTable(1001);
            dataReadOption.setGroupUnitType(11);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setIsParse(Intrinsics.areEqual(localDate4, LocalDate.now()) ? 2 : 0);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stepDetailSuspendRepo$queryDetail$1.L$0 = localDate3;
            stepDetailSuspendRepo$queryDetail$1.L$1 = localDate4;
            stepDetailSuspendRepo$queryDetail$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            j = jCurrentTimeMillis;
            stepDetailSuspendRepo$queryDetail$1.J$0 = j;
            stepDetailSuspendRepo$queryDetail$1.label = 1;
            objC = qeh.c(sportHealthData, stepDetailSuspendRepo$queryDetail$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = stepDetailSuspendRepo$queryDetail$1.J$0;
            LocalDate localDate5 = (LocalDate) stepDetailSuspendRepo$queryDetail$1.L$1;
            LocalDate localDate6 = (LocalDate) stepDetailSuspendRepo$queryDetail$1.L$0;
            ResultKt.throwOnFailure(objC);
            j = j2;
            localDate3 = localDate6;
            localDate4 = localDate5;
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<? extends SportDataDetail> listE = e((CommonBackBean) objC);
        Intrinsics.checkNotNull(listE, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportDataDetail>");
        adl.INSTANCE.a(localDate3, localDate4, listE);
        f2b.o("StepDetailRepository", "queryDetail " + localDate3 + ", cost:" + (System.currentTimeMillis() - j));
        LocalDate localDatePlusDays2 = localDate4.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
        return c(localDate3, localDatePlusDays2, CollectionsKt.toMutableList((Collection) listE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(LocalDate localDate, LocalDate localDate2, int i, Continuation<? super List<? extends HeartRateDataStat>> continuation) {
        StepDetailSuspendRepo$queryHeartRateHistoryStatData$1 stepDetailSuspendRepo$queryHeartRateHistoryStatData$1;
        long j;
        if (continuation instanceof StepDetailSuspendRepo$queryHeartRateHistoryStatData$1) {
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1 = (StepDetailSuspendRepo$queryHeartRateHistoryStatData$1) continuation;
            int i2 = stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                stepDetailSuspendRepo$queryHeartRateHistoryStatData$1 = new StepDetailSuspendRepo$queryHeartRateHistoryStatData$1(this, continuation);
            }
        }
        Object objC = stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("StepDetailRepository", "queryHeartRateHistoryStatData " + localDate + "-" + localDate2 + Consistents.SPLIT_DOS + jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            a.Companion companion = a.INSTANCE;
            dataReadOption.setStartTime(companion.p(localDate));
            dataReadOption.setEndTime(companion.p(localDate2));
            dataReadOption.setDataTable(1009);
            dataReadOption.setGroupUnitType(i);
            dataReadOption.setSortOrder(0);
            ?? r2 = h55.i(System.currentTimeMillis()) <= h55.i(dataReadOption.getEndTime()) ? 1 : 0;
            if (r2 != 0) {
                dataReadOption.setIsParse(2);
            }
            f2b.o("StepDetailRepository", "queryHeartRateHistoryStatData sameDay is " + ((boolean) r2));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.I$0 = i;
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.J$0 = jCurrentTimeMillis;
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.I$1 = r2;
            stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.label = 1;
            objC = qeh.c(sportHealthData, stepDetailSuspendRepo$queryHeartRateHistoryStatData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = stepDetailSuspendRepo$queryHeartRateHistoryStatData$1.J$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        f2b.o("StepDetailRepository", "queryHeartRateHistoryStatData cost:" + (System.currentTimeMillis() - j));
        List<Object> listE = e((CommonBackBean) objC);
        Intrinsics.checkNotNull(listE, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.HeartRateDataStat>");
        return listE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, int i, @NotNull Continuation<? super List<? extends SportDataStat>> continuation) {
        StepDetailSuspendRepo$queryStatInDailyActTable$1 stepDetailSuspendRepo$queryStatInDailyActTable$1;
        LocalDate localDate3;
        long j;
        if (continuation instanceof StepDetailSuspendRepo$queryStatInDailyActTable$1) {
            stepDetailSuspendRepo$queryStatInDailyActTable$1 = (StepDetailSuspendRepo$queryStatInDailyActTable$1) continuation;
            int i2 = stepDetailSuspendRepo$queryStatInDailyActTable$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stepDetailSuspendRepo$queryStatInDailyActTable$1.label = i2 - Integer.MIN_VALUE;
            } else {
                stepDetailSuspendRepo$queryStatInDailyActTable$1 = new StepDetailSuspendRepo$queryStatInDailyActTable$1(this, continuation);
            }
        }
        Object objC = stepDetailSuspendRepo$queryStatInDailyActTable$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = stepDetailSuspendRepo$queryStatInDailyActTable$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("StepDetailRepository", "queryStatInDailyActTable " + localDate + "-" + localDate2 + ", curTime:" + jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            a.Companion companion = a.INSTANCE;
            dataReadOption.setStartTime(companion.p(localDate));
            dataReadOption.setEndTime(companion.p(localDate2));
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1002);
            dataReadOption.setGroupUnitType(i);
            dataReadOption.setSortOrder(0);
            if (h55.i(System.currentTimeMillis()) <= h55.i(dataReadOption.getEndTime())) {
                dataReadOption.setIsParse(2);
            }
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stepDetailSuspendRepo$queryStatInDailyActTable$1.L$0 = localDate;
            stepDetailSuspendRepo$queryStatInDailyActTable$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
            stepDetailSuspendRepo$queryStatInDailyActTable$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stepDetailSuspendRepo$queryStatInDailyActTable$1.I$0 = i;
            stepDetailSuspendRepo$queryStatInDailyActTable$1.J$0 = jCurrentTimeMillis;
            stepDetailSuspendRepo$queryStatInDailyActTable$1.label = 1;
            objC = qeh.c(sportHealthData, stepDetailSuspendRepo$queryStatInDailyActTable$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            localDate3 = localDate;
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = stepDetailSuspendRepo$queryStatInDailyActTable$1.J$0;
            localDate3 = (LocalDate) stepDetailSuspendRepo$queryStatInDailyActTable$1.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        f2b.o("StepDetailRepository", "queryStatInDailyActTable " + localDate3 + ", cost:" + (System.currentTimeMillis() - j));
        if (commonBackBean.getErrorCode() != 0) {
            return CollectionsKt.emptyList();
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(LocalDate localDate, LocalDate localDate2, Continuation<? super List<StepFrequency>> continuation) {
        StepDetailSuspendRepo$queryStepFreq$1 stepDetailSuspendRepo$queryStepFreq$1;
        long jCurrentTimeMillis;
        if (continuation instanceof StepDetailSuspendRepo$queryStepFreq$1) {
            stepDetailSuspendRepo$queryStepFreq$1 = (StepDetailSuspendRepo$queryStepFreq$1) continuation;
            int i = stepDetailSuspendRepo$queryStepFreq$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stepDetailSuspendRepo$queryStepFreq$1.label = i - Integer.MIN_VALUE;
            } else {
                stepDetailSuspendRepo$queryStepFreq$1 = new StepDetailSuspendRepo$queryStepFreq$1(this, continuation);
            }
        }
        Object objC = stepDetailSuspendRepo$queryStepFreq$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stepDetailSuspendRepo$queryStepFreq$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("StepDetailRepository", "queryStepFreq " + localDate + "-" + localDate2 + ", curTime:" + jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            dataReadOption.setStartTime(b.m(localDate));
            dataReadOption.setEndTime(b.c(b.m(localDate2)));
            dataReadOption.setDataTable(1001);
            dataReadOption.setSortOrder(0);
            dataReadOption.setDataReadType("activity_step_frequency");
            boolean z = h55.i(System.currentTimeMillis()) <= h55.i(dataReadOption.getEndTime());
            dataReadOption.setIsParse(0);
            f2b.c("StepDetailRepository", "queryStepFreq sameDay is " + z);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stepDetailSuspendRepo$queryStepFreq$1.L$0 = localDate;
            stepDetailSuspendRepo$queryStepFreq$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
            stepDetailSuspendRepo$queryStepFreq$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stepDetailSuspendRepo$queryStepFreq$1.J$0 = jCurrentTimeMillis;
            stepDetailSuspendRepo$queryStepFreq$1.label = 1;
            objC = qeh.c(sportHealthData, stepDetailSuspendRepo$queryStepFreq$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = stepDetailSuspendRepo$queryStepFreq$1.J$0;
            LocalDate localDate3 = (LocalDate) stepDetailSuspendRepo$queryStepFreq$1.L$0;
            ResultKt.throwOnFailure(objC);
            jCurrentTimeMillis = j;
            localDate = localDate3;
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        f2b.o("StepDetailRepository", "queryStepFreq " + localDate + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        List<Object> listE = e((CommonBackBean) objC);
        Intrinsics.checkNotNull(listE, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.StepFrequency>");
        return listE;
    }

    @Nullable
    public final Object o(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull Continuation<? super List<StepStat>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new StepDetailSuspendRepo$queryWeekStat$2(this, localDate, localDate2, null), continuation);
    }

    public StepDetailSuspendRepo(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.mSsoid = mSsoid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StepDetailSuspendRepo(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(str, "getSsoid(...)");
        }
        this(str);
    }
}
