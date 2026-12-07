package com.heytap.health.menstrual_period.device;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Cycle;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleSetting;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$OvulationDataV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Period;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PeriodV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Symptom;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yfn;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/menstrual_period/device/a;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0011¢\u0006\u0004\b\u001f\u0010\u0015J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020'0\u0011H\u0002¢\u0006\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/heytap/health/menstrual_period/device/a$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleData;", "cycle", "", "e", "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleData;)Ljava/lang/String;", "", "", "j", "(I)J", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleSetting;", "cycleSetting", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleSetting;)Ljava/lang/String;", "", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$SymptomPerDay;", "symptomList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)Ljava/lang/String;", "Lcom/heytap/health/protocol/workout/WorkoutProto$ErrorCode;", "errorCode", "g", "(Lcom/heytap/health/protocol/workout/WorkoutProto$ErrorCode;)Ljava/lang/String;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleV2;", "f", "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$CycleV2;)Ljava/lang/String;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$PeriodV2;", "periodList", "d", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$OvulationDataV2;", "ovulation", "b", "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$OvulationDataV2;)Ljava/lang/String;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Cycle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Cycle;)Ljava/lang/String;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$Period;", "c", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCycleDevicePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleDevicePrinter.kt\ncom/heytap/health/menstrual_period/device/CycleDevicePrinter$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1563#2:129\n1634#2,3:130\n1869#2:133\n1869#2,2:134\n1870#2:136\n1869#2,2:137\n1563#2:139\n1634#2,3:140\n1869#2:143\n1869#2,2:144\n1870#2:146\n1563#2:147\n1634#2,3:148\n*S KotlinDebug\n*F\n+ 1 CycleDevicePrinter.kt\ncom/heytap/health/menstrual_period/device/CycleDevicePrinter$Companion\n*L\n16#1:129\n16#1:130,3\n23#1:133\n27#1:134,2\n23#1:136\n34#1:137,2\n62#1:139\n62#1:140,3\n85#1:143\n89#1:144,2\n85#1:146\n112#1:147\n112#1:148,3\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.device.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(MenstrualCycle$Cycle cycle) {
            LocalDateTime localDateTimeC = y45.C(j(cycle.getCycleStartDate()), null, 1, null);
            long j = j(cycle.getCycleStartDate());
            int cycleDurationDays = cycle.getCycleDurationDays();
            List<MenstrualCycle$Period> cyclePeriodList = cycle.getCyclePeriodList();
            Intrinsics.checkNotNullExpressionValue(cyclePeriodList, "getCyclePeriodList(...)");
            return "cycleStartDate:" + localDateTimeC + "-" + j + ", durationDays:" + cycleDurationDays + ", period:" + c(cyclePeriodList);
        }

        @NotNull
        public final String b(@NotNull MenstrualCycle$OvulationDataV2 ovulation) {
            Intrinsics.checkNotNullParameter(ovulation, "ovulation");
            return "ovulationStartDay = " + yfn.a(j(ovulation.getOvulationStartDay())) + "; ovulationEndDay = " + yfn.a(j(ovulation.getOvulationEndDay())) + "; ovulationDay = " + yfn.a(j(ovulation.getOvulationDay())) + "; ModifiedTime = " + yfn.a(j(ovulation.getModifiedTime()));
        }

        public final String c(List<MenstrualCycle$Period> periodList) {
            List<MenstrualCycle$Period> list = periodList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MenstrualCycle$Period menstrualCycle$Period : list) {
                int startDayOffset = menstrualCycle$Period.getStartDayOffset();
                int durationDays = menstrualCycle$Period.getDurationDays();
                Companion companion = a.INSTANCE;
                arrayList.add("period startDayOffset:" + startDayOffset + ",duration:" + durationDays + ",periodModifiedTime:" + y45.C(companion.j(menstrualCycle$Period.getPeriodModifiedTime()), null, 1, null) + "-" + companion.j(menstrualCycle$Period.getPeriodModifiedTime()) + ",closeStatus:" + menstrualCycle$Period.getPeriodCloseType() + "\n");
            }
            return arrayList.toString();
        }

        @NotNull
        public final String d(@NotNull List<MenstrualCycle$PeriodV2> periodList) {
            Intrinsics.checkNotNullParameter(periodList, "periodList");
            List<MenstrualCycle$PeriodV2> list = periodList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2 : list) {
                Companion companion = a.INSTANCE;
                arrayList.add("periodStartDay = " + yfn.a(companion.j(menstrualCycle$PeriodV2.getPeriodStartDay())) + "; periodEndDay = " + yfn.a(companion.j(menstrualCycle$PeriodV2.getPeriodEndDay())) + "; periodModifiedTime = " + yfn.a(companion.j(menstrualCycle$PeriodV2.getPeriodModifiedTime())) + "; periodCloseType = " + menstrualCycle$PeriodV2.getPeriodCloseType() + "; ");
            }
            return arrayList.toString();
        }

        @NotNull
        public final String e(@NotNull MenstrualCycle$CycleData cycle) {
            Intrinsics.checkNotNullParameter(cycle, "cycle");
            int size = cycle.getCycleListList().size();
            List<MenstrualCycle$Cycle> cycleListList = cycle.getCycleListList();
            Intrinsics.checkNotNullExpressionValue(cycleListList, "getCycleListList(...)");
            List<MenstrualCycle$Cycle> list = cycleListList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MenstrualCycle$Cycle menstrualCycle$Cycle : list) {
                Companion companion = a.INSTANCE;
                Intrinsics.checkNotNull(menstrualCycle$Cycle);
                arrayList.add(companion.a(menstrualCycle$Cycle));
            }
            return "cycleListSize:" + size + Consistents.SPLIT_DOS + arrayList;
        }

        @NotNull
        public final String f(@NotNull MenstrualCycle$CycleV2 cycle) {
            Intrinsics.checkNotNullParameter(cycle, "cycle");
            String strA = yfn.a(cycle.getCycleStartDate() * 1000);
            String strA2 = yfn.a(cycle.getCycleEndDate() * 1000);
            List<MenstrualCycle$PeriodV2> cyclePeriodList = cycle.getCyclePeriodList();
            Intrinsics.checkNotNullExpressionValue(cyclePeriodList, "getCyclePeriodList(...)");
            String strD = d(cyclePeriodList);
            MenstrualCycle$OvulationDataV2 ovulation = cycle.getOvulation();
            Intrinsics.checkNotNullExpressionValue(ovulation, "getOvulation(...)");
            return "cycleStartDate = " + strA + "; cycleEndDate = " + strA2 + "; periodList  = " + strD + " ovulation = " + b(ovulation) + " ";
        }

        @NotNull
        public final String g(@NotNull WorkoutProto$ErrorCode errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return "errorCode:" + errorCode.getCode() + ", msg:" + errorCode.getExtraData();
        }

        @NotNull
        public final String h(@NotNull MenstrualCycle$CycleSetting cycleSetting) {
            Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
            return "cycleSetting cycleDur:" + cycleSetting.getUserCycleDur() + ",periodDur: " + cycleSetting.getUserPeriodDur() + ",modifiedTime:" + y45.C(j(cycleSetting.getModifiedTime()), null, 1, null) + "-" + j(cycleSetting.getModifiedTime()) + ",lastPeriod:" + y45.C(j(cycleSetting.getUserLastPeriod()), null, 1, null);
        }

        @NotNull
        public final String i(@NotNull List<MenstrualCycle$SymptomPerDay> symptomList) {
            Intrinsics.checkNotNullParameter(symptomList, "symptomList");
            StringBuilder sb = new StringBuilder();
            sb.append("symptomSize:" + symptomList.size() + Consistents.CONTACT_DOS);
            for (MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay : symptomList) {
                sb.append("date:" + y45.C(a.INSTANCE.j(menstrualCycle$SymptomPerDay.getCreateTime()), null, 1, null));
                sb.append(Consistents.CONTACT_DOS);
                sb.append("symptomList:[");
                List<MenstrualCycle$Symptom> symptomList2 = menstrualCycle$SymptomPerDay.getSymptomList();
                Intrinsics.checkNotNullExpressionValue(symptomList2, "getSymptomList(...)");
                for (MenstrualCycle$Symptom menstrualCycle$Symptom : symptomList2) {
                    sb.append("symptom(");
                    sb.append("type:");
                    sb.append(menstrualCycle$Symptom.getSymptomType());
                    sb.append(",value:");
                    sb.append(menstrualCycle$Symptom.getSymptomValue());
                    sb.append(",modified:" + menstrualCycle$Symptom.getModifiedTime());
                    sb.append("),");
                }
                sb.append("];");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final long j(int i) {
            return i * 1000;
        }

        public Companion() {
        }
    }
}
