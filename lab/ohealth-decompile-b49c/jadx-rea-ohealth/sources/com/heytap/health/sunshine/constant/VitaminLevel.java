package com.heytap.health.sunshine.constant;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.sunshine.R$string;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/sunshine/constant/VitaminLevel;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "NONE", "LOW", "MIDDLE", "ENOUGH", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VitaminLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VitaminLevel[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final VitaminLevel NONE = new VitaminLevel("NONE", 0);
    public static final VitaminLevel LOW = new VitaminLevel("LOW", 1);
    public static final VitaminLevel MIDDLE = new VitaminLevel("MIDDLE", 2);
    public static final VitaminLevel ENOUGH = new VitaminLevel("ENOUGH", 3);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/sunshine/constant/VitaminLevel$a;", "", "<init>", "()V", "Lcom/heytap/health/sunshine/constant/VitaminLevel;", DBPhysicalMentalAchievement.LEVEL, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/sunshine/constant/VitaminLevel;)Ljava/lang/String;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sunshine.constant.VitaminLevel$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.sunshine.constant.VitaminLevel$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0398a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VitaminLevel.values().length];
                try {
                    iArr[VitaminLevel.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VitaminLevel.LOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VitaminLevel.MIDDLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VitaminLevel.ENOUGH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull VitaminLevel level) {
            Intrinsics.checkNotNullParameter(level, "level");
            int i = C0398a.$EnumSwitchMapping$0[level.ordinal()];
            if (i == 1) {
                return "--";
            }
            if (i == 2) {
                return w0h.j(R$string.health_sunshine_stat_vitamin_low);
            }
            if (i == 3) {
                return w0h.j(R$string.health_sunshine_stat_vitamin_middle);
            }
            if (i == 4) {
                return w0h.j(R$string.health_sunshine_stat_vitamin_enough);
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ VitaminLevel[] $values() {
        return new VitaminLevel[]{NONE, LOW, MIDDLE, ENOUGH};
    }

    static {
        VitaminLevel[] vitaminLevelArr$values = $values();
        $VALUES = vitaminLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vitaminLevelArr$values);
        INSTANCE = new Companion(null);
    }

    private VitaminLevel(String str, int i) {
    }

    @NotNull
    public static EnumEntries<VitaminLevel> getEntries() {
        return $ENTRIES;
    }

    public static VitaminLevel valueOf(String str) {
        return (VitaminLevel) Enum.valueOf(VitaminLevel.class, str);
    }

    public static VitaminLevel[] values() {
        return (VitaminLevel[]) $VALUES.clone();
    }
}
