package com.heytap.health.settings.me.router;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.router.UserInfoService;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.pee;
import com.oplus.aiunit.vision.qee;
import java.util.HashMap;

@Route(path = "/settings/UserInfoServiceImpl")
/* loaded from: classes11.dex */
public class UserInfoServiceImpl implements UserInfoService {
    public final String i = "gender";
    public final String j = DBTableConstants.DBFamilyMemberInfoTable.HEIGHT;
    public final String k = "weight";
    public final String l = "age";

    public class a implements qee {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.qee
        public void R1() {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void V6(String str) {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void ba() {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void k9() {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void n3(int i, int i2) {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void o9(String str) {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void p2() {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void q3(int i, int i2, String str, String str2) {
            UserInfoServiceImpl.this.B3(this.i, i, i2, str, str2);
        }

        @Override // com.oplus.aiunit.vision.qee
        public void w3(int i, double d) {
        }

        @Override // com.oplus.aiunit.vision.qee
        public void z1(int i, int i2, String str, String str2) {
            UserInfoServiceImpl.this.B3(this.i, i, i2, str, str2);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void B3(final MutableLiveData<HashMap<String, Object>> mutableLiveData, int i, int i2, String str, String str2) {
        final HashMap map = new HashMap();
        map.put("gender", str);
        map.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, Integer.valueOf(i));
        map.put("weight", Integer.valueOf(i2));
        bm.a().getAge().D0(mqh.d()).h0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.l7o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.e4(map, mutableLiveData, (Integer) obj);
            }
        });
    }

    public final /* synthetic */ void e4(HashMap map, MutableLiveData mutableLiveData, Integer num) throws Throwable {
        f2b.o("UserInfoServiceImpl", "handleUserInfo:" + num);
        map.put("age", num);
        mutableLiveData.postValue(map);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.router.UserInfoService
    public MutableLiveData<HashMap<String, Object>> p3(Context context) {
        MutableLiveData<HashMap<String, Object>> mutableLiveData = new MutableLiveData<>();
        pee.g().m((LifecycleOwner) context, new a(mutableLiveData));
        return mutableLiveData;
    }
}
