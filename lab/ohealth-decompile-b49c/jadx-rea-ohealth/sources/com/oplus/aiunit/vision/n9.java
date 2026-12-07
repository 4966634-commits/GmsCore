package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Interceptor;

/* loaded from: classes11.dex */
public abstract class n9 {
    private static final String TAG = "AcBaseNetManager";
    public static ko9 netAvailable;
    private wb mNetRequestMgr;

    public class a implements mo9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mo9
        public void e(String str, String str2) {
            if (AcLogUtil.enableDebug()) {
                AcLogUtil.e(n9.TAG + str, str2);
                return;
            }
            AcLogUtil.e(n9.TAG + str, str2, false);
        }

        @Override // com.oplus.aiunit.vision.mo9
        public void i(String str, String str2) {
            if (AcLogUtil.enableDebug()) {
                AcLogUtil.i(n9.TAG + str, str2);
                return;
            }
            AcLogUtil.i(n9.TAG + str, str2, false);
        }
    }

    public n9(Context context, String str) {
        AcLogUtil.d(TAG, "init AcSdkNetManager");
        ub ubVar = new ub();
        ubVar.a = getAppK();
        ubVar.b = getAppSecret();
        ubVar.c = str;
        ubVar.d = 20;
        ubVar.f = 20;
        ubVar.e = 20;
        this.mNetRequestMgr = new wb(context, ubVar, getInterceptors(context), new a());
    }

    private String getMessageByCode(int i) {
        switch (i) {
            case -417006:
                return "Device network is not available";
            case -417005:
                return "Unknown error";
            case -417004:
                return "Network response error";
            case -417003:
                return "Network request failed";
            case -417002:
                return "SSL certificate error";
            case -417001:
                return "Connection failed. Check your network settings or try again later.";
            default:
                return "unKnown";
        }
    }

    @NonNull
    private static <T, E> String getNetMessage(f1h<AcSdkNetResponse<T, E>> f1hVar) {
        String strG = f1hVar.g();
        StringBuilder sb = new StringBuilder();
        sb.append(f1hVar.b());
        if (strG == null) {
            strG = "";
        }
        sb.append(strG);
        return sb.toString();
    }

    private <T, E> AcSdkNetResponse<T, E> handleRetrofitError(Throwable th) {
        int i = th instanceof IOException ? ((th instanceof SSLHandshakeException) && !TextUtils.isEmpty(th.getMessage()) && (th.getMessage().contains("CertificateExpiredException") || th.getMessage().contains("CertificateNotYetValidException"))) ? -417002 : th instanceof UnknownHostException ? -417006 : -417001 : -417005;
        String message = th.getMessage() != null ? th.getMessage() : "";
        AcLogUtil.e(TAG, "RetrofitCall onFailure code=" + i + " msg=" + message + ", t = " + th);
        return AcSdkNetResponse.createError(i, getMessageByCode(i), message);
    }

    private static <T, E> boolean isResponseSuccessful(f1h<AcSdkNetResponse<T, E>> f1hVar) {
        return f1hVar != null && f1hVar.b() == 200;
    }

    public <T> T getAcNetRequestService(Class<T> cls) {
        return (T) this.mNetRequestMgr.a(cls);
    }

    public abstract String getAppK();

    public abstract String getAppSecret();

    public List<Interceptor> getInterceptors(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tb());
        return arrayList;
    }

    public abstract String getRegion();

    @WorkerThread
    public <T, E> AcSdkNetResponse<T, E> retrofitCallSync(bo2<AcSdkNetResponse<T, E>> bo2Var) {
        try {
            f1h<AcSdkNetResponse<T, E>> f1hVarExecute = bo2Var.execute();
            if (!isResponseSuccessful(f1hVarExecute)) {
                return AcSdkNetResponse.createError(-417003, getMessageByCode(-417003), getNetMessage(f1hVarExecute));
            }
            AcSdkNetResponse<T, E> acSdkNetResponseA = f1hVarExecute.a();
            StringBuilder sb = new StringBuilder();
            sb.append("RetrofitCall onResponse httpCode: code=");
            sb.append(f1hVarExecute.b());
            sb.append(", bizCode: ");
            sb.append(acSdkNetResponseA == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(acSdkNetResponseA.getCode()));
            AcLogUtil.i(TAG, sb.toString());
            return acSdkNetResponseA == null ? AcSdkNetResponse.createError(-417004, getMessageByCode(-417004), getNetMessage(f1hVarExecute)) : acSdkNetResponseA;
        } catch (Throwable th) {
            return handleRetrofitError(th);
        }
    }
}
