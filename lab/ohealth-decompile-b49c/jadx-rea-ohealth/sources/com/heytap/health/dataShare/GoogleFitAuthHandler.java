package com.heytap.health.dataShare;

import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.a;
import com.google.android.gms.fitness.data.DataType;
import com.heytap.health.base.router.health.IDataShareService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fv7;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nkm;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@Route(path = "/health/GoogleFitAuthHandler")
/* loaded from: classes10.dex */
public class GoogleFitAuthHandler implements IDataShareService {
    private static final long GLOBAL_SYNC_START_TIME = 1546272000000L;
    protected final String TAG = "GoogleFitAuthHandler";
    private Context mContext = jf8.a();
    private List<DataType> mOptionList = Arrays.asList(DataType.TYPE_STEP_COUNT_DELTA, DataType.TYPE_CALORIES_EXPENDED, DataType.TYPE_SLEEP_SEGMENT, DataType.TYPE_HEART_RATE_BPM);

    public enum TransportDataType {
        STEP,
        CALORIES,
        SLEEP,
        HEART_RATE
    }

    private fv7 generateFitOpts(List<DataType> list) {
        fv7.a aVarC = fv7.c();
        Iterator<DataType> it = list.iterator();
        while (it.hasNext()) {
            aVarC.b(it.next(), 1);
        }
        aVarC.a(1);
        return aVarC.c();
    }

    private GoogleSignInOptions generateGoogleOpts(fv7 fv7Var) {
        return new GoogleSignInOptions.a().a(fv7Var).b();
    }

    public nkm<Void> fitRevokeAccess() {
        return a.b(this.mContext, generateGoogleOpts(generateFitOpts(this.mOptionList))).h();
    }

    public Intent getFitSignInIntent() {
        return a.b(this.mContext, generateGoogleOpts(generateFitOpts(this.mOptionList))).g();
    }

    public GoogleSignInAccount getGoogleAccount() {
        GoogleSignInAccount googleSignInAccountA = a.a(this.mContext, generateFitOpts(this.mOptionList));
        if (com.google.android.gms.common.internal.a.DEFAULT_ACCOUNT.equals(googleSignInAccountA)) {
            f2b.o("GoogleFitAuthHandler", "account is default");
        }
        return googleSignInAccountA;
    }

    public void globalSync() {
        for (TransportDataType transportDataType : TransportDataType.values()) {
            DataStoreFactory.getDataStore(transportDataType).updateData(1546272000000L, System.currentTimeMillis());
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    public boolean oAuthPermissionsApproved() {
        f2b.o("GoogleFitAuthHandler", "oAuthPermissionsApproved authed:false");
        return false;
    }

    public void sync(int i, long j, long j2) {
        Iterator<TransportDataType> it = GoogleFitTypeConverter.getOrDefault(i).iterator();
        while (it.hasNext()) {
            DataStoreFactory.getDataStore(it.next()).updateData(j, j2);
        }
    }
}
