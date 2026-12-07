package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.ComEntryCell;
import com.heytap.sports.recommend.bean.EntryCell;
import com.heytap.sports.recommend.bean.EntryData;
import com.heytap.sports.recommend.bean.EntryWTime;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthCellStatus;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.LevelEntryData;
import com.heytap.sports.recommend.bean.MenstrualStatusV2;
import com.heytap.sports.recommend.bean.MotionHealthStatus;
import com.heytap.sports.recommend.bean.NormalStatus;
import com.heytap.sports.recommend.bean.StatusEntry;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/v15;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class v15 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001e\u0010\u001cJ%\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b \u0010\u001cJ%\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\b\u0010!\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\"\u0010\u001cJ%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\b\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b$\u0010\u001cJ\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\b\u0012\u0004\u0012\u00020%0,2\b\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010+\u001a\u00020%¢\u0006\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/v15$a;", "", "<init>", "()V", "", "g", "()Ljava/lang/String;", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "data", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/recommend/bean/HealthStatus;)Ljava/lang/String;", "Lcom/heytap/sports/recommend/bean/MenstrualStatusV2;", "menstrualData", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/recommend/bean/MenstrualStatusV2;)I", "Lcom/heytap/sports/recommend/bean/EntryData;", "entry", "e", "(Lcom/heytap/sports/recommend/bean/EntryData;)Ljava/lang/String;", "standardLanguageCode", "f", "(Lcom/heytap/sports/recommend/bean/EntryData;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/sports/recommend/bean/HealthCell;", "sleepData", "Lkotlin/Pair;", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sports/recommend/bean/HealthCell;)Lkotlin/Pair;", "hrvData", "k", "motionData", CmcdData.OBJECT_TYPE_MANIFEST, "pressData", "j", "basicSignsData", "d", "", "seconds", "c", "(J)Ljava/lang/String;", "Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "status", "defaultColor", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/recommend/bean/MotionHealthStatus;J)Ljava/util/List;", "TAG", "Ljava/lang/String;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataShowUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataShowUtil.kt\ncom/heytap/sports/recommend/util/DataShowUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.v15$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.v15$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0574a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;
            public static final /* synthetic */ int[] $EnumSwitchMapping$3;

            static {
                int[] iArr = new int[MenstrualStatusV2.values().length];
                try {
                    iArr[MenstrualStatusV2.MENSTRUAL_OTHER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MenstrualStatusV2.MENSTRUAL_PERIOD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MenstrualStatusV2.PROLIFERAT_PHASE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MenstrualStatusV2.OVULATION_PERIOD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MenstrualStatusV2.LUTEAL_PHASE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MenstrualStatusV2.PRE_MENSTRUAL_PERIOD.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[NormalStatus.values().length];
                try {
                    iArr2[NormalStatus.LEVEL_ABNORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[NormalStatus.LEVEL_NORMAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[HealthCellStatus.values().length];
                try {
                    iArr3[HealthCellStatus.HEALTH_EXCELLENT.ordinal()] = 1;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[HealthCellStatus.HEALTH_GOOD.ordinal()] = 2;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr3[HealthCellStatus.HEALTH_NORMAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr3[HealthCellStatus.HEALTH_POOR.ordinal()] = 4;
                } catch (NoSuchFieldError unused12) {
                }
                $EnumSwitchMapping$2 = iArr3;
                int[] iArr4 = new int[MotionHealthStatus.values().length];
                try {
                    iArr4[MotionHealthStatus.H_NULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr4[MotionHealthStatus.REAL_POOR.ordinal()] = 2;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr4[MotionHealthStatus.POOR.ordinal()] = 3;
                } catch (NoSuchFieldError unused15) {
                }
                $EnumSwitchMapping$3 = iArr4;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ List b(Companion companion, MotionHealthStatus motionHealthStatus, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = 4294967295L;
            }
            return companion.a(motionHealthStatus, j);
        }

        @NotNull
        public final List<Long> a(@Nullable MotionHealthStatus status, long defaultColor) {
            if (status == null) {
                return CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(defaultColor), Long.valueOf(defaultColor)});
            }
            int i = C0574a.$EnumSwitchMapping$3[status.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? CollectionsKt.listOf((Object[]) new Long[]{4286628608L, 4286628608L, 4280533289L, 4280533289L}) : CollectionsKt.listOf((Object[]) new Long[]{4294102295L, 4294554636L, 4294938633L}) : CollectionsKt.listOf((Object[]) new Long[]{4294925507L, 4294924203L, 4294925444L}) : CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(defaultColor), Long.valueOf(defaultColor)});
        }

        @NotNull
        public final String c(long seconds) {
            Context contextA = jf8.a();
            if (seconds < 60) {
                String string = contextA.getString(com.heytap.sports.recommend.R$string.recommend_time_now);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (seconds < 3600) {
                String string2 = contextA.getString(com.heytap.sports.recommend.R$string.recommend_minute_before, c3d.i(seconds / 60));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            if (seconds >= 86400) {
                return "";
            }
            String string3 = contextA.getString(com.heytap.sports.recommend.R$string.recommend_hour_before, c3d.i(seconds / 3600));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }

        @NotNull
        public final Pair<Integer, Boolean> d(@Nullable HealthCell basicSignsData) {
            NormalStatus normalStatusIsNor = basicSignsData != null ? basicSignsData.isNor() : null;
            int i = normalStatusIsNor == null ? -1 : C0574a.$EnumSwitchMapping$1[normalStatusIsNor.ordinal()];
            Boolean bool = i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE;
            HealthCellStatus healthLevel = basicSignsData != null ? basicSignsData.getHealthLevel() : null;
            int i2 = healthLevel != null ? C0574a.$EnumSwitchMapping$2[healthLevel.ordinal()] : -1;
            return TuplesKt.to(Integer.valueOf(i2 != 1 ? (i2 == 2 || i2 == 3) ? com.heytap.sports.recommend.R$string.recommend_common_state_normal : i2 != 4 ? com.heytap.sports.recommend.R$string.recommend_common_no_data : com.heytap.sports.recommend.R$string.recommend_common_state_risk : com.heytap.sports.recommend.R$string.recommend_base_title_notice), bool);
        }

        @NotNull
        public final String e(@Nullable EntryData entry) {
            if (entry == null) {
                return "";
            }
            String strD = bra.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getLanguageNoCountry(...)");
            return f(entry, strD);
        }

        @NotNull
        public final String f(@NotNull EntryData entry, @NotNull String standardLanguageCode) {
            List<EntryCell> data;
            Object next;
            String entryStr;
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(standardLanguageCode, "standardLanguageCode");
            if (standardLanguageCode.length() == 0) {
                return entry.getDefaultStr();
            }
            String strReplace$default = StringsKt.replace$default(standardLanguageCode, '_', Soundex.SILENT_MARKER, false, 4, (Object) null);
            ComEntryCell trans = entry.getTrans();
            if (trans != null && (data = trans.getData()) != null) {
                Iterator<T> it = data.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(StringsKt.replace$default(((EntryCell) next).getLangCode(), '_', Soundex.SILENT_MARKER, false, 4, (Object) null), strReplace$default)) {
                        break;
                    }
                }
                EntryCell entryCell = (EntryCell) next;
                if (entryCell != null && (entryStr = entryCell.getEntryStr()) != null) {
                    String str = entryStr.length() > 0 ? entryStr : null;
                    if (str != null) {
                        return str;
                    }
                }
            }
            return entry.getDefaultStr();
        }

        @NotNull
        public final String g() {
            String strI = bm.a().i();
            int hour = LocalDateTime.now().getHour();
            String strJ = (6 > hour || hour >= 11) ? (11 > hour || hour >= 14) ? (14 > hour || hour >= 18) ? w0h.j(com.heytap.sports.recommend.R$string.recommend_main_data_time4) : w0h.j(com.heytap.sports.recommend.R$string.recommend_main_data_time3) : w0h.j(com.heytap.sports.recommend.R$string.recommend_main_data_time2) : w0h.j(com.heytap.sports.recommend.R$string.recommend_main_data_time1);
            int i = com.heytap.sports.recommend.R$string.recommend_main_data_title_1;
            if (strI == null) {
                strI = "";
            }
            return w0h.n(i, strI, strJ);
        }

        @Nullable
        public final String h(@Nullable HealthStatus data) {
            StatusEntry mainEntry;
            List<LevelEntryData> entry;
            LevelEntryData levelEntryData;
            List<EntryWTime> entryArr;
            Object next;
            if (data == null || (mainEntry = data.getMainEntry()) == null || (entry = mainEntry.getEntry()) == null || (levelEntryData = (LevelEntryData) CollectionsKt.firstOrNull((List) entry)) == null || (entryArr = levelEntryData.getEntryArr()) == null) {
                return null;
            }
            int secondOfDay = LocalTime.now().toSecondOfDay();
            Iterator<T> it = entryArr.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EntryWTime entryWTime = (EntryWTime) next;
                if (entryWTime.getEndTime() >= entryWTime.getStartTime()) {
                    if (secondOfDay >= entryWTime.getStartTime() && secondOfDay <= entryWTime.getEndTime()) {
                        break;
                    }
                } else if (secondOfDay >= entryWTime.getStartTime() || secondOfDay <= entryWTime.getEndTime()) {
                    break;
                }
            }
            EntryWTime entryWTime2 = (EntryWTime) next;
            if (entryWTime2 == null) {
                return null;
            }
            return e(entryWTime2.getEntry());
        }

        public final int i(@NotNull MenstrualStatusV2 menstrualData) {
            Intrinsics.checkNotNullParameter(menstrualData, "menstrualData");
            switch (C0574a.$EnumSwitchMapping$0[menstrualData.ordinal()]) {
                case 1:
                    return com.heytap.sports.recommend.R$string.recommend_common_no_data;
                case 2:
                    return com.heytap.sports.recommend.R$string.recommend_menstrual_v2_state1;
                case 3:
                    return com.heytap.sports.recommend.R$string.recommend_menstrual_v2_state2;
                case 4:
                    return com.heytap.sports.recommend.R$string.recommend_menstrual_v2_state3;
                case 5:
                    return com.heytap.sports.recommend.R$string.recommend_menstrual_v2_state4;
                case 6:
                    return com.heytap.sports.recommend.R$string.recommend_menstrual_v2_state5;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        public final Pair<Integer, Boolean> j(@Nullable HealthCell pressData) {
            NormalStatus normalStatusIsNor = pressData != null ? pressData.isNor() : null;
            int i = normalStatusIsNor == null ? -1 : C0574a.$EnumSwitchMapping$1[normalStatusIsNor.ordinal()];
            Boolean bool = i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE;
            HealthCellStatus healthLevel = pressData != null ? pressData.getHealthLevel() : null;
            int i2 = healthLevel != null ? C0574a.$EnumSwitchMapping$2[healthLevel.ordinal()] : -1;
            return TuplesKt.to(Integer.valueOf(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? com.heytap.sports.recommend.R$string.recommend_common_no_data : com.heytap.sports.recommend.R$string.recommend_physical_mental_state4 : com.heytap.sports.recommend.R$string.recommend_physical_mental_state3 : com.heytap.sports.recommend.R$string.recommend_physical_mental_state2 : com.heytap.sports.recommend.R$string.recommend_physical_mental_state1), bool);
        }

        @NotNull
        public final Pair<Integer, Boolean> k(@Nullable HealthCell hrvData) {
            NormalStatus normalStatusIsNor = hrvData != null ? hrvData.isNor() : null;
            int i = normalStatusIsNor == null ? -1 : C0574a.$EnumSwitchMapping$1[normalStatusIsNor.ordinal()];
            Boolean bool = i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE;
            HealthCellStatus healthLevel = hrvData != null ? hrvData.getHealthLevel() : null;
            int i2 = healthLevel != null ? C0574a.$EnumSwitchMapping$2[healthLevel.ordinal()] : -1;
            return TuplesKt.to(Integer.valueOf(i2 != 2 ? i2 != 3 ? i2 != 4 ? com.heytap.sports.recommend.R$string.recommend_common_no_data : com.heytap.sports.recommend.R$string.recommend_common_state_low : com.heytap.sports.recommend.R$string.recommend_common_state_normal_range : com.heytap.sports.recommend.R$string.recommend_common_state_high), bool);
        }

        @NotNull
        public final Pair<Integer, Boolean> l(@Nullable HealthCell sleepData) {
            NormalStatus normalStatusIsNor = sleepData != null ? sleepData.isNor() : null;
            int i = normalStatusIsNor == null ? -1 : C0574a.$EnumSwitchMapping$1[normalStatusIsNor.ordinal()];
            Boolean bool = i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE;
            HealthCellStatus healthLevel = sleepData != null ? sleepData.getHealthLevel() : null;
            int i2 = healthLevel != null ? C0574a.$EnumSwitchMapping$2[healthLevel.ordinal()] : -1;
            return TuplesKt.to(Integer.valueOf(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? com.heytap.sports.recommend.R$string.recommend_sleep_quality_no_score : com.heytap.sports.recommend.R$string.recommend_sleep_quality_state4 : com.heytap.sports.recommend.R$string.recommend_sleep_quality_state3 : com.heytap.sports.recommend.R$string.recommend_sleep_quality_state2 : com.heytap.sports.recommend.R$string.recommend_sleep_quality_state1), bool);
        }

        @NotNull
        public final Pair<Integer, Boolean> m(@Nullable HealthCell motionData) {
            NormalStatus normalStatusIsNor = motionData != null ? motionData.isNor() : null;
            int i = normalStatusIsNor == null ? -1 : C0574a.$EnumSwitchMapping$1[normalStatusIsNor.ordinal()];
            Boolean bool = i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE;
            HealthCellStatus healthLevel = motionData != null ? motionData.getHealthLevel() : null;
            int i2 = healthLevel != null ? C0574a.$EnumSwitchMapping$2[healthLevel.ordinal()] : -1;
            return TuplesKt.to(Integer.valueOf(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? com.heytap.sports.recommend.R$string.recommend_common_no_data : com.heytap.sports.recommend.R$string.recommend_sport_duration_state5 : com.heytap.sports.recommend.R$string.recommend_sport_duration_state4 : com.heytap.sports.recommend.R$string.recommend_sport_duration_state3 : com.heytap.sports.recommend.R$string.recommend_sport_duration_state2), bool);
        }

        public Companion() {
        }
    }
}
