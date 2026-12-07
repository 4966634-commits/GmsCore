package com.heytap.sports.cast.phone;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneSportEndSurfaceEffect;", "", "<init>", "(Ljava/lang/String;I)V", "DISMISS_FLOAT", "CANCEL_END_NOTIFICATION", "POST_VIEW_RECORD", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneSportEndSurfaceEffect {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneSportEndSurfaceEffect[] $VALUES;
    public static final PhoneSportEndSurfaceEffect DISMISS_FLOAT = new PhoneSportEndSurfaceEffect("DISMISS_FLOAT", 0);
    public static final PhoneSportEndSurfaceEffect CANCEL_END_NOTIFICATION = new PhoneSportEndSurfaceEffect("CANCEL_END_NOTIFICATION", 1);
    public static final PhoneSportEndSurfaceEffect POST_VIEW_RECORD = new PhoneSportEndSurfaceEffect("POST_VIEW_RECORD", 2);

    private static final /* synthetic */ PhoneSportEndSurfaceEffect[] $values() {
        return new PhoneSportEndSurfaceEffect[]{DISMISS_FLOAT, CANCEL_END_NOTIFICATION, POST_VIEW_RECORD};
    }

    static {
        PhoneSportEndSurfaceEffect[] phoneSportEndSurfaceEffectArr$values = $values();
        $VALUES = phoneSportEndSurfaceEffectArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneSportEndSurfaceEffectArr$values);
    }

    private PhoneSportEndSurfaceEffect(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneSportEndSurfaceEffect> getEntries() {
        return $ENTRIES;
    }

    public static PhoneSportEndSurfaceEffect valueOf(String str) {
        return (PhoneSportEndSurfaceEffect) Enum.valueOf(PhoneSportEndSurfaceEffect.class, str);
    }

    public static PhoneSportEndSurfaceEffect[] values() {
        return (PhoneSportEndSurfaceEffect[]) $VALUES.clone();
    }
}
