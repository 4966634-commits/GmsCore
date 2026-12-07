package com.heytap.sports.record.load;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadPage;", "", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "<init>", "(Ljava/lang/String;II)V", "I", "getI", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "WEEK", "MONTH", "YEAR", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ExerciseLoadPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExerciseLoadPage[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int i;
    public static final ExerciseLoadPage WEEK = new ExerciseLoadPage("WEEK", 0, 0);
    public static final ExerciseLoadPage MONTH = new ExerciseLoadPage("MONTH", 1, 1);
    public static final ExerciseLoadPage YEAR = new ExerciseLoadPage("YEAR", 2, 2);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadPage$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/record/load/ExerciseLoadPage;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/record/load/ExerciseLoadPage;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.load.ExerciseLoadPage$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExerciseLoadPage a(int i) {
            ExerciseLoadPage exerciseLoadPage = ExerciseLoadPage.WEEK;
            if (i != exerciseLoadPage.getI()) {
                ExerciseLoadPage exerciseLoadPage2 = ExerciseLoadPage.MONTH;
                if (i == exerciseLoadPage2.getI()) {
                    return exerciseLoadPage2;
                }
                ExerciseLoadPage exerciseLoadPage3 = ExerciseLoadPage.YEAR;
                if (i == exerciseLoadPage3.getI()) {
                    return exerciseLoadPage3;
                }
            }
            return exerciseLoadPage;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ ExerciseLoadPage[] $values() {
        return new ExerciseLoadPage[]{WEEK, MONTH, YEAR};
    }

    static {
        ExerciseLoadPage[] exerciseLoadPageArr$values = $values();
        $VALUES = exerciseLoadPageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exerciseLoadPageArr$values);
        INSTANCE = new Companion(null);
    }

    private ExerciseLoadPage(String str, int i, int i2) {
        this.i = i2;
    }

    @NotNull
    public static EnumEntries<ExerciseLoadPage> getEntries() {
        return $ENTRIES;
    }

    public static ExerciseLoadPage valueOf(String str) {
        return (ExerciseLoadPage) Enum.valueOf(ExerciseLoadPage.class, str);
    }

    public static ExerciseLoadPage[] values() {
        return (ExerciseLoadPage[]) $VALUES.clone();
    }

    public final int getI() {
        return this.i;
    }
}
