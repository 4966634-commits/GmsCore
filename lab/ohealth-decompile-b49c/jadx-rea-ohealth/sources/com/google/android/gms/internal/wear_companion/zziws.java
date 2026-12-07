package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zziws implements zzjjy {
    UNSPECIFIED_CHANGED(0),
    SMALL_ICON_CHANGED(1),
    CONTENT_TEXT_CHANGED(2),
    SUB_TEXT_CHANGED(3),
    LARGE_ICON_CHANGED(4),
    ACTIONS_CHANGED(5),
    COLOR_CHANGED(6),
    BIG_TEXT_CHANGED(7),
    SUMMARY_TEXT_CHANGED(8),
    BIG_TITLE_CHANGED(9),
    HAS_PROMOTABLE_CHARACTERISTICS_CHANGED(10),
    PROGRESS_INDETERMINATE_CHANGED(11),
    PROGRESS_SEGMENTS_CHANGED(12),
    PROGRESS_POINTS_CHANGED(13),
    PROGRESS_VALUE_CHANGED(14),
    PROGRESS_TRACKER_ICON_CHANGED(15),
    PROGRESS_START_ICON_CHANGED(16),
    PROGRESS_END_ICON_CHANGED(17),
    WHEN_CHANGED(18),
    SHOW_WHEN_CHANGED(19),
    SHORT_CRITICAL_TEXT_CHANGED(20),
    SHOW_CHRONOMETER_CHANGED(21),
    CHRONOMETER_COUNT_DOWN_CHANGED(22),
    NOTIFICATION_STYLE_CHANGED(23);

    private static final zzjjz zzy = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zziwq
    };
    private final int zzz;

    zziws(int i) {
        this.zzz = i;
    }

    public static zziws zzb(int i) {
        switch (i) {
            case 0:
                return UNSPECIFIED_CHANGED;
            case 1:
                return SMALL_ICON_CHANGED;
            case 2:
                return CONTENT_TEXT_CHANGED;
            case 3:
                return SUB_TEXT_CHANGED;
            case 4:
                return LARGE_ICON_CHANGED;
            case 5:
                return ACTIONS_CHANGED;
            case 6:
                return COLOR_CHANGED;
            case 7:
                return BIG_TEXT_CHANGED;
            case 8:
                return SUMMARY_TEXT_CHANGED;
            case 9:
                return BIG_TITLE_CHANGED;
            case 10:
                return HAS_PROMOTABLE_CHARACTERISTICS_CHANGED;
            case 11:
                return PROGRESS_INDETERMINATE_CHANGED;
            case 12:
                return PROGRESS_SEGMENTS_CHANGED;
            case 13:
                return PROGRESS_POINTS_CHANGED;
            case 14:
                return PROGRESS_VALUE_CHANGED;
            case 15:
                return PROGRESS_TRACKER_ICON_CHANGED;
            case 16:
                return PROGRESS_START_ICON_CHANGED;
            case 17:
                return PROGRESS_END_ICON_CHANGED;
            case 18:
                return WHEN_CHANGED;
            case 19:
                return SHOW_WHEN_CHANGED;
            case 20:
                return SHORT_CRITICAL_TEXT_CHANGED;
            case 21:
                return SHOW_CHRONOMETER_CHANGED;
            case 22:
                return CHRONOMETER_COUNT_DOWN_CHANGED;
            case 23:
                return NOTIFICATION_STYLE_CHANGED;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzz);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzz;
    }
}
