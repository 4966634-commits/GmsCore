package com.heytap.sports.home.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0002$\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "", "", "isSupported", "", "hr", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;", DBPhysicalMentalAchievement.LEVEL, "<init>", "(ZILcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;)V", "b", "(ZILcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;)Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "f", "()Z", "setSupported", "(Z)V", "I", "d", "setHr", "(I)V", "c", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;", "e", "()Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;", "setLevel", "(Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;)V", "Level", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class SportsHomeFatMaxUI {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @NotNull
    public static final SportsHomeFatMaxUI f = new SportsHomeFatMaxUI(false, 0, Level.Flat);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isSupported;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int hr;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public Level level;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$Level;", "", "<init>", "(Ljava/lang/String;I)V", "Up", "Flat", "Down", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Level {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Level[] $VALUES;
        public static final Level Up = new Level("Up", 0);
        public static final Level Flat = new Level("Flat", 1);
        public static final Level Down = new Level("Down", 2);

        private static final /* synthetic */ Level[] $values() {
            return new Level[]{Up, Flat, Down};
        }

        static {
            Level[] levelArr$values = $values();
            $VALUES = levelArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(levelArr$values);
        }

        private Level(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI$a;", "", "<init>", "()V", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "defaultData", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.compose.SportsHomeFatMaxUI$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportsHomeFatMaxUI a() {
            return SportsHomeFatMaxUI.f;
        }

        public Companion() {
        }
    }

    public SportsHomeFatMaxUI(boolean z, int i, @NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.isSupported = z;
        this.hr = i;
        this.level = level;
    }

    public static /* synthetic */ SportsHomeFatMaxUI c(SportsHomeFatMaxUI sportsHomeFatMaxUI, boolean z, int i, Level level, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = sportsHomeFatMaxUI.isSupported;
        }
        if ((i2 & 2) != 0) {
            i = sportsHomeFatMaxUI.hr;
        }
        if ((i2 & 4) != 0) {
            level = sportsHomeFatMaxUI.level;
        }
        return sportsHomeFatMaxUI.b(z, i, level);
    }

    @NotNull
    public final SportsHomeFatMaxUI b(boolean isSupported, int hr, @NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new SportsHomeFatMaxUI(isSupported, hr, level);
    }

    /* renamed from: d, reason: from getter */
    public final int getHr() {
        return this.hr;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Level getLevel() {
        return this.level;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsHomeFatMaxUI)) {
            return false;
        }
        SportsHomeFatMaxUI sportsHomeFatMaxUI = (SportsHomeFatMaxUI) other;
        return this.isSupported == sportsHomeFatMaxUI.isSupported && this.hr == sportsHomeFatMaxUI.hr && this.level == sportsHomeFatMaxUI.level;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsSupported() {
        return this.isSupported;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isSupported) * 31) + Integer.hashCode(this.hr)) * 31) + this.level.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportsHomeFatMaxUI(isSupported=" + this.isSupported + ", hr=" + this.hr + ", level=" + this.level + ")";
    }
}
