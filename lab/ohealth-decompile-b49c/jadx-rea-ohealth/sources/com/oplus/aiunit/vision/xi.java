package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.feq.FreqStrategyType;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.f9;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAuthLoginRequestBean;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;

/* loaded from: classes11.dex */
public class xi {
    public final ho9 a;
    public final IAcIpcUriProvider b;
    public final po9 c;
    public final uj d;
    public fa e;
    public f9 f = new f9();

    public class a implements f9.a<String> {
        public final /* synthetic */ ab a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ AcLoginParam c;
        public final /* synthetic */ AcBaseConstants.RequestApiType d;

        public a(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType) {
            this.a = abVar;
            this.b = z;
            this.c = acLoginParam;
            this.d = requestApiType;
        }

        @Override // com.oplus.aiunit.vision.f9.a
        public void a(o9<AcApiResponse<String>> o9Var) {
            xi.this.c(this.a, this.b, this.c, this.d, o9Var);
        }
    }

    public class b implements IAcIpcRequestCallback<AcIpcResponse> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ o9 d;

        public b(String str, Context context, String str2, o9 o9Var) {
            this.a = str;
            this.b = context;
            this.c = str2;
            this.d = o9Var;
        }

        @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(AcIpcResponse acIpcResponse) {
            boolean z = acIpcResponse.getCode() == ResponseEnum.SUCCESS.code;
            AcLogUtil.i("AcRefreshV1Api", "refreshV1 end, isSuccess:" + z + " code:" + acIpcResponse.getCode() + " msg:" + acIpcResponse.getMsg(), this.a);
            String str = z ? "success" : "fail";
            xi.this.c.a(this.b).k(this.c, this.a, rj.b(str, acIpcResponse.getCode() + "", acIpcResponse.getMsg()));
            this.d.call(db.a(String.class, acIpcResponse, xi.this.d.a(this.b)));
        }
    }

    public xi(ho9 ho9Var, IAcIpcUriProvider iAcIpcUriProvider, po9 po9Var, uj ujVar) {
        this.a = ho9Var;
        this.b = iAcIpcUriProvider;
        this.c = po9Var;
        this.d = ujVar;
    }

    public final fa a(Context context) {
        if (this.e == null) {
            this.e = fa.c(context, "refreshV1TokenApiControl", this.a, FreqStrategyType.SUCCESS, FreqStrategyType.FAIL);
        }
        return this.e;
    }

    public void b(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<String>> o9Var) {
        if (z) {
            c(abVar, z, acLoginParam, requestApiType, o9Var);
        } else {
            this.f.d(abVar.j(), o9Var, new a(abVar, z, acLoginParam, requestApiType));
        }
    }

    public void c(ab abVar, boolean z, AcLoginParam acLoginParam, AcBaseConstants.RequestApiType requestApiType, o9<AcApiResponse<String>> o9Var) {
        Context contextE = abVar.e();
        String strJ = abVar.j();
        String strC = abVar.c();
        String strD = abVar.d();
        String strF = abVar.f();
        String strG = abVar.g();
        int iH = abVar.h();
        String strI = abVar.i();
        AcLogUtil.i("AcRefreshV1Api", "refreshV1 start.", strJ);
        String strB = a(contextE).b(ea.f(strC));
        if (strB != null) {
            AcLogUtil.e("AcRefreshV1Api", "request freq, interrupted by " + strB, strJ);
            ResponseEnum responseEnum = ResponseEnum.REFRESH_V1_TOKEN_FREQUENTLY_ERROR;
            o9Var.call(new AcApiResponse<>(responseEnum.code, responseEnum.remark, null));
            return;
        }
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(strF, strG, iH, strI);
        acBasicInfoBean.setBizAppI(strC);
        acBasicInfoBean.setBizAppK(strD);
        IpcRequest ipcRequest = new IpcRequest();
        AcAuthLoginRequestBean acAuthLoginRequestBean = new AcAuthLoginRequestBean(strC, strD, true, z, null, null, requestApiType.apiName, acLoginParam);
        ipcRequest.setRequestType(RequestConstant.TYPE_REFRESH_V1);
        ipcRequest.setParamsJson(ib.d(acAuthLoginRequestBean));
        ipcRequest.setTraceId(strJ);
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        this.c.a(contextE).k(strC, strJ, rj.a(requestApiType.apiName));
        AcIpcRequestHelper.requestIpc(true, contextE, abVar.k(), ipcRequest, strJ, new b(strJ, contextE, strC, o9Var), this.b);
    }
}
