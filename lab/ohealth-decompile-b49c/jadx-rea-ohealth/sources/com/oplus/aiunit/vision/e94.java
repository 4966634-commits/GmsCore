package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.services.CourseWatchOverlayLayout;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.HrZoneLabelKind;
import com.heytap.sports.cast.notification.NotificationHrZonePolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/e94;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "isCourseProjection", "Lcom/oplus/aiunit/vision/g94;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Z)Lcom/oplus/aiunit/vision/g94;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCourseWatchOverlayMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseWatchOverlayMapper.kt\ncom/heytap/sports/cast/course/CourseWatchOverlayMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes7.dex */
public final class e94 {

    @NotNull
    public static final e94 a = new e94();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HrZoneLabelKind.values().length];
            try {
                iArr[HrZoneLabelKind.UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HrZoneLabelKind.OUT_OF_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HrZoneLabelKind.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final CourseWatchOverlayUiState a(@NotNull Context context, @NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String heartRate = data.getHeartRate();
        String str = StringsKt.isBlank(heartRate) ? "--" : heartRate;
        String string2 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_course_watch_hr_a11y, str);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        u84 u84Var = u84.a;
        if (!u84Var.a(isCourseProjection, data)) {
            return new CourseWatchOverlayUiState(CourseWatchOverlayLayout.HEART_ONLY, str, string2, null, 0, null, 0.0f, false, null, null, null, null, null, null, data.getIsWatchConnected(), 16376, null);
        }
        wh9 wh9Var = wh9.a;
        HrZoneLabelKind hrZoneLabelKindL = wh9Var.l(data, true);
        int[] iArr = a.$EnumSwitchMapping$0;
        int i = iArr[hrZoneLabelKindL.ordinal()];
        if (i == 1) {
            string = "--";
        } else if (i == 2) {
            string = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_out_of_range);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = wh9Var.m(context, data, true);
        }
        int iB = NotificationHrZonePolicy.a.b(data);
        int iB2 = iArr[hrZoneLabelKindL.ordinal()] == 3 ? u84Var.b(HeartRateZoneHelper.a.b(iB)) : -1;
        Integer intOrNull = StringsKt.toIntOrNull(str);
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
        boolean zN = heartRateZoneHelper.n(iIntValue, data, true);
        float fC = n08.a.c(3, heartRateZoneHelper.b(iB), heartRateZoneHelper.h(data));
        CourseWatchOverlayLayout courseWatchOverlayLayout = CourseWatchOverlayLayout.FAT_BURN_FULL;
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(u84Var.b(0)), Integer.valueOf(u84Var.b(1)), Integer.valueOf(u84Var.b(2))});
        float fCoerceIn = RangesKt.coerceIn(fC, 0.0f, 1.0f);
        boolean z = hrZoneLabelKindL == HrZoneLabelKind.NORMAL && zN && data.getIsWatchConnected() && iIntValue > 0;
        String calories = data.getCalories();
        if (StringsKt.isBlank(calories)) {
            calories = "--";
        }
        if (!Intrinsics.areEqual(calories, "--") && !Intrinsics.areEqual(calories, "---")) {
            calories = tyk.a.c(calories).getFirst();
        }
        String calories2 = data.getCalories();
        String strA = (StringsKt.isBlank(calories2) || Intrinsics.areEqual(calories2, "--") || Intrinsics.areEqual(calories2, "---")) ? e13.a.a(0) : tyk.a.c(calories2).getSecond();
        String fatGrams = data.getFatGrams();
        String str2 = StringsKt.isBlank(fatGrams) ? "--" : fatGrams;
        String string3 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_fat_label);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String carbohydrateGrams = data.getCarbohydrateGrams();
        String str3 = StringsKt.isBlank(carbohydrateGrams) ? "--" : carbohydrateGrams;
        String string4 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_carbohydrate_label);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new CourseWatchOverlayUiState(courseWatchOverlayLayout, str, string2, string, iB2, listListOf, fCoerceIn, z, calories, strA, str2, string3, str3, string4, data.getIsWatchConnected());
    }
}
