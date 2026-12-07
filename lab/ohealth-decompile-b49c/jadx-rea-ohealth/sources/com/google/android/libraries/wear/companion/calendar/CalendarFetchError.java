package com.google.android.libraries.wear.companion.calendar;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/calendar/CalendarFetchError;", "", "<init>", "(Ljava/lang/String;I)V", "CALENDAR_READ_ERROR", "PERMISSION_ERROR", "java.com.google.android.libraries.wear.companion.calendar_calendar"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CalendarFetchError {
    public static final CalendarFetchError CALENDAR_READ_ERROR;
    public static final CalendarFetchError PERMISSION_ERROR;
    private static final /* synthetic */ CalendarFetchError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        CalendarFetchError calendarFetchError = new CalendarFetchError("CALENDAR_READ_ERROR", 0);
        CALENDAR_READ_ERROR = calendarFetchError;
        CalendarFetchError calendarFetchError2 = new CalendarFetchError("PERMISSION_ERROR", 1);
        PERMISSION_ERROR = calendarFetchError2;
        CalendarFetchError[] calendarFetchErrorArr = {calendarFetchError, calendarFetchError2};
        zza = calendarFetchErrorArr;
        zzb = EnumEntriesKt.enumEntries(calendarFetchErrorArr);
    }

    private CalendarFetchError(String str, int i) {
    }

    public static EnumEntries<CalendarFetchError> getEntries() {
        return zzb;
    }

    public static CalendarFetchError valueOf(String str) {
        return (CalendarFetchError) Enum.valueOf(CalendarFetchError.class, str);
    }

    public static CalendarFetchError[] values() {
        return (CalendarFetchError[]) zza.clone();
    }
}
