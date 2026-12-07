package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class e8k<U, V extends SportHealthData> implements bx9<V>, dx9 {
    public Context a;
    public li3 b;
    public AppDatabase c;

    public e8k() {
        Context contextC = q42.common.c();
        this.a = contextC;
        this.c = AppDatabase.M(contextC);
    }

    @Override // com.oplus.aiunit.vision.dx9
    public int a(List<DataSet> list) {
        return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE;
    }

    @Override // com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.bx9
    public int c(List<V> list) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.dx9
    public List<DataSet> d(DataReadOption dataReadOption) {
        zz4.a.a(dataReadOption, this.c);
        l(dataReadOption);
        List<U> listK = k(dataReadOption);
        if (l80.b(listK)) {
            listK = new ArrayList<>();
        }
        wm4.a("SportDataStore", listK.toString());
        return f(listK, dataReadOption);
    }

    public List<DataSet> f(List<U> list, DataReadOption dataReadOption) {
        return new ArrayList();
    }

    public abstract List<V> g(List<U> list, DataReadOption dataReadOption);

    public List<V> h(List<DataSet> list) {
        return new ArrayList();
    }

    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        wx4.p(dataReadOption.getIsParse() == 1);
        if (i == 1003 || i == 1021 || i == 1030 || i == 1041 || i == 1051 || i == 1027 || i == 1028) {
            wx4.d(i, list, iDataReadResultListener);
        } else {
            wx4.k(i, list, iDataReadResultListener);
        }
    }

    public long j(long j, int i, long j2) {
        long j3;
        if (i == 3) {
            j3 = 3599999;
        } else if (i == 4) {
            j3 = 86399999;
        } else if (i == 5) {
            j3 = 604799999;
        } else if (i == 6) {
            j3 = 2591999999L;
        } else if (i == 7) {
            j3 = 31535999999L;
        } else {
            if (i != 11) {
                return j2;
            }
            j3 = 1799999;
        }
        return j + j3;
    }

    public abstract List<U> k(DataReadOption dataReadOption);

    public final void l(final DataReadOption dataReadOption) {
        if (m(dataReadOption.getSsoid())) {
            wm4.c("SportDataStore", "option userId is not right:" + dataReadOption.getSsoid());
            return;
        }
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSsoid(dataReadOption.getSsoid());
        dataSyncOption.setEarliestVersion(dataReadOption.getStartTime());
        final b1m b1mVarA = r2m.a(dataReadOption.getDataTable(), dataSyncOption);
        if (b1mVarA == null || (nl0.f() && !q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.a())) {
            wm4.c(String.valueOf(dataReadOption.getDataTable()), "not support sync optimization");
        } else if (dataReadOption.getIsParse() == 2) {
            lki.r(Boolean.TRUE).y(s2m.b()).k(new a04() { // from class: com.oplus.aiunit.vision.d8k
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    b1m b1mVar = b1mVarA;
                    DataReadOption dataReadOption2 = dataReadOption;
                    b1mVar.a(dataReadOption2.getStartTime(), dataReadOption2.getEndTime());
                }
            }).v();
        } else {
            b1mVarA.a(dataReadOption.getStartTime(), dataReadOption.getEndTime());
        }
    }

    public final boolean m(String str) {
        return str.contains("com.") || TextUtils.isEmpty(str);
    }

    @Override // com.oplus.aiunit.vision.bx9
    public final void read(DataReadOption dataReadOption, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        zz4.a.a(dataReadOption, this.c);
        l(dataReadOption);
        i(dataReadOption.getDataTable(), g(k(dataReadOption), dataReadOption), iDataReadResultListener, dataReadOption);
    }
}
