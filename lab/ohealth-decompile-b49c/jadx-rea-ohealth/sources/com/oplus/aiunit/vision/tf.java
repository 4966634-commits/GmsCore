package com.oplus.aiunit.vision;

import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.bean.AcOauthRequest;
import com.platform.usercenter.account.ams.ipc.AcAuthRequestBean;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;

/* loaded from: classes11.dex */
public class tf {
    public IAcIpcUriProvider a;

    public tf(IAcIpcUriProvider iAcIpcUriProvider) {
        this.a = iAcIpcUriProvider;
    }

    public static /* synthetic */ void a(ab abVar, o9 o9Var, AcIpcResponse acIpcResponse) {
        AcLogUtil.i("AcOpenOAuthApi", "OAuthApi response code: " + acIpcResponse.getCode(), abVar.j());
        o9Var.call(acIpcResponse);
    }

    public void b(final ab abVar, AcOauthRequest acOauthRequest, final o9<AcIpcResponse> o9Var) {
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(abVar.f(), abVar.g(), abVar.h(), abVar.i());
        acBasicInfoBean.setBizAppI(abVar.c());
        acBasicInfoBean.setBizAppK(abVar.d());
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1003);
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        ipcRequest.setParamsJson(ib.d(new AcAuthRequestBean(acOauthRequest.getAppId(), acOauthRequest.getAppKey(), true, true, acOauthRequest.getState(), acOauthRequest.getScope())));
        ipcRequest.setTraceId(abVar.j());
        AcIpcRequestHelper.requestIpc(true, abVar.e(), abVar.k(), ipcRequest, abVar.j(), new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.sf
            @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
            public final void call(Object obj) {
                tf.a(abVar, o9Var, (AcIpcResponse) obj);
            }
        }, this.a);
    }
}
