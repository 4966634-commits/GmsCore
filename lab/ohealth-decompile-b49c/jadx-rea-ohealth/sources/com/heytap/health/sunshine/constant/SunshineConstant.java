package com.heytap.health.sunshine.constant;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/sunshine/constant/SunshineConstant;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", "getBASE_LINES", "()Ljava/util/List;", "BASE_LINES", "Ljava/time/LocalDate;", "c", "Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "DEFAULT_MIN_DATE", "AchievementLevel", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SunshineConstant {

    @NotNull
    public static final SunshineConstant a = new SunshineConstant();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> BASE_LINES = CollectionsKt.listOf((Object[]) new Integer[]{75, 50, 25});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_MIN_DATE;
    public static final int d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/sunshine/constant/SunshineConstant$AchievementLevel;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "GOOD", "PERFECT", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AchievementLevel {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AchievementLevel[] $VALUES;
        private final int value;
        public static final AchievementLevel NORMAL = new AchievementLevel("NORMAL", 0, 0);
        public static final AchievementLevel GOOD = new AchievementLevel("GOOD", 1, 1);
        public static final AchievementLevel PERFECT = new AchievementLevel("PERFECT", 2, 2);

        private static final /* synthetic */ AchievementLevel[] $values() {
            return new AchievementLevel[]{NORMAL, GOOD, PERFECT};
        }

        static {
            AchievementLevel[] achievementLevelArr$values = $values();
            $VALUES = achievementLevelArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(achievementLevelArr$values);
        }

        private AchievementLevel(String str, int i, int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries<AchievementLevel> getEntries() {
            return $ENTRIES;
        }

        public static AchievementLevel valueOf(String str) {
            return (AchievementLevel) Enum.valueOf(AchievementLevel.class, str);
        }

        public static AchievementLevel[] values() {
            return (AchievementLevel[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    static {
        LocalDate localDateOf = LocalDate.of(2023, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        DEFAULT_MIN_DATE = localDateOf;
        d = 8;
    }

    @NotNull
    public final LocalDate a() {
        return DEFAULT_MIN_DATE;
    }
}
