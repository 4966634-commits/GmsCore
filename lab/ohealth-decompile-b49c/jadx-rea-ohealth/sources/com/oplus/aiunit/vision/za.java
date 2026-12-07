package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;

/* loaded from: classes11.dex */
public abstract class za {
    public ho9 a;
    public IAcIpcUriProvider b;
    public po9 c;
    public final j9 d;
    public final ia e;
    public final xi f;
    public final jb g;
    public final uj h;

    public za(ho9 ho9Var, IAcIpcUriProvider iAcIpcUriProvider, po9 po9Var, jb jbVar, uj ujVar) {
        this.a = ho9Var;
        this.b = iAcIpcUriProvider;
        this.c = po9Var;
        this.g = jbVar;
        this.h = ujVar;
        this.d = new j9(ho9Var, iAcIpcUriProvider, po9Var, jbVar, ujVar);
        this.e = new ia(ho9Var, iAcIpcUriProvider, po9Var, ujVar);
        this.f = new xi(ho9Var, iAcIpcUriProvider, po9Var, ujVar);
    }

    public long a() {
        return this.d.e();
    }

    public void b(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<AcAccountToken>> o9Var) {
        this.d.h(abVar, z, acLoginParam, requestApiType, o9Var);
    }

    public AcApiResponse<AcAccountInfo> c(ab abVar) {
        return d(abVar, false);
    }

    public AcApiResponse<AcAccountInfo> d(ab abVar, boolean z) {
        Context contextE = abVar.e();
        AcApiResponse<AcAccountInfo> acApiResponseE = this.e.e(abVar, z);
        if (acApiResponseE.isSuccess() && acApiResponseE.getData() != null) {
            AcLogUtil.i("AcIpcManagerBase", "save data");
            this.g.x(contextE, acApiResponseE.getData());
        }
        return acApiResponseE;
    }

    public void e(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<String>> o9Var) {
        this.f.b(abVar, z, acLoginParam, requestApiType, o9Var);
    }

    public AcApiResponse<AcAccountToken> f(AcApiResponse<AcAuthResponse> acApiResponse, String str) {
        return this.d.j(acApiResponse, str);
    }
}
