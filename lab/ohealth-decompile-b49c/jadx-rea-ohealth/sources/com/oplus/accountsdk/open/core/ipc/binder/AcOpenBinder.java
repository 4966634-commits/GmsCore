package com.oplus.accountsdk.open.core.ipc.binder;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.util.Consumer;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.ipc.binder.AcOpenBinder;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.io9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ya;
import com.oplus.aiunit.vision.yc;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.IAmsBinder;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* loaded from: classes11.dex */
public class AcOpenBinder extends IAmsBinder.Stub {
    private static final String TAG = "AcOpenBinder";
    private final Context context;

    public AcOpenBinder(Context context) {
        this.context = context;
    }

    public static /* synthetic */ void a(AcOpenBinder acOpenBinder, IpcRequest ipcRequest, ResultReceiver resultReceiver, AcBasicInfoBean acBasicInfoBean) {
        acOpenBinder.getClass();
        io9 io9VarA = ya.b().a(ipcRequest.getRequestType());
        if (io9VarA == null) {
            lm.c(TAG, "execute request error");
            ResponseEnum responseEnum = ResponseEnum.REMOTE_REQ_TYPE_ILLEGAL;
            acOpenBinder.sendFailResultWithConfig(resultReceiver, responseEnum.code, responseEnum.remark);
        } else {
            if ((io9VarA instanceof yc) && ((yc) io9VarA).f()) {
                yc.d(acOpenBinder.context);
            }
            io9VarA.a(acOpenBinder.context, acBasicInfoBean, ipcRequest.getTraceId(), ipcRequest.getParamsJson(), resultReceiver);
        }
    }

    private void checkRequestValid(IpcRequest ipcRequest, ResultReceiver resultReceiver, Consumer<AcBasicInfoBean> consumer) {
        AcBasicInfoBean acBasicInfoBean = (AcBasicInfoBean) ib.c(ipcRequest.getBasicInfo(), AcBasicInfoBean.class);
        if (acBasicInfoBean == null) {
            lm.c(TAG, "execute request " + ipcRequest.getRequestType() + " error: get request basicInfo failed, basicInfo: " + ipcRequest.getBasicInfo());
            ResponseEnum responseEnum = ResponseEnum.REMOTE_CALLED_INFO_NONE;
            sendFailResultWithConfig(resultReceiver, responseEnum.getCode(), responseEnum.getRemark());
            return;
        }
        if (TextUtils.isEmpty(acBasicInfoBean.getPkgName()) || TextUtils.isEmpty(acBasicInfoBean.getPkgVersion()) || TextUtils.isEmpty(acBasicInfoBean.getSdkVersion())) {
            ResponseEnum responseEnum2 = ResponseEnum.REMOTE_CALLED_INFO_NONE;
            sendFailResultWithConfig(resultReceiver, responseEnum2.getCode(), responseEnum2.getRemark());
            return;
        }
        String[] packagesForUid = this.context.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid != null) {
            for (String str : packagesForUid) {
                if (str.equals(acBasicInfoBean.getPkgName())) {
                    lm.f(TAG, "execute request " + ipcRequest.getRequestType() + " on " + Thread.currentThread().getId() + " , basicInfo: " + acBasicInfoBean);
                    consumer.accept(acBasicInfoBean);
                    return;
                }
            }
        }
        lm.c(TAG, "execute request " + ipcRequest.getRequestType() + " error: package " + acBasicInfoBean.getPkgName() + " not valid!");
        ResponseEnum responseEnum3 = ResponseEnum.REMOTE_CALLED_APP_ILLEGAL;
        sendFailResultWithConfig(resultReceiver, responseEnum3.getCode(), responseEnum3.getRemark());
    }

    private void sendFailResultWithConfig(ResultReceiver resultReceiver, int i, String str) {
        Bundle failResult = AcResultHelper.getFailResult(str);
        yc.e(failResult);
        AcResultHelper.sendResult(resultReceiver, i, failResult);
    }

    @Override // com.platform.usercenter.account.ams.ipc.IAmsBinder
    public void execute(final IpcRequest ipcRequest, final ResultReceiver resultReceiver) {
        try {
            checkRequestValid(ipcRequest, resultReceiver, new Consumer() { // from class: com.oplus.aiunit.vision.zc
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    AcOpenBinder.a(this.i, ipcRequest, resultReceiver, (AcBasicInfoBean) obj);
                }
            });
        } catch (Exception e) {
            AcLogUtil.e(TAG, "execute request " + ipcRequest.getRequestType() + " error: " + Log.getStackTraceString(e));
        }
    }
}
