package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.apis.AcOpenGetV1TokenApi;
import com.platform.usercenter.account.ams.bean.AcOauthRequest;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;

/* loaded from: classes11.dex */
public class oc extends b9 {
    public final AcOpenGetV1TokenApi j;
    public final mf k;
    public final tf l;

    public static class a {
        public static final oc a = new oc();
    }

    public oc() {
        super(new mg(), new nf(), new ih(), pf.y(), new rf(), rg.e());
        this.j = new AcOpenGetV1TokenApi(this.b);
        this.k = new mf(this.b);
        this.l = new tf(this.b);
    }

    public static oc i() {
        return a.a;
    }

    public AcApiResponse<AcAccountToken> j(Context context, String str, String str2, String str3, String str4) {
        AcApiResponse<AcAuthResponse> acApiResponseC = this.i.c(context, str, str2, str3, str4);
        AcLogUtil.i("AcOpenApiManager", "refreshToken response " + acApiResponseC.getCode() + ", appI: " + str, str3);
        return f(acApiResponseC, str3);
    }

    public AcApiResponse<AcAccountToken> k(ab abVar) {
        return this.j.e(abVar);
    }

    public void l(Context context, String str, AcOpenAccountConfig acOpenAccountConfig, final o9<AcApiResponse<Boolean>> o9Var) {
        this.k.b(context, str, acOpenAccountConfig, new o9() { // from class: com.oplus.aiunit.vision.nc
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcApiResponse acApiResponse = (AcApiResponse) obj;
                o9Var.call(new AcApiResponse(acApiResponse.getCode(), acApiResponse.getMsg(), null));
            }
        });
    }

    public void m(ab abVar, AcOauthRequest acOauthRequest, final o9<AcApiResponse<String>> o9Var) {
        this.l.b(abVar, acOauthRequest, new o9() { // from class: com.oplus.aiunit.vision.mc
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcIpcResponse acIpcResponse = (AcIpcResponse) obj;
                o9Var.call(new AcApiResponse(acIpcResponse.getCode(), acIpcResponse.getMsg(), acIpcResponse.getData() != null ? acIpcResponse.getData().getResponseJson() : null));
            }
        });
    }
}
