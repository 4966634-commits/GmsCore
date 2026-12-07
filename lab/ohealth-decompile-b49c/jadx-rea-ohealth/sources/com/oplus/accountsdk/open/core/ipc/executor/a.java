package com.oplus.accountsdk.open.core.ipc.executor;

import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.R$dimen;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$OpenWebScene;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeResponse;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.df;
import com.oplus.aiunit.vision.ee;
import com.oplus.aiunit.vision.gi;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.oi;
import com.oplus.aiunit.vision.yc;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.usercenter.account.ams.ipc.AcAuthRequestBean;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.OAuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.util.Locale;

/* loaded from: classes11.dex */
public class a extends yc {
    public static /* synthetic */ void i(a aVar, AcAuthRequestBean acAuthRequestBean, Context context, AcBasicInfoBean acBasicInfoBean, AcOpenCoreSourceInfo acOpenCoreSourceInfo, ResultReceiver resultReceiver) {
        aVar.getClass();
        if (Element.ELEMENT_NAME_OPENID.equals(acAuthRequestBean.getScope())) {
            aVar.m(context, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, acAuthRequestBean, resultReceiver);
        } else {
            aVar.n(context, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, acAuthRequestBean, resultReceiver);
        }
    }

    public static /* synthetic */ void j(a aVar, AcAuthRequestBean acAuthRequestBean, Context context, AcBasicInfoBean acBasicInfoBean, AcOpenCoreSourceInfo acOpenCoreSourceInfo, ResultReceiver resultReceiver) {
        aVar.getClass();
        if (Element.ELEMENT_NAME_OPENID.equals(acAuthRequestBean.getScope())) {
            aVar.m(context, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, acAuthRequestBean, resultReceiver);
        } else {
            aVar.n(context, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, acAuthRequestBean, resultReceiver);
        }
    }

