package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.bean.CalendarBean;
import com.heytap.health.watch.calendar.proto.Proto;
import com.heytap.health.watch.calendar.service.CalendarMainApi;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010)R\u0011\u0010,\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b+\u0010\rR\u0011\u0010.\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b-\u0010\r¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/el2;", "", "<init>", "()V", "", "calendarId", "", "authority", "Lkotlin/Pair;", "d", "(ILjava/lang/String;)Lkotlin/Pair;", "", "n", "()Z", "j", "syncResult", "", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "", "timeMills", "k", "(J)Ljava/lang/String;", "g", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)I", "Lcom/heytap/health/watch/calendar/bean/CalendarBean;", "item", "Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;", "f", "(Lcom/heytap/health/watch/calendar/bean/CalendarBean;)Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;", "protoBean", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;)Lcom/heytap/health/watch/calendar/bean/CalendarBean;", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)J", "", "[Ljava/lang/String;", "EVENT_PROJECTION", CmcdData.STREAMING_FORMAT_HLS, "hasCalendarReadPermission", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "hasCalendarWritePermission", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class el2 {

    @NotNull
    public static final el2 a = new el2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String[] EVENT_PROJECTION = {"calendar_displayName", "calendar_color"};

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    @JvmStatic
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair<String, Integer> d(int calendarId, @NotNull String authority) {
        Throwable th;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        String string;
        Intrinsics.checkNotNullParameter(authority, "authority");
        String str = "";
        int color = -1;
        if (calendarId < 0) {
            f2b.g("CalHealth.CalUtils", "getCalendarBookInfo calendarId < 0");
            return new Pair<>("", -1);
        }
        String str2 = "content://" + authority + "/calendars";
        boolean zD = fn2.d();
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorQuery = jf8.a().getContentResolver().query(Uri.parse(str2), EVENT_PROJECTION, "_id = ?", new String[]{String.valueOf(calendarId)}, null);
            Unit unit = null;
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (cursor2.moveToNext()) {
                        string = cursor2.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        try {
                            if (zD && calendarId == 1) {
                                color = Color.parseColor("#476CFF");
                                f2b.o("CalHealth.CalUtils", "getCalendarBookInfo use oppo theme color");
                            } else {
                                color = cursor2.getInt(1);
                            }
                            str = string;
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                try {
                                    CloseableKt.closeFinally(cursor, th3);
                                    throw th4;
                                } catch (Throwable th5) {
                                    th = th5;
                                    str = string;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                    if (thM4892exceptionOrNullimpl != null) {
                                    }
                                    f2b.c("CalHealth.CalUtils", "getCalendarBookInfo calendarId " + calendarId + " : calendarName " + ((Object) str) + " calendarColor " + color);
                                    return new Pair<>(str, Integer.valueOf(color));
                                }
                            }
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th6) {
                    th = th6;
                    string = str;
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(unit);
        } catch (Throwable th7) {
            th = th7;
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("CalHealth.CalUtils", "getCalendarBookInfo error " + thM4892exceptionOrNullimpl.getMessage());
        }
        f2b.c("CalHealth.CalUtils", "getCalendarBookInfo calendarId " + calendarId + " : calendarName " + ((Object) str) + " calendarColor " + color);
        return new Pair<>(str, Integer.valueOf(color));
    }

    public static /* synthetic */ Pair e(int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = a.g();
        }
        return d(i, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean j() throws PackageManager.NameNotFoundException {
        boolean z;
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfo2;
        try {
            applicationInfo = jf8.a().getPackageManager().getApplicationInfo("com.coloros.calendar", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            applicationInfo2 = jf8.a().getPackageManager().getApplicationInfo("com.android.providers.calendar", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo2, "getApplicationInfo(...)");
        } catch (Exception unused) {
        }
        if (!applicationInfo.metaData.getBoolean("mergeVersion") || !applicationInfo2.metaData.getBoolean("mergeVersion")) {
            z = false;
        } else if (Settings.System.getInt(jf8.a().getContentResolver(), "key_calendar_migration", 0) == 1) {
            z = true;
        }
        boolean z2 = xim.o() >= 27;
        f2b.o("CalHealth.CalUtils", "isMigratedVersion " + z + " isAbove13_1 " + z2 + " ");
        return z && z2;
    }

    @JvmStatic
    @NotNull
    public static final String k(long timeMills) {
        String strA = i55.a(timeMills, "yyyy年**月**日");
        Intrinsics.checkNotNullExpressionValue(strA, "dateFormat(...)");
        return strA;
    }

    @JvmStatic
    public static final void l(boolean syncResult) {
        f2b.o("CalHealth.CalUtils", "notifyOOBECalendarSyncFinish: " + syncResult);
        CalendarMainApi.INSTANCE.a(syncResult);
    }

    @JvmStatic
    public static final boolean n() {
        boolean z = fn2.d() && !j();
        f2b.o("CalHealth.CalUtils", "useOppoCalendar " + z);
        return z;
    }

    public final long a(Context context) {
        Object objM4889constructorimpl;
        f2b.o("CalHealth.CalUtils", "addCalendarAccount begin");
        TimeZone timeZone = TimeZone.getDefault();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", rl2.a);
        contentValues.put("account_name", rl2.b);
        contentValues.put("account_type", rl2.c);
        contentValues.put("calendar_displayName", rl2.d);
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_access_level", "calendar_access_level");
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("calendar_timezone", timeZone.getID());
        contentValues.put("ownerAccount", rl2.b);
        contentValues.put("canOrganizerRespond", (Integer) 0);
        Uri uriBuild = Uri.parse("content://" + g() + "/calendars").buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", rl2.b).appendQueryParameter("account_type", rl2.c).build();
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri uriInsert = context.getContentResolver().insert(uriBuild, contentValues);
            objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(uriInsert == null ? -1L : ContentUris.parseId(uriInsert)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o("CalHealth.CalUtils", "addCalendarAccount error " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = -1L;
        }
        long jLongValue = ((Number) objM4889constructorimpl).longValue();
        f2b.o("CalHealth.CalUtils", "addCalendarAccount id: " + jLongValue);
        return jLongValue;
    }

    public final int b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iC = c(context);
        if (iC >= 0) {
            f2b.o("CalHealth.CalUtils", "oldId:" + iC);
            return iC;
        }
        if (a(context) < 0) {
            return -1;
        }
        f2b.o("CalHealth.CalUtils", "addId:" + iC);
        return c(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v18 */
    @SuppressLint({"Range"})
    public final int c(Context context) {
        Object objM4889constructorimpl;
        ?? r9;
        String str = "content://" + g() + "/calendars";
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), null, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    int count = cursor2.getCount();
                    f2b.o("CalHealth.CalUtils", "checkCalendarAccount user cursor count:" + count);
                    if (count > 0) {
                        cursor2.moveToFirst();
                        int i = cursor2.getInt(cursor2.getColumnIndex("_id"));
                        f2b.o("CalHealth.CalUtils", "checkCalendarAccount id:" + i);
                        CloseableKt.closeFinally(cursor, null);
                        return i;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                    r9 = Unit.INSTANCE;
                } finally {
                }
            } else {
                f2b.o("CalHealth.CalUtils", "checkCalendarAccount user cursor is null");
                this = this;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(r9);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return -1;
        }
        f2b.g("CalHealth.CalUtils", "checkCalendarAccount error " + thM4892exceptionOrNullimpl.getMessage());
        return -1;
    }

    @NotNull
    public final Proto.CalendarProtoBean f(@NotNull CalendarBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Proto.CalendarProtoBean.Builder builderNewBuilder = Proto.CalendarProtoBean.newBuilder();
        List<Integer> reminderTime = item.getReminderTime();
        if (reminderTime != null) {
            builderNewBuilder.addAllReminderTime(reminderTime);
        }
        Proto.CalendarProtoBean.Builder operateType = builderNewBuilder.setEventId(item.getEventId()).setTitle(TextUtils.isEmpty(item.getMTitle()) ? "" : item.getMTitle()).setLocation(TextUtils.isEmpty(item.getMLocation()) ? "" : item.getMLocation()).setDescription(TextUtils.isEmpty(item.getMDescription()) ? "" : item.getMDescription()).setStartTime(item.getMStartTime()).setEndTime(item.getMEndTime()).setTimeZone(TextUtils.isEmpty(item.getMTimeZone()) ? "" : item.getMTimeZone()).setAllDay(item.getMAllDay()).setHasAlarm(item.getMHasAlarm()).setReminderMethod(item.getMMethod()).setMinute(item.getMMinutes()).setDuration(TextUtils.isEmpty(item.getMDuration()) ? "" : item.getMDuration()).setCalendarId(item.getMCalendarId()).setState(item.getMState()).setOther(item.getMOther()).setDataType(1).setRepeatType(TextUtils.isEmpty(item.getMRepeatType()) ? "" : item.getMRepeatType()).setOperateType(item.getMOperateType());
        String rDate = item.getRDate();
        if (rDate == null) {
            rDate = "";
        }
        Proto.CalendarProtoBean.Builder rDate2 = operateType.setRDate(rDate);
        String exRule = item.getExRule();
        if (exRule == null) {
            exRule = "";
        }
        Proto.CalendarProtoBean.Builder exRule2 = rDate2.setExRule(exRule);
        String exDate = item.getExDate();
        if (exDate == null) {
            exDate = "";
        }
        Proto.CalendarProtoBean.Builder exDate2 = exRule2.setExDate(exDate);
        String originalId = item.getOriginalId();
        if (originalId == null) {
            originalId = "";
        }
        Proto.CalendarProtoBean.Builder originalId2 = exDate2.setOriginalId(originalId);
        String originalInstanceTime = item.getOriginalInstanceTime();
        if (originalInstanceTime == null) {
            originalInstanceTime = "";
        }
        Proto.CalendarProtoBean.Builder originalInstanceTime2 = originalId2.setOriginalInstanceTime(originalInstanceTime);
        String originalAllDay = item.getOriginalAllDay();
        if (originalAllDay == null) {
            originalAllDay = "";
        }
        Proto.CalendarProtoBean.Builder eventStatus = originalInstanceTime2.setOriginalAllDay(originalAllDay).setEventStatus(item.getEventStatus());
        String phoneEventId = item.getPhoneEventId();
        if (phoneEventId == null) {
            phoneEventId = "";
        }
        Proto.CalendarProtoBean.Builder watchEventId = eventStatus.setPhoneEventId(phoneEventId).setWatchEventId(item.getWatchEventId());
        String calendarName = item.getCalendarName();
        Proto.CalendarProtoBean calendarProtoBeanBuild = watchEventId.setCalendarName(calendarName != null ? calendarName : "").setCalendarColor(item.getCalendarColor()).setEventUpdateTime(item.getEventUpdateTime()).build();
        Intrinsics.checkNotNullExpressionValue(calendarProtoBeanBuild, "build(...)");
        return calendarProtoBeanBuild;
    }

    @NotNull
    public final String g() {
        return n() ? "com.coloros.calendar" : "com.android.calendar";
    }

    public final boolean h() {
        boolean zJ = zde.j(11, "android.permission.READ_CALENDAR");
        f2b.o("CalHealth.CalUtils", "hasCalendarReadPermission readPermission=" + zJ);
        return zJ;
    }

    public final boolean i() {
        boolean zJ = zde.j(11, "android.permission.WRITE_CALENDAR");
        f2b.o("CalHealth.CalUtils", "hasCalendarWritePermission writePermission= " + zJ);
        return zJ;
    }

    @NotNull
    public final CalendarBean m(@NotNull Proto.CalendarProtoBean protoBean) {
        Intrinsics.checkNotNullParameter(protoBean, "protoBean");
        CalendarBean calendarBean = new CalendarBean();
        calendarBean.setEventId(protoBean.getEventId());
        calendarBean.setTitle(protoBean.getTitle());
        calendarBean.setLocation(protoBean.getLocation());
        calendarBean.setDescription(protoBean.getDescription());
        calendarBean.setStartTime(protoBean.getStartTime());
        calendarBean.setEndTime(protoBean.getEndTime());
        calendarBean.setTimeZone(protoBean.getTimeZone());
        calendarBean.setAllDay(protoBean.getAllDay());
        calendarBean.setHasAlarm(protoBean.getHasAlarm());
        calendarBean.setMethod(protoBean.getReminderMethod());
        calendarBean.setMinutes(protoBean.getMinute());
        calendarBean.setDuration(protoBean.getDuration());
        calendarBean.setCalendarId(protoBean.getCalendarId());
        calendarBean.setState(protoBean.getState());
        calendarBean.setOther(protoBean.getOther());
        calendarBean.setOperateType(protoBean.getOperateType());
        calendarBean.setRepeatType(protoBean.getRepeatType());
        calendarBean.setReminderTime(protoBean.getReminderTimeList());
        calendarBean.setRDate(protoBean.getRDate());
        calendarBean.setExRule(protoBean.getExRule());
        calendarBean.setExDate(protoBean.getExDate());
        calendarBean.setOriginalId(protoBean.getOriginalId());
        calendarBean.setOriginalInstanceTime(protoBean.getOriginalInstanceTime());
        calendarBean.setOriginalAllDay(protoBean.getOriginalAllDay());
        calendarBean.setEventStatus(protoBean.getEventStatus());
        calendarBean.setPhoneEventId(protoBean.getPhoneEventId());
        calendarBean.setWatchEventId(protoBean.getWatchEventId());
        calendarBean.setCalendarName(protoBean.getCalendarName());
        calendarBean.setCalendarColor(protoBean.getCalendarColor());
        calendarBean.setEventUpdateTime(protoBean.getEventUpdateTime());
        return calendarBean;
    }
}
