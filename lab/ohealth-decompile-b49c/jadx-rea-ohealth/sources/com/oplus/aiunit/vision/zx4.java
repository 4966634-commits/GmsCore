package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBUserInfo;

/* loaded from: classes8.dex */
public class zx4 {
    public static void a(DBUserInfo dBUserInfo, int i, String str) {
        try {
            dBUserInfo.setBirthday(q42.dbDataEncrypt.U(dBUserInfo.getBirthday(), str, str.substring(0, 16), i));
        } catch (Exception e) {
            wm4.b("DataEncryptDecryptUtil", "userInfo birthday crypt exception = " + e.getMessage());
            if (2 == i) {
                if (TextUtils.isEmpty(dBUserInfo.getBirthday()) || !cgl.v(dBUserInfo.getBirthday().replace("-", ""))) {
                    dBUserInfo.setBirthday(UserInfo.BIRTHDAY_DEFAULT);
                } else {
                    dBUserInfo.setBirthday(dBUserInfo.getBirthday());
                }
            }
        }
    }

    public static void b(DBUserInfo dBUserInfo, int i, String str) {
        try {
            dBUserInfo.setHeight(q42.dbDataEncrypt.U(dBUserInfo.getHeight(), str, str.substring(0, 16), i));
        } catch (Exception e) {
            wm4.b("DataEncryptDecryptUtil", "userInfo height crypt exception = " + e.getMessage());
            if (2 == i) {
                if (cgl.v(dBUserInfo.getHeight())) {
                    dBUserInfo.setHeight(dBUserInfo.getHeight());
                } else {
                    dBUserInfo.setHeight(UserInfo.HEIGHT_DEFAULT);
                }
            }
        }
    }

    public static void c(DBUserInfo dBUserInfo, int i, String str) {
        try {
            dBUserInfo.setSex(q42.dbDataEncrypt.U(dBUserInfo.getSex(), str, str.substring(0, 16), i));
        } catch (Exception e) {
            wm4.b("DataEncryptDecryptUtil", "userInfo sex crypt exception = " + e.getMessage());
            if (2 == i) {
                dBUserInfo.setSex(UserInfo.SEX_FEMALE.equals(dBUserInfo.getSex()) ? dBUserInfo.getSex() : "M");
            }
        }
    }

    public static void d(DBUserInfo dBUserInfo, int i, String str) {
        try {
            dBUserInfo.setWeight(q42.dbDataEncrypt.U(dBUserInfo.getWeight(), str, str.substring(0, 16), i));
        } catch (Exception e) {
            wm4.b("DataEncryptDecryptUtil", "userInfo weight crypt exception = " + e.getMessage());
            if (2 == i) {
                if (cgl.v(dBUserInfo.getWeight())) {
                    dBUserInfo.setWeight(dBUserInfo.getWeight());
                } else {
                    dBUserInfo.setWeight("60000");
                }
            }
        }
    }

    public static void e(DBUserInfo dBUserInfo, int i, String str) {
        b(dBUserInfo, i, str);
        d(dBUserInfo, i, str);
        c(dBUserInfo, i, str);
        a(dBUserInfo, i, str);
    }

    public static void f(DBUserGoalInfo dBUserGoalInfo, int i) {
        if (dBUserGoalInfo == null || dBUserGoalInfo.getSsoid() == null) {
            return;
        }
        String strP = q42.dbDataEncrypt.P("DataEncryptDecryptUtil", dBUserGoalInfo.getSsoid() + "_" + dBUserGoalInfo.getType(), i);
        if (strP == null) {
            return;
        }
        try {
            dBUserGoalInfo.setValue(q42.dbDataEncrypt.U(dBUserGoalInfo.getValue(), strP, strP.substring(0, 16), i));
        } catch (Exception e) {
            wm4.b("DataEncryptDecryptUtil", "userGoalInfo crypt exception = " + e.getMessage() + ", type = " + dBUserGoalInfo.getType());
            if (2 == i) {
                dBUserGoalInfo.setValue(dBUserGoalInfo.getValue());
            }
        }
    }

    public static void g(DBUserInfo dBUserInfo, int i) {
        if (dBUserInfo == null || TextUtils.isEmpty(dBUserInfo.getSsoid())) {
            wm4.b("DataEncryptDecryptUtil", "user info is null or user id is null");
            return;
        }
        String strY = q42.dbDataEncrypt.y("DataEncryptDecryptUtil", dBUserInfo.getSsoid(), i);
        if (strY == null) {
            return;
        }
        e(dBUserInfo, i, strY);
    }
}
