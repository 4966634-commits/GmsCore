package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.feq.FreqStrategyType;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.f9;
import com.oplus.aiunit.vision.zj;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public class ia {
    public final ho9 a;
    public final IAcIpcUriProvider b;
    public final po9 c;
    public final uj d;
    public fa e = null;
    public final f9 f = new f9();

    public class a implements f9.a<AcAccountInfo> {
        public final /* synthetic */ ab a;
        public final /* synthetic */ boolean b;

        public a(ab abVar, boolean z) {
            this.a = abVar;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.f9.a
        public void a(o9<AcApiResponse<AcAccountInfo>> o9Var) {
            ia.this.g(this.a, this.b, o9Var);
        }
    }

    public class b implements o9<zj.d<AcApiResponse<AcAccountInfo>>> {
        public final /* synthetic */ ab a;
        public final /* synthetic */ boolean b;

        public class a implements o9<AcApiResponse<AcAccountInfo>> {
            public final /* synthetic */ zj.d a;

            public a(zj.d dVar) {
                this.a = dVar;
            }

            @Override // com.oplus.aiunit.vision.o9
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void call(AcApiResponse<AcAccountInfo> acApiResponse) {
                this.a.a(acApiResponse);
            }
        }

        public b(ab abVar, boolean z) {
            this.a = abVar;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.o9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(zj.d<AcApiResponse<AcAccountInfo>> dVar) {
            ia.this.f(this.a, this.b, new a(dVar));
        }
    }

    public ia(ho9 ho9Var, IAcIpcUriProvider iAcIpcUriProvider, po9 po9Var, uj ujVar) {
        this.a = ho9Var;
        this.b = iAcIpcUriProvider;
        this.c = po9Var;
        this.d = ujVar;
    }

    public static /* synthetic */ void a(ia iaVar, String str, fa faVar, String str2, Context context, o9 o9Var, AcIpcResponse acIpcResponse) {
        iaVar.getClass();
        AcLogUtil.i("AcGetProfileApi", "requestBasicInfo response code: " + acIpcResponse.getCode(), str);
        if (d(acIpcResponse.getCode())) {
            ResponseEnum responseEnum = ResponseEnum.AUTH_NOT_SHOW_PAGE;
            acIpcResponse = new AcIpcResponse(responseEnum.code, responseEnum.remark, null);
        }
        faVar.a(ea.d(str2), acIpcResponse);
        String str3 = acIpcResponse.getCode() == ResponseEnum.SUCCESS.code ? "success" : "fail";
        iaVar.c.a(context).k(str2, str, mj.b(str3, acIpcResponse.getCode() + "", acIpcResponse.getMsg()));
        AcLogUtil.i("AcGetProfileApi", "ipc request info finish code: " + acIpcResponse.getCode(), " msg: " + acIpcResponse.getMsg());
        o9Var.call(db.a(AcAccountInfo.class, acIpcResponse, iaVar.d.a(context)));
    }

    public static boolean d(int i) {
        return 3040 == i || 3041 == i || 4046 == i || 1117001 == i || 3031 == i || 4039 == i || 4040 == i || 4043 == i || 4044 == i || 1012108 == i || 3005 == i || 3012 == i || 3018 == i || 4010000 == i;
    }

    public final fa c(Context context) {
        if (this.e == null) {
            this.e = fa.c(context, "profileApiControl", this.a, FreqStrategyType.FAIL);
        }
        return this.e;
    }

    public AcApiResponse<AcAccountInfo> e(ab abVar, boolean z) {
        AcApiResponse<AcAccountInfo> acApiResponse = (AcApiResponse) zj.a().e(10000L, new b(abVar, z));
        return acApiResponse == null ? new AcApiResponse<>(ResponseEnum.ERROR_REQUEST_TIMEOUT, null) : acApiResponse;
    }

    public final void f(ab abVar, boolean z, o9<AcApiResponse<AcAccountInfo>> o9Var) {
        this.f.d(abVar.j(), o9Var, new a(abVar, z));
    }

    public void g(ab abVar, boolean z, final o9<AcApiResponse<AcAccountInfo>> o9Var) {
        final Context contextE = abVar.e();
        final String strC = abVar.c();
        String strD = abVar.d();
        String strF = abVar.f();
        String strG = abVar.g();
        int iH = abVar.h();
        String strI = abVar.i();
        final String strJ = abVar.j();
        final fa faVarC = c(contextE);
        String str = AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_INFO.apiName;
        String strB = faVarC.b(ea.d(strC));
        if (strB != null) {
            AcLogUtil.e("AcGetProfileApi", "request freq, interrupted by " + strB, strJ);
            ResponseEnum responseEnum = ResponseEnum.GET_PROFILE_FREQUENTLY_ERROR;
            o9Var.call(new AcApiResponse<>(responseEnum.code, responseEnum.remark, null));
            return;
        }
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(strF, strG, iH, strI);
        acBasicInfoBean.setBizAppI(strC);
        acBasicInfoBean.setBizAppK(strD);
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(RequestConstant.TYPE_PROFILE_REQUEST);
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        if (z) {
            ipcRequest.setParamsJson("{\"forceRefresh\":true}");
        }
        this.c.a(contextE).k(strC, strJ, mj.a());
        AcIpcRequestHelper.requestIpc(false, contextE, new WeakReference(contextE), ipcRequest, strJ, new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.ha
            @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
            public final void call(Object obj) {
                ia.a(this.a, strJ, faVarC, strC, contextE, o9Var, (AcIpcResponse) obj);
            }
        }, this.b);
    }
}
