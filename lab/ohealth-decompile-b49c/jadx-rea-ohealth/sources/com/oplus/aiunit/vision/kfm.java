package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import com.heytap.databaseengineservice.sync.responsebean.PullSportGoalRspBody;
import com.heytap.databaseengineservice.sync.responsebean.UpdateSportGoalParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class kfm {
    public final Context a;
    public final String b;
    public final g6o c;

    public class a extends um4<List<PullSportGoalRspBody>> {
        public final /* synthetic */ List i;
        public final /* synthetic */ List j;
        public final /* synthetic */ List k;
        public final /* synthetic */ List l;

        public a(List list, List list2, List list3, List list4) {
            this.i = list;
            this.j = list2;
            this.k = list3;
            this.l = list4;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSportGoal", "pullData errMsg: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<PullSportGoalRspBody> list) throws NumberFormatException {
            wm4.c("SyncSportGoal", "pullData onSuccess: " + list.toString());
            if (l80.b(this.i) && l80.b(list)) {
                wm4.c("SyncSportGoal", "cloud and local goal info are both null");
                return;
            }
            if (l80.b(list)) {
                wm4.c("SyncSportGoal", "cloud goal info is null");
                if (l80.b(this.i)) {
                    return;
                }
                kfm.this.j(this.i);
                return;
            }
            if (l80.b(this.i)) {
                wm4.c("SyncSportGoal", "local db goal info is null");
                for (PullSportGoalRspBody pullSportGoalRspBody : list) {
                    kfm.this.f(pullSportGoalRspBody);
                    kfm.this.k(pullSportGoalRspBody);
                    DBUserGoalInfo dBUserGoalInfo = new DBUserGoalInfo();
                    dBUserGoalInfo.setSsoid(kfm.this.b);
                    dBUserGoalInfo.setType(pullSportGoalRspBody.getGoalType());
                    dBUserGoalInfo.setValue(pullSportGoalRspBody.getGoalStr());
                    dBUserGoalInfo.setSyncStatus(1);
                    dBUserGoalInfo.setModifiedTime(pullSportGoalRspBody.getModifiedTime());
                    s9k.INSTANCE.a().e(kfm.this.b, pullSportGoalRspBody.getGoalType(), pullSportGoalRspBody.getGoalStr());
                    zx4.f(dBUserGoalInfo, 1);
                    this.j.add(dBUserGoalInfo);
                }
                kfm.this.c.a(this.j);
                return;
            }
            List listG = kfm.g(this.i, list);
            wm4.a("SyncSportGoal", "pullData commTypeList：" + listG);
            for (DBUserGoalInfo dBUserGoalInfo2 : this.i) {
                if (listG.contains(Integer.valueOf(dBUserGoalInfo2.getType()))) {
                    for (PullSportGoalRspBody pullSportGoalRspBody2 : list) {
                        if (dBUserGoalInfo2.getType() == pullSportGoalRspBody2.getGoalType()) {
                            if (dBUserGoalInfo2.getModifiedTime() > pullSportGoalRspBody2.getModifiedTime()) {
                                wm4.c("SyncSportGoal", "push data add to list!");
                                this.k.add(dBUserGoalInfo2);
                            } else if (dBUserGoalInfo2.getModifiedTime() < pullSportGoalRspBody2.getModifiedTime()) {
                                kfm.this.f(pullSportGoalRspBody2);
                                kfm.this.k(pullSportGoalRspBody2);
                                dBUserGoalInfo2.setValue(pullSportGoalRspBody2.getGoalStr());
                                dBUserGoalInfo2.setSyncStatus(1);
                                dBUserGoalInfo2.setModifiedTime(pullSportGoalRspBody2.getModifiedTime());
                                s9k.INSTANCE.a().e(kfm.this.b, pullSportGoalRspBody2.getGoalType(), pullSportGoalRspBody2.getGoalStr());
                                zx4.f(dBUserGoalInfo2, 1);
                                this.l.add(dBUserGoalInfo2);
                            }
                        }
                    }
                }
            }
            for (PullSportGoalRspBody pullSportGoalRspBody3 : list) {
                if (!listG.contains(Integer.valueOf(pullSportGoalRspBody3.getGoalType()))) {
                    DBUserGoalInfo dBUserGoalInfo3 = new DBUserGoalInfo();
                    dBUserGoalInfo3.setSsoid(kfm.this.b);
                    dBUserGoalInfo3.setType(pullSportGoalRspBody3.getGoalType());
                    dBUserGoalInfo3.setValue(pullSportGoalRspBody3.getGoalStr());
                    dBUserGoalInfo3.setSyncStatus(1);
                    dBUserGoalInfo3.setModifiedTime(pullSportGoalRspBody3.getModifiedTime());
                    s9k.INSTANCE.a().e(kfm.this.b, pullSportGoalRspBody3.getGoalType(), pullSportGoalRspBody3.getGoalStr());
                    zx4.f(dBUserGoalInfo3, 1);
                    this.j.add(dBUserGoalInfo3);
                    kfm.this.k(pullSportGoalRspBody3);
                }
            }
            for (DBUserGoalInfo dBUserGoalInfo4 : this.i) {
                if (!listG.contains(Integer.valueOf(dBUserGoalInfo4.getType()))) {
                    this.k.add(dBUserGoalInfo4);
                }
            }
            if (!l80.b(this.k)) {
                kfm.this.j(this.k);
            }
            if (!l80.b(this.j)) {
                kfm.this.c.a(this.j);
            }
            if (l80.b(this.l)) {
                return;
            }
            kfm.this.c.b(this.l);
        }
    }

    public class b extends um4<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSportGoal", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("SyncSportGoal", "pushData success!");
        }
    }

    public kfm() {
        Context contextC = q42.common.c();
        this.a = contextC;
        this.b = qm.a.b();
        this.c = AppDatabase.M(contextC).g1();
    }

    public static List<Integer> g(List<DBUserGoalInfo> list, List<PullSportGoalRspBody> list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(list.size() + list2.size());
        Iterator<DBUserGoalInfo> it = list.iterator();
        while (it.hasNext()) {
            map.put(Integer.valueOf(it.next().getType()), 1);
        }
        for (PullSportGoalRspBody pullSportGoalRspBody : list2) {
            Integer num = (Integer) map.get(Integer.valueOf(pullSportGoalRspBody.getGoalType()));
            if (num != null) {
                map.put(Integer.valueOf(pullSportGoalRspBody.getGoalType()), Integer.valueOf(num.intValue() + 1));
            } else {
                map.put(Integer.valueOf(pullSportGoalRspBody.getGoalType()), 1);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == 2) {
                arrayList.add((Integer) entry.getKey());
            }
        }
        return arrayList;
    }

    public final void f(PullSportGoalRspBody pullSportGoalRspBody) {
        if (Arrays.asList(0, 5, 8, 7, 6).contains(Integer.valueOf(pullSportGoalRspBody.getGoalType()))) {
            pullSportGoalRspBody.setGoalStr(String.valueOf(Double.valueOf(pullSportGoalRspBody.getGoalStr()).intValue()));
        }
    }

    public final m7o h() {
        return (m7o) k3h.b(m7o.class);
    }

    public void i() {
        wm4.c("SyncSportGoal", "pullData enter");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<DBUserGoalInfo> listQuery = this.c.query(this.b);
        wm4.a("SyncSportGoal", "dbGoalList: " + listQuery);
        h().d().D0(s2m.b()).subscribe(new a(listQuery, arrayList2, arrayList, arrayList3));
    }

    public void j(List<DBUserGoalInfo> list) {
        wm4.c("SyncSportGoal", "push data() enter!");
        if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.a()) {
            return;
        }
        for (DBUserGoalInfo dBUserGoalInfo : list) {
            zx4.f(dBUserGoalInfo, 2);
            wm4.c("SyncSportGoal", "push data goalInfo:" + dBUserGoalInfo);
            h().a(new UpdateSportGoalParams(dBUserGoalInfo.getType(), dBUserGoalInfo.getValue(), 1L, 1L, dBUserGoalInfo.getModifiedTime())).D0(s2m.b()).subscribe(new b());
        }
    }

    public final void k(PullSportGoalRspBody pullSportGoalRspBody) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        wm4.a("SyncSportGoal", "sendGoalToWatch body " + pullSportGoalRspBody);
        if (pullSportGoalRspBody == null) {
            return;
        }
        int goalType = pullSportGoalRspBody.getGoalType();
        if (goalType == 0) {
            try {
                i = Integer.parseInt(pullSportGoalRspBody.getGoalStr());
            } catch (Exception unused) {
                i = Integer.parseInt(UserGoalInfo.STEPS_GOAL_DEFAULT);
            }
            if (pullSportGoalRspBody.getModifiedTime() > 1) {
                z12.w(this.a, 0, String.valueOf(i));
            }
            z4d.h().s(String.valueOf(i), this.b, pullSportGoalRspBody.getGoalType(), Arrays.asList(-2, -4, -3));
            return;
        }
        if (goalType == 1) {
            try {
                i2 = Integer.parseInt(pullSportGoalRspBody.getGoalStr());
            } catch (Exception unused2) {
                i2 = Integer.parseInt("60000");
            }
            z12.w(this.a, 1, String.valueOf(i2));
            return;
        }
        if (goalType == 5) {
            try {
                i3 = Integer.parseInt(pullSportGoalRspBody.getGoalStr());
            } catch (Exception unused3) {
                i3 = Integer.parseInt(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);
            }
            if (pullSportGoalRspBody.getModifiedTime() > 1) {
                z12.w(this.a, 5, String.valueOf(i3 / 1000));
            }
            z4d.h().s(String.valueOf(i3), this.b, pullSportGoalRspBody.getGoalType(), Arrays.asList(-2, -4, -3));
            return;
        }
        if (goalType == 9) {
            try {
                i4 = Integer.parseInt(pullSportGoalRspBody.getGoalStr());
            } catch (Exception unused4) {
                i4 = Integer.parseInt(UserGoalInfo.WORKOUT_GOAL_DEFAULT);
            }
            if (pullSportGoalRspBody.getModifiedTime() > 1) {
                z12.w(this.a, 9, String.valueOf(i4));
            }
            z4d.h().s(String.valueOf(i4), this.b, pullSportGoalRspBody.getGoalType(), Arrays.asList(-2, -4, -3));
            return;
        }
        if (goalType != 10) {
            return;
        }
        try {
            i5 = Integer.parseInt(pullSportGoalRspBody.getGoalStr());
        } catch (Exception unused5) {
            i5 = Integer.parseInt(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
        }
        if (pullSportGoalRspBody.getModifiedTime() > 1) {
            z12.w(this.a, 10, String.valueOf(i5));
        }
        z4d.h().s(String.valueOf(i5), this.b, pullSportGoalRspBody.getGoalType(), Arrays.asList(-2, -4, -3));
    }
}
