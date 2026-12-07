package com.heytap.health.dataShare.concretedatastore;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.fitness.request.SessionInsertRequest;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.dataShare.DataStore;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import io.reactivex.rxjava3.disposables.a;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class SleepDataStore extends DataStore {
    public SleepDataStore() {
        this.mHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.dyi
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$new$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DataSet lambda$insertData$2(DataSource dataSource, CommonBackBean commonBackBean) throws Throwable {
        f2b.c(this.TAG, "fetch sleep day data end, errorCode is ：" + commonBackBean.getErrorCode());
        DataSet.a aVarBuilder = DataSet.builder(dataSource);
        if (commonBackBean.getObj() == null) {
            return aVarBuilder.b();
        }
        for (Sleep sleep : (List) commonBackBean.getObj()) {
            aVarBuilder.a(DataPoint.builder(dataSource).c(Field.FIELD_SLEEP_SEGMENT_TYPE, sleepStateConvert(sleep.getSleepState())).d(sleep.getStartTimestamp(), sleep.getEndTimestamp(), TimeUnit.MILLISECONDS).a());
        }
        return aVarBuilder.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Object obj) {
        f2b.o(this.TAG, "Updating the data set in the Sessions API.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        this.mLiveDataRequest.observeForever(new Observer() { // from class: com.oplus.aiunit.vision.ayi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.lambda$new$0(obj);
            }
        });
    }

    private int sleepStateConvert(int i) {
        if (i == 2) {
            return 5;
        }
        if (i == 3) {
            return 6;
        }
        if (i == 4) {
            return 4;
        }
        if (i != 5) {
            return i != 6 ? 2 : 3;
        }
        return 1;
    }

    @Override // com.heytap.health.dataShare.IDataStore
    public void insertData(final DataSource dataSource, MutableLiveData<Object> mutableLiveData, long j, final long j2) {
        f2b.o(this.TAG, "fetch sleep day data begin");
        final long j3 = j + GlobalBean.ACCOUNT_INTERVAL_TIME;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j3);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1010);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.byi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertData$2(dataSource, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.cyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return DataSet.builder(dataSource).b();
            }
        }).D0(mqh.d()).subscribe(new bed<DataSet>() { // from class: com.heytap.health.dataShare.concretedatastore.SleepDataStore.1
            @Override // com.oplus.aiunit.vision.bed
            public void onComplete() {
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onError(Throwable th) {
                f2b.c(((DataStore) SleepDataStore.this).TAG, th.getMessage());
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onSubscribe(a aVar) {
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onNext(DataSet dataSet) {
                Session.a aVar = new Session.a();
                long j4 = j3;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                ((DataStore) SleepDataStore.this).mLiveDataRequest.postValue(new SessionInsertRequest.a().c(aVar.d(j4, timeUnit).c(j2, timeUnit).b(Element.ELEMENT_NAME_SLEEP).a()).a(dataSet).b());
            }
        });
    }
}
