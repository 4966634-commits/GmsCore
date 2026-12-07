package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.store.stat.UserParaForStaticCal;
import com.heytap.health.sleepcheck.para.SnoreUserBean;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class mv8 implements uo9 {
    public Context a;
    public AppDatabase b;
    public String c;
    public ExecutorService d;

    public mv8() {
        Context contextC = q42.common.c();
        this.a = contextC;
        this.b = AppDatabase.M(contextC);
        this.c = qm.a.b();
        this.d = q42.common.d("HealthDataAlgProcess");
    }

    public final String b(String str) throws JSONException {
        StringBuilder sb = new StringBuilder();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("sleep_data_6_7_bit") || TextUtils.isEmpty(jSONObject.getString("sleep_data_6_7_bit"))) {
                return "00";
            }
            String string = jSONObject.getString("sleep_data_6_7_bit");
            sb.append(string.charAt(1));
            sb.append(string.charAt(0));
            return sb.toString();
        } catch (Exception e) {
            wm4.b("HealthDataAlgProcess", "get67Bit jsonObject exception e = " + e.getMessage());
            return "00";
        }
    }

    public short[] c(List<DBSleep> list) {
        int startTimestamp = (int) ((list.get(list.size() - 1).getStartTimestamp() - list.get(0).getStartTimestamp()) / 60000);
        short[] sArr = new short[startTimestamp];
        Arrays.fill(sArr, (short) 0);
        for (int i = 0; i < list.size(); i++) {
            sArr[(int) ((list.get(i).getStartTimestamp() - list.get(0).getStartTimestamp()) / 60000)] = Short.parseShort(b(list.get(i).getMetadata()) + g(list.get(i).getMetadata()) + d(list.get(i).getSleepState()), 2);
        }
        wm4.c("HealthDataAlgProcess", "getShortSleepAlgData: , sleep startTime: " + f(list.get(0).getStartTimestamp(), "yyyy-MM-dd HH:mm:ss") + ", sleep endTime: " + f(list.get(list.size() - 1).getStartTimestamp(), "yyyy-MM-dd HH:mm:ss") + ", size: " + startTimestamp + ", data: " + Arrays.toString(sArr));
        return sArr;
    }

    public final String d(int i) {
        if (i == 4) {
            i = 1;
        } else if (i == 5) {
            i = 4;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((i >> 2) & 1) == 1 ? "1" : "0");
        sb.append(((i >> 1) & 1) == 1 ? "1" : "0");
        sb.append((i & 1) == 1 ? "1" : "0");
        return sb.toString();
    }

    @NotNull
    public SnoreUserBean e(int i) {
        UserParaForStaticCal userParaForStaticCalF = r5l.f(this.b.h1().query(this.c));
        SnoreUserBean snoreUserBean = new SnoreUserBean();
        snoreUserBean.sex = !UserInfo.SEX_FEMALE.equals(userParaForStaticCalF.getGender()) ? 1 : 0;
        snoreUserBean.age = r5l.b(userParaForStaticCalF.getBirthday(), i);
        snoreUserBean.height = userParaForStaticCalF.getHeight();
        snoreUserBean.weight = userParaForStaticCalF.getWeight();
        return snoreUserBean;
    }

    public String f(long j, String str) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(str));
    }

    public final String g(String str) throws JSONException {
        StringBuilder sb = new StringBuilder();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("state") || TextUtils.isEmpty(jSONObject.getString("state"))) {
                return "000";
            }
            String string = jSONObject.getString("state");
            sb.append(string.charAt(1));
            sb.append(string.charAt(0));
            sb.append(string.charAt(2));
            return sb.toString();
        } catch (Exception e) {
            wm4.b("HealthDataAlgProcess", "getUserSleepState jsonObject exception e = " + e.getMessage());
            return "000";
        }
    }
}
