package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.sunshine.bean.VitaminIntakeRecord;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ3\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u00170\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u00170\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/mmo;", "", "<init>", "()V", "", "Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;", "vitaminIntakeRecords", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "sunshineStats", "", "currentDate", "Lcom/oplus/aiunit/vision/nmo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/List;I)Lcom/oplus/aiunit/vision/nmo;", "d", "(Ljava/util/List;)I", "records", "c", "intakeRecords", "startDate", "Lcom/oplus/aiunit/vision/omo;", "b", "(Ljava/util/List;Ljava/util/List;I)Lcom/oplus/aiunit/vision/omo;", "Lkotlin/Pair;", "", "f", "(Ljava/util/List;I)Ljava/util/List;", "e", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitaminAnalyze.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitaminAnalyze.kt\ncom/heytap/health/sunshine/viewmodel/VitaminAnalyze\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n774#2:182\n865#2,2:183\n774#2:185\n865#2,2:186\n774#2:188\n865#2,2:189\n1563#2:191\n1634#2,3:192\n774#2:196\n865#2,2:197\n1#3:195\n*S KotlinDebug\n*F\n+ 1 VitaminAnalyze.kt\ncom/heytap/health/sunshine/viewmodel/VitaminAnalyze\n*L\n46#1:182\n46#1:183,2\n51#1:185\n51#1:186,2\n89#1:188\n89#1:189,2\n92#1:191\n92#1:192,3\n166#1:196\n166#1:197,2\n*E\n"})
/* loaded from: classes11.dex */
public final class mmo {
    @NotNull
    public final VitaminAnalyzeData a(@NotNull List<VitaminIntakeRecord> vitaminIntakeRecords, @NotNull List<SunshineStat> sunshineStats, int currentDate) {
        Intrinsics.checkNotNullParameter(vitaminIntakeRecords, "vitaminIntakeRecords");
        Intrinsics.checkNotNullParameter(sunshineStats, "sunshineStats");
        VitaminAnalyzeData vitaminAnalyzeData = new VitaminAnalyzeData(0, 0, 0, null, 15, null);
        LocalDate localDateMinusDays = z45.t(h55.a(currentDate)).minusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        int i = h55.i(z45.x(localDateMinusDays));
        ArrayList arrayList = new ArrayList();
        for (Object obj : vitaminIntakeRecords) {
            int i2 = h55.i(((VitaminIntakeRecord) obj).getTimestampMillis());
            if (i <= i2 && i2 <= currentDate) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int vitaminDIngestion = 0;
        for (Object obj2 : sunshineStats) {
            SunshineStat sunshineStat = (SunshineStat) obj2;
            if (currentDate == sunshineStat.getDate()) {
                vitaminDIngestion = sunshineStat.getVitaminDIngestion();
            }
            int date = sunshineStat.getDate();
            if (i <= date && date <= currentDate) {
                arrayList2.add(obj2);
            }
        }
        f2b.c("VitaminAnalyzeVM", "currentView sizes: intakeRecords=" + arrayList.size() + ", sunshineStats=" + arrayList2.size());
        vitaminAnalyzeData.h(vitaminDIngestion);
        vitaminAnalyzeData.g(d(arrayList2));
        vitaminAnalyzeData.f(c(arrayList));
        vitaminAnalyzeData.e(b(arrayList, arrayList2, i));
        return vitaminAnalyzeData;
    }

    public final VitaminChartData b(List<VitaminIntakeRecord> intakeRecords, List<SunshineStat> sunshineStats, int startDate) {
        VitaminChartData vitaminChartData = new VitaminChartData(0, null, null, 7, null);
        vitaminChartData.e(startDate);
        vitaminChartData.f(f(sunshineStats, startDate));
        vitaminChartData.d(e(intakeRecords, startDate));
        return vitaminChartData;
    }

    public final int c(List<VitaminIntakeRecord> records) {
        int intakeIU = 0;
        if (records.isEmpty()) {
            return 0;
        }
        Iterator<T> it = records.iterator();
        while (it.hasNext()) {
            intakeIU += ((VitaminIntakeRecord) it.next()).getIntakeIU();
        }
        return MathKt.roundToInt(intakeIU / 7.0d);
    }

    public final int d(List<SunshineStat> sunshineStats) {
        if (sunshineStats.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sunshineStats) {
            if (((SunshineStat) obj).getVitaminD() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((SunshineStat) it.next()).getVitaminD()));
        }
        return MathKt.roundToInt(CollectionsKt.averageOfInt(arrayList2));
    }

    public final List<Pair<Integer, Float>> e(List<VitaminIntakeRecord> intakeRecords, int startDate) {
        LocalDate localDateT = z45.t(h55.a(startDate));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 7; i++) {
            LocalDate localDatePlusDays = localDateT.plusDays(i);
            Intrinsics.checkNotNull(localDatePlusDays);
            long jX = z45.x(localDatePlusDays);
            long j = (86400000 + jX) - 1;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : intakeRecords) {
                long timestampMillis = ((VitaminIntakeRecord) obj).getTimestampMillis();
                if (jX <= timestampMillis && timestampMillis <= j) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            int intakeIU = 0;
            while (it.hasNext()) {
                intakeIU += ((VitaminIntakeRecord) it.next()).getIntakeIU();
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(i), Float.valueOf(intakeIU)));
        }
        return arrayList;
    }

    public final List<Pair<Integer, Float>> f(List<SunshineStat> sunshineStats, int startDate) {
        Object next;
        LocalDate localDateT = z45.t(h55.a(startDate));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 7; i++) {
            LocalDate localDatePlusDays = localDateT.plusDays(i);
            Intrinsics.checkNotNull(localDatePlusDays);
            int i2 = h55.i(z45.x(localDatePlusDays));
            Iterator<T> it = sunshineStats.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((SunshineStat) next).getDate() == i2) {
                    break;
                }
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(i), Float.valueOf(((SunshineStat) next) != null ? r3.getVitaminD() : 0.0f)));
        }
        return arrayList;
    }
}
