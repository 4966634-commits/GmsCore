package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.weight.FamilyMemberInfo;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.sync.weight.UserTagCloudBody;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class ef7 extends e8k<DBFamilyMemberInfo, FamilyMemberInfo> {
    public final xe7 e = this.c.J();
    public final dhp f = this.c.k1();
    public final we7 d = (we7) q42.syncCloudEncrypt.T(we7.class);

    public class a extends um4<List<UserTagCloudBody>> {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("FamilyMemberInfoStore", "queryWeightUserTagList onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<UserTagCloudBody> list) {
            wm4.c("FamilyMemberInfoStore", "queryWeightUserTagList success!");
            if (l80.b(list)) {
                return;
            }
            wm4.c("FamilyMemberInfoStore", "queryWeightUserTagList success save to db!");
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            for (UserTagCloudBody userTagCloudBody : list) {
                DBFamilyMemberInfo dBFamilyMemberInfo = new DBFamilyMemberInfo();
                dBFamilyMemberInfo.setSsoid(this.i);
                dBFamilyMemberInfo.setUserTagId(userTagCloudBody.getUserTagId());
                dBFamilyMemberInfo.setUserName(userTagCloudBody.getUserName());
                dBFamilyMemberInfo.setSex(userTagCloudBody.getSex());
                dBFamilyMemberInfo.setHeight(userTagCloudBody.getHeight());
                dBFamilyMemberInfo.setBirthday(userTagCloudBody.getBirthday());
                dBFamilyMemberInfo.setCreateTimestamp(userTagCloudBody.getCreateTime());
                dBFamilyMemberInfo.setAvatar(userTagCloudBody.getAvatar());
                dBFamilyMemberInfo.setSubAccount(1);
                copyOnWriteArrayList.add(dBFamilyMemberInfo);
            }
            AppDatabase.M(ef7.this.a).J().a(copyOnWriteArrayList);
            z12.e(ef7.this.a, 12);
        }
    }

    public class b extends um4<String> {
        public final /* synthetic */ DBFamilyMemberInfo i;
        public final /* synthetic */ int[] j;

        public b(DBFamilyMemberInfo dBFamilyMemberInfo, int[] iArr) {
            this.i = dBFamilyMemberInfo;
            this.j = iArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("FamilyMemberInfoStore", "addWeightUserTag onFailure: " + str);
            try {
                this.j[0] = Integer.parseInt(str.split(":")[0]);
            } catch (NumberFormatException e) {
                wm4.b("FamilyMemberInfoStore", "addWeightUserTag NumberFormatException: " + e);
                this.j[0] = 101001;
            }
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(String str) {
            wm4.c("FamilyMemberInfoStore", "addWeightUserTag success!");
            this.i.setUserTagId(str);
            if (AppDatabase.M(ef7.this.a).J().c(this.i).longValue() <= 0) {
                this.j[0] = 101001;
            }
            z12.e(ef7.this.a, 12);
        }
    }

    public class c extends um4<Object> {
        public final /* synthetic */ DBFamilyMemberInfo i;
        public final /* synthetic */ int[] j;

        public c(DBFamilyMemberInfo dBFamilyMemberInfo, int[] iArr) {
            this.i = dBFamilyMemberInfo;
            this.j = iArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("FamilyMemberInfoStore", "editWeightUserTag onFailure: " + str);
            try {
                this.j[0] = Integer.parseInt(str.split(":")[0]);
            } catch (NumberFormatException e) {
                wm4.b("FamilyMemberInfoStore", "editWeightUserTag NumberFormatException: " + e);
                this.j[0] = 101001;
            }
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("FamilyMemberInfoStore", "editWeightUserTag success!");
            if (AppDatabase.M(ef7.this.a).J().c(this.i).longValue() <= 0) {
                this.j[0] = 101001;
            }
            z12.e(ef7.this.a, 12);
        }
    }

    public class d extends um4<Object> {
        public final /* synthetic */ DBFamilyMemberInfo i;
        public final /* synthetic */ boolean[] j;
        public final /* synthetic */ String k;

        public d(DBFamilyMemberInfo dBFamilyMemberInfo, boolean[] zArr, String str) {
            this.i = dBFamilyMemberInfo;
            this.j = zArr;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("FamilyMemberInfoStore", "editWeightUserTag onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("FamilyMemberInfoStore", "editWeightUserTag success!");
            this.i.setDeleted(1);
            this.i.setModifiedTimestamp(System.currentTimeMillis());
            this.j[0] = ef7.this.e.c(this.i).longValue() > 0;
            List<DBWeightBodyFat> listF = ef7.this.f.f(this.k);
            for (DBWeightBodyFat dBWeightBodyFat : listF) {
                dBWeightBodyFat.setDeleted(1);
                dBWeightBodyFat.setModifiedTime(System.currentTimeMillis());
            }
            ef7.this.f.a(listF);
        }
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return w(dataDeleteOption.getSsoid(), dataDeleteOption.getWeightUserTagId()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<FamilyMemberInfo> list) {
        wm4.c("FamilyMemberInfoStore", "saveSportHealthData list size is " + list.size());
        List listD = nk8.d(nk8.g(list), DBFamilyMemberInfo.class);
        if (l80.b(listD)) {
            return 0;
        }
        DBFamilyMemberInfo dBFamilyMemberInfo = (DBFamilyMemberInfo) listD.get(0);
        return TextUtils.isEmpty(dBFamilyMemberInfo.getUserTagId()) ? v(dBFamilyMemberInfo) : x(dBFamilyMemberInfo);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<FamilyMemberInfo> g(List<DBFamilyMemberInfo> list, DataReadOption dataReadOption) {
        return i25.a.k(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBFamilyMemberInfo> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        String weightUserTagId = dataReadOption.getWeightUserTagId();
        wm4.c("FamilyMemberInfoStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("FamilyMemberInfoStore", sb.toString());
        this.d.j().subscribe(new a(ssoid));
        List<DBFamilyMemberInfo> arrayList = new ArrayList<>();
        wm4.a("FamilyMemberInfoStore", "familyMemberInfoList userTagId: " + weightUserTagId);
        if (TextUtils.isEmpty(weightUserTagId)) {
            arrayList = this.e.query(ssoid);
        } else {
            DBFamilyMemberInfo dBFamilyMemberInfoE = this.e.e(ssoid, weightUserTagId);
            if (dBFamilyMemberInfoE != null) {
                arrayList.add(dBFamilyMemberInfoE);
            }
        }
        for (DBFamilyMemberInfo dBFamilyMemberInfo : arrayList) {
            dBFamilyMemberInfo.setSex("M".equals(dBFamilyMemberInfo.getSex()) ? "0" : "1");
        }
        return arrayList;
    }

    public final int v(DBFamilyMemberInfo dBFamilyMemberInfo) {
        y(dBFamilyMemberInfo);
        int[] iArr = {0};
        UserTagCloudBody userTagCloudBody = new UserTagCloudBody();
        userTagCloudBody.setUserTagId(dBFamilyMemberInfo.getUserTagId());
        userTagCloudBody.setUserName(dBFamilyMemberInfo.getUserName());
        userTagCloudBody.setSex(dBFamilyMemberInfo.getSex());
        userTagCloudBody.setHeight(dBFamilyMemberInfo.getHeight());
        userTagCloudBody.setBirthday(dBFamilyMemberInfo.getBirthday());
        userTagCloudBody.setAvatar(dBFamilyMemberInfo.getAvatar());
        userTagCloudBody.setCreateTime(dBFamilyMemberInfo.getCreateTimestamp());
        this.d.g(userTagCloudBody).subscribe(new b(dBFamilyMemberInfo, iArr));
        return iArr[0];
    }

    public final boolean w(String str, String str2) {
        boolean[] zArr = {false};
        DBFamilyMemberInfo dBFamilyMemberInfoE = this.e.e(str, str2);
        wm4.a("FamilyMemberInfoStore", "deleteFamilyMember: " + dBFamilyMemberInfoE);
        if (dBFamilyMemberInfoE == null) {
            wm4.d("FamilyMemberInfoStore", "deleteFamilyMember data is null!");
            return false;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userTagId", str2);
        jsonObject.addProperty("avatarUrl", dBFamilyMemberInfoE.getAvatar());
        this.d.d(jsonObject).subscribe(new d(dBFamilyMemberInfoE, zArr, str2));
        return zArr[0];
    }

    public final int x(DBFamilyMemberInfo dBFamilyMemberInfo) {
        y(dBFamilyMemberInfo);
        int[] iArr = {0};
        DBFamilyMemberInfo dBFamilyMemberInfoE = AppDatabase.M(this.a).J().e(dBFamilyMemberInfo.getSsoid(), dBFamilyMemberInfo.getUserTagId());
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userTagId", dBFamilyMemberInfo.getUserTagId());
        jsonObject.addProperty(DBTableConstants.DBFamilyMemberInfoTable.SEX, dBFamilyMemberInfo.getSex());
        jsonObject.addProperty(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, dBFamilyMemberInfo.getHeight());
        jsonObject.addProperty(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, dBFamilyMemberInfo.getBirthday());
        jsonObject.addProperty(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, dBFamilyMemberInfo.getAvatar());
        if (!TextUtils.equals(dBFamilyMemberInfo.getUserName(), dBFamilyMemberInfoE.getUserName())) {
            jsonObject.addProperty("userName", dBFamilyMemberInfo.getUserName());
        }
        this.d.b(jsonObject).subscribe(new c(dBFamilyMemberInfo, iArr));
        return iArr[0];
    }

    public final void y(DBFamilyMemberInfo dBFamilyMemberInfo) {
        dBFamilyMemberInfo.setSex("0".equals(dBFamilyMemberInfo.getSex()) ? "M" : UserInfo.SEX_FEMALE);
    }
}
