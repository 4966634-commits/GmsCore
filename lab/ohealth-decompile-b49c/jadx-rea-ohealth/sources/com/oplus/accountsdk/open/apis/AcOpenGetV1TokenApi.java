package com.oplus.accountsdk.open.apis;

import com.google.gson.reflect.TypeToken;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.apis.AcOpenGetV1TokenApi;
import com.oplus.aiunit.vision.ab;
import com.oplus.aiunit.vision.db;
import com.oplus.aiunit.vision.hb;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.zj;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;
import java.util.Map;

/* loaded from: classes11.dex */
public class AcOpenGetV1TokenApi {
    public volatile hb<AcAccountInfo> a;
    public IAcIpcUriProvider b;

    public AcOpenGetV1TokenApi(IAcIpcUriProvider iAcIpcUriProvider) {
        this.b = iAcIpcUriProvider;
    }

    public static /* synthetic */ void a(String str) {
    }

    public static /* synthetic */ void b(AcOpenGetV1TokenApi acOpenGetV1TokenApi, final ab abVar, IpcRequest ipcRequest, final zj.d dVar) {
        acOpenGetV1TokenApi.getClass();
        acOpenGetV1TokenApi.d(abVar.c()).d(false, abVar.e(), ipcRequest, abVar.j(), new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.se
            @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
            public final void call(Object obj) {
                AcOpenGetV1TokenApi.c(abVar, dVar, (AcIpcResponse) obj);
            }
        }, acOpenGetV1TokenApi.b);
    }

    public static /* synthetic */ void c(ab abVar, zj.d dVar, AcIpcResponse acIpcResponse) {
        AcLogUtil.i("AcOpenGetV1TokenApi", "requestBasicInfo response code: " + acIpcResponse.getCode(), abVar.j());
        dVar.a(acIpcResponse);
    }

    public final hb<AcAccountInfo> d(String str) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = new hb<>(str);
                    }
                } finally {
                }
            }
        }
        return this.a;
    }

    public AcApiResponse<AcAccountToken> e(final ab abVar) {
        AcBasicInfoBean acBasicInfoBean = new AcBasicInfoBean(abVar.f(), abVar.g(), abVar.h(), abVar.i());
        acBasicInfoBean.setBizAppI(abVar.c());
        acBasicInfoBean.setBizAppK(abVar.d());
        final IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1011);
        ipcRequest.setBasicInfo(ib.d(acBasicInfoBean));
        ipcRequest.setTraceId(abVar.j());
        AcIpcResponse acIpcResponse = (AcIpcResponse) zj.a().e(10000L, new o9() { // from class: com.oplus.aiunit.vision.qe
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcOpenGetV1TokenApi.b(this.a, abVar, ipcRequest, (zj.d) obj);
            }
        });
        if (acIpcResponse == null) {
            ResponseEnum responseEnum = ResponseEnum.ERROR_REQUEST_TIMEOUT;
            acIpcResponse = new AcIpcResponse(responseEnum.code, responseEnum.remark, null);
        }
        AcApiResponse acApiResponseB = db.b(new TypeToken<Map<String, String>>() { // from class: com.oplus.accountsdk.open.apis.AcOpenGetV1TokenApi.1
        }, acIpcResponse, new db.a() { // from class: com.oplus.aiunit.vision.re
            @Override // com.oplus.aiunit.vision.db.a
            public final void a(String str) {
                AcOpenGetV1TokenApi.a(str);
            }
        });
        String strF = abVar.f();
        Map map = (Map) acApiResponseB.getData();
        return (map == null || map.isEmpty() || !map.containsKey(strF)) ? new AcApiResponse<>(acIpcResponse.getCode(), acIpcResponse.getMsg(), new AcAccountToken("", "", "")) : new AcApiResponse<>(acIpcResponse.getCode(), acIpcResponse.getMsg(), new AcAccountToken((String) map.get(strF), "", ""));
    }
}
