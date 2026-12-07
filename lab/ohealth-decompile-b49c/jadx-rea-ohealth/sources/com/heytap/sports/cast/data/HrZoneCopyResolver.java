package com.heytap.sports.cast.data;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.sportcast.R$string;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/cast/data/HrZoneCopyResolver;", "", "<init>", "()V", "", "hrZonesVersion", "Lcom/heytap/sports/cast/data/HrZoneCopyResolver$CopySet;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/cast/data/HrZoneCopyResolver$CopySet;", "zone", "Lcom/heytap/sports/cast/data/a;", "context", "d", "(ILcom/heytap/sports/cast/data/a;)I", "", "Lcom/heytap/sports/cast/data/HrZoneCopyResolver$a;", "rules", "c", "(ILcom/heytap/sports/cast/data/a;Ljava/util/List;)I", "copySet", "", "b", "(Lcom/heytap/sports/cast/data/HrZoneCopyResolver$CopySet;)[I", "[I", "STANDARD_RES_IDS", "AEROBIC_BASE_RES_IDS", "Ljava/util/List;", "RULES", "CopySet", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrZoneCopyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrZoneCopyResolver.kt\ncom/heytap/sports/cast/data/HrZoneCopyResolver\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n11348#2:132\n11468#2,4:133\n1#3:137\n*S KotlinDebug\n*F\n+ 1 HrZoneCopyResolver.kt\ncom/heytap/sports/cast/data/HrZoneCopyResolver\n*L\n76#1:132\n76#1:133,4\n*E\n"})
/* loaded from: classes7.dex */
public final class HrZoneCopyResolver {

    @NotNull
    public static final HrZoneCopyResolver a = new HrZoneCopyResolver();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final int[] STANDARD_RES_IDS = {R$string.sport_cast_coach_recommend_warmup, R$string.sport_cast_coach_recommend_fatloss, R$string.sport_cast_coach_recommend_stamina, R$string.sport_cast_coach_recommend_anaerobic_exercise, R$string.sport_cast_coach_recommend_limit};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final int[] AEROBIC_BASE_RES_IDS = {R$string.sport_cast_hr_zone_copy2_warmup, R$string.sport_cast_hr_zone_copy2_aerobic_base, R$string.sport_cast_hr_zone_copy2_aerobic_endurance, R$string.sport_cast_hr_zone_copy2_threshold_hr, R$string.sport_cast_hr_zone_copy2_anaerobic_endurance};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<a> RULES = CollectionsKt.emptyList();
    public static final int e = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/data/HrZoneCopyResolver$CopySet;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "AEROBIC_BASE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CopySet {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CopySet[] $VALUES;
        public static final CopySet STANDARD = new CopySet("STANDARD", 0);
        public static final CopySet AEROBIC_BASE = new CopySet("AEROBIC_BASE", 1);

        private static final /* synthetic */ CopySet[] $values() {
            return new CopySet[]{STANDARD, AEROBIC_BASE};
        }

        static {
            CopySet[] copySetArr$values = $values();
            $VALUES = copySetArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(copySetArr$values);
        }

        private CopySet(String str, int i) {
        }

        @NotNull
        public static EnumEntries<CopySet> getEntries() {
            return $ENTRIES;
        }

        public static CopySet valueOf(String str) {
            return (CopySet) Enum.valueOf(CopySet.class, str);
        }

        public static CopySet[] values() {
            return (CopySet[]) $VALUES.clone();
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/cast/data/HrZoneCopyResolver$a;", "", "Lkotlin/Function1;", "Lcom/heytap/sports/cast/data/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "matches", "", "", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "overrides", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function1<HrCopyContext, Boolean> matches;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<Integer, Integer> overrides;

        @NotNull
        public final Function1<HrCopyContext, Boolean> a() {
            return this.matches;
        }

        @NotNull
        public final Map<Integer, Integer> b() {
            return this.overrides;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CopySet.values().length];
            try {
                iArr[CopySet.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopySet.AEROBIC_BASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final CopySet a(int hrZonesVersion) {
        return hrZonesVersion != 0 ? hrZonesVersion != 1 ? CopySet.AEROBIC_BASE : CopySet.AEROBIC_BASE : CopySet.STANDARD;
    }

    public final int[] b(CopySet copySet) {
        int i = b.$EnumSwitchMapping$0[copySet.ordinal()];
        if (i == 1) {
            return STANDARD_RES_IDS;
        }
        if (i == 2) {
            return AEROBIC_BASE_RES_IDS;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    public final int c(int zone, @NotNull HrCopyContext context, @NotNull List<a> rules) {
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rules, "rules");
        int[] iArrB = b(a(context.getHrZonesVersion()));
        int i = zone - 1;
        if (i < 0 || i >= iArrB.length) {
            return 0;
        }
        for (a aVar : rules) {
            if (aVar.a().invoke(context).booleanValue() && (num = aVar.b().get(Integer.valueOf(zone))) != null) {
                return num.intValue();
            }
        }
        return iArrB[i];
    }

    @StringRes
    public final int d(int zone, @NotNull HrCopyContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(zone, context, RULES);
    }
}
