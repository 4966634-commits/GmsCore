package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class y7q implements Runnable {
    public final /* synthetic */ Context i;
    public final /* synthetic */ Handler j;

    public y7q(Context context, Handler handler) {
        this.i = context;
        this.j = handler;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        Boolean boolValueOf;
        Handler handler;
        Context context = this.i;
        if (context != null) {
            o7q o7qVar = new o7q(context);
            StringBuilder sb = new StringBuilder();
            sb.append("request data=");
            sb.append(c7q.b + c7q.e);
            LogUtil.d("FeedbackActivity", sb.toString());
            HttpsURLConnection httpsURLConnection2 = null;
            strA = null;
            String strA = null;
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(c7q.b + c7q.e).openConnection();
                try {
                    try {
                        httpsURLConnection.setConnectTimeout(30000);
                        httpsURLConnection.setReadTimeout(30000);
                        httpsURLConnection.setDoOutput(true);
                        httpsURLConnection.addRequestProperty("Content-type", FileSyncModel.JsonMime);
                        Map<String, String> header = HeaderInfoHelper.getHeader(o7qVar.a, true);
                        if (header != null) {
                            if (header.containsKey("FB-SLANGUAGE")) {
                                String str = header.get("FB-SLANGUAGE");
                                if (!TextUtils.isEmpty(str)) {
                                    header.put("FB-LANGUAGE", str);
                                    LogUtil.d("feedbacke.feedbackc", "replace language -> " + str);
                                }
                            }
                            for (String str2 : header.keySet()) {
                                if (!str2.equalsIgnoreCase("FB-IP")) {
                                    httpsURLConnection.addRequestProperty(str2, header.get(str2));
                                }
                            }
                        }
                        httpsURLConnection.connect();
                        strA = d7q.a(httpsURLConnection.getInputStream());
                        httpsURLConnection.disconnect();
                    } catch (Exception e) {
                        e = e;
                        LogUtil.e("feedbacke.feedbackc", "SendAndWaitResponse IOException:" + e);
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        LogUtil.d("FeedbackActivity", "result=" + strA);
                        if (strA != null) {
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1011;
                        messageObtain.obj = boolValueOf;
                        handler = this.j;
                        if (handler == null) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection2 = httpsURLConnection;
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpsURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection2 != null) {
                }
                throw th;
            }
            LogUtil.d("FeedbackActivity", "result=" + strA);
            if (strA != null) {
                boolValueOf = Boolean.FALSE;
            } else {
                try {
                    boolValueOf = Boolean.valueOf(new JSONObject(strA).getBoolean("data"));
                } catch (JSONException e3) {
                    LogUtil.e("JsonParser", "exceptionInfo：" + e3);
                    boolValueOf = Boolean.FALSE;
                }
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 1011;
            messageObtain2.obj = boolValueOf;
            handler = this.j;
            if (handler == null) {
                handler.sendMessage(messageObtain2);
            }
        }
    }
}
