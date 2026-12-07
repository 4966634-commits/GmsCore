package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.model.weight.WeightLabel;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.weight.WeightCalResultRsp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class a6f {
    public final Context a;
    public final dhp b;
    public final boolean c;

    public class a extends um4<List<DBWeightBodyFat>> {
        public final /* synthetic */ String i;
        public final /* synthetic */ long[] j;
        public final /* synthetic */ int[] k;

        public a(String str, long[] jArr, int[] iArr) {
            this.i = str;
            this.j = jArr;
            this.k = iArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("QueryWeightData", "queryUserWeight onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBWeightBodyFat> list) {
            wm4.c("QueryWeightData", "queryUserWeight success!");
            if (l80.b(list)) {
                return;
            }
            wm4.a("QueryWeightData", "queryUserWeight success! result: " + list);
            list.sort(Comparator.comparingLong(new iy1()));
            Iterator<DBWeightBodyFat> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DBWeightBodyFat next = it.next();
                if (TextUtils.isEmpty(next.getUserTagId()) || "0".equals(next.getUserTagId())) {
                    next.setUserTagId("");
                }
                next.setSsoid(this.i);
                boolean z = h55.i(next.getMeasurementTime()) == h55.i(System.currentTimeMillis());
                wm4.c("QueryWeightData", "queryUserWeight success! current day: " + z);
                if (z) {
                    z12.e(a6f.this.a, 4);
                }
                if (!TextUtils.isEmpty(next.getUserTagId())) {
                    a6f.this.p(next, false);
                }
            }
            a6f.this.b.a(list);
            this.j[0] = list.get(list.size() - 1).getModifiedTime();
            this.k[0] = list.size();
            if (this.k[0] < 10) {
                a6f.this.t(this.i);
            }
        }
    }

    public class b extends um4<WeightCalResultRsp> {
        public final /* synthetic */ DBWeightBodyFat i;
        public final /* synthetic */ boolean j;

        public b(DBWeightBodyFat dBWeightBodyFat, boolean z) {
            this.i = dBWeightBodyFat;
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("QueryWeightData", str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(WeightCalResultRsp weightCalResultRsp) {
            wm4.c("QueryWeightData", "queryCalculateResult onSuccess");
            if (weightCalResultRsp == null) {
                g00.b(a6f.this.a, 1800000L, "com.heytap.databaseengineservice.action.WEIGHT_BODY_FAT");
            } else {
                a6f.this.r(this.i, weightCalResultRsp, this.j);
                g00.a(a6f.this.a, "com.heytap.databaseengineservice.action.WEIGHT_BODY_FAT");
            }
        }
    }

    public a6f(boolean z) {
        this.c = z;
        Context applicationContext = q42.common.c().getApplicationContext();
        this.a = applicationContext;
        this.b = AppDatabase.M(applicationContext).k1();
    }

    public static /* synthetic */ boolean c(int[] iArr, int[] iArr2, DBBaseResponse dBBaseResponse) {
        iArr[0] = dBBaseResponse.getErrorCode();
        iArr2[0] = iArr2[0] + 1;
        return true;
    }

    public long i(String str, String str2) {
        return this.b.p(str, str2, System.currentTimeMillis());
    }

    public long j(String str) {
        return this.b.o(str, System.currentTimeMillis());
    }

    public long k(String str) {
        return this.b.l(str, System.currentTimeMillis());
    }

    public final we7 l() {
        return (we7) k3h.b(we7.class);
    }

    public final /* synthetic */ udd m(int[] iArr, int[] iArr2, JsonObject jsonObject, Object obj) throws Throwable {
        if (iArr[0] != 23208 || iArr2[0] > 5 || !this.c) {
            return ocd.g0();
        }
        wm4.a("QueryWeightData", "queryCalculateResult repeat para: " + jsonObject + ", repeat times: " + iArr2[0]);
        return ocd.N0((int) Math.pow(2.0d, iArr2[0] - 1), TimeUnit.SECONDS);
    }

    public final /* synthetic */ udd n(final int[] iArr, final int[] iArr2, final JsonObject jsonObject, ocd ocdVar) throws Throwable {
        return ocdVar.N(new g98() { // from class: com.oplus.aiunit.vision.z5f
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m(iArr, iArr2, jsonObject, obj);
            }
        });
    }

    public void o(String str) {
        wm4.c("QueryWeightData", "pullWeightDataFromCloud begin! repeat get weight cal: " + this.c);
        long[] jArr = {k(str)};
        int[] iArr = {10};
        while (iArr[0] >= 10) {
            iArr[0] = 0;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("pageSize", (Number) 10);
            jsonObject.addProperty("modifiedTime", Long.valueOf(jArr[0]));
            jsonObject.addProperty("order", (Number) 1);
            wm4.a("QueryWeightData", "queryUserWeight para: " + jsonObject);
            l().c(jsonObject).D0(s2m.b()).subscribe(new a(str, jArr, iArr));
        }
    }

    public final void p(DBWeightBodyFat dBWeightBodyFat, boolean z) {
        final int[] iArr = {0};
        final int[] iArr2 = {0};
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userTagId", dBWeightBodyFat.getUserTagId());
        jsonObject.addProperty("weightId", dBWeightBodyFat.getWeightId());
        l().h(jsonObject).L(new vse() { // from class: com.oplus.aiunit.vision.x5f
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return a6f.c(iArr2, iArr, (DBBaseResponse) obj);
            }
        }).s0(new g98() { // from class: com.oplus.aiunit.vision.y5f
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n(iArr2, iArr, jsonObject, (ocd) obj);
            }
        }).D0(s2m.b()).subscribe(new b(dBWeightBodyFat, z));
    }

    public void q(DBWeightBodyFat dBWeightBodyFat) {
        p(dBWeightBodyFat, true);
    }

    public final void r(DBWeightBodyFat dBWeightBodyFat, WeightCalResultRsp weightCalResultRsp, boolean z) {
        wm4.c("QueryWeightData", "saveCalResultDownloadData enter!");
        wm4.a("QueryWeightData", "saveCalResultDownloadData userTagId: " + dBWeightBodyFat.getUserTagId() + ", weightId: " + dBWeightBodyFat.getWeightId() + ", body: " + weightCalResultRsp.toString());
        String bodyStyleText = weightCalResultRsp.getBodyStyleText();
        String bodyAdviceText = weightCalResultRsp.getBodyAdviceText();
        int weight = weightCalResultRsp.getWeight();
        List<WeightLabel> weightLabelList = weightCalResultRsp.getWeightLabelList();
        dBWeightBodyFat.setWeight(String.valueOf(weight));
        dBWeightBodyFat.setBodyStyleText(bodyStyleText);
        dBWeightBodyFat.setBodyAdviceText(bodyAdviceText);
        dBWeightBodyFat.setMetadata(nk8.g(weightLabelList));
        this.b.h(dBWeightBodyFat);
        if (z) {
            t(dBWeightBodyFat.getSsoid());
        }
        for (WeightLabel weightLabel : weightLabelList) {
            if ("基础代谢".equals(weightLabel.getLabel())) {
                s(dBWeightBodyFat.getSsoid(), h55.i(dBWeightBodyFat.getMeasurementTime()), Double.valueOf(Math.max(weightLabel.getLabelValue(), AudioStats.AUDIO_AMPLITUDE_NONE)).longValue());
            }
        }
    }

    public final void s(String str, int i, long j) {
        y6k y6kVarQ0 = AppDatabase.M(this.a).Q0();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (DBSportDataStat dBSportDataStat : y6kVarQ0.s(str, Arrays.asList(-2, -4, -3), i)) {
            if (dBSportDataStat.getStaticCalSource() < 200) {
                dBSportDataStat.setTotalStaticCal(j);
                dBSportDataStat.setStaticCalSource(200);
                dBSportDataStat.setSyncStatus(0);
                arrayList.add(dBSportDataStat);
                z = true;
            }
        }
        if (z) {
            y6kVarQ0.b(arrayList);
        }
    }

    public final void t(String str) {
        DBWeightBodyFat dBWeightBodyFatE = AppDatabase.M(this.a).k1().e(str);
        if (dBWeightBodyFatE != null) {
            DBUserInfo dBUserInfoQuery = AppDatabase.M(this.a).h1().query(str);
            if (dBWeightBodyFatE.getMeasurementTime() > dBUserInfoQuery.getModifiedTime()) {
                zx4.g(dBUserInfoQuery, 2);
                dBUserInfoQuery.setWeight(dBWeightBodyFatE.getWeight());
                dBUserInfoQuery.setModifiedTime(dBWeightBodyFatE.getMeasurementTime());
                zx4.g(dBUserInfoQuery, 1);
                AppDatabase.M(this.a).h1().b(dBUserInfoQuery);
                hy4.a.f(3, 0);
            }
        }
        cgl.H(this.a, str);
    }
}
