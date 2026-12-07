package com.oplus.accountsdk.open.core.web.executor;

import androidx.annotation.Keep;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ke;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.nd;
import com.oplus.aiunit.vision.qc;
import com.oplus.aiunit.vision.u9;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import com.platform.usercenter.ac.env.AccountUrlManager;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "getClientHeader", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class GetClientHeaderV3Executor extends BaseJsApiExecutor {
    private static String TAG = "getClientHeaderV3";

    private JSONObject putMap2HeadJson(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            HashMap map = new HashMap();
            String strJ = u9.j();
            Charset charset = StandardCharsets.UTF_8;
            map.put("X-Device-Model", URLEncoder.encode(strJ, charset.name()));
            map.put("X-Device-HardwareType", URLEncoder.encode(u9.g(ls9Var.getActivity()), charset.name()));
            map.put("X-Device-ClientType", "ANDROIDSDK");
            map.put("X-App-DeviceId", AcOpenStorageHelper.getInstance(ls9Var.getActivity()).getDeviceId());
            map.put("X-App-AcAppKey", AccountUrlManager.getOpenAB());
            AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
            map.put("X-Context-Country", acOpenCoreConfigA.getCountry());
            map.put("X-Device-Brand", acOpenCoreConfigA.getBrand());
            map.put("X-Context-TimeZone", u9.B());
            map.put("X-Context-Locale", u9.p());
            map.put("X-Context-MaskRegion", acOpenCoreConfigA.getCountry());
            map.put("X-Sys-RomVersion", URLEncoder.encode(u9.r(), charset.name()));
            map.put("X-Sys-AndroidVersion", u9.d());
            map.put("X-Sys-OsVersionCode", u9.s() + "");
            map.put("X-Sys-OsVersion", u9.c());
            map.put("X-App-AcPackage", nd.a);
            map.put("X-App-AcVersion", "3.0.7.1");
            map.put("X-App-OverseaClient", qc.h() + "");
            map.put("X-App-HostPackage", u9.m(ls9Var.getActivity()));
            map.put("X-App-HostVersion", u9.n(ls9Var.getActivity()));
            map.put("X-Biz-Package", u9.m(ls9Var.getActivity()));
            map.put("X-Biz-Version", u9.n(ls9Var.getActivity()));
            map.put(AcBaseConstants.a.a, acOpenCoreConfigA.getAppK());
            map.put(AcBaseConstants.a.b, acOpenCoreConfigA.getAppI());
            AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
            map.put("X-Biz-TraceId", acOpenCoreSourceInfoA.getBizTraceId());
            map.put("X-App-TraceId", acOpenCoreSourceInfoA.getAppTraceId());
            map.put("X-SDK-TYPE", TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
            map.put("X-SDK-VERSION", "3.0.7.1");
            map.put("X-Sys-TalkBackState", String.valueOf(ke.c(ls9Var.getActivity().getApplicationContext())));
            invokeSuccess(js9Var, putMap2HeadJson(map));
        } catch (Exception unused) {
            invokeFailed(js9Var);
        }
    }
}
