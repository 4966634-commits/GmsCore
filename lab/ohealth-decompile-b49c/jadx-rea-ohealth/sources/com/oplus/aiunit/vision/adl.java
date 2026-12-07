package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/adl;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class adl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/adl$a;", "", "<init>", "()V", "", "tag", "extraMsg", "", "Lcom/oplus/aiunit/vision/zdl;", "stepStats", "", "logType", "", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "Ljava/time/LocalDate;", "startDate", "endDate", "Lcom/heytap/databaseengine/model/SportDataDetail;", "sportDataDetails", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;)V", "TAG", "Ljava/lang/String;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStepLogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepLogHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/tools/StepLogHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1563#2:77\n1634#2,3:78\n1869#2,2:81\n*S KotlinDebug\n*F\n+ 1 StepLogHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/tools/StepLogHelper$Companion\n*L\n40#1:77\n40#1:78,3\n61#1:81,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.adl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(Companion companion, String str, String str2, List list, int i, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                i = 1;
            }
            companion.b(str, str2, list, i);
        }

        public final void a(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<? extends SportDataDetail> sportDataDetails) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(sportDataDetails, "sportDataDetails");
            f2b.o("StepDetailLog", "sportDataStat from db:" + startDate + " - " + endDate + ", detailSize:" + sportDataDetails.size());
            ArrayList arrayList = new ArrayList();
            for (SportDataDetail sportDataDetail : sportDataDetails) {
                if (sportDataDetail.getSteps() > 0) {
                    a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                    arrayList.add(new StepDetailSuspendRepo.SimpleDetail(companion.k(sportDataDetail.getStartTimestamp()), companion.k(sportDataDetail.getEndTimestamp()), sportDataDetail.getSportMode(), sportDataDetail.getSteps()));
                }
            }
            zcl.a("StepDetailLog", "sportDetail half hour:" + arrayList);
        }

        public final void b(@NotNull String tag, @NotNull String extraMsg, @NotNull List<StepStat> stepStats, int logType) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
            Intrinsics.checkNotNullParameter(stepStats, "stepStats");
            if (stepStats.isEmpty()) {
                if (logType == 0) {
                    zcl.a(tag, "stepStats is empty");
                    return;
                } else {
                    zcl.c(tag, "stepStats is empty");
                    return;
                }
            }
            List<StepStat> list = stepStats;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (StepStat stepStat : list) {
                arrayList.add(new StepDetailSuspendRepo.SimpleStepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.k(stepStat.getTimeStamp()), stepStat.getStep(), stepStat.getStepGoal(), stepStat.getDistance(), stepStat.getAltitude(), stepStat.getDuration()));
            }
            List listSubList = arrayList.subList(RangesKt.coerceAtLeast(arrayList.size() - 10, 0), arrayList.size());
            if (logType == 0) {
                zcl.a(tag, extraMsg + " :" + listSubList);
                return;
            }
            zcl.c(tag, extraMsg + " :" + listSubList);
        }

        public Companion() {
        }
    }
}
