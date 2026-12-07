package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.oplus.aiunit.vision.gm8;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/uz4;", "", "<init>", "()V", "", "startTime", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "dataList", "", "c", "(JLjava/util/List;)Ljava/util/List;", "endTime", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "", "type", "e", "(JJLjava/util/List;I)Ljava/util/List;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;)Ljava/util/List;", "b", "d", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataProcess.kt\ncom/heytap/health/hrv/model/DataProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n774#2:170\n865#2,2:171\n1869#2,2:173\n1056#2:175\n*S KotlinDebug\n*F\n+ 1 DataProcess.kt\ncom/heytap/health/hrv/model/DataProcess\n*L\n44#1:170\n44#1:171,2\n105#1:173,2\n167#1:175\n*E\n"})
/* loaded from: classes10.dex */
public final class uz4 {
    @NotNull
    public final List<PhysicalMentalAchievement> a(long startTime, long endTime, @NotNull List<PhysicalMentalAchievement> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        LocalDate localDateG = gm8.INSTANCE.g(startTime);
        long jAbs = (long) (Math.abs(r0.g(endTime).toEpochDay() - localDateG.toEpochDay()) + 1);
        for (long j = 0; j < jAbs; j++) {
            PhysicalMentalAchievement physicalMentalAchievement = new PhysicalMentalAchievement();
            LocalDate localDatePlusDays = localDateG.plusDays(j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            physicalMentalAchievement.setDate(h55.i(z45.x(localDatePlusDays)));
            arrayList.add(physicalMentalAchievement);
        }
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            for (long j2 = 0; j2 < jAbs; j2++) {
                int i2 = (int) j2;
                if (dataList.get(i).getDate() == ((PhysicalMentalAchievement) arrayList.get(i2)).getDate()) {
                    arrayList.set(i2, dataList.get(i));
                }
            }
        }
        return arrayList;
    }

    public final List<PhysicalMentalStat> b(long startTime, long endTime, List<PhysicalMentalStat> dataList) {
        ArrayList arrayList = new ArrayList();
        LocalDate localDateG = gm8.INSTANCE.g(startTime);
        long jAbs = (long) (Math.abs(r2.g(endTime).toEpochDay() - localDateG.toEpochDay()) + 1);
        for (long j = 0; j < jAbs; j++) {
            PhysicalMentalStat physicalMentalStat = new PhysicalMentalStat(null, 0, null, null, 0, 0, 0, 0, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, ViewCompat.MEASURED_SIZE_MASK, null);
            LocalDate localDatePlusDays = localDateG.plusDays(j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            physicalMentalStat.setDate(h55.i(z45.x(localDatePlusDays)));
            arrayList.add(physicalMentalStat);
        }
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            for (long j2 = 0; j2 < jAbs; j2++) {
                int i2 = (int) j2;
                if (dataList.get(i).getDate() == ((PhysicalMentalStat) arrayList.get(i2)).getDate()) {
                    arrayList.set(i2, dataList.get(i));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<PhysicalMentalStatus> c(long startTime, @NotNull List<PhysicalMentalStatus> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        if (dataList.isEmpty()) {
            gm8.Companion companion = gm8.INSTANCE;
            long jK = companion.k(companion.g(startTime));
            LocalDate localDatePlusDays = companion.g(startTime).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            long jK2 = companion.k(localDatePlusDays);
            arrayList.add(new PhysicalMentalStatus(null, jK, null, null, 0, 0, 0, 0, 0, 509, null));
            arrayList.add(new PhysicalMentalStatus(null, jK2, null, null, 0, 0, 0, 0, 0, 509, null));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : dataList) {
            if (((PhysicalMentalStatus) obj).getStress() > 0) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final List<PhysicalMentalStat> d(long startTime, long endTime, List<PhysicalMentalStat> dataList) {
        ArrayList arrayList = new ArrayList();
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateO = z45.o(companion.g(startTime));
        long totalMonths = Period.between(localDateO, z45.o(companion.g(endTime))).toTotalMonths() + 1;
        for (long j = 0; j < totalMonths; j++) {
            PhysicalMentalStat physicalMentalStat = new PhysicalMentalStat(null, 0, null, null, 0, 0, 0, 0, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, ViewCompat.MEASURED_SIZE_MASK, null);
            LocalDate localDatePlusMonths = localDateO.plusMonths(j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            physicalMentalStat.setDate(h55.i(z45.x(localDatePlusMonths)));
            arrayList.add(physicalMentalStat);
        }
        for (PhysicalMentalStat physicalMentalStat2 : dataList) {
            physicalMentalStat2.setDate(h55.i(z45.x(z45.o(z45.t(h55.a(physicalMentalStat2.getDate()))))));
        }
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            for (long j2 = 0; j2 < totalMonths; j2++) {
                int i2 = (int) j2;
                if (dataList.get(i).getDate() == ((PhysicalMentalStat) arrayList.get(i2)).getDate()) {
                    arrayList.set(i2, dataList.get(i));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<PhysicalMentalStat> e(long startTime, long endTime, @NotNull List<PhysicalMentalStat> dataList, int type) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return type == 4 ? b(startTime, endTime, dataList) : d(startTime, endTime, dataList);
    }
}
