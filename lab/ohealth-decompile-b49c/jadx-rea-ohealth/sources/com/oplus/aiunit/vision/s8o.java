package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
import com.heytap.health.base.switchManager.UserSetting;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class s8o {
    public static final String[] a = {SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE.name(), SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE.name(), SportHealthSetting.HIGH_RATE_VALUE.name(), SportHealthSetting.QUIET_RATE_VALUE.name(), SportHealthSetting.QUIET_RATE_LOW_VALUE.name()};

    public class a extends yb1<UserSetting> {
        public final /* synthetic */ DBUserPreference i;
        public final /* synthetic */ String j;
        public final /* synthetic */ DBUserPreference k;
        public final /* synthetic */ s7o l;
        public final /* synthetic */ int[] m;
        public final /* synthetic */ CountDownLatch n;

        public a(DBUserPreference dBUserPreference, String str, DBUserPreference dBUserPreference2, s7o s7oVar, int[] iArr, CountDownLatch countDownLatch) {
            this.i = dBUserPreference;
            this.j = str;
            this.k = dBUserPreference2;
            this.l = s7oVar;
            this.m = iArr;
            this.n = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            wm4.b("UserSettingUtil", str);
            this.m[0] = 101001;
            this.n.countDown();
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(UserSetting userSetting) {
            long jE;
            wm4.c("UserSettingUtil", "syncUserSetting success!");
            DBUserPreference dBUserPreference = this.i;
            if (dBUserPreference != null) {
                dBUserPreference.setKey(this.j);
                this.i.setModule(this.k.getModule());
                this.i.setValue(this.k.getValue());
                this.i.setSyncStatus(0);
                this.i.setModifiedTime(System.currentTimeMillis());
                jE = this.l.c(this.i);
            } else {
                jE = s8o.e(this.k.getSsoid(), this.j, this.k.getValue(), this.k.getModule(), this.l);
            }
            if (jE < 1) {
                this.m[0] = 101001;
            }
            this.n.countDown();
        }
    }

    public class b extends yb1<UserSetting> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ s7o k;
        public final /* synthetic */ CountDownLatch l;

        public b(String str, String str2, s7o s7oVar, CountDownLatch countDownLatch) {
            this.i = str;
            this.j = str2;
            this.k = s7oVar;
            this.l = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            wm4.b("UserSettingUtil", str);
            this.l.countDown();
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(UserSetting userSetting) {
            wm4.c("UserSettingUtil", "queryUserSetting onSuccess!");
            s8o.i(userSetting, this.i, this.j, this.k);
            this.l.countDown();
        }
    }

    public class c extends yb1<List<UserSetting>> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ s7o k;
        public final /* synthetic */ CountDownLatch l;

        public c(String str, String str2, s7o s7oVar, CountDownLatch countDownLatch) {
            this.i = str;
            this.j = str2;
            this.k = s7oVar;
            this.l = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            wm4.b("UserSettingUtil", str);
            this.l.countDown();
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<UserSetting> list) {
            wm4.c("UserSettingUtil", "queryUserSetting onSuccess!");
            s8o.j(list, this.i, this.j, this.k);
            this.l.countDown();
        }
    }

    public static ArrayMap<String, DBUserPreference> d(String str, String str2, s7o s7oVar) {
        List<DBUserPreference> listE = s7oVar.e(str, str2);
        ArrayMap<String, DBUserPreference> arrayMap = new ArrayMap<>();
        if (!l80.b(listE)) {
            for (DBUserPreference dBUserPreference : listE) {
                arrayMap.put(dBUserPreference.getKey(), dBUserPreference);
            }
        }
        return arrayMap;
    }

    public static long e(String str, String str2, String str3, String str4, s7o s7oVar) {
        DBUserPreference dBUserPreference = new DBUserPreference();
        dBUserPreference.setSsoid(str);
        dBUserPreference.setModule(str4);
        dBUserPreference.setKey(str2);
        dBUserPreference.setValue(str3);
        dBUserPreference.setSyncStatus(1);
        dBUserPreference.setModifiedTime(System.currentTimeMillis());
        return s7oVar.d(dBUserPreference).longValue();
    }

    public static boolean f(String str) {
        return Objects.equals(qm.a.a(), str);
    }

    public static void g(String str, String str2, String str3, boolean z, s7o s7oVar) throws InterruptedException {
        if (f(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str3)) {
            h(str, str3, z, s7oVar);
            return;
        }
        if (!k(str2)) {
            str2 = str2.split("/")[1];
        }
        if (Arrays.asList(a).contains(str2) || z) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HashMap map = new HashMap();
            map.put("settingKey", str2);
            if (!TextUtils.isEmpty(str3)) {
                map.put("module", str3);
            }
            ((syl) k3h.b(syl.class)).a(map).D0(mqh.d()).subscribe(new b(str, str2, s7oVar, countDownLatch));
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                wm4.b("UserSettingUtil", "queryUserSetting InterruptedException e = " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void h(String str, String str2, boolean z, s7o s7oVar) throws InterruptedException {
        if (z) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HashMap map = new HashMap();
            map.put("module", str2);
            ((syl) k3h.b(syl.class)).g(map).D0(mqh.d()).subscribe(new c(str, str2, s7oVar, countDownLatch));
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                wm4.b("UserSettingUtil", "queryUserSetting InterruptedException e = " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void i(UserSetting userSetting, String str, String str2, s7o s7oVar) {
        if (userSetting != null) {
            DBUserPreference dBUserPreferenceF = s7oVar.f(str, str2);
            if (dBUserPreferenceF == null) {
                e(str, str2, userSetting.getSettingValue(), userSetting.getModule(), s7oVar);
                return;
            }
            dBUserPreferenceF.setModule(userSetting.getModule());
            dBUserPreferenceF.setValue(userSetting.getSettingValue());
            s7oVar.c(dBUserPreferenceF);
        }
    }

    public static void j(List<UserSetting> list, String str, String str2, s7o s7oVar) {
        if (list != null) {
            ArrayMap<String, DBUserPreference> arrayMapD = d(str, str2, s7oVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (UserSetting userSetting : list) {
                DBUserPreference dBUserPreference = arrayMapD.get(userSetting.getSettingKey());
                if (dBUserPreference == null) {
                    DBUserPreference dBUserPreference2 = new DBUserPreference();
                    dBUserPreference2.setSsoid(str);
                    dBUserPreference2.setModule(str2);
                    dBUserPreference2.setKey(userSetting.getSettingKey());
                    dBUserPreference2.setValue(userSetting.getSettingValue());
                    dBUserPreference2.setSyncStatus(1);
                    dBUserPreference2.setModifiedTime(System.currentTimeMillis());
                    arrayList.add(dBUserPreference2);
                } else {
                    dBUserPreference.setValue(userSetting.getSettingValue());
                    arrayList2.add(dBUserPreference);
                }
            }
            s7oVar.a(arrayList);
            s7oVar.b(arrayList2);
        }
    }

    public static boolean k(String str) {
        return str.split("/").length <= 1 || !Arrays.asList(a).contains(str.split("/")[1]);
    }

    public static int l(DBUserPreference dBUserPreference, DBUserPreference dBUserPreference2, UserPreference userPreference, s7o s7oVar) throws InterruptedException {
        int[] iArr = {0};
        String key = k(dBUserPreference.getKey()) ? dBUserPreference.getKey() : dBUserPreference.getKey().split("/")[1];
        if (Arrays.asList(a).contains(key) || userPreference.getPushToCloud()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HashMap map = new HashMap();
            map.put("settingKey", key);
            map.put("settingValue", dBUserPreference.getValue());
            if (!TextUtils.isEmpty(dBUserPreference.getModule())) {
                map.put("module", dBUserPreference.getModule());
            }
            ((syl) k3h.b(syl.class)).c(map).D0(mqh.d()).subscribe(new a(dBUserPreference2, key, dBUserPreference, s7oVar, iArr, countDownLatch));
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                wm4.b("UserSettingUtil", "syncUserSetting InterruptedException e = " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        return iArr[0];
    }

    public static int m(UserPreference userPreference, DBUserPreference dBUserPreference, int i, DBUserPreference dBUserPreference2, s7o s7oVar) {
        if (cgl.i(dBUserPreference.getValue(), dBUserPreference2.getValue())) {
            wm4.c("UserSettingUtil", "setUserPreference: update:" + dBUserPreference.getValue());
            if (!f(dBUserPreference.getSsoid()) && (!k(dBUserPreference.getKey()) || userPreference.getPushToCloud())) {
                return l(dBUserPreference, dBUserPreference2, userPreference, s7oVar);
            }
            wm4.c("UserSettingUtil", "setUserPreference saveSameKeySetting update");
            dBUserPreference2.setValue(dBUserPreference.getValue());
            dBUserPreference2.setModule(dBUserPreference.getModule());
            dBUserPreference2.setSyncStatus(0);
            dBUserPreference2.setModifiedTime(System.currentTimeMillis());
            if (s7oVar.c(dBUserPreference2) != 1) {
                return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE;
            }
        }
        return i;
    }
}
