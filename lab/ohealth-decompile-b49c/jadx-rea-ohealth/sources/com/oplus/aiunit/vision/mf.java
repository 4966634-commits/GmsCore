package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public class mf {
    public final IAcIpcUriProvider a;

    public mf(IAcIpcUriProvider iAcIpcUriProvider) {
        this.a = iAcIpcUriProvider;
    }

    public static /* synthetic */ void a(o9 o9Var, AcIpcResponse acIpcResponse) {
        AcLogUtil.i("AcInitApi", "requestIpc callback =" + acIpcResponse.getCode());
        o9Var.call(new AcApiResponse(acIpcResponse.getCode(), acIpcResponse.getMsg(), null));
    }

    public void b(Context context, String str, AcOpenAccountConfig acOpenAccountConfig, final o9<AcApiResponse<Boolean>> o9Var) {
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(y9.d(context), y9.e(context), y9.f(context), "3.0.7.1");
        acBasicInfoBean.setBizAppI(acOpenAccountConfig.getAppI());
        acBasicInfoBean.setBizAppK(acOpenAccountConfig.getAppK());
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1010);
        ipcRequest.setParamsJson(ib.d(acOpenAccountConfig));
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        ipcRequest.setTraceId(str);
        AcIpcRequestHelper.requestIpc(true, context, new WeakReference(context), ipcRequest, str, new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.lf
            @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
            public final void call(Object obj) {
                mf.a(o9Var, (AcIpcResponse) obj);
            }
        }, this.a);
    }
}
