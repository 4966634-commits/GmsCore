package com.google.android.libraries.wear.companion.calendar;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/calendar/AccountCalendars;", "", AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "", "calendars", "", "Lcom/google/android/libraries/wear/companion/calendar/Calendar;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccountName", "()Ljava/lang/String;", "getCalendars", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.calendar_calendar"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AccountCalendars {

    /* renamed from: zza, reason: from toString */
    private final String accountName;

    /* renamed from: zzb, reason: from toString */
    private final List calendars;

    public AccountCalendars(String accountName, List<Calendar> calendars) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(calendars, "calendars");
        this.accountName = accountName;
        this.calendars = calendars;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountCalendars copy$default(AccountCalendars accountCalendars, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accountCalendars.accountName;
        }
        if ((i & 2) != 0) {
            list = accountCalendars.calendars;
        }
        return accountCalendars.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    public final List<Calendar> component2() {
        return this.calendars;
    }

    public final AccountCalendars copy(String accountName, List<Calendar> calendars) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(calendars, "calendars");
        return new AccountCalendars(accountName, calendars);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountCalendars)) {
            return false;
        }
        AccountCalendars accountCalendars = (AccountCalendars) other;
        return Intrinsics.areEqual(this.accountName, accountCalendars.accountName) && Intrinsics.areEqual(this.calendars, accountCalendars.calendars);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final List<Calendar> getCalendars() {
        return this.calendars;
    }

    public int hashCode() {
        return (this.accountName.hashCode() * 31) + this.calendars.hashCode();
    }

    public String toString() {
        String str = this.accountName;
        int length = String.valueOf(str).length();
        List list = this.calendars;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(list).length() + 1);
        sb.append("AccountCalendars(accountName=");
        sb.append(str);
        sb.append(", calendars=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
