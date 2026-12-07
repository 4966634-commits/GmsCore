package com.heytap.health.sunshine.constant;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/sunshine/constant/SunshineType;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "DEFAULT", "ONE", "TWO", "THREE", "FOUR", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SunshineType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SunshineType[] $VALUES;
    private final int value;
    public static final SunshineType DEFAULT = new SunshineType("DEFAULT", 0, 0);
    public static final SunshineType ONE = new SunshineType("ONE", 1, 1);
    public static final SunshineType TWO = new SunshineType("TWO", 2, 2);
    public static final SunshineType THREE = new SunshineType("THREE", 3, 3);
    public static final SunshineType FOUR = new SunshineType("FOUR", 4, 4);

    private static final /* synthetic */ SunshineType[] $values() {
        return new SunshineType[]{DEFAULT, ONE, TWO, THREE, FOUR};
    }

    static {
        SunshineType[] sunshineTypeArr$values = $values();
        $VALUES = sunshineTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sunshineTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private SunshineType(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<SunshineType> getEntries() {
        return $ENTRIES;
    }

    public static SunshineType valueOf(String str) {
        return (SunshineType) Enum.valueOf(SunshineType.class, str);
    }

    public static SunshineType[] values() {
        return (SunshineType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
