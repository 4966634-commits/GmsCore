package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.calendar.Calendar;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/en2;", "", "", "isMainSwitch", "mainSwitchEnable", "isAccount", "", AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "Lcom/google/android/libraries/wear/companion/calendar/Calendar;", "calendar", "isCalendarEnable", "<init>", "(ZZZLjava/lang/String;Lcom/google/android/libraries/wear/companion/calendar/Calendar;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "f", "()Z", "b", "c", "d", "Ljava/lang/String;", "e", "Lcom/google/android/libraries/wear/companion/calendar/Calendar;", "()Lcom/google/android/libraries/wear/companion/calendar/Calendar;", "g", "(Z)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.en2, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class CalendarSyncData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isMainSwitch;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean mainSwitchEnable;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isAccount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accountName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Calendar calendar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isCalendarEnable;

    public CalendarSyncData() {
        this(false, false, false, null, null, false, 63, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Calendar getCalendar() {
        return this.calendar;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getMainSwitchEnable() {
        return this.mainSwitchEnable;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsAccount() {
        return this.isAccount;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsCalendarEnable() {
        return this.isCalendarEnable;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarSyncData)) {
            return false;
        }
        CalendarSyncData calendarSyncData = (CalendarSyncData) other;
        return this.isMainSwitch == calendarSyncData.isMainSwitch && this.mainSwitchEnable == calendarSyncData.mainSwitchEnable && this.isAccount == calendarSyncData.isAccount && Intrinsics.areEqual(this.accountName, calendarSyncData.accountName) && Intrinsics.areEqual(this.calendar, calendarSyncData.calendar) && this.isCalendarEnable == calendarSyncData.isCalendarEnable;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsMainSwitch() {
        return this.isMainSwitch;
    }

    public final void g(boolean z) {
        this.isCalendarEnable = z;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.isMainSwitch) * 31) + Boolean.hashCode(this.mainSwitchEnable)) * 31) + Boolean.hashCode(this.isAccount)) * 31) + this.accountName.hashCode()) * 31;
        Calendar calendar = this.calendar;
        return ((iHashCode + (calendar == null ? 0 : calendar.hashCode())) * 31) + Boolean.hashCode(this.isCalendarEnable);
    }

    @NotNull
    public String toString() {
        return "CalendarSyncData(isMainSwitch=" + this.isMainSwitch + ", mainSwitchEnable=" + this.mainSwitchEnable + ", isAccount=" + this.isAccount + ", accountName=" + this.accountName + ", calendar=" + this.calendar + ", isCalendarEnable=" + this.isCalendarEnable + ")";
    }

    public CalendarSyncData(boolean z, boolean z2, boolean z3, @NotNull String accountName, @Nullable Calendar calendar, boolean z4) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        this.isMainSwitch = z;
        this.mainSwitchEnable = z2;
        this.isAccount = z3;
        this.accountName = accountName;
        this.calendar = calendar;
        this.isCalendarEnable = z4;
    }

    public /* synthetic */ CalendarSyncData(boolean z, boolean z2, boolean z3, String str, Calendar calendar, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? null : calendar, (i & 32) != 0 ? true : z4);
    }
}
