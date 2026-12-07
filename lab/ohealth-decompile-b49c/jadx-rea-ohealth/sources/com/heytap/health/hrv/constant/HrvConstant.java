package com.heytap.health.hrv.constant;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/heytap/health/hrv/constant/HrvConstant;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "BASE_LINES", "AchievementLevel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvConstant {

    @NotNull
    public static final HrvConstant a = new HrvConstant();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> BASE_LINES = CollectionsKt.listOf((Object[]) new Integer[]{75, 50, 25});
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/hrv/constant/HrvConstant$AchievementLevel;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "GOOD", "PERFECT", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @NotNull
    public final List<Integer> a() {
        return BASE_LINES;
    }
}
