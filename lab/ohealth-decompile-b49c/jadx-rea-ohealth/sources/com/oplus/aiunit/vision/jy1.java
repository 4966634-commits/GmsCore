package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.weight.WeightBodyFat;
import com.heytap.databaseengine.model.weight.WeightLabel;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.sync.weight.DeleteSignedWeightReq;
import com.heytap.databaseengineservice.sync.weight.DeleteUnsignedWeightReq;
import com.heytap.sporthealth.blib.Consistents;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class jy1 extends e8k<DBWeightBodyFat, WeightBodyFat> {
    public final dhp d = this.c.k1();
    public final a6f e = new a6f(false);
    public final we7 f = (we7) q42.syncCloudEncrypt.T(we7.class);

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
            wm4.b("BodyFatStore", "queryUnsignedWeight onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBWeightBodyFat> list) {
            wm4.c("BodyFatStore", "queryUnsignedWeight success!");
            if (l80.b(list)) {
                return;
            }
            wm4.a("BodyFatStore", "queryUnsignedWeight success! result: " + list);
            Collections.sort(list, Comparator.comparingLong(new iy1()));
            for (DBWeightBodyFat dBWeightBodyFat : list) {
                dBWeightBodyFat.setSsoid(this.i);
                dBWeightBodyFat.setUserTagId("");
            }
            jy1.this.d.a(list);
            this.j[0] = list.get(0).getModifiedTime();
            this.k[0] = list.size();
        }
    }

    public class b extends um4<List<DBWeightBodyFat>> {
        public final /* synthetic */ String i;
        public final /* synthetic */ long[] j;
        public final /* synthetic */ int[] k;
        public final /* synthetic */ String l;

        public b(String str, long[] jArr, int[] iArr, String str2) {
            this.i = str;
            this.j = jArr;
            this.k = iArr;
            this.l = str2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("BodyFatStore", "querySignedWeight onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<DBWeightBodyFat> list) {
            wm4.c("BodyFatStore", "querySignedWeight success!");
            if (!l80.b(list)) {
                wm4.a("BodyFatStore", "querySignedWeight success! result: " + list);
                Collections.sort(list, Comparator.comparingLong(new iy1()));
                for (DBWeightBodyFat dBWeightBodyFat : list) {
                    dBWeightBodyFat.setSsoid(this.i);
                    jy1.this.e.q(dBWeightBodyFat);
                }
                jy1.this.d.a(list);
                this.j[0] = list.get(0).getModifiedTime();
                this.k[0] = list.size();
            }
            Iterator<DBWeightBodyFat> it = jy1.this.d.r(this.l, 0).iterator();
            while (it.hasNext()) {
                jy1.this.e.q(it.next());
            }
        }
    }

    public class c extends um4<String> {
        public final /* synthetic */ DBWeightBodyFat i;
        public final /* synthetic */ int j;
        public final /* synthetic */ boolean[] k;

        public c(DBWeightBodyFat dBWeightBodyFat, int i, boolean[] zArr) {
            this.i = dBWeightBodyFat;
            this.j = i;
            this.k = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("BodyFatStore", "addWeight onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(String str) {
            wm4.c("BodyFatStore", "addWeight success! result: " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.i.setWeightId(str);
            this.i.setWeight(String.valueOf(this.j));
            this.k[0] = AppDatabase.M(jy1.this.a).k1().h(this.i).longValue() > 0;
            if (this.i.getSsoid().equals(this.i.getUserTagId())) {
                int iY = cgl.y(LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                int iY2 = cgl.y(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.i.getMeasurementTime()), ZoneId.systemDefault()).toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                DBUserInfo dBUserInfoQuery = jy1.this.c.h1().query(this.i.getSsoid());
                if (this.i.getMeasurementTime() > dBUserInfoQuery.getModifiedTime()) {
                    zx4.g(dBUserInfoQuery, 2);
                    dBUserInfoQuery.setWeight(this.i.getWeight());
                    dBUserInfoQuery.setModifiedTime(this.i.getMeasurementTime());
                    zx4.g(dBUserInfoQuery, 1);
                    AppDatabase.M(jy1.this.a).h1().b(dBUserInfoQuery);
                    hy4.a.f(3, 0);
                }
                if (iY2 == iY) {
                    r5l.k(jy1.this.a, dBUserInfoQuery, this.i, Arrays.asList(cgl.c));
                }
                cgl.H(jy1.this.a, this.i.getSsoid());
            }
        }
    }

    public class d extends um4<Object> {
        public final /* synthetic */ DBWeightBodyFat i;
        public final /* synthetic */ boolean[] j;

        public d(DBWeightBodyFat dBWeightBodyFat, boolean[] zArr) {
            this.i = dBWeightBodyFat;
            this.j = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("BodyFatStore", "assignWeightToUser onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("BodyFatStore", "assignWeightToUser success!");
            String userTagId = this.i.getUserTagId();
            String oldUserTagId = this.i.getOldUserTagId();
            DBWeightBodyFat dBWeightBodyFatG = AppDatabase.M(jy1.this.a).k1().g(this.i.getWeightId(), this.i.getMeasurementTime());
            if (dBWeightBodyFatG != null) {
                AppDatabase.M(jy1.this.a).k1().i(dBWeightBodyFatG);
                dBWeightBodyFatG.setUserTagId(userTagId);
                dBWeightBodyFatG.setOldUserTagId(oldUserTagId);
                dBWeightBodyFatG.setBmi(this.i.getBmi());
                this.j[0] = AppDatabase.M(jy1.this.a).k1().h(dBWeightBodyFatG).longValue() > 0;
            }
            g00.b(jy1.this.a, 1000L, "com.heytap.databaseengineservice.action.WEIGHT_BODY_FAT");
        }
    }

    public class e extends um4<Object> {
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean[] j;

        public e(List list, boolean[] zArr) {
            this.i = list;
            this.j = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("BodyFatStore", "deleteWeightBodyFat onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.a("BodyFatStore", "deleteWeightBodyFat dbWeightBodyFatList: " + this.i);
            Iterator it = this.i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DBWeightBodyFat dBWeightBodyFat = (DBWeightBodyFat) it.next();
                dBWeightBodyFat.setDeleted(1);
                dBWeightBodyFat.setModifiedTime(System.currentTimeMillis());
            }
            this.j[0] = jy1.this.d.a(this.i).size() > 0;
        }
    }

    @NonNull
    public static String B(String str, int i) {
        return "ssoid = ? AND user_tag_id = ? AND measurement_timestamp BETWEEN ? AND ? AND deleted != 1 AND measurement_timestamp = " + ("(SELECT t2.measurement_timestamp FROM " + str + " t2 WHERE t2.ssoid = ? AND t2.user_tag_id = ? AND t2.deleted != 1 AND strftime('%Y%m%d', datetime(t2.measurement_timestamp/1000, 'unixepoch', 'localtime')) = " + ("strftime('%Y%m%d', datetime(" + str + ".measurement_timestamp/1000, 'unixepoch', 'localtime'))") + " ORDER BY " + (i == 112 ? "t2.measurement_timestamp DESC" : i == 113 ? "CAST(t2.weight AS REAL) DESC, t2.measurement_timestamp DESC" : "CAST(t2.weight AS REAL) ASC, t2.measurement_timestamp DESC") + " LIMIT 1)");
    }

    public static SupportSQLiteQuery C(String str, String str2, long j, int i, int i2) {
        String str3;
        String str4;
        if (i2 == 0) {
            str3 = " > ?";
            str4 = " asc";
        } else {
            str3 = " < ?";
            str4 = " desc";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBWeightBodyFatTable.TABLE_NAME).groupBy(DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP).orderBy(DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP + str4).limit(String.valueOf(i)).selection("ssoid = ? and user_tag_id = ? and measurement_timestamp" + str3 + " and deleted != 1", new Object[]{str, str2, Long.valueOf(j)}).create();
    }

    public final boolean A(String str, List<String> list) {
        List<DBWeightBodyFat> listC;
        Object deleteUnsignedWeightReq;
        boolean[] zArr = {false};
        if (TextUtils.isEmpty(str)) {
            listC = this.d.c(list);
            deleteUnsignedWeightReq = new DeleteUnsignedWeightReq(list);
        } else {
            listC = this.d.d(str, list);
            deleteUnsignedWeightReq = new DeleteSignedWeightReq(str, list);
        }
        if (l80.b(listC)) {
            wm4.d("BodyFatStore", "deleteWeightBodyFat dbWeightBodyFatList data is null!");
            return false;
        }
        this.f.f(deleteUnsignedWeightReq).subscribe(new e(listC, zArr));
        return zArr[0];
    }

    public final void D(String str, String str2) {
        long[] jArr = {this.e.i(str, str2)};
        int[] iArr = {10};
        while (iArr[0] >= 10) {
            iArr[0] = 0;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("userTagId", str2);
            jsonObject.addProperty("pageSize", (Number) 10);
            jsonObject.addProperty("modifiedTime", Long.valueOf(jArr[0]));
            jsonObject.addProperty("order", (Number) 1);
            wm4.a("BodyFatStore", "querySignedWeight para: " + jsonObject);
            this.f.e(jsonObject).subscribe(new b(str, jArr, iArr, str2));
        }
    }

    public final void E(String str) {
        long[] jArr = {this.e.j(str)};
        int[] iArr = {10};
        while (iArr[0] >= 10) {
            iArr[0] = 0;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("pageSize", (Number) 10);
            jsonObject.addProperty("modifiedTime", Long.valueOf(jArr[0]));
            jsonObject.addProperty("order", (Number) 1);
            wm4.a("BodyFatStore", "queryUnsignedWeight para: " + jsonObject);
            this.f.i(jsonObject).subscribe(new a(str, jArr, iArr));
        }
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return A(dataDeleteOption.getWeightUserTagId(), dataDeleteOption.getWeightIdList()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<WeightBodyFat> list) {
        wm4.c("BodyFatStore", "saveSportHealthData list size is " + list.size());
        List<DBWeightBodyFat> listC = i25.a.c(list);
        if (l80.b(listC)) {
            return 0;
        }
        DBWeightBodyFat dBWeightBodyFat = listC.get(0);
        return TextUtils.isEmpty(dBWeightBodyFat.getWeightId()) ? y(dBWeightBodyFat) : z(dBWeightBodyFat) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBWeightBodyFat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_BODY_WEIGHT);
        for (DBWeightBodyFat dBWeightBodyFat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_BODY_WEIGHT).e(dBWeightBodyFat.getMeasurementTime()).d(Element.ELEMENT_WEIGHT, dBWeightBodyFat.getWeight()).d(Element.ELEMENT_BMI, dBWeightBodyFat.getBmi()).d(Element.ELEMENT_BODY_STYLE_TEXT, dBWeightBodyFat.getBodyStyleText()).d(Element.ELEMENT_BODY_ADVICE_TEXT, dBWeightBodyFat.getBodyAdviceText()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<WeightBodyFat> g(List<DBWeightBodyFat> list, DataReadOption dataReadOption) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (TextUtils.isEmpty(dataReadOption.getWeightUserTagId())) {
            if (dataReadOption.getCount() > 0) {
                return i25.a.X(list);
            }
            Iterator<Long> it = this.d.q(dataReadOption.getSsoid()).iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                WeightBodyFat weightBodyFat = new WeightBodyFat();
                weightBodyFat.setMeasurementTime(jLongValue);
                copyOnWriteArrayList.add(weightBodyFat);
            }
        } else if (dataReadOption.getCount() == -1) {
            Iterator<Long> it2 = this.d.j(dataReadOption.getWeightUserTagId()).iterator();
            while (it2.hasNext()) {
                long jLongValue2 = it2.next().longValue();
                WeightBodyFat weightBodyFat2 = new WeightBodyFat();
                weightBodyFat2.setMeasurementTime(jLongValue2);
                copyOnWriteArrayList.add(weightBodyFat2);
            }
        } else if (!l80.b(list)) {
            for (DBWeightBodyFat dBWeightBodyFat : list) {
                WeightBodyFat weightBodyFatW = i25.a.W(dBWeightBodyFat);
                if (weightBodyFatW != null) {
                    weightBodyFatW.setWeightLabelList(nk8.d(dBWeightBodyFat.getMetadata(), WeightLabel.class));
                    copyOnWriteArrayList.add(weightBodyFatW);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBWeightBodyFat> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        String weightUserTagId = dataReadOption.getWeightUserTagId();
        int sortOrder = dataReadOption.getSortOrder();
        long weightMeasurementMinTimestamp = dataReadOption.getWeightMeasurementMinTimestamp();
        int count = dataReadOption.getCount();
        wm4.c("BodyFatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BodyFatStore", sb.toString());
        if (TextUtils.isEmpty(weightUserTagId)) {
            E(ssoid);
            if (count > 0) {
                return this.d.n(ssoid, weightMeasurementMinTimestamp, count);
            }
            return null;
        }
        D(ssoid, weightUserTagId);
        int aggregateType = dataReadOption.getAggregateType();
        if (aggregateType == 111 || aggregateType == 112 || aggregateType == 113) {
            return this.d.b(SupportSQLiteQueryBuilder.builder(DBTableConstants.DBWeightBodyFatTable.TABLE_NAME).selection(B(DBTableConstants.DBWeightBodyFatTable.TABLE_NAME, aggregateType), new Object[]{ssoid, weightUserTagId, Long.valueOf(dataReadOption.getStartTime()), Long.valueOf(dataReadOption.getEndTime()), ssoid, weightUserTagId}).orderBy(sortOrder == 1 ? "measurement_timestamp DESC" : "measurement_timestamp ASC").create());
        }
        if (dataReadOption.getAggregateType() == 109) {
            return this.d.k(weightUserTagId, dataReadOption.getStartTime(), dataReadOption.getEndTime());
        }
        if (count > 0) {
            return this.d.b(C(ssoid, weightUserTagId, weightMeasurementMinTimestamp, count, sortOrder));
        }
        if (count == 0) {
            return this.d.m(weightUserTagId);
        }
        return null;
    }

    public final boolean y(DBWeightBodyFat dBWeightBodyFat) {
        boolean[] zArr = {false};
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userTagId", dBWeightBodyFat.getUserTagId());
        try {
            int i = (int) Double.parseDouble(dBWeightBodyFat.getWeight());
            jsonObject.addProperty("weight", Integer.valueOf(i));
            jsonObject.addProperty("modifiedTime", Long.valueOf(dBWeightBodyFat.getMeasurementTime()));
            this.f.k(jsonObject).subscribe(new c(dBWeightBodyFat, i, zArr));
            return zArr[0];
        } catch (NumberFormatException e2) {
            wm4.b("BodyFatStore", "addWeight weight number format exception e = " + e2.getMessage());
            return false;
        }
    }

    public final boolean z(DBWeightBodyFat dBWeightBodyFat) {
        boolean[] zArr = {false};
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userTagId", dBWeightBodyFat.getUserTagId());
        jsonObject.addProperty("weightId", dBWeightBodyFat.getWeightId());
        if (!TextUtils.isEmpty(dBWeightBodyFat.getOldUserTagId())) {
            jsonObject.addProperty("oldUserTagId", dBWeightBodyFat.getOldUserTagId());
        }
        this.f.a(jsonObject).subscribe(new d(dBWeightBodyFat, zArr));
        return zArr[0];
    }
}
