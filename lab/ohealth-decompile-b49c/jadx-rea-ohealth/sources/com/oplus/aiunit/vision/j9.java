package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.feq.FreqStrategyType;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.f9;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAuthLoginRequestBean;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class j9 {
    public final ho9 a;
    public final IAcIpcUriProvider b;
    public final po9 c;
    public final uj d;
    public final jb e;
    public volatile ConcurrentHashMap<String, fa> g;
    public volatile ConcurrentHashMap<String, String> h;
    public long i = 0;
    public final f9 f = new f9();

    public class a implements IAcIpcRequestCallback<AcIpcResponse> {
        public final /* synthetic */ String a;
        public final /* synthetic */ AcBaseConstants.RequestApiType b;
        public final /* synthetic */ fa c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Context e;
        public final /* synthetic */ ab f;
        public final /* synthetic */ o9 g;
        public final /* synthetic */ AcBasicInfoBean h;

        public a(String str, AcBaseConstants.RequestApiType requestApiType, fa faVar, String str2, Context context, ab abVar, o9 o9Var, AcBasicInfoBean acBasicInfoBean) {
            this.a = str;
            this.b = requestApiType;
            this.c = faVar;
            this.d = str2;
            this.e = context;
            this.f = abVar;
            this.g = o9Var;
            this.h = acBasicInfoBean;
        }

        @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(AcIpcResponse acIpcResponse) {
            StringBuilder sb = new StringBuilder();
            sb.append("auth finish. response: ");
            sb.append(acIpcResponse.getCode());
            sb.append(", data is null? ");
            sb.append(acIpcResponse.getData() == null);
            AcLogUtil.i("AcAuthApi", sb.toString(), this.a);
            AcBaseConstants.RequestApiType requestApiType = this.b;
            if (requestApiType != AcBaseConstants.RequestApiType.AC_LOGIN) {
                this.c.a(ea.a(this.d, requestApiType), acIpcResponse);
            }
            AcApiResponse<AcAuthResponse> acApiResponseA = db.a(AcAuthResponse.class, acIpcResponse, j9.this.d.a(this.e));
            AcLogUtil.i("AcAuthApi", "auth finish, response " + ib.d(acApiResponseA), AcLogUtil.enableDebug());
            if (acApiResponseA.isSuccess() && acApiResponseA.getData() != null) {
                j9.this.e.p(this.e, acApiResponseA.getData(), this.f.c());
                j9.this.i = acApiResponseA.getData().getServerDiffTime();
            }
            if (acApiResponseA.getCode() == ResponseEnum.NET_ACCOUNT_EXPIRED.getCode()) {
                j9.this.e.c(this.e, this.f.c());
            }
            this.g.call(j9.this.j(acApiResponseA, this.f.j()));
            String str = acIpcResponse.getCode() == ResponseEnum.SUCCESS.code ? "success" : "fail";
            j9.this.c.a(this.e).k(this.h.bizAppId, this.a, hj.b(str, acIpcResponse.getCode() + "", acIpcResponse.getMsg()));
        }
    }

    public class b implements f9.a<AcAccountToken> {
        public final /* synthetic */ ab a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ AcLoginParam c;
        public final /* synthetic */ AcBaseConstants.RequestApiType d;

        public b(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType) {
            this.a = abVar;
            this.b = z;
            this.c = acLoginParam;
            this.d = requestApiType;
        }

        @Override // com.oplus.aiunit.vision.f9.a
        public void a(o9<AcApiResponse<AcAccountToken>> o9Var) {
            j9.this.i(this.a, this.b, this.c, this.d, o9Var);
        }
    }

    public j9(ho9 ho9Var, IAcIpcUriProvider iAcIpcUriProvider, po9 po9Var, jb jbVar, uj ujVar) {
        this.a = ho9Var;
        this.b = iAcIpcUriProvider;
        this.c = po9Var;
        this.d = ujVar;
        this.e = jbVar;
    }

    public final AcAuthLoginRequestBean d(String str, String str2, boolean z, boolean z2, AcLoginParam acLoginParam, String str3) {
        return new AcAuthLoginRequestBean(str, str2, z, z2, null, null, str3, acLoginParam);
    }

    public long e() {
        return ck.e ? ck.d() - SystemClock.elapsedRealtime() : this.i;
    }

    public final fa f(Context context, AcBaseConstants.RequestApiType requestApiType) {
        g();
        String str = this.h.get(requestApiType.apiName);
        if (TextUtils.isEmpty(str)) {
            str = "authApiControl";
        }
        fa faVar = this.g.get(requestApiType.apiName);
        if (faVar != null) {
            return faVar;
        }
        fa faVarC = fa.c(context, str, this.a, FreqStrategyType.SUCCESS, FreqStrategyType.FAIL);
        this.g.putIfAbsent(requestApiType.apiName, faVarC);
        return faVarC;
    }

    public final void g() {
        if (this.h == null) {
            this.h = new ConcurrentHashMap<>();
            this.h.put(AcBaseConstants.RequestApiType.AC_LOGIN.apiName, "authApiControl");
            this.h.put(AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_TOKEN.apiName, "authApiControl");
            this.h.put(AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_INFO.apiName, "authApiControl");
            this.h.put(AcBaseConstants.RequestApiType.AC_REFRESH.apiName, "silentAuthApiControl");
        }
        if (this.g == null) {
            this.g = new ConcurrentHashMap<>();
        }
    }

    public void h(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<AcAccountToken>> o9Var) {
        if (z) {
            i(abVar, z, acLoginParam, requestApiType, o9Var);
        } else {
            this.f.d(abVar.j(), o9Var, new b(abVar, z, acLoginParam, requestApiType));
        }
    }

    public final void i(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<AcAccountToken>> o9Var) {
        String strB;
        AcApiResponse<AcAccountToken> acApiResponse;
        Context contextE = abVar.e();
        WeakReference weakReference = new WeakReference(contextE);
        String strJ = abVar.j();
        String strC = abVar.c();
        String strD = abVar.d();
        String strF = abVar.f();
        String strG = abVar.g();
        int iH = abVar.h();
        String strI = abVar.i();
        fa faVarF = f(contextE, requestApiType);
        if (requestApiType != AcBaseConstants.RequestApiType.AC_LOGIN && (strB = faVarF.b(ea.a(strC, requestApiType))) != null) {
            AcLogUtil.e("AcAuthApi", "request freq, interrupted by " + strB, strJ);
            if (strB.equals(fa.b)) {
                AcAuthResponse acAuthResponseG = this.e.g(contextE, abVar.c());
                acApiResponse = acAuthResponseG == null ? new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH.getCode(), "request success frequently  but local data null", null) : new AcApiResponse<>(ResponseEnum.SUCCESS_FREQUENTLY.getCode(), "request success frequently", new AcAccountToken(acAuthResponseG.getAccessToken(), acAuthResponseG.getDeviceId(), si.b(acAuthResponseG), acAuthResponseG.getExtraDataJson()));
            } else {
                ResponseEnum responseEnum = ResponseEnum.AUTH_CALLED_FREQUENTLY_ERROR;
                acApiResponse = new AcApiResponse<>(responseEnum.code, responseEnum.remark, null);
            }
            o9Var.call(acApiResponse);
            return;
        }
        String strD2 = ib.d(d(strC, strD, true, z, acLoginParam, requestApiType.apiName));
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(strF, strG, iH, strI);
        acBasicInfoBean.setBizAppI(abVar.c());
        acBasicInfoBean.setBizAppK(abVar.d());
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1001);
        ipcRequest.setParamsJson(strD2);
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        ipcRequest.setTraceId(strJ);
        AcLogUtil.i("AcAuthApi", "request by isShowPage: " + z + ", isForeground: true requestType: " + requestApiType.apiName, strJ);
        this.c.a(contextE).k(strC, strJ, hj.a(requestApiType.apiName));
        AcIpcRequestHelper.requestIpc(true, contextE, weakReference, ipcRequest, strJ, new a(strJ, requestApiType, faVarF, strC, contextE, abVar, o9Var, acBasicInfoBean), this.b);
    }

    public AcApiResponse<AcAccountToken> j(AcApiResponse<AcAuthResponse> acApiResponse, String str) {
        if (!acApiResponse.isSuccess()) {
            return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), null);
        }
        AcAuthResponse data = acApiResponse.getData();
        if (data == null) {
            AcLogUtil.i("AcAuthApi", "transferAuthResponse but authResult = null", str);
            return new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
        }
        return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), new AcAccountToken(data.getAccessToken(), data.getDeviceId(), si.b(data), data.getExtraDataJson()));
    }
}