    public static /* synthetic */ void k(final a aVar, final Context context, final AcBasicInfoBean acBasicInfoBean, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, final ResultReceiver resultReceiver, final AcAuthRequestBean acAuthRequestBean, AcSdkNetResponse acSdkNetResponse) {
        aVar.getClass();
        if (acSdkNetResponse.isSuccess()) {
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.xf
                @Override // java.lang.Runnable
                public final void run() {
                    com.oplus.accountsdk.open.core.ipc.executor.a.i(this.i, acAuthRequestBean, context, acBasicInfoBean, acOpenCoreSourceInfo, resultReceiver);
                }
            });
            return;
        }
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), oi.b("fail", acSdkNetResponse.getCode() + "", acSdkNetResponse.getErrorMessage()));
        yc.g(resultReceiver, acSdkNetResponse.getCode(), acSdkNetResponse.getErrorMessage());
    }

    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(final Context context, final AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, final ResultReceiver resultReceiver) {
        super.a(context, acBasicInfoBean, str, str2, resultReceiver);
        final AcOpenCoreSourceInfo acOpenCoreSourceInfo = new AcOpenCoreSourceInfo(acBasicInfoBean.getBizAppI(), str);
        ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), oi.a());
        AcLogUtil.i("AcOpenOAuthIpcExecutor", "execute start-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        final AcAuthRequestBean acAuthRequestBean = (AcAuthRequestBean) ib.c(str2, AcAuthRequestBean.class);
        if (acAuthRequestBean != null && !TextUtils.isEmpty(acAuthRequestBean.getScope()) && !TextUtils.isEmpty(acAuthRequestBean.getAppKey())) {
            if (AcOpenStorageHelper.getInstance(context).hasLoginState()) {
                zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.wf
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.oplus.accountsdk.open.core.ipc.executor.a.j(this.i, acAuthRequestBean, context, acBasicInfoBean, acOpenCoreSourceInfo, resultReceiver);
                    }
                });
                return;
            } else {
                AcResultHelper.sendJumpAction(resultReceiver, ld.q().l(context, AcOpenTraceConstant$OpenWebScene.OAUTH.scene, acOpenCoreSourceInfo, new o9() { // from class: com.oplus.aiunit.vision.vf
                    @Override // com.oplus.aiunit.vision.o9
                    public final void call(Object obj) {
                        com.oplus.accountsdk.open.core.ipc.executor.a.k(this.a, context, acBasicInfoBean, acOpenCoreSourceInfo, resultReceiver, acAuthRequestBean, (AcSdkNetResponse) obj);
                    }
                }));
                return;
            }
        }
        ee eeVarV = ee.v(context);
        String str3 = acBasicInfoBean.bizAppId;
        String appTraceId = acOpenCoreSourceInfo.getAppTraceId();
        StringBuilder sb = new StringBuilder();
        ResponseEnum responseEnum = ResponseEnum.ERROR_APID_APKY_NULL;
        sb.append(responseEnum.getCode());
        sb.append("");
        eeVarV.A(str3, appTraceId, oi.b("fail", sb.toString(), "oauth request params invalid"));
        yc.g(resultReceiver, responseEnum.getCode(), "oauth request params invalid");
    }

    public final String l(Context context, AcAuthRequestBean acAuthRequestBean) {
        try {
            String strD = df.d(context, "obviousOauthUrl");
            if (TextUtils.isEmpty(strD)) {
                return null;
            }
            return String.format(Locale.US, strD, acAuthRequestBean.getScope(), acAuthRequestBean.getAppKey(), bd.c().a() != null ? bd.c().b().getPkgName() : "", acAuthRequestBean.getState());
        } catch (Exception e) {
            AcLogUtil.e("AcOpenOAuthIpcExecutor", "buildOAuthUrl exception: " + e.getMessage(), true);
            return null;
        }
    }

    public final void m(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo, AcAuthRequestBean acAuthRequestBean, ResultReceiver resultReceiver) {
        AcLogUtil.i("AcOpenOAuthIpcExecutor", "oauthSilently start, traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> acSdkNetResponseR = ld.q().r(context, acOpenCoreSourceInfo, AcOpenStorageHelper.getInstance(context).getDeviceId(), acAuthRequestBean.getScope(), acAuthRequestBean.getState());
        if (!acSdkNetResponseR.isSuccess()) {
            AcLogUtil.e("AcOpenOAuthIpcExecutor", "oauthSilently error: " + acSdkNetResponseR.getCode() + Consistents.SPLIT_DOS + acSdkNetResponseR.getErrorMessage(), true);
            ee.v(context).A(str, acOpenCoreSourceInfo.getAppTraceId(), oi.b("fail", acSdkNetResponseR.getCode() + "", acSdkNetResponseR.getErrorMessage()));
            yc.g(resultReceiver, acSdkNetResponseR.getCode(), acSdkNetResponseR.getErrorMessage());
            return;
        }
        AcOpenBizOAuthCodeResponse data = acSdkNetResponseR.getData();
        if (data != null && !TextUtils.isEmpty(data.getCode()) && !TextUtils.isEmpty(data.getState())) {
            ee.v(context).A(str, acOpenCoreSourceInfo.getAppTraceId(), gi.b("success", "", ""));
            AcLogUtil.i("AcOpenOAuthIpcExecutor", "oauthSilently success, traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
            yc.h(resultReceiver, AcResultHelper.getSuccessResult(ib.d(new OAuthResponse(data.getCode(), data.getState()))));
            return;
        }
        AcLogUtil.e("AcOpenOAuthIpcExecutor", "oauthSilently error: response data or code/state is null", true);
        ee eeVarV = ee.v(context);
        String appTraceId = acOpenCoreSourceInfo.getAppTraceId();
        StringBuilder sb = new StringBuilder();
        ResponseEnum responseEnum = ResponseEnum.NETWORK_DATA_NULL;
        sb.append(responseEnum.getCode());
        sb.append("");
        eeVarV.A(str, appTraceId, oi.b("fail", sb.toString(), "oauthSilently error: response data or code/state is null"));
        yc.g(resultReceiver, responseEnum.getCode(), "oauthSilently error: response data or code/state is null");
    }

    public final void n(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo, AcAuthRequestBean acAuthRequestBean, ResultReceiver resultReceiver) {
        String strL = l(context, acAuthRequestBean);
        if (TextUtils.isEmpty(strL)) {
            ee eeVarV = ee.v(context);
            String appTraceId = acOpenCoreSourceInfo.getAppTraceId();
            StringBuilder sb = new StringBuilder();
            AcOpenResponseEnum acOpenResponseEnum = AcOpenResponseEnum.OAUTH_URL_NULL_ERROR;
            sb.append(acOpenResponseEnum.getCode());
            sb.append("");
            eeVarV.A(str, appTraceId, oi.b("fail", sb.toString(), "Failed to get OAuth URL"));
            AcLogUtil.e("AcOpenOAuthIpcExecutor", "startExplicitOAuthPage: failed to get OAuth URL", true);
            yc.g(resultReceiver, acOpenResponseEnum.getCode(), "Failed to get OAuth URL");
            return;
        }
        AcOpenExplicitOAuthResultReceiver acOpenExplicitOAuthResultReceiver = new AcOpenExplicitOAuthResultReceiver(resultReceiver, acOpenCoreSourceInfo.getAppTraceId(), acAuthRequestBean.getState());
        Intent intent = new Intent("com.usercenter.action.activity.SDK_CORE_EXPLICIT_OAUTH");
        intent.setPackage(context.getPackageName());
        intent.putExtra(Constants.KEY_WEB_URL, strL);
        intent.putExtra(Constants.KEY_IS_PANEL, true);
        intent.putExtra(Constants.KEY_PANEL_HEIGHT, (int) context.getResources().getDimension(R$dimen.ac_dimen_common_458_dp));
        intent.putExtra(Constants.KEY_BUSINESS_MODULE, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        intent.putExtra("scope", acAuthRequestBean.getScope());
        intent.putExtra("appK", acAuthRequestBean.getAppKey());
        intent.putExtra("state", acAuthRequestBean.getState());
        intent.putExtra("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        intent.putExtra("extra_source_info", ib.d(acOpenCoreSourceInfo));
        intent.putExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER, acOpenExplicitOAuthResultReceiver);
        ee.v(context).A(str, acOpenCoreSourceInfo.getAppTraceId(), gi.b("success", "", "ACTION_EXPLICIT_OAUTH"));
        AcResultHelper.sendJumpAction(resultReceiver, intent);
    }
}
