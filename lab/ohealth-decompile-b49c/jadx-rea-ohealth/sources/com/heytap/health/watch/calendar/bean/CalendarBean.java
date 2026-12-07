package com.heytap.health.watch.calendar.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b/\n\u0002\u0010 \n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010\u000bH\u0002J(\u0010p\u001a\u00020q2\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G2\u000e\u0010s\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010GH\u0002J\u0013\u0010t\u001a\u00020q2\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010u\u001a\u00020\u0005H\u0016J\b\u0010v\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR\u001c\u00101\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010\u001bR\u001a\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\"\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\r\"\u0004\bN\u0010\u000fR\u001c\u0010O\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\r\"\u0004\bQ\u0010\u000fR\u001c\u0010R\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\r\"\u0004\bT\u0010\u000fR\u001c\u0010U\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\r\"\u0004\bW\u0010\u000fR\u001c\u0010X\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\r\"\u0004\bZ\u0010\u000fR\u001c\u0010[\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\r\"\u0004\b]\u0010\u000fR\u001a\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001c\u0010a\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\r\"\u0004\bc\u0010\u000fR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001c\u0010g\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\r\"\u0004\bi\u0010\u000fR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0019\"\u0004\bo\u0010\u001b¨\u0006w"}, d2 = {"Lcom/heytap/health/watch/calendar/bean/CalendarBean;", "", "<init>", "()V", "eventId", "", "getEventId", "()I", "setEventId", "(I)V", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "location", "getLocation", "setLocation", "description", "getDescription", "setDescription", "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "endTime", "getEndTime", "setEndTime", "timeZone", "getTimeZone", "setTimeZone", "allDay", "getAllDay", "setAllDay", "hasAlarm", "getHasAlarm", "setHasAlarm", HttpHeaders.METHOD, "getMethod", "setMethod", "minutes", "getMinutes", "setMinutes", "repeatType", "getRepeatType", "setRepeatType", "duration", "getDuration", "setDuration", "calendarId", "getCalendarId", "setCalendarId", "state", "getState", "setState", Vo2MaxRecord.MeasurementMethod.OTHER, "getOther", "setOther", "operateType", "getOperateType", "setOperateType", "operateTime", "getOperateTime", "setOperateTime", "operateStatus", "getOperateStatus", "setOperateStatus", "reminderTime", "", "getReminderTime", "()Ljava/util/List;", "setReminderTime", "(Ljava/util/List;)V", "rDate", "getRDate", "setRDate", "exRule", "getExRule", "setExRule", "exDate", "getExDate", "setExDate", "originalId", "getOriginalId", "setOriginalId", "originalInstanceTime", "getOriginalInstanceTime", "setOriginalInstanceTime", "originalAllDay", "getOriginalAllDay", "setOriginalAllDay", "eventStatus", "getEventStatus", "setEventStatus", "phoneEventId", "getPhoneEventId", "setPhoneEventId", "watchEventId", "getWatchEventId", "setWatchEventId", "calendarName", "getCalendarName", "setCalendarName", "calendarColor", "getCalendarColor", "setCalendarColor", "eventUpdateTime", "getEventUpdateTime", "setEventUpdateTime", "isSame", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "equals", "hashCode", "toString", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarBean {

    /* renamed from: allDay, reason: from kotlin metadata and from toString */
    private int mAllDay;
    private int calendarColor;

    /* renamed from: calendarId, reason: from kotlin metadata and from toString */
    private int mCalendarId;

    @Nullable
    private String calendarName;

    /* renamed from: description, reason: from kotlin metadata and from toString */
    @Nullable
    private String mDescription;

    /* renamed from: duration, reason: from kotlin metadata and from toString */
    @Nullable
    private String mDuration;

    /* renamed from: endTime, reason: from kotlin metadata and from toString */
    private long mEndTime;
    private int eventId;
    private int eventStatus;
    private long eventUpdateTime;

    @Nullable
    private String exDate;

    @Nullable
    private String exRule;

    /* renamed from: hasAlarm, reason: from kotlin metadata and from toString */
    private int mHasAlarm;

    /* renamed from: location, reason: from kotlin metadata and from toString */
    @Nullable
    private String mLocation;

    /* renamed from: method, reason: from kotlin metadata and from toString */
    private int mMethod;

    /* renamed from: minutes, reason: from kotlin metadata and from toString */
    private int mMinutes;

    /* renamed from: operateStatus, reason: from kotlin metadata and from toString */
    private int mOperateStatus;

    /* renamed from: operateTime, reason: from kotlin metadata and from toString */
    private long mOperateTime;

    /* renamed from: operateType, reason: from kotlin metadata and from toString */
    private int mOperateType;

    @Nullable
    private String originalAllDay;

    @Nullable
    private String originalId;

    @Nullable
    private String originalInstanceTime;

    /* renamed from: other, reason: from kotlin metadata and from toString */
    private int mOther = -1;

    @Nullable
    private String phoneEventId;

    @Nullable
    private String rDate;

    @Nullable
    private List<Integer> reminderTime;

    /* renamed from: repeatType, reason: from kotlin metadata and from toString */
    @Nullable
    private String mRepeatType;

    /* renamed from: startTime, reason: from kotlin metadata and from toString */
    private long mStartTime;

    /* renamed from: state, reason: from kotlin metadata and from toString */
    private int mState;

    /* renamed from: timeZone, reason: from kotlin metadata and from toString */
    @Nullable
    private String mTimeZone;

    /* renamed from: title, reason: from kotlin metadata and from toString */
    @Nullable
    private String mTitle;
    private int watchEventId;

    private final boolean isSame(String a, String b) {
        return (TextUtils.isEmpty(a) || StringsKt.equals(a, AbstractJsonLexerKt.NULL, true)) ? TextUtils.isEmpty(b) || StringsKt.equals(b, AbstractJsonLexerKt.NULL, true) : TextUtils.equals(a, b);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && Intrinsics.areEqual(CalendarBean.class, other.getClass())) {
            CalendarBean calendarBean = (CalendarBean) other;
            if (this.eventId == calendarBean.eventId && this.mStartTime == calendarBean.mStartTime && this.mEndTime == calendarBean.mEndTime && this.mAllDay == calendarBean.mAllDay && this.mMinutes == calendarBean.mMinutes && isSame(this.mRepeatType, calendarBean.mRepeatType) && isSame(this.mTitle, calendarBean.mTitle) && isSame(this.mLocation, calendarBean.mLocation) && isSame(this.mDescription, calendarBean.mDescription) && isSame(this.mTimeZone, calendarBean.mTimeZone) && isSame(this.reminderTime, calendarBean.reminderTime) && isSame(this.rDate, calendarBean.rDate) && isSame(this.exRule, calendarBean.exRule) && isSame(this.exDate, calendarBean.exDate) && isSame(this.originalId, calendarBean.originalId) && isSame(this.originalInstanceTime, calendarBean.originalInstanceTime) && isSame(this.originalAllDay, calendarBean.originalAllDay) && this.eventStatus == calendarBean.eventStatus && isSame(this.phoneEventId, calendarBean.phoneEventId) && isSame(this.calendarName, calendarBean.calendarName) && this.calendarColor == calendarBean.calendarColor && this.eventUpdateTime == calendarBean.eventUpdateTime) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getAllDay, reason: from getter */
    public final int getMAllDay() {
        return this.mAllDay;
    }

    public final int getCalendarColor() {
        return this.calendarColor;
    }

    /* renamed from: getCalendarId, reason: from getter */
    public final int getMCalendarId() {
        return this.mCalendarId;
    }

    @Nullable
    public final String getCalendarName() {
        return this.calendarName;
    }

    @Nullable
    /* renamed from: getDescription, reason: from getter */
    public final String getMDescription() {
        return this.mDescription;
    }

    @Nullable
    /* renamed from: getDuration, reason: from getter */
    public final String getMDuration() {
        return this.mDuration;
    }

    /* renamed from: getEndTime, reason: from getter */
    public final long getMEndTime() {
        return this.mEndTime;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final int getEventStatus() {
        return this.eventStatus;
    }

    public final long getEventUpdateTime() {
        return this.eventUpdateTime;
    }

    @Nullable
    public final String getExDate() {
        return this.exDate;
    }

    @Nullable
    public final String getExRule() {
        return this.exRule;
    }

    /* renamed from: getHasAlarm, reason: from getter */
    public final int getMHasAlarm() {
        return this.mHasAlarm;
    }

    @Nullable
    /* renamed from: getLocation, reason: from getter */
    public final String getMLocation() {
        return this.mLocation;
    }

    /* renamed from: getMethod, reason: from getter */
    public final int getMMethod() {
        return this.mMethod;
    }

    /* renamed from: getMinutes, reason: from getter */
    public final int getMMinutes() {
        return this.mMinutes;
    }

    /* renamed from: getOperateStatus, reason: from getter */
    public final int getMOperateStatus() {
        return this.mOperateStatus;
    }

    /* renamed from: getOperateTime, reason: from getter */
    public final long getMOperateTime() {
        return this.mOperateTime;
    }

    /* renamed from: getOperateType, reason: from getter */
    public final int getMOperateType() {
        return this.mOperateType;
    }

    @Nullable
    public final String getOriginalAllDay() {
        return this.originalAllDay;
    }

    @Nullable
    public final String getOriginalId() {
        return this.originalId;
    }

    @Nullable
    public final String getOriginalInstanceTime() {
        return this.originalInstanceTime;
    }

    /* renamed from: getOther, reason: from getter */
    public final int getMOther() {
        return this.mOther;
    }

    @Nullable
    public final String getPhoneEventId() {
        return this.phoneEventId;
    }

    @Nullable
    public final String getRDate() {
        return this.rDate;
    }

    @Nullable
    public final List<Integer> getReminderTime() {
        return this.reminderTime;
    }

    @Nullable
    /* renamed from: getRepeatType, reason: from getter */
    public final String getMRepeatType() {
        return this.mRepeatType;
    }

    /* renamed from: getStartTime, reason: from getter */
    public final long getMStartTime() {
        return this.mStartTime;
    }

    /* renamed from: getState, reason: from getter */
    public final int getMState() {
        return this.mState;
    }

    @Nullable
    /* renamed from: getTimeZone, reason: from getter */
    public final String getMTimeZone() {
        return this.mTimeZone;
    }

    @Nullable
    /* renamed from: getTitle, reason: from getter */
    public final String getMTitle() {
        return this.mTitle;
    }

    public final int getWatchEventId() {
        return this.watchEventId;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.eventId), this.mTitle, this.mLocation, this.mDescription, Long.valueOf(this.mStartTime), Long.valueOf(this.mEndTime), this.mTimeZone, Integer.valueOf(this.mAllDay), Integer.valueOf(this.mMinutes), this.mRepeatType, this.reminderTime, this.rDate, this.exRule, this.exDate, this.originalId, this.originalInstanceTime, this.originalAllDay, Integer.valueOf(this.eventStatus), this.phoneEventId, this.calendarName, Integer.valueOf(this.calendarColor), Long.valueOf(this.eventUpdateTime));
    }

    public final void setAllDay(int i) {
        this.mAllDay = i;
    }

    public final void setCalendarColor(int i) {
        this.calendarColor = i;
    }

    public final void setCalendarId(int i) {
        this.mCalendarId = i;
    }

    public final void setCalendarName(@Nullable String str) {
        this.calendarName = str;
    }

    public final void setDescription(@Nullable String str) {
        this.mDescription = str;
    }

    public final void setDuration(@Nullable String str) {
        this.mDuration = str;
    }

    public final void setEndTime(long j) {
        this.mEndTime = j;
    }

    public final void setEventId(int i) {
        this.eventId = i;
    }

    public final void setEventStatus(int i) {
        this.eventStatus = i;
    }

    public final void setEventUpdateTime(long j) {
        this.eventUpdateTime = j;
    }

    public final void setExDate(@Nullable String str) {
        this.exDate = str;
    }

    public final void setExRule(@Nullable String str) {
        this.exRule = str;
    }

    public final void setHasAlarm(int i) {
        this.mHasAlarm = i;
    }

    public final void setLocation(@Nullable String str) {
        this.mLocation = str;
    }

    public final void setMethod(int i) {
        this.mMethod = i;
    }

    public final void setMinutes(int i) {
        this.mMinutes = i;
    }

    public final void setOperateStatus(int i) {
        this.mOperateStatus = i;
    }

    public final void setOperateTime(long j) {
        this.mOperateTime = j;
    }

    public final void setOperateType(int i) {
        this.mOperateType = i;
    }

    public final void setOriginalAllDay(@Nullable String str) {
        this.originalAllDay = str;
    }

    public final void setOriginalId(@Nullable String str) {
        this.originalId = str;
    }

    public final void setOriginalInstanceTime(@Nullable String str) {
        this.originalInstanceTime = str;
    }

    public final void setOther(int i) {
        this.mOther = i;
    }

    public final void setPhoneEventId(@Nullable String str) {
        this.phoneEventId = str;
    }

    public final void setRDate(@Nullable String str) {
        this.rDate = str;
    }

    public final void setReminderTime(@Nullable List<Integer> list) {
        this.reminderTime = list;
    }

    public final void setRepeatType(@Nullable String str) {
        this.mRepeatType = str;
    }

    public final void setStartTime(long j) {
        this.mStartTime = j;
    }

    public final void setState(int i) {
        this.mState = i;
    }

    public final void setTimeZone(@Nullable String str) {
        this.mTimeZone = str;
    }

    public final void setTitle(@Nullable String str) {
        this.mTitle = str;
    }

    public final void setWatchEventId(int i) {
        this.watchEventId = i;
    }

    @NotNull
    public String toString() {
        return "CalendarBean{mEventId=" + this.eventId + ", mTitle='" + this.mTitle + "', mLocation='" + this.mLocation + "', mDescription='" + this.mDescription + "', mStartTime=" + this.mStartTime + ", mEndTime=" + this.mEndTime + ", mTimeZone='" + this.mTimeZone + "', mAllDay=" + this.mAllDay + ", mHasAlarm=" + this.mHasAlarm + ", mMethod=" + this.mMethod + ", mMinutes=" + this.mMinutes + ", mRepeatType='" + this.mRepeatType + "', mDuration='" + this.mDuration + "', mCalendarId=" + this.mCalendarId + ", mState=" + this.mState + ", mOther=" + this.mOther + ", mOperateType=" + this.mOperateType + ", mOperateTime=" + this.mOperateTime + ", mOperateStatus=" + this.mOperateStatus + ", reminderTime=" + this.reminderTime + ", rDate=" + this.rDate + ", exRule=" + this.exRule + ", exDate=" + this.exDate + ", originalId=" + this.originalId + ", originalInstanceTime=" + this.originalInstanceTime + ", originalAllDay=" + this.originalAllDay + ", eventStatus=" + this.eventStatus + ", phoneEventId=" + this.phoneEventId + ", watchEventId=" + this.watchEventId + ", calendarName=" + this.calendarName + ", calendarColor=" + this.calendarColor + ", eventUpdateTime=" + this.eventUpdateTime + "}";
    }

    private final boolean isSame(List<Integer> a, List<Integer> b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.size() != b.size()) {
            return false;
        }
        int size = a.size();
        for (int i = 0; i < size; i++) {
            if (a.get(i).intValue() != b.get(i).intValue()) {
                return false;
            }
        }
        return true;
    }
}
