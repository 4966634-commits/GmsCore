package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.service.SkipDay;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/mr;", "", "<init>", "()V", "", "startDate", "endDate", "", "Lcom/heytap/health/hrv/service/SkipDay;", "skipDayList", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "dataList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILjava/util/List;Ljava/util/List;)Ljava/util/List;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementTransform.kt\ncom/heytap/health/hrv/model/AchievementTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1869#2,2:42\n1869#2,2:44\n*S KotlinDebug\n*F\n+ 1 AchievementTransform.kt\ncom/heytap/health/hrv/model/AchievementTransform\n*L\n24#1:42,2\n30#1:44,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mr {
    @NotNull
    public final List<SkipDay> a(int startDate, int endDate, @NotNull List<SkipDay> skipDayList, @NotNull List<PhysicalMentalAchievement> dataList) {
        Intrinsics.checkNotNullParameter(skipDayList, "skipDayList");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        HashMap map = new HashMap();
        for (SkipDay skipDay : skipDayList) {
            if (!map.containsKey(Integer.valueOf(skipDay.getDate()))) {
                map.put(Integer.valueOf(skipDay.getDate()), skipDay);
            }
        }
        for (PhysicalMentalAchievement physicalMentalAchievement : dataList) {
            int date = physicalMentalAchievement.getDate();
            if (z35.h(physicalMentalAchievement) && startDate <= date && date <= endDate && !map.containsKey(Integer.valueOf(date))) {
                map.put(Integer.valueOf(date), new SkipDay(date, physicalMentalAchievement.getTodaySkipReason()));
            }
        }
        Collection collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toMutableList(collectionValues);
    }
}
