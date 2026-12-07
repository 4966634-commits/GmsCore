package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.sync.responsebean.PullUserInfoResBody;
import com.heytap.databaseengineservice.sync.responsebean.UpdateUserInfoParams;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.qq9;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class ghm {
    public final Context a;
    public final String b;
    public final u6o c;

    public class a extends um4<PullUserInfoResBody> {
        public final /* synthetic */ DBUserInfo i;
        public final /* synthetic */ long[] j;

        public a(DBUserInfo dBUserInfo, long[] jArr) {
            this.i = dBUserInfo;
            this.j = jArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncUpdateUserInfo", "");
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullUserInfoResBody pullUserInfoResBody) {
            wm4.a("SyncUpdateUserInfo", "pullData result: " + pullUserInfoResBody);
            if (pullUserInfoResBody == null) {
                wm4.d("SyncUpdateUserInfo", "pullData result is null!");
                DBUserInfo dBUserInfo = this.i;
                if (dBUserInfo != null) {
                    ghm.this.l(dBUserInfo);
                    return;
                }
                return;
            }
            ghm.this.j(pullUserInfoResBody);
            long modifiedTime = pullUserInfoResBody.getModifiedTime();
            wm4.c("SyncUpdateUserInfo", "cloudModify: " + modifiedTime + ", dbModify: " + this.j[0]);
            long j = this.j[0];
            if (j > modifiedTime) {
                ghm.this.l(this.i);
                return;
            }
            if (j < modifiedTime) {
                wm4.c("SyncUpdateUserInfo", "database modify time is less or equal with server");
                qq9.c cVar = q42.spData;
                cVar.put(cVar.j(), pullUserInfoResBody.getSex());
                qq9.c cVar2 = q42.spData;
                cVar2.put(cVar2.C(), pullUserInfoResBody.getBirthday());
                DBUserInfo dBUserInfo2 = this.i;
                if (dBUserInfo2 == null) {
                    ghm.this.g(pullUserInfoResBody, modifiedTime);
                    return;
                }
                boolean zH = ghm.this.h(pullUserInfoResBody, dBUserInfo2);
                ghm.this.m(pullUserInfoResBody, modifiedTime, this.i, false);
                if (zH) {
                    ghm.this.l(this.i);
                } else {
                    zx4.g(this.i, 2);
                }
            }
        }
    }

    public class b extends um4<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncUpdateUserInfo", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncUpdateUserInfo", "pushData success!");
        }
    }

    public ghm() {
        Context contextC = q42.common.c();
        this.a = contextC;
        this.b = qm.a.b();
        this.c = AppDatabase.M(contextC).h1();
    }

    public final String e(DBUserInfo dBUserInfo, PullUserInfoResBody pullUserInfoResBody) {
        if (pullUserInfoResBody == null || TextUtils.isEmpty(pullUserInfoResBody.getSex())) {
            return TextUtils.isEmpty(dBUserInfo.getSex()) ? "M" : dBUserInfo.getSex();
        }
        String sex = dBUserInfo.getSex();
        long modifiedTime = dBUserInfo.getModifiedTime();
        String sex2 = pullUserInfoResBody.getSex();
        return (TextUtils.isEmpty(sex) || sex.equalsIgnoreCase(sex2) || modifiedTime <= pullUserInfoResBody.getModifiedTime()) ? sex2 : sex;
    }

    public final m7o f() {
        return (m7o) k3h.b(m7o.class);
    }

    public final void g(PullUserInfoResBody pullUserInfoResBody, long j) {
        m(pullUserInfoResBody, j, new DBUserInfo(), true);
    }

    public final boolean h(PullUserInfoResBody pullUserInfoResBody, DBUserInfo dBUserInfo) {
        if (!"0".equals(pullUserInfoResBody.getHeight()) && !"0".equals(pullUserInfoResBody.getWeight())) {
            return false;
        }
        DBUserInfo dBUserInfo2 = new DBUserInfo();
        dBUserInfo2.setHeight(dBUserInfo.getHeight());
        dBUserInfo2.setWeight(dBUserInfo.getWeight());
        dBUserInfo2.setBirthday(dBUserInfo.getBirthday());
        dBUserInfo2.setSex(dBUserInfo.getSex());
        zx4.g(dBUserInfo2, 2);
        if (dBUserInfo2.getHeight() == null || "0".equals(dBUserInfo2.getHeight())) {
            return false;
        }
        wm4.c("SyncUpdateUserInfo", "isLocalEffectiveThanCloud");
        pullUserInfoResBody.setHeight(dBUserInfo2.getHeight());
        pullUserInfoResBody.setWeight(dBUserInfo2.getWeight());
        return true;
    }

    public final void i(DBUserInfo dBUserInfo) {
        if (!TextUtils.isEmpty(dBUserInfo.getSex()) && !UserInfo.SEX_FEMALE.equals(dBUserInfo.getSex())) {
            dBUserInfo.setSex("M");
        }
        if (!TextUtils.isEmpty(dBUserInfo.getBirthday()) && !cgl.v(dBUserInfo.getBirthday().replace("-", ""))) {
            dBUserInfo.setBirthday(UserInfo.BIRTHDAY_DEFAULT);
        }
        if (TextUtils.isEmpty(dBUserInfo.getHeight()) || !cgl.v(dBUserInfo.getHeight())) {
            dBUserInfo.setHeight(UserInfo.HEIGHT_DEFAULT);
        }
        if (TextUtils.isEmpty(dBUserInfo.getWeight()) || !cgl.v(dBUserInfo.getWeight())) {
            dBUserInfo.setWeight("60000");
        }
    }

    public final void j(PullUserInfoResBody pullUserInfoResBody) {
        if (!TextUtils.isEmpty(pullUserInfoResBody.getSex()) && !UserInfo.SEX_FEMALE.equals(pullUserInfoResBody.getSex())) {
            pullUserInfoResBody.setSex("M");
        }
        if (!TextUtils.isEmpty(pullUserInfoResBody.getBirthday()) && !cgl.v(pullUserInfoResBody.getBirthday().replace("-", ""))) {
            pullUserInfoResBody.setBirthday(UserInfo.BIRTHDAY_DEFAULT);
        }
        if (TextUtils.isEmpty(pullUserInfoResBody.getHeight()) || !cgl.v(pullUserInfoResBody.getHeight())) {
            pullUserInfoResBody.setHeight(UserInfo.HEIGHT_DEFAULT);
        }
        if (TextUtils.isEmpty(pullUserInfoResBody.getWeight()) || !cgl.v(pullUserInfoResBody.getWeight())) {
            pullUserInfoResBody.setWeight("60000");
        }
    }

    public void k() {
        wm4.c("SyncUpdateUserInfo", "pullData enter");
        long[] jArr = {0};
        DBUserInfo dBUserInfoQuery = this.c.query(this.b);
        if (dBUserInfoQuery != null) {
            jArr[0] = dBUserInfoQuery.getModifiedTime();
        }
        wm4.a("SyncUpdateUserInfo", "pullData userInfo: " + dBUserInfoQuery);
        f().c().D0(s2m.b()).subscribe(new a(dBUserInfoQuery, jArr));
    }

    public void l(DBUserInfo dBUserInfo) {
        wm4.c("SyncUpdateUserInfo", "pushData enter");
        if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.a()) {
            return;
        }
        zx4.g(dBUserInfo, 2);
        i(dBUserInfo);
        UpdateUserInfoParams updateUserInfoParams = new UpdateUserInfoParams(dBUserInfo.getHeight(), dBUserInfo.getWeight(), dBUserInfo.getBirthday(), dBUserInfo.getSex(), dBUserInfo.getBloodPressureType(), dBUserInfo.getModifiedTime() > 0 ? dBUserInfo.getModifiedTime() : System.currentTimeMillis());
        wm4.a("SyncUpdateUserInfo", "pushData userInfo: " + updateUserInfoParams);
        f().b(updateUserInfoParams).D0(s2m.b()).subscribe(new b());
    }

    public final void m(PullUserInfoResBody pullUserInfoResBody, long j, DBUserInfo dBUserInfo, boolean z) {
        dBUserInfo.setSsoid(this.b);
        dBUserInfo.setHeight((TextUtils.isEmpty(pullUserInfoResBody.getHeight()) || "0".equals(pullUserInfoResBody.getHeight())) ? UserInfo.HEIGHT_DEFAULT : pullUserInfoResBody.getHeight());
        dBUserInfo.setWeight((TextUtils.isEmpty(pullUserInfoResBody.getWeight()) || "0".equals(pullUserInfoResBody.getWeight())) ? "60000" : pullUserInfoResBody.getWeight());
        dBUserInfo.setBirthday(!TextUtils.isEmpty(pullUserInfoResBody.getBirthday()) ? pullUserInfoResBody.getBirthday() : UserInfo.BIRTHDAY_DEFAULT);
        dBUserInfo.setSex(e(dBUserInfo, pullUserInfoResBody));
        dBUserInfo.setGuideStatus(pullUserInfoResBody.getGuideStatus());
        dBUserInfo.setBloodPressureType(pullUserInfoResBody.getBloodPressureType());
        dBUserInfo.setModifiedTime(j);
        try {
            z12.x(this.a, dBUserInfo.getBirthday().replace("-", "") + Consistents.CONTACT_DOS + (cgl.y(dBUserInfo.getHeight()) / 10) + Consistents.CONTACT_DOS + (cgl.y(dBUserInfo.getWeight()) / 1000) + Consistents.CONTACT_DOS + ("M".equals(dBUserInfo.getSex()) ? 1 : 0) + Consistents.CONTACT_DOS + dBUserInfo.getWeight() + Consistents.CONTACT_DOS + dBUserInfo.getModifiedTime() + Consistents.CONTACT_DOS + dBUserInfo.getBloodPressureType());
        } catch (Exception e) {
            wm4.b("SyncUpdateUserInfo", "send body property message e = " + e.getMessage());
        }
        zx4.g(dBUserInfo, 1);
        r5l.k(this.a, dBUserInfo, null, Arrays.asList(cgl.c));
        if (z) {
            this.c.b(dBUserInfo);
        } else {
            this.c.a(dBUserInfo);
        }
    }
}
