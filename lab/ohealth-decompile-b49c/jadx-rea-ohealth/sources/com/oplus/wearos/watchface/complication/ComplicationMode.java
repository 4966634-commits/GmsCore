package com.oplus.wearos.watchface.complication;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b#\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/oplus/wearos/watchface/complication/ComplicationMode;", "", "", "mode", "<init>", "(Ljava/lang/String;II)V", "I", "getMode", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "UNKNOWN", "SMALL", "MEDIUM", "LARGE", "DATA", "STRIP_LEFT", "STRIP_CENTER", "STRIP_RIGHT", "ARC_UP_LEFT", "ARC_UP_CENTER", "ARC_UP_RIGHT", "ARC_DOWN_LEFT", "ARC_DOWN_CENTER", "ARC_DOWN_RIGHT", "ROUND_ARC_UP_LEFT", "ROUND_ARC_UP_RIGHT", "ROUND_ARC_DOWN_LEFT", "ROUND_ARC_DOWN_RIGHT", "ROUND_ARC_UP", "ROUND_ARC_DOWN", "ROUND_ARC_LEFT", "ROUND_ARC_RIGHT", "ROUND_ARC_UP_LARGE", "ROUND_ARC_DOWN_LARGE", "ROUND_ARC_LEFT_LARGE", "ROUND_ARC_RIGHT_LARGE", "complications-out"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ComplicationMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ComplicationMode[] $VALUES;
    private final int mode;
    public static final ComplicationMode UNKNOWN = new ComplicationMode("UNKNOWN", 0, -1);
    public static final ComplicationMode SMALL = new ComplicationMode("SMALL", 1, 0);
    public static final ComplicationMode MEDIUM = new ComplicationMode("MEDIUM", 2, 1);
    public static final ComplicationMode LARGE = new ComplicationMode("LARGE", 3, 2);
    public static final ComplicationMode DATA = new ComplicationMode("DATA", 4, 3);
    public static final ComplicationMode STRIP_LEFT = new ComplicationMode("STRIP_LEFT", 5, 4);
    public static final ComplicationMode STRIP_CENTER = new ComplicationMode("STRIP_CENTER", 6, 5);
    public static final ComplicationMode STRIP_RIGHT = new ComplicationMode("STRIP_RIGHT", 7, 6);
    public static final ComplicationMode ARC_UP_LEFT = new ComplicationMode("ARC_UP_LEFT", 8, 7);
    public static final ComplicationMode ARC_UP_CENTER = new ComplicationMode("ARC_UP_CENTER", 9, 8);
    public static final ComplicationMode ARC_UP_RIGHT = new ComplicationMode("ARC_UP_RIGHT", 10, 9);
    public static final ComplicationMode ARC_DOWN_LEFT = new ComplicationMode("ARC_DOWN_LEFT", 11, 10);
    public static final ComplicationMode ARC_DOWN_CENTER = new ComplicationMode("ARC_DOWN_CENTER", 12, 11);
    public static final ComplicationMode ARC_DOWN_RIGHT = new ComplicationMode("ARC_DOWN_RIGHT", 13, 12);
    public static final ComplicationMode ROUND_ARC_UP_LEFT = new ComplicationMode("ROUND_ARC_UP_LEFT", 14, 13);
    public static final ComplicationMode ROUND_ARC_UP_RIGHT = new ComplicationMode("ROUND_ARC_UP_RIGHT", 15, 14);
    public static final ComplicationMode ROUND_ARC_DOWN_LEFT = new ComplicationMode("ROUND_ARC_DOWN_LEFT", 16, 15);
    public static final ComplicationMode ROUND_ARC_DOWN_RIGHT = new ComplicationMode("ROUND_ARC_DOWN_RIGHT", 17, 16);
    public static final ComplicationMode ROUND_ARC_UP = new ComplicationMode("ROUND_ARC_UP", 18, 17);
    public static final ComplicationMode ROUND_ARC_DOWN = new ComplicationMode("ROUND_ARC_DOWN", 19, 18);
    public static final ComplicationMode ROUND_ARC_LEFT = new ComplicationMode("ROUND_ARC_LEFT", 20, 19);
    public static final ComplicationMode ROUND_ARC_RIGHT = new ComplicationMode("ROUND_ARC_RIGHT", 21, 20);
    public static final ComplicationMode ROUND_ARC_UP_LARGE = new ComplicationMode("ROUND_ARC_UP_LARGE", 22, 21);
    public static final ComplicationMode ROUND_ARC_DOWN_LARGE = new ComplicationMode("ROUND_ARC_DOWN_LARGE", 23, 22);
    public static final ComplicationMode ROUND_ARC_LEFT_LARGE = new ComplicationMode("ROUND_ARC_LEFT_LARGE", 24, 23);
    public static final ComplicationMode ROUND_ARC_RIGHT_LARGE = new ComplicationMode("ROUND_ARC_RIGHT_LARGE", 25, 24);

    private static final /* synthetic */ ComplicationMode[] $values() {
        return new ComplicationMode[]{UNKNOWN, SMALL, MEDIUM, LARGE, DATA, STRIP_LEFT, STRIP_CENTER, STRIP_RIGHT, ARC_UP_LEFT, ARC_UP_CENTER, ARC_UP_RIGHT, ARC_DOWN_LEFT, ARC_DOWN_CENTER, ARC_DOWN_RIGHT, ROUND_ARC_UP_LEFT, ROUND_ARC_UP_RIGHT, ROUND_ARC_DOWN_LEFT, ROUND_ARC_DOWN_RIGHT, ROUND_ARC_UP, ROUND_ARC_DOWN, ROUND_ARC_LEFT, ROUND_ARC_RIGHT, ROUND_ARC_UP_LARGE, ROUND_ARC_DOWN_LARGE, ROUND_ARC_LEFT_LARGE, ROUND_ARC_RIGHT_LARGE};
    }

    static {
        ComplicationMode[] complicationModeArr$values = $values();
        $VALUES = complicationModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(complicationModeArr$values);
        INSTANCE = new Companion(null);
    }

    private ComplicationMode(String str, int i, int i2) {
        this.mode = i2;
    }

    @NotNull
    public static EnumEntries<ComplicationMode> getEntries() {
        return $ENTRIES;
    }

    public static ComplicationMode valueOf(String str) {
        return (ComplicationMode) Enum.valueOf(ComplicationMode.class, str);
    }

    public static ComplicationMode[] values() {
        return (ComplicationMode[]) $VALUES.clone();
    }

    public final int getMode() {
        return this.mode;
    }
}
