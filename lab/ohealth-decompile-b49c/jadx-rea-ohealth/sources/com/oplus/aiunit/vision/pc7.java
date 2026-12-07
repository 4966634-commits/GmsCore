package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class pc7 {
    public static final Uri a = Uri.parse("content://com.coloros.healthservice.stepprovider/day_statistic");
    public static final Uri b = Uri.parse("content://com.coloros.healthservice.stepprovider/step_data");
    public static final Uri c = Uri.parse("content://com.coloros.assistantscreen.export.stepprovider/day_statistic");
    public static boolean d = true;

    public class a extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("ExtendStepCounterUtil", "enter insertDayStepData onResult");
            f2b.c("ExtendStepCounterUtil", "errorCode:" + commonBackBean.getErrorCode());
            f2b.c("ExtendStepCounterUtil", "List:" + commonBackBean.getObj().toString());
            if (commonBackBean.getErrorCode() == 0) {
                hnh.m("extend_step_sp").D("user_had_get_history_step", true);
            }
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() == 0) {
                hnh hnhVarM = hnh.m("extend_step_sp");
                List list = this.i;
                hnhVarM.A("extendstep_last_insert_data2db_time", ((c8l) list.get(list.size() - 1)).c());
            }
            pc7.d = true;
            f2b.o("ExtendStepCounterUtil", "insertMinuteStepData errorCode is: " + commonBackBean.getErrorCode());
            f2b.c("ExtendStepCounterUtil", "insertMinuteStepData Object is: " + commonBackBean.getObj().toString());
        }
    }

    public static /* synthetic */ void a(Context context, Integer num) {
        Cursor cursorQuery;
        try {
            cursorQuery = context.getContentResolver().query(a, null, null, null, null);
        } catch (SecurityException e) {
            f2b.c("ExtendStepCounterUtil", "getHistoryStepData SecurityException = " + e.getMessage());
            cursorQuery = null;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append("getHistoryStepData cursor = ");
        sb.append(cursorQuery == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(cursorQuery.getCount()));
        f2b.c("ExtendStepCounterUtil", sb.toString());
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("day_date"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("day_timestamp"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("day_step"));
                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("day_offset"));
                f2b.c("ExtendStepCounterUtil", "date = " + string + "; timestamp = " + string2 + "; step = " + string3 + "; offset = " + string4);
                arrayList.add(string);
                arrayList.add(string4);
            }
        }
        f2b.c("ExtendStepCounterUtil", "getHistoryStepData data = " + arrayList.toString());
        h(arrayList);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    public static /* synthetic */ void b(Integer num) {
        String strC;
        long jR = hnh.m("extend_step_sp").r("extendstep_last_insert_data2db_time", i55.k(System.currentTimeMillis()));
        if (jR > System.currentTimeMillis()) {
            f2b.o("ExtendStepCounterUtil", "last time > current time  :" + jR);
            strC = null;
        } else {
            strC = i55.c(jR);
        }
        if (TextUtils.isEmpty(strC)) {
            strC = i55.c(System.currentTimeMillis() - 86400000);
        }
        if (bm.a().getSsoid().isEmpty() || !d) {
            return;
        }
        d = false;
        f(strC);
    }

    @SuppressLint({"CheckResult"})
    public static void d(final Context context) {
        f2b.c("ExtendStepCounterUtil", "getHistoryStepData enter ");
        if (!hnh.l().h("open_phone_step_counter", true)) {
            f2b.o("ExtendStepCounterUtil", "getHistoryStepData  return");
        } else {
            if (hnh.m("extend_step_sp").h("user_had_get_history_step", false)) {
                return;
            }
            ocd.d0(0).D0(mqh.f()).d(new a04() { // from class: com.oplus.aiunit.vision.nc7
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    pc7.a(context, (Integer) obj);
                }
            });
        }
    }

    @SuppressLint({"CheckResult"})
    public static void e() {
        if (hnh.l().h("open_phone_step_counter", true)) {
            ocd.d0(0).D0(mqh.f()).d(new a04() { // from class: com.oplus.aiunit.vision.oc7
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    pc7.b((Integer) obj);
                }
            });
        } else {
            f2b.o("ExtendStepCounterUtil", "getPeriodStepCounts  return");
        }
    }

    public static void f(String str) {
        Cursor cursorQuery;
        String strC = i55.c(System.currentTimeMillis());
        String[] strArr = {str, strC};
        f2b.o("ExtendStepCounterUtil", "getPeriodStepCounts nowTime = " + strC);
        try {
            cursorQuery = v9k.a().getContentResolver().query(b, null, " minute_time between ? and ?", strArr, null);
        } catch (SecurityException e) {
            f2b.c("ExtendStepCounterUtil", "getPeriodStepCounts SecurityException = " + e.getMessage());
            cursorQuery = null;
        }
        Cursor cursor = cursorQuery;
        f2b.o("ExtendStepCounterUtil", "getPeriodStepCounts lastTime = " + str);
        StringBuilder sb = new StringBuilder();
        sb.append("getPeriodStepCounts cursor = ");
        sb.append(cursor == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(cursor.getCount()));
        f2b.c("ExtendStepCounterUtil", sb.toString());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm", Locale.ENGLISH);
        if (cursor == null || cursor.getCount() <= 0) {
            d = true;
        } else {
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("minute_time"));
                String string2 = cursor.getString(cursor.getColumnIndex("minute_step"));
                String string3 = cursor.getString(cursor.getColumnIndex("minute_type"));
                String string4 = cursor.getString(cursor.getColumnIndex("minute_state"));
                String string5 = cursor.getString(cursor.getColumnIndex("minute_offset"));
                c8l c8lVar = new c8l();
                if (string != null) {
                    try {
                        c8lVar.f(simpleDateFormat.parse(string).getTime());
                    } catch (ParseException e2) {
                        f2b.g("ExtendStepCounterUtil", "getPeriodStepCounts  ParseException: " + e2.getMessage());
                    }
                }
                if (string2 != null) {
                    c8lVar.h(Integer.parseInt(string2));
                }
                if (string3 != null) {
                    c8lVar.g(Integer.parseInt(string3));
                }
                if (string4 != null) {
                    c8lVar.e(Integer.parseInt(string4));
                }
                if (string5 != null) {
                    c8lVar.d(Integer.parseInt(string5));
                }
                arrayList.add(c8lVar);
            }
            if (arrayList.size() > 0) {
                i(arrayList);
            }
        }
        if (cursor != null) {
            cursor.close();
        }
    }

    public static List<SportHealthData> g(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i += 2) {
            int i2 = i + 1;
            if (!list.get(i2).equals("0")) {
                SportDataStat sportDataStat = new SportDataStat();
                sportDataStat.setSsoid(bm.a().getSsoid());
                sportDataStat.setDeviceUniqueId(xim.i());
                sportDataStat.setDate(Integer.parseInt(list.get(i).replace("-", "")));
                sportDataStat.setSportMode(-2);
                int i3 = list.get(i2) != null ? Integer.parseInt(list.get(i2)) : 0;
                if (i3 > 0) {
                    sportDataStat.setTotalSteps(i3);
                    int iF = (int) kel.f(i3, 1);
                    long jD = (long) kel.d(iF, 1, AudioStats.AUDIO_AMPLITUDE_NONE);
                    sportDataStat.setTotalDistance(iF * 1000);
                    sportDataStat.setTotalCalories(jD * 1000);
                    arrayList.add(sportDataStat);
                }
            }
        }
        return arrayList;
    }

    public static void h(List<String> list) {
        List<SportHealthData> listG = g(list);
        f2b.c("ExtendStepCounterUtil", "insertDayStepData dataList:" + listG.toString());
        if (listG.size() == 0) {
            hnh.m("extend_step_sp").D("user_had_get_history_step", true);
            return;
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(listG);
        dataInsertOption.setDataTable(1002);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new a());
    }

    public static void i(List<c8l> list) {
        f2b.c("ExtendStepCounterUtil", "insertMinuteStepData enter");
        ArrayList arrayList = new ArrayList();
        for (c8l c8lVar : list) {
            if (c8lVar.a() > 0) {
                SportDataDetail sportDataDetail = new SportDataDetail();
                sportDataDetail.setSsoid(hnh.l().t("user_ssoid"));
                sportDataDetail.setDeviceUniqueId(xim.i());
                sportDataDetail.setDeviceType("Phone");
                sportDataDetail.setStartTimestamp(h55.h(c8lVar.c()));
                sportDataDetail.setEndTimestamp(h55.h(c8lVar.c()) + 60000);
                long jA = c8lVar.a();
                int iG = kel.g(c8lVar.b());
                double dF = kel.f(jA, iG);
                double d2 = kel.d(dF, iG, AudioStats.AUDIO_AMPLITUDE_NONE);
                sportDataDetail.setSteps((int) jA);
                sportDataDetail.setCalories((long) (d2 * 1000.0d));
                sportDataDetail.setDistance((int) (dF * 1000.0d));
                sportDataDetail.setAltitudeOffset(0);
                sportDataDetail.setSportMode(iG);
                arrayList.add(sportDataDetail);
            }
        }
        f2b.o("ExtendStepCounterUtil", "insertMinuteStepData insertList.size() = " + arrayList.size());
        if (arrayList.size() == 0) {
            hnh.m("extend_step_sp").A("extendstep_last_insert_data2db_time", list.get(list.size() - 1).c());
            d = true;
        } else {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1001);
            dataInsertOption.setDatas(arrayList);
            SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new b(list));
        }
    }

    public static boolean j(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(33171034) : null;
        StringBuilder sb = new StringBuilder();
        sb.append("isExtendStepCounterExist : ");
        sb.append(defaultSensor != null);
        f2b.o("ExtendStepCounterUtil", sb.toString());
        return defaultSensor != null && k("com.coloros.healthservice");
    }

    public static boolean k(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = v9k.a().getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            f2b.g("ExtendStepCounterUtil", e.getMessage());
            packageInfo = null;
        }
        return packageInfo != null;
    }
}
