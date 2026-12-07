package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigRequest;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigResponse;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceDomainConfig;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceUploadBean;
import com.oplus.accountsdk.base.common.constants.AcBaseResponseEnum;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class jh implements qo9 {
    public volatile AcTraceConfigResponse a;
    public n9 b;
    public volatile AtomicBoolean c = new AtomicBoolean(false);
    public volatile AtomicBoolean d = new AtomicBoolean(false);

    public jh(Context context) {
        this.b = hh.a(context);
    }

    private AcTraceConfigResponse c(Context context) {
        if (this.a != null) {
            return this.a;
        }
        String strE = lb.e(context, "account_trace_opensdk", "trace_config_opensdk");
        if (!TextUtils.isEmpty(strE)) {
            return (AcTraceConfigResponse) ib.c(strE, AcTraceConfigResponse.class);
        }
        AcLogUtil.i("AcOpenTraceRepo", "getLocalTraceConfig, configJson is empty");
        return null;
    }

    @Override // com.oplus.aiunit.vision.qo9
    public AcSdkNetResponse<AcTraceConfigResponse, Object> a(Context context, String str) {
        if (this.d.get()) {
            return AcSdkNetResponse.createSuccess(this.a);
        }
        AcTraceConfigResponse acTraceConfigResponseC = c(context);
        if (!this.c.compareAndSet(false, true)) {
            AcBaseResponseEnum acBaseResponseEnum = AcBaseResponseEnum.ERROR_CONFIG_REQUESTING;
            return AcSdkNetResponse.createError(acBaseResponseEnum.getCode(), acBaseResponseEnum.getRemark(), acBaseResponseEnum.getRemark());
        }
        if (this.d.get()) {
            return AcSdkNetResponse.createSuccess(this.a);
        }
        AcTraceConfigResponse acTraceConfigResponse = null;
        try {
            AcSdkNetResponse acSdkNetResponseRetrofitCallSync = this.b.retrofitCallSync(((ek) this.b.getAcNetRequestService(ek.class)).a(str, new AcTraceConfigRequest(acTraceConfigResponseC != null ? acTraceConfigResponseC.version : 0)));
            if (acSdkNetResponseRetrofitCallSync.isSuccess() && acSdkNetResponseRetrofitCallSync.getData() != null) {
                acTraceConfigResponseC = (AcTraceConfigResponse) acSdkNetResponseRetrofitCallSync.getData();
            } else if (acSdkNetResponseRetrofitCallSync.getCode() != 304) {
                acTraceConfigResponseC = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            d(context, acTraceConfigResponseC);
        } catch (Throwable th2) {
            th = th2;
            acTraceConfigResponse = acTraceConfigResponseC;
            try {
                AcLogUtil.e("AcOpenTraceRepo", "getTraceConfig network request failed", th);
                this.d.set(true);
                acTraceConfigResponseC = acTraceConfigResponse;
                return AcSdkNetResponse.createSuccess(acTraceConfigResponseC);
            } finally {
                this.d.set(true);
            }
        }
        return AcSdkNetResponse.createSuccess(acTraceConfigResponseC);
    }

    @Override // com.oplus.aiunit.vision.qo9
    public AcSdkNetResponse<String, Object> b(AcTraceConfigResponse acTraceConfigResponse, AcTraceUploadBean acTraceUploadBean) {
        AcTraceDomainConfig acTraceDomainConfig = acTraceConfigResponse.domainConfig.get(this.b.getRegion());
        if (acTraceDomainConfig == null || !acTraceDomainConfig.report) {
            AcLogUtil.e("AcOpenTraceRepo", "upload but config is null or not report " + acTraceConfigResponse);
            AcBaseResponseEnum acBaseResponseEnum = AcBaseResponseEnum.ERROR_TRACK_DOMAIN_ERROR;
            return AcSdkNetResponse.createError(acBaseResponseEnum.getCode(), acBaseResponseEnum.getRemark(), "");
        }
        AcSdkNetResponse<String, Object> acSdkNetResponseRetrofitCallSync = this.b.retrofitCallSync(((ek) this.b.getAcNetRequestService(ek.class)).b(acTraceDomainConfig.domain, acTraceUploadBean));
        AcLogUtil.i("AcOpenTraceRepo", "trace upload end, isSuccess = " + acSdkNetResponseRetrofitCallSync.isSuccess() + " code = " + acSdkNetResponseRetrofitCallSync.getCode() + " msg = " + acSdkNetResponseRetrofitCallSync.getErrorMessage());
        if (acSdkNetResponseRetrofitCallSync.getCode() == 600001) {
            this.a = null;
        }
        return acSdkNetResponseRetrofitCallSync;
    }

    public final void d(Context context, AcTraceConfigResponse acTraceConfigResponse) {
        this.a = acTraceConfigResponse;
        lb.j(context, "account_trace_opensdk", "trace_config_opensdk", ib.d(acTraceConfigResponse));
    }
}
