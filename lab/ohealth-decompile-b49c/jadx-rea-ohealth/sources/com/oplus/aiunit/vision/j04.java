package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.provider.adapter.open.SportDataAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j04 {
    public String a = hnh.m("consumption_goal").u("consumption_goal_value", UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);

    public static /* synthetic */ void b(int i, OLiveData oLiveData, CommonBackBean commonBackBean) {
        if (commonBackBean.getErrorCode() == 0) {
            f2b.o("ConsumptionGoalRepository", "set consumption goal success");
            ContentValues contentValues = new ContentValues();
            contentValues.put("calGoal", Integer.valueOf(i));
            SportDataAdapter.updateSportData(jf8.a(), contentValues);
        } else {
            f2b.o("ConsumptionGoalRepository", "set consumption goal fail, errorCode :" + commonBackBean.getErrorCode());
        }
        oLiveData.postValue(Integer.valueOf(i));
        f2b.o("ConsumptionGoalRepository", "set consumption goal end");
    }

    public final /* synthetic */ void e(OLiveData oLiveData, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() == 0) {
            f2b.o("ConsumptionGoalRepository", "obtain consumption goal success");
            if (commonBackBean.getObj() != null) {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList.get(0) != null) {
                    this.a = ((UserGoalInfo) arrayList.get(0)).getValue();
                    f2b.c("ConsumptionGoalRepository", "obtain consumption goal success, consumption value is : " + this.a);
                } else {
                    f2b.o("ConsumptionGoalRepository", "obtain consumption goal success, list first object is null");
                }
            } else {
                f2b.o("ConsumptionGoalRepository", "obtain consumption goal success, but common bean is null");
            }
        } else {
            f2b.o("ConsumptionGoalRepository", "obtain consumption goal fail, errorCode : " + commonBackBean.getErrorCode());
        }
        oLiveData.postValue(Integer.valueOf((int) (Float.parseFloat(this.a) / 1000.0f)));
        f2b.o("ConsumptionGoalRepository", "query consumption goal end");
    }

    public final /* synthetic */ void f(OLiveData oLiveData, Throwable th) throws Throwable {
        f2b.g("ConsumptionGoalRepository", "obtain consumption goal error, msg : " + th.getMessage());
        oLiveData.postValue(Integer.valueOf((int) (Float.parseFloat(this.a) / 1000.0f)));
    }

    public ocd<CommonBackBean> g(final OLiveData<Integer> oLiveData) {
        f2b.c("ConsumptionGoalRepository", "query consumption goal start");
        return SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 5).D0(mqh.d()).E(new a04() { // from class: com.oplus.aiunit.vision.f04
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.e(oLiveData, (CommonBackBean) obj);
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.g04
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.f(oLiveData, (Throwable) obj);
            }
        });
    }

    public ocd<CommonBackBean> h(final int i, final OLiveData<Integer> oLiveData) {
        f2b.o("ConsumptionGoalRepository", "set consumption goal begin");
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(5);
        userGoalInfo.setValue(String.valueOf(i));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(System.currentTimeMillis());
        arrayList.add(userGoalInfo);
        return SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).D0(mqh.d()).E(new a04() { // from class: com.oplus.aiunit.vision.h04
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                j04.b(i, oLiveData, (CommonBackBean) obj);
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.i04
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.o("ConsumptionGoalRepository", "set consumption goal occur error, err msg : " + ((Throwable) obj).getMessage());
            }
        });
    }
}
