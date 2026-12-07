package com.heytap.sports.cast.phone;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "", "<init>", "(Ljava/lang/String;I)V", "ADDED", "ALREADY_ATTACHED", "FAILED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneSportOverlayAddResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneSportOverlayAddResult[] $VALUES;
    public static final PhoneSportOverlayAddResult ADDED = new PhoneSportOverlayAddResult("ADDED", 0);
    public static final PhoneSportOverlayAddResult ALREADY_ATTACHED = new PhoneSportOverlayAddResult("ALREADY_ATTACHED", 1);
    public static final PhoneSportOverlayAddResult FAILED = new PhoneSportOverlayAddResult("FAILED", 2);

    private static final /* synthetic */ PhoneSportOverlayAddResult[] $values() {
        return new PhoneSportOverlayAddResult[]{ADDED, ALREADY_ATTACHED, FAILED};
    }

    static {
        PhoneSportOverlayAddResult[] phoneSportOverlayAddResultArr$values = $values();
        $VALUES = phoneSportOverlayAddResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneSportOverlayAddResultArr$values);
    }

    private PhoneSportOverlayAddResult(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneSportOverlayAddResult> getEntries() {
        return $ENTRIES;
    }

    public static PhoneSportOverlayAddResult valueOf(String str) {
        return (PhoneSportOverlayAddResult) Enum.valueOf(PhoneSportOverlayAddResult.class, str);
    }

    public static PhoneSportOverlayAddResult[] values() {
        return (PhoneSportOverlayAddResult[]) $VALUES.clone();
    }
}
