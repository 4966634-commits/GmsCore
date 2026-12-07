package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.calendar.bean.CalendarBean;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.TreeMap;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class uvg {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile uvg c;
    public static final String[] d = {"_id", DBHealthReviewPlan.TITLE, "eventLocation", "description", "dtstart", "dtend", "eventTimezone", "allDay", "hasAlarm", "rrule", "duration", "eventStatus", "calendar_id", "events_json_extensions", "rdate", "exrule", "exdate", "original_id", "originalInstanceTime", "originalAllDay", "visible"};
    public static final String[] e = {"_id", DBHealthReviewPlan.TITLE, "eventLocation", "description", "dtstart", "dtend", "eventTimezone", "allDay", "hasAlarm", "rrule", "duration", "eventStatus", "calendar_id", "rdate", "exrule", "exdate", "original_id", "originalInstanceTime", "originalAllDay", "visible"};
    public static final String[] f = {"event_id", "minutes", HttpHeaders.METHOD};
    public static final String[] g = {"event_id", "state"};
    public Context a;
    public boolean b = xim.J();

    public static uvg e() {
        if (c == null) {
            synchronized (uvg.class) {
                try {
                    if (c == null) {
                        c = new uvg();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final void b(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        try {
            cursor.close();
        } catch (Exception e2) {
            f2b.o("CalHealth.RemoteDbManger", "closeCursor error" + e2.getMessage());
        }
    }

    public final String[] c(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if ("description".equals(str)) {
                strArr2[i] = "substr(" + str + ",1,500) AS " + str;
            } else {
                strArr2[i] = str;
            }
        }
        return strArr2;
    }

    public final ArrayList<CalendarBean> d() {
        return g("com.android.calendar");
    }

    public final ArrayList<CalendarBean> f() {
        return g("com.coloros.calendar");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0323 A[Catch: all -> 0x02a9, Exception | OutOfMemoryError -> 0x02ae, Exception | OutOfMemoryError -> 0x02ae, TryCatch #3 {all -> 0x02a9, blocks: (B:83:0x02a0, B:85:0x02a5, B:104:0x02e0, B:106:0x0323, B:107:0x032b, B:90:0x02b9, B:95:0x02ca), top: B:226:0x02a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03c9 A[Catch: all -> 0x03b2, Exception | OutOfMemoryError -> 0x03b7, TryCatch #8 {all -> 0x03b2, blocks: (B:115:0x03a5, B:125:0x03c1, B:127:0x03c9, B:129:0x03d5, B:131:0x03e1, B:134:0x0411, B:135:0x0432, B:137:0x0438, B:156:0x0475, B:158:0x0490, B:159:0x0498), top: B:234:0x03a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e1 A[Catch: all -> 0x03b2, Exception | OutOfMemoryError -> 0x03b7, TryCatch #8 {all -> 0x03b2, blocks: (B:115:0x03a5, B:125:0x03c1, B:127:0x03c9, B:129:0x03d5, B:131:0x03e1, B:134:0x0411, B:135:0x0432, B:137:0x0438, B:156:0x0475, B:158:0x0490, B:159:0x0498), top: B:234:0x03a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0295 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ca A[Catch: all -> 0x02a9, Exception | OutOfMemoryError -> 0x02ae, Exception | OutOfMemoryError -> 0x02ae, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x02a9, blocks: (B:83:0x02a0, B:85:0x02a5, B:104:0x02e0, B:106:0x0323, B:107:0x032b, B:90:0x02b9, B:95:0x02ca), top: B:226:0x02a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ce A[Catch: all -> 0x0452, Exception | OutOfMemoryError -> 0x0457, Exception | OutOfMemoryError -> 0x0457, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception | OutOfMemoryError -> 0x0457, blocks: (B:109:0x0351, B:109:0x0351, B:112:0x0364, B:112:0x0364, B:93:0x02c5, B:97:0x02ce, B:97:0x02ce), top: B:230:0x0351 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d7 A[ADDED_TO_REGION] */
    @SuppressLint({"Range"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList<CalendarBean> g(String str) throws Throwable {
        TreeMap treeMap;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        boolean zJ;
        boolean zD;
        String[] strArr;
        Cursor cursor3;
        boolean z;
        String str2;
        int columnIndex;
        JSONObject jSONObjectOptJSONObject;
        int i;
        String string;
        String str3;
        int i2;
        String str4;
        SparseArray sparseArray;
        Pair<String, Integer> pairD;
        uvg uvgVar = this;
        String str5 = "event_id";
        String str6 = DBHealthReviewPlan.TITLE;
        String str7 = "content://" + str + "/events";
        String str8 = "content://" + str + "/reminders";
        String str9 = "content://" + str + "/calendar_alerts";
        boolean zEquals = TextUtils.equals("com.android.calendar", str);
        TreeMap treeMap2 = new TreeMap(new Comparator() { // from class: com.oplus.aiunit.vision.tvg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Integer) obj2).compareTo((Integer) obj);
            }
        });
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = new SparseArray();
        try {
            try {
                zJ = el2.j();
                zD = fn2.d();
                f2b.o("CalHealth.RemoteDbManger", "getRemoteCalendar isMigratedVersion " + zJ);
                if ((!zEquals || zJ) && fn2.c()) {
                    try {
                        strArr = d;
                    } catch (Exception | OutOfMemoryError e2) {
                        e = e2;
                        treeMap = treeMap2;
                        cursor = null;
                        cursorQuery = null;
                        cursor2 = null;
                        try {
                            f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                            uvgVar.b(cursor2);
                            uvgVar.b(cursor);
                            uvgVar.b(cursorQuery);
                            return new ArrayList<>(treeMap.values());
                        } catch (Throwable th) {
                            th = th;
                            uvgVar.b(cursor2);
                            uvgVar.b(cursor);
                            uvgVar.b(cursorQuery);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        cursorQuery = null;
                        cursor2 = null;
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        throw th;
                    }
                } else {
                    strArr = e;
                }
                cursorQuery = uvgVar.a.getContentResolver().query(Uri.parse(str7), uvgVar.c(strArr), "deleted<>1", null, "_id desc ");
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
                cursorQuery = null;
                cursor2 = null;
            }
        } catch (Exception | OutOfMemoryError e3) {
            e = e3;
            treeMap = treeMap2;
            cursor = null;
            cursorQuery = null;
            cursor2 = null;
        }
        if (cursorQuery != null) {
            try {
                try {
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception | OutOfMemoryError e4) {
                e = e4;
            }
            if (cursorQuery.getCount() != 0) {
                ml2 ml2VarA = ol2.a(lo4.managerApi.getCurrentConnectId());
                boolean zP6 = ml2VarA.p6();
                boolean zQ0 = ml2VarA.Q0();
                f2b.o("CalHealth.RemoteDbManger", "getRemoteCalendar useNewProtocol  = " + zP6);
                while (cursorQuery.moveToNext()) {
                    try {
                        try {
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex("visible")) == 0) {
                                StringBuilder sb = new StringBuilder();
                                z = zEquals;
                                sb.append("getRemoteCalendar is invisible event id = ");
                                sb.append(i3);
                                f2b.v("CalHealth.RemoteDbManger", sb.toString());
                            } else {
                                z = zEquals;
                                int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("eventStatus"));
                                if (zQ0 || i4 != 2) {
                                    boolean z2 = zP6;
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(str6));
                                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("eventLocation"));
                                    boolean z3 = zJ;
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("description"));
                                    TreeMap treeMap3 = treeMap2;
                                    ArrayList arrayList2 = arrayList;
                                    try {
                                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex("dtstart"));
                                        String str10 = str5;
                                        long timeInMillis = cursorQuery.getLong(cursorQuery.getColumnIndex("dtend"));
                                        boolean z4 = zD;
                                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("eventTimezone"));
                                        SparseArray sparseArray3 = sparseArray2;
                                        int i5 = cursorQuery.getInt(cursorQuery.getColumnIndex("allDay"));
                                        try {
                                            try {
                                                int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("hasAlarm"));
                                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("rrule"));
                                                String string7 = cursorQuery.getString(cursorQuery.getColumnIndex("duration"));
                                                int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("calendar_id"));
                                                CalendarBean calendarBean = new CalendarBean();
                                                try {
                                                    try {
                                                        if (!z || z3) {
                                                            try {
                                                                try {
                                                                    columnIndex = cursorQuery.getColumnIndex("events_json_extensions");
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    str2 = str6;
                                                                }
                                                                if (columnIndex != -1) {
                                                                    String string8 = cursorQuery.getString(columnIndex);
                                                                    if (!TextUtils.isEmpty(string8) && (jSONObjectOptJSONObject = new JSONObject(string8).optJSONObject("EVENT_ADDRESS")) != null) {
                                                                        String strOptString = jSONObjectOptJSONObject.optString(str6);
                                                                        try {
                                                                            StringBuilder sb2 = new StringBuilder();
                                                                            str2 = str6;
                                                                            try {
                                                                                sb2.append("getRemoteCalendar location  = ");
                                                                                sb2.append(strOptString);
                                                                                f2b.c("CalHealth.RemoteDbManger", sb2.toString());
                                                                                string3 = strOptString;
                                                                            } catch (Exception e6) {
                                                                                e = e6;
                                                                                string3 = strOptString;
                                                                                f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar location error = " + e.getMessage());
                                                                                String str11 = string3;
                                                                                String string9 = cursorQuery.getString(cursorQuery.getColumnIndex("rdate"));
                                                                                String string10 = cursorQuery.getString(cursorQuery.getColumnIndex("exrule"));
                                                                                String string11 = cursorQuery.getString(cursorQuery.getColumnIndex("exdate"));
                                                                                i = cursorQuery.getInt(cursorQuery.getColumnIndex("original_id"));
                                                                                String string12 = cursorQuery.getString(cursorQuery.getColumnIndex("originalInstanceTime"));
                                                                                string = cursorQuery.getString(cursorQuery.getColumnIndex("originalAllDay"));
                                                                                cursor3 = cursorQuery;
                                                                                if (z) {
                                                                                }
                                                                                str3 = string;
                                                                                calendarBean.setEventId(i3);
                                                                                if (i <= 0) {
                                                                                }
                                                                                if (z) {
                                                                                }
                                                                                f2b.o("CalHealth.RemoteDbManger", "allday calendar startTime = " + j + " endTime = " + timeInMillis);
                                                                                Calendar calendar = Calendar.getInstance();
                                                                                calendar.setTimeInMillis(j);
                                                                                calendar.set(11, 9);
                                                                                i2 = i3;
                                                                                long timeInMillis2 = calendar.getTimeInMillis();
                                                                                calendar.clear();
                                                                                calendar.setTimeInMillis(timeInMillis);
                                                                                calendar.set(11, 9);
                                                                                timeInMillis = calendar.getTimeInMillis();
                                                                                if (calendarBean.getReminderTime() == null) {
                                                                                }
                                                                                calendarBean.getReminderTime().add(0);
                                                                                f2b.v("CalHealth.RemoteDbManger", "fix allday calendar startTime = " + timeInMillis2 + " endTime = " + timeInMillis);
                                                                                j = timeInMillis2;
                                                                                calendarBean.setTitle(string2);
                                                                                calendarBean.setLocation(str11);
                                                                                calendarBean.setDescription(string4);
                                                                                calendarBean.setStartTime(j);
                                                                                if (timeInMillis <= 0) {
                                                                                }
                                                                                calendarBean.setEndTime(timeInMillis);
                                                                                calendarBean.setTimeZone(string5);
                                                                                calendarBean.setAllDay(i5);
                                                                                calendarBean.setHasAlarm(i6);
                                                                                calendarBean.setRepeatType(string6);
                                                                                calendarBean.setDuration(string7);
                                                                                calendarBean.setCalendarId(i7);
                                                                                calendarBean.setOther(-1);
                                                                                calendarBean.setRDate(string9);
                                                                                calendarBean.setExRule(string10);
                                                                                calendarBean.setExDate(string11);
                                                                                calendarBean.setOriginalInstanceTime(string12);
                                                                                calendarBean.setOriginalAllDay(str3);
                                                                                calendarBean.setEventStatus(i4);
                                                                                if (z2) {
                                                                                }
                                                                                sparseArray = sparseArray3;
                                                                                pairD = (Pair) sparseArray.get(i7);
                                                                                if (pairD == null) {
                                                                                }
                                                                                if (uvgVar.j(pairD.getFirst())) {
                                                                                }
                                                                            }
                                                                        } catch (Exception e7) {
                                                                            e = e7;
                                                                            str2 = str6;
                                                                        }
                                                                    }
                                                                    String str112 = string3;
                                                                    String string92 = cursorQuery.getString(cursorQuery.getColumnIndex("rdate"));
                                                                    String string102 = cursorQuery.getString(cursorQuery.getColumnIndex("exrule"));
                                                                    String string112 = cursorQuery.getString(cursorQuery.getColumnIndex("exdate"));
                                                                    i = cursorQuery.getInt(cursorQuery.getColumnIndex("original_id"));
                                                                    String string122 = cursorQuery.getString(cursorQuery.getColumnIndex("originalInstanceTime"));
                                                                    string = cursorQuery.getString(cursorQuery.getColumnIndex("originalAllDay"));
                                                                    cursor3 = cursorQuery;
                                                                    if (z || !z4 || z3) {
                                                                        str3 = string;
                                                                        calendarBean.setEventId(i3);
                                                                        if (i <= 0) {
                                                                            calendarBean.setOriginalId("");
                                                                        } else {
                                                                            calendarBean.setOriginalId(String.valueOf(i));
                                                                        }
                                                                    } else {
                                                                        str3 = string;
                                                                        try {
                                                                            try {
                                                                                calendarBean.setEventId(i3 + 1000000000);
                                                                                if (i <= 0) {
                                                                                    calendarBean.setOriginalId("");
                                                                                } else {
                                                                                    calendarBean.setOriginalId(String.valueOf(i + 1000000000));
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                cursorQuery = cursor3;
                                                                                cursor = null;
                                                                                cursor2 = null;
                                                                                uvgVar = this;
                                                                                uvgVar.b(cursor2);
                                                                                uvgVar.b(cursor);
                                                                                uvgVar.b(cursorQuery);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception | OutOfMemoryError e8) {
                                                                            e = e8;
                                                                            cursor = null;
                                                                            cursor2 = null;
                                                                            uvgVar = this;
                                                                            treeMap = treeMap3;
                                                                            cursorQuery = cursor3;
                                                                            f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                                                            uvgVar.b(cursor2);
                                                                            uvgVar.b(cursor);
                                                                            uvgVar.b(cursorQuery);
                                                                            return new ArrayList<>(treeMap.values());
                                                                        }
                                                                    }
                                                                    if ((z || z3) && i5 == 1) {
                                                                        f2b.o("CalHealth.RemoteDbManger", "allday calendar startTime = " + j + " endTime = " + timeInMillis);
                                                                        Calendar calendar2 = Calendar.getInstance();
                                                                        calendar2.setTimeInMillis(j);
                                                                        calendar2.set(11, 9);
                                                                        i2 = i3;
                                                                        long timeInMillis22 = calendar2.getTimeInMillis();
                                                                        calendar2.clear();
                                                                        calendar2.setTimeInMillis(timeInMillis);
                                                                        calendar2.set(11, 9);
                                                                        timeInMillis = calendar2.getTimeInMillis();
                                                                        if (calendarBean.getReminderTime() == null) {
                                                                            calendarBean.setReminderTime(new ArrayList());
                                                                        }
                                                                        calendarBean.getReminderTime().add(0);
                                                                        f2b.v("CalHealth.RemoteDbManger", "fix allday calendar startTime = " + timeInMillis22 + " endTime = " + timeInMillis);
                                                                        j = timeInMillis22;
                                                                    } else {
                                                                        i2 = i3;
                                                                    }
                                                                    calendarBean.setTitle(string2);
                                                                    calendarBean.setLocation(str112);
                                                                    calendarBean.setDescription(string4);
                                                                    calendarBean.setStartTime(j);
                                                                    if (timeInMillis <= 0) {
                                                                        timeInMillis = j;
                                                                    }
                                                                    calendarBean.setEndTime(timeInMillis);
                                                                    calendarBean.setTimeZone(string5);
                                                                    calendarBean.setAllDay(i5);
                                                                    calendarBean.setHasAlarm(i6);
                                                                    calendarBean.setRepeatType(string6);
                                                                    calendarBean.setDuration(string7);
                                                                    calendarBean.setCalendarId(i7);
                                                                    calendarBean.setOther(-1);
                                                                    calendarBean.setRDate(string92);
                                                                    calendarBean.setExRule(string102);
                                                                    calendarBean.setExDate(string112);
                                                                    calendarBean.setOriginalInstanceTime(string122);
                                                                    calendarBean.setOriginalAllDay(str3);
                                                                    calendarBean.setEventStatus(i4);
                                                                    if (z2) {
                                                                        uvgVar = this;
                                                                    } else {
                                                                        uvgVar = this;
                                                                        try {
                                                                            try {
                                                                                if (!uvgVar.b) {
                                                                                    str4 = str;
                                                                                    sparseArray = sparseArray3;
                                                                                }
                                                                                treeMap = treeMap3;
                                                                                try {
                                                                                    treeMap.put(Integer.valueOf(i2), calendarBean);
                                                                                    arrayList2.add(String.valueOf(i2));
                                                                                    treeMap2 = treeMap;
                                                                                    sparseArray2 = sparseArray;
                                                                                    arrayList = arrayList2;
                                                                                    zEquals = z;
                                                                                    zP6 = z2;
                                                                                    zJ = z3;
                                                                                    str5 = str10;
                                                                                    zD = z4;
                                                                                    str6 = str2;
                                                                                    cursorQuery = cursor3;
                                                                                } catch (Exception | OutOfMemoryError e9) {
                                                                                    e = e9;
                                                                                    cursorQuery = cursor3;
                                                                                    cursor = null;
                                                                                    cursor2 = null;
                                                                                    f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                                                                    uvgVar.b(cursor2);
                                                                                    uvgVar.b(cursor);
                                                                                    uvgVar.b(cursorQuery);
                                                                                    return new ArrayList<>(treeMap.values());
                                                                                }
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                cursorQuery = cursor3;
                                                                                cursor = null;
                                                                                cursor2 = null;
                                                                                uvgVar.b(cursor2);
                                                                                uvgVar.b(cursor);
                                                                                uvgVar.b(cursorQuery);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception | OutOfMemoryError e10) {
                                                                            e = e10;
                                                                            treeMap = treeMap3;
                                                                            cursorQuery = cursor3;
                                                                            cursor = null;
                                                                            cursor2 = null;
                                                                            f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                                                            uvgVar.b(cursor2);
                                                                            uvgVar.b(cursor);
                                                                            uvgVar.b(cursorQuery);
                                                                            return new ArrayList<>(treeMap.values());
                                                                        }
                                                                    }
                                                                    sparseArray = sparseArray3;
                                                                    pairD = (Pair) sparseArray.get(i7);
                                                                    if (pairD == null) {
                                                                        str4 = str;
                                                                        pairD = el2.d(i7, str4);
                                                                        sparseArray.put(i7, pairD);
                                                                    } else {
                                                                        str4 = str;
                                                                    }
                                                                    if (uvgVar.j(pairD.getFirst())) {
                                                                        f2b.v("CalHealth.RemoteDbManger", "filter Chinese Festival " + calendarBean.getMTitle());
                                                                        sparseArray2 = sparseArray;
                                                                        zEquals = z;
                                                                        zP6 = z2;
                                                                        zJ = z3;
                                                                        treeMap2 = treeMap3;
                                                                        arrayList = arrayList2;
                                                                        str5 = str10;
                                                                        zD = z4;
                                                                        str6 = str2;
                                                                        cursorQuery = cursor3;
                                                                    } else {
                                                                        if (z2) {
                                                                            calendarBean.setPhoneEventId(String.valueOf(calendarBean.getEventId()));
                                                                            calendarBean.setCalendarName(pairD.getFirst());
                                                                            calendarBean.setCalendarColor(pairD.getSecond().intValue());
                                                                        }
                                                                        treeMap = treeMap3;
                                                                        treeMap.put(Integer.valueOf(i2), calendarBean);
                                                                        arrayList2.add(String.valueOf(i2));
                                                                        treeMap2 = treeMap;
                                                                        sparseArray2 = sparseArray;
                                                                        arrayList = arrayList2;
                                                                        zEquals = z;
                                                                        zP6 = z2;
                                                                        zJ = z3;
                                                                        str5 = str10;
                                                                        zD = z4;
                                                                        str6 = str2;
                                                                        cursorQuery = cursor3;
                                                                    }
                                                                } else {
                                                                    str2 = str6;
                                                                    try {
                                                                        f2b.g("CalHealth.RemoteDbManger", "eventsJsonExtensionsIndex = -1");
                                                                    } catch (Exception e11) {
                                                                        e = e11;
                                                                        f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar location error = " + e.getMessage());
                                                                        String str1122 = string3;
                                                                        String string922 = cursorQuery.getString(cursorQuery.getColumnIndex("rdate"));
                                                                        String string1022 = cursorQuery.getString(cursorQuery.getColumnIndex("exrule"));
                                                                        String string1122 = cursorQuery.getString(cursorQuery.getColumnIndex("exdate"));
                                                                        i = cursorQuery.getInt(cursorQuery.getColumnIndex("original_id"));
                                                                        String string1222 = cursorQuery.getString(cursorQuery.getColumnIndex("originalInstanceTime"));
                                                                        string = cursorQuery.getString(cursorQuery.getColumnIndex("originalAllDay"));
                                                                        cursor3 = cursorQuery;
                                                                        if (z) {
                                                                        }
                                                                        str3 = string;
                                                                        calendarBean.setEventId(i3);
                                                                        if (i <= 0) {
                                                                        }
                                                                        if (z) {
                                                                        }
                                                                        f2b.o("CalHealth.RemoteDbManger", "allday calendar startTime = " + j + " endTime = " + timeInMillis);
                                                                        Calendar calendar22 = Calendar.getInstance();
                                                                        calendar22.setTimeInMillis(j);
                                                                        calendar22.set(11, 9);
                                                                        i2 = i3;
                                                                        long timeInMillis222 = calendar22.getTimeInMillis();
                                                                        calendar22.clear();
                                                                        calendar22.setTimeInMillis(timeInMillis);
                                                                        calendar22.set(11, 9);
                                                                        timeInMillis = calendar22.getTimeInMillis();
                                                                        if (calendarBean.getReminderTime() == null) {
                                                                        }
                                                                        calendarBean.getReminderTime().add(0);
                                                                        f2b.v("CalHealth.RemoteDbManger", "fix allday calendar startTime = " + timeInMillis222 + " endTime = " + timeInMillis);
                                                                        j = timeInMillis222;
                                                                        calendarBean.setTitle(string2);
                                                                        calendarBean.setLocation(str1122);
                                                                        calendarBean.setDescription(string4);
                                                                        calendarBean.setStartTime(j);
                                                                        if (timeInMillis <= 0) {
                                                                        }
                                                                        calendarBean.setEndTime(timeInMillis);
                                                                        calendarBean.setTimeZone(string5);
                                                                        calendarBean.setAllDay(i5);
                                                                        calendarBean.setHasAlarm(i6);
                                                                        calendarBean.setRepeatType(string6);
                                                                        calendarBean.setDuration(string7);
                                                                        calendarBean.setCalendarId(i7);
                                                                        calendarBean.setOther(-1);
                                                                        calendarBean.setRDate(string922);
                                                                        calendarBean.setExRule(string1022);
                                                                        calendarBean.setExDate(string1122);
                                                                        calendarBean.setOriginalInstanceTime(string1222);
                                                                        calendarBean.setOriginalAllDay(str3);
                                                                        calendarBean.setEventStatus(i4);
                                                                        if (z2) {
                                                                        }
                                                                        sparseArray = sparseArray3;
                                                                        pairD = (Pair) sparseArray.get(i7);
                                                                        if (pairD == null) {
                                                                        }
                                                                        if (uvgVar.j(pairD.getFirst())) {
                                                                        }
                                                                    }
                                                                    String str11222 = string3;
                                                                    String string9222 = cursorQuery.getString(cursorQuery.getColumnIndex("rdate"));
                                                                    String string10222 = cursorQuery.getString(cursorQuery.getColumnIndex("exrule"));
                                                                    String string11222 = cursorQuery.getString(cursorQuery.getColumnIndex("exdate"));
                                                                    i = cursorQuery.getInt(cursorQuery.getColumnIndex("original_id"));
                                                                    String string12222 = cursorQuery.getString(cursorQuery.getColumnIndex("originalInstanceTime"));
                                                                    string = cursorQuery.getString(cursorQuery.getColumnIndex("originalAllDay"));
                                                                    cursor3 = cursorQuery;
                                                                    if (z) {
                                                                    }
                                                                    str3 = string;
                                                                    calendarBean.setEventId(i3);
                                                                    if (i <= 0) {
                                                                    }
                                                                    if (z) {
                                                                    }
                                                                    f2b.o("CalHealth.RemoteDbManger", "allday calendar startTime = " + j + " endTime = " + timeInMillis);
                                                                    Calendar calendar222 = Calendar.getInstance();
                                                                    calendar222.setTimeInMillis(j);
                                                                    calendar222.set(11, 9);
                                                                    i2 = i3;
                                                                    long timeInMillis2222 = calendar222.getTimeInMillis();
                                                                    calendar222.clear();
                                                                    calendar222.setTimeInMillis(timeInMillis);
                                                                    calendar222.set(11, 9);
                                                                    timeInMillis = calendar222.getTimeInMillis();
                                                                    if (calendarBean.getReminderTime() == null) {
                                                                    }
                                                                    calendarBean.getReminderTime().add(0);
                                                                    f2b.v("CalHealth.RemoteDbManger", "fix allday calendar startTime = " + timeInMillis2222 + " endTime = " + timeInMillis);
                                                                    j = timeInMillis2222;
                                                                    calendarBean.setTitle(string2);
                                                                    calendarBean.setLocation(str11222);
                                                                    calendarBean.setDescription(string4);
                                                                    calendarBean.setStartTime(j);
                                                                    if (timeInMillis <= 0) {
                                                                    }
                                                                    calendarBean.setEndTime(timeInMillis);
                                                                    calendarBean.setTimeZone(string5);
                                                                    calendarBean.setAllDay(i5);
                                                                    calendarBean.setHasAlarm(i6);
                                                                    calendarBean.setRepeatType(string6);
                                                                    calendarBean.setDuration(string7);
                                                                    calendarBean.setCalendarId(i7);
                                                                    calendarBean.setOther(-1);
                                                                    calendarBean.setRDate(string9222);
                                                                    calendarBean.setExRule(string10222);
                                                                    calendarBean.setExDate(string11222);
                                                                    calendarBean.setOriginalInstanceTime(string12222);
                                                                    calendarBean.setOriginalAllDay(str3);
                                                                    calendarBean.setEventStatus(i4);
                                                                    if (z2) {
                                                                    }
                                                                    sparseArray = sparseArray3;
                                                                    pairD = (Pair) sparseArray.get(i7);
                                                                    if (pairD == null) {
                                                                    }
                                                                    if (uvgVar.j(pairD.getFirst())) {
                                                                    }
                                                                }
                                                            } catch (OutOfMemoryError e12) {
                                                                e = e12;
                                                                cursor = null;
                                                                cursor2 = null;
                                                                uvgVar = this;
                                                                treeMap = treeMap3;
                                                                f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                                                uvgVar.b(cursor2);
                                                                uvgVar.b(cursor);
                                                                uvgVar.b(cursorQuery);
                                                                return new ArrayList<>(treeMap.values());
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                cursor = null;
                                                                cursor2 = null;
                                                                uvgVar = this;
                                                                uvgVar.b(cursor2);
                                                                uvgVar.b(cursor);
                                                                uvgVar.b(cursorQuery);
                                                                throw th;
                                                            }
                                                        }
                                                        calendarBean.setTitle(string2);
                                                        calendarBean.setLocation(str11222);
                                                        calendarBean.setDescription(string4);
                                                        calendarBean.setStartTime(j);
                                                        if (timeInMillis <= 0) {
                                                        }
                                                        calendarBean.setEndTime(timeInMillis);
                                                        calendarBean.setTimeZone(string5);
                                                        calendarBean.setAllDay(i5);
                                                        calendarBean.setHasAlarm(i6);
                                                        calendarBean.setRepeatType(string6);
                                                        calendarBean.setDuration(string7);
                                                        calendarBean.setCalendarId(i7);
                                                        calendarBean.setOther(-1);
                                                        calendarBean.setRDate(string9222);
                                                        calendarBean.setExRule(string10222);
                                                        calendarBean.setExDate(string11222);
                                                        calendarBean.setOriginalInstanceTime(string12222);
                                                        calendarBean.setOriginalAllDay(str3);
                                                        calendarBean.setEventStatus(i4);
                                                        if (z2) {
                                                        }
                                                        sparseArray = sparseArray3;
                                                        pairD = (Pair) sparseArray.get(i7);
                                                        if (pairD == null) {
                                                        }
                                                        if (uvgVar.j(pairD.getFirst())) {
                                                        }
                                                    } catch (Exception | OutOfMemoryError e13) {
                                                        e = e13;
                                                        uvgVar = this;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    uvgVar = this;
                                                    cursorQuery = cursor3;
                                                    cursor = null;
                                                    cursor2 = null;
                                                    uvgVar.b(cursor2);
                                                    uvgVar.b(cursor);
                                                    uvgVar.b(cursorQuery);
                                                    throw th;
                                                }
                                                str2 = str6;
                                                String str112222 = string3;
                                                String string92222 = cursorQuery.getString(cursorQuery.getColumnIndex("rdate"));
                                                String string102222 = cursorQuery.getString(cursorQuery.getColumnIndex("exrule"));
                                                String string112222 = cursorQuery.getString(cursorQuery.getColumnIndex("exdate"));
                                                i = cursorQuery.getInt(cursorQuery.getColumnIndex("original_id"));
                                                String string122222 = cursorQuery.getString(cursorQuery.getColumnIndex("originalInstanceTime"));
                                                string = cursorQuery.getString(cursorQuery.getColumnIndex("originalAllDay"));
                                                cursor3 = cursorQuery;
                                                if (z) {
                                                }
                                                str3 = string;
                                                calendarBean.setEventId(i3);
                                                if (i <= 0) {
                                                }
                                                if (z) {
                                                }
                                                f2b.o("CalHealth.RemoteDbManger", "allday calendar startTime = " + j + " endTime = " + timeInMillis);
                                                Calendar calendar2222 = Calendar.getInstance();
                                                calendar2222.setTimeInMillis(j);
                                                calendar2222.set(11, 9);
                                                i2 = i3;
                                                long timeInMillis22222 = calendar2222.getTimeInMillis();
                                                calendar2222.clear();
                                                calendar2222.setTimeInMillis(timeInMillis);
                                                calendar2222.set(11, 9);
                                                timeInMillis = calendar2222.getTimeInMillis();
                                                if (calendarBean.getReminderTime() == null) {
                                                }
                                                calendarBean.getReminderTime().add(0);
                                                f2b.v("CalHealth.RemoteDbManger", "fix allday calendar startTime = " + timeInMillis22222 + " endTime = " + timeInMillis);
                                                j = timeInMillis22222;
                                            } catch (Exception | OutOfMemoryError e14) {
                                                e = e14;
                                                uvgVar = this;
                                                treeMap = treeMap3;
                                                cursor = null;
                                                cursor2 = null;
                                                f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                                uvgVar.b(cursor2);
                                                uvgVar.b(cursor);
                                                uvgVar.b(cursorQuery);
                                                return new ArrayList<>(treeMap.values());
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            uvgVar = this;
                                            cursor = null;
                                            cursor2 = null;
                                            uvgVar.b(cursor2);
                                            uvgVar.b(cursor);
                                            uvgVar.b(cursorQuery);
                                            throw th;
                                        }
                                    } catch (Exception | OutOfMemoryError e15) {
                                        e = e15;
                                    }
                                }
                            }
                            zEquals = z;
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    } catch (Exception | OutOfMemoryError e16) {
                        e = e16;
                        treeMap = treeMap2;
                        cursor = null;
                        cursor2 = null;
                        f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        return new ArrayList<>(treeMap.values());
                    }
                }
                String str12 = str5;
                cursor3 = cursorQuery;
                treeMap = treeMap2;
                String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                StringBuilder sb3 = new StringBuilder(" in (");
                int length = strArr2.length;
                for (int i8 = 0; i8 < length; i8++) {
                    sb3.append("?,");
                }
                sb3.deleteCharAt(sb3.lastIndexOf(Consistents.CONTACT_DOS)).append(")");
                String string13 = sb3.toString();
                Cursor cursorQuery2 = uvgVar.a.getContentResolver().query(Uri.parse(str8), f, str12 + string13, strArr2, null);
                if (cursorQuery2 != null) {
                    try {
                        if (cursorQuery2.getCount() > 0) {
                            while (cursorQuery2.moveToNext()) {
                                cursorQuery = cursor3;
                                try {
                                    int i9 = cursorQuery2.getInt(cursorQuery.getColumnIndex("_id"));
                                    int i10 = cursorQuery2.getInt(cursorQuery2.getColumnIndex("minutes"));
                                    int i11 = cursorQuery2.getInt(cursorQuery2.getColumnIndex(HttpHeaders.METHOD));
                                    CalendarBean calendarBean2 = (CalendarBean) treeMap.get(Integer.valueOf(i9));
                                    if (calendarBean2 != null) {
                                        calendarBean2.setMethod(i11);
                                        calendarBean2.setMinutes(i10);
                                        if (i10 >= 0) {
                                            if (calendarBean2.getReminderTime() == null) {
                                                calendarBean2.setReminderTime(new ArrayList());
                                            }
                                            if (!calendarBean2.getReminderTime().contains(Integer.valueOf(i10))) {
                                                calendarBean2.getReminderTime().add(Integer.valueOf(i10));
                                            }
                                        }
                                    }
                                    cursor3 = cursorQuery;
                                } catch (Exception | OutOfMemoryError e17) {
                                    e = e17;
                                    cursor2 = cursorQuery2;
                                    cursor = null;
                                    f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                                    uvgVar.b(cursor2);
                                    uvgVar.b(cursor);
                                    uvgVar.b(cursorQuery);
                                    return new ArrayList<>(treeMap.values());
                                } catch (Throwable th11) {
                                    th = th11;
                                    cursor2 = cursorQuery2;
                                    cursor = null;
                                    uvgVar.b(cursor2);
                                    uvgVar.b(cursor);
                                    uvgVar.b(cursorQuery);
                                    throw th;
                                }
                            }
                        }
                    } catch (Exception | OutOfMemoryError e18) {
                        e = e18;
                        cursorQuery = cursor3;
                        cursor2 = cursorQuery2;
                        cursor = null;
                        f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        return new ArrayList<>(treeMap.values());
                    } catch (Throwable th12) {
                        th = th12;
                        cursorQuery = cursor3;
                        cursor2 = cursorQuery2;
                        cursor = null;
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        throw th;
                    }
                }
                cursorQuery = cursor3;
                Cursor cursorQuery3 = uvgVar.a.getContentResolver().query(Uri.parse(str9), g, str12 + string13, strArr2, null);
                if (cursorQuery3 != null) {
                    try {
                        if (cursorQuery3.getCount() > 0) {
                            while (cursorQuery3.moveToNext()) {
                                int i12 = cursorQuery3.getInt(cursorQuery.getColumnIndex("_id"));
                                int i13 = cursorQuery3.getInt(cursorQuery3.getColumnIndex("state"));
                                CalendarBean calendarBean3 = (CalendarBean) treeMap.get(Integer.valueOf(i12));
                                if (calendarBean3 != null) {
                                    calendarBean3.setState(i13);
                                }
                            }
                        }
                    } catch (Exception | OutOfMemoryError e19) {
                        e = e19;
                        cursor2 = cursorQuery2;
                        cursor = cursorQuery3;
                        f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        return new ArrayList<>(treeMap.values());
                    } catch (Throwable th13) {
                        th = th13;
                        cursor2 = cursorQuery2;
                        cursor = cursorQuery3;
                        uvgVar.b(cursor2);
                        uvgVar.b(cursor);
                        uvgVar.b(cursorQuery);
                        throw th;
                    }
                }
                uvgVar.b(cursorQuery2);
                uvgVar.b(cursorQuery3);
                uvgVar.b(cursorQuery);
                return new ArrayList<>(treeMap.values());
            }
        }
        treeMap = treeMap2;
        try {
            f2b.g("CalHealth.RemoteDbManger", " get data empty for authority " + str);
            uvgVar.b(cursorQuery);
            ArrayList<CalendarBean> arrayList3 = new ArrayList<>();
            uvgVar.b(null);
            uvgVar.b(null);
            uvgVar.b(cursorQuery);
            return arrayList3;
        } catch (Exception | OutOfMemoryError e20) {
            e = e20;
            cursor = null;
            cursor2 = null;
            f2b.g("CalHealth.RemoteDbManger", "getRemoteCalendar error " + e.getMessage());
            uvgVar.b(cursor2);
            uvgVar.b(cursor);
            uvgVar.b(cursorQuery);
            return new ArrayList<>(treeMap.values());
        } catch (Throwable th14) {
            th = th14;
            cursor = null;
            cursor2 = null;
            uvgVar.b(cursor2);
            uvgVar.b(cursor);
            uvgVar.b(cursorQuery);
            throw th;
        }
    }

    public ArrayList<CalendarBean> h() {
        ArrayList<CalendarBean> arrayListD = d();
        f2b.o("CalHealth.RemoteDbManger", "getRemoteCalendarBean android size " + arrayListD.size());
        CalendarBean calendarBean = !arrayListD.isEmpty() ? arrayListD.get(0) : null;
        if (el2.n()) {
            ArrayList<CalendarBean> arrayListF = f();
            f2b.o("CalHealth.RemoteDbManger", "getRemoteCalendarBean oppo size " + arrayListF.size());
            if (!arrayListF.isEmpty()) {
                calendarBean = arrayListF.get(0);
            }
            arrayListD.addAll(arrayListF);
        }
        if (calendarBean != null) {
            String mLocation = calendarBean.getMLocation();
            if (mLocation == null) {
                mLocation = "";
            }
            f2b.o("CalHealth.RemoteDbManger", "getRemoteCalendarBean infoContent " + (arrayListD.size() + "个日程\\n" + ("日程标题: " + kpl.a(calendarBean.getMTitle(), 1, 0) + "\\n日程时间: " + el2.k(calendarBean.getMStartTime()) + "-" + el2.k(calendarBean.getMEndTime()) + "\\n日程地点: " + kpl.a(mLocation, 3, 0))));
        }
        return arrayListD;
    }

    public void i(Context context) {
        this.a = context;
    }

    public final boolean j(String str) {
        return this.b && TextUtils.equals("中国节日", str);
    }
}
