package com.oplus.aiunit.vision;

import android.content.ContentValues;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.core.provider.SportHealthProvider;
import com.heytap.health.devicemanager.api.WatchPairService;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ucl {
    public static final String b = "ucl";
    public String a = UserGoalInfo.STEPS_GOAL_DEFAULT;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g(ucl.b, "obtain queryStepGoal error, msg : " + th.getMessage());
            this.i.postValue(ucl.this.a);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                f2b.c(ucl.b, "queryStepGoal error " + commonBackBean.getErrorCode());
            } else if (commonBackBean.getObj() != null) {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList.get(0) != null) {
                    ucl.this.a = ((UserGoalInfo) arrayList.get(0)).getValue();
                    f2b.c(ucl.b, "queryStepGoal Success:" + ucl.this.a);
                } else {
                    f2b.c(ucl.b, "queryStepGoal Fail");
                }
            } else {
                f2b.c(ucl.b, "queryStepGoal Fail");
            }
            this.i.postValue(ucl.this.a);
            f2b.c(ucl.b, "queryStepGoal finished");
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;
        public final /* synthetic */ int j;

        public b(MutableLiveData mutableLiveData, int i) {
            this.i = mutableLiveData;
            this.j = i;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.c(ucl.b, "setStepGoal  ErrorCode:" + th.getMessage());
            this.i.postValue(101001);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c(ucl.b, "setStepGoal  ErrorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() != 0) {
                this.i.postValue(Integer.valueOf(commonBackBean.getErrorCode()));
                return;
            }
            this.i.postValue(0);
            ContentValues contentValues = new ContentValues();
            contentValues.put("stepGoal", Integer.valueOf(this.j));
            SportHealthProvider.updateSportData(v9k.a(), contentValues);
            ((WatchPairService) u1.c().a("/watch/WatchPairServiceImpl").navigation()).K3(this.j);
        }
    }

    public void d(MutableLiveData<String> mutableLiveData) {
        f2b.c(b, "queryStepGoal start");
        SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 0).D0(mqh.d()).subscribe(new a(mutableLiveData));
    }

    public void e(int i, MutableLiveData<Integer> mutableLiveData) {
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(0);
        userGoalInfo.setValue(String.valueOf(i));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(System.currentTimeMillis());
        arrayList.add(userGoalInfo);
        SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).subscribe(new b(mutableLiveData, i));
    }
}
