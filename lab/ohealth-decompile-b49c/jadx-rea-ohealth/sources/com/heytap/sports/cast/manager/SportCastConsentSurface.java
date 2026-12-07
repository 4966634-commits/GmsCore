package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "DIALOG", "PANEL", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastConsentSurface {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastConsentSurface[] $VALUES;
    public static final SportCastConsentSurface NONE = new SportCastConsentSurface("NONE", 0);
    public static final SportCastConsentSurface DIALOG = new SportCastConsentSurface("DIALOG", 1);
    public static final SportCastConsentSurface PANEL = new SportCastConsentSurface("PANEL", 2);

    private static final /* synthetic */ SportCastConsentSurface[] $values() {
        return new SportCastConsentSurface[]{NONE, DIALOG, PANEL};
    }

    static {
        SportCastConsentSurface[] sportCastConsentSurfaceArr$values = $values();
        $VALUES = sportCastConsentSurfaceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastConsentSurfaceArr$values);
    }

    private SportCastConsentSurface(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastConsentSurface> getEntries() {
        return $ENTRIES;
    }

    public static SportCastConsentSurface valueOf(String str) {
        return (SportCastConsentSurface) Enum.valueOf(SportCastConsentSurface.class, str);
    }

    public static SportCastConsentSurface[] values() {
        return (SportCastConsentSurface[]) $VALUES.clone();
    }
}
