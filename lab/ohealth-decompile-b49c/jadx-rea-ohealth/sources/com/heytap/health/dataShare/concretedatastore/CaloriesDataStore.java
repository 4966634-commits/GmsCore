package com.heytap.health.dataShare.concretedatastore;

import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.fitness.request.DataUpdateRequest;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.dataShare.DataStore;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mqh;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class CaloriesDataStore extends DataStore {
    public CaloriesDataStore() {
        super(DataType.TYPE_CALORIES_EXPENDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DataSet lambda$insertData$0(DataSource dataSource, CommonBackBean commonBackBean) throws Throwable {
        f2b.c(this.TAG, "get Cur steps ： errorCode " + commonBackBean.getErrorCode());
        DataSet.a aVarBuilder = DataSet.builder(dataSource);
        if (commonBackBean.getObj() == null) {
            return aVarBuilder.b();
        }
        for (SportDataDetail sportDataDetail : (List) commonBackBean.getObj()) {
            aVarBuilder.a(DataPoint.builder(dataSource).b(Field.FIELD_CALORIES, sportDataDetail.getCalories() / 1000.0f).d(sportDataDetail.getStartTimestamp(), sportDataDetail.getEndTimestamp(), TimeUnit.MILLISECONDS).a());
        }
        return aVarBuilder.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertData$2(long j, long j2, DataSet dataSet) throws Throwable {
        this.mLiveDataRequest.postValue(new DataUpdateRequest.a().b(dataSet).c(j, j2, TimeUnit.MILLISECONDS).a());
    }

    @Override // com.heytap.health.dataShare.IDataStore
    public void insertData(final DataSource dataSource, MutableLiveData<Object> mutableLiveData, final long j, final long j2) {
        f2b.o(this.TAG, "fetch calories data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1001);
        dataReadOption.setAggregateType(107);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.hq2
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertData$0(dataSource, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.iq2
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return DataSet.builder(dataSource).b();
            }
        }).D0(mqh.d()).E(new a04() { // from class: com.oplus.aiunit.vision.jq2
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$insertData$2(j, j2, (DataSet) obj);
            }
        }).c();
    }
}
