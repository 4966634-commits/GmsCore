package com.oplus.aiunit.vision;

import android.content.ContentValues;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.core.provider.adapter.open.SportDataAdapter;
import com.heytap.health.devicemanager.api.WatchPairService;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class vcl {
    public String a = UserGoalInfo.STEPS_GOAL_DEFAULT;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g("StepGoalRepository", "obtain queryStepGoal error, msg : " + th.getMessage());
            this.i.postValue(vcl.this.a);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                f2b.c("StepGoalRepository", "queryStepGoal error " + commonBackBean.getErrorCode());
            } else if (commonBackBean.getObj() != null) {
                ArrayList arrayList = (ArrayList) commonBackBean.getObj();
                if (arrayList.get(0) != null) {
                    vcl.this.a = ((UserGoalInfo) arrayList.get(0)).getValue();
                    f2b.c("StepGoalRepository", "queryStepGoal Success:" + vcl.this.a);
                } else {
                    f2b.c("StepGoalRepository", "queryStepGoal Fail");
                }
            } else {
                f2b.c("StepGoalRepository", "queryStepGoal Fail");
            }
            this.i.postValue(vcl.this.a);
            f2b.c("StepGoalRepository", "queryStepGoal finished");
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;
        public final /* synthetic */ int j;
        public final /* synthetic */ MutableLiveData k;

        public b(MutableLiveData mutableLiveData, int i, MutableLiveData mutableLiveData2) {
            this.i = mutableLiveData;
            this.j = i;
            this.k = mutableLiveData2;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.c("StepGoalRepository", "setStepGoal  ErrorCode:" + th.getMessage());
            this.i.postValue(101001);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("StepGoalRepository", "setStepGoal  ErrorCode:" + commonBackBean.getErrorCode());
            this.i.postValue(Integer.valueOf(commonBackBean.getErrorCode()));
            if (commonBackBean.getErrorCode() == 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("stepGoal", Integer.valueOf(this.j));
                SportDataAdapter.updateSportData(jf8.a(), contentValues);
                ((WatchPairService) u1.c().a("/watch/WatchPairServiceImpl").navigation()).K3(this.j);
                this.k.postValue(String.valueOf(this.j));
            }
        }
    }

    public void c(MutableLiveData<String> mutableLiveData) {
        f2b.c("StepGoalRepository", "queryStepGoal start");
        SportHealthDataAPI.getInstance().getUserGoalInfo(bm.a().getSsoid(), 0).D0(mqh.d()).subscribe(new a(mutableLiveData));
    }

    public void d(int i, MutableLiveData<Integer> mutableLiveData, MutableLiveData<String> mutableLiveData2) {
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(0);
        userGoalInfo.setValue(String.valueOf(i));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(System.currentTimeMillis());
        arrayList.add(userGoalInfo);
        SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).subscribe(new b(mutableLiveData, i, mutableLiveData2));
    }
}
