package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.aiunit.vision.z6q;
import java.io.DataOutputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class p7q implements Runnable {
    public final /* synthetic */ Context i;
    public final /* synthetic */ z6q.b j;

    public p7q(Context context, z6q.b bVar) {
        this.i = context;
        this.j = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.oplus.aiunit.vision.z6q$b] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        String strA;
        Integer numValueOf;
        o7q o7qVar = new o7q(this.i);
        HttpsURLConnection httpsURLConnection2 = null;
        String message = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(c7q.b + c7q.f).openConnection();
            try {
                try {
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                    httpsURLConnection.addRequestProperty("Content-type", FileSyncModel.JsonMime);
                    Map<String, String> header = HeaderInfoHelper.getHeader(o7qVar.a, true);
                    if (header != null) {
                        for (String str : header.keySet()) {
                            String strEncode = header.get(str);
                            if (str.equals("FB-PC") || str.equals("FB-VAID") || str.equals("FB-REGION")) {
                                strEncode = URLEncoder.encode(ol0.k.a(o7qVar.a, header.get(str)), "UTF-8");
                            }
                            if (!str.equalsIgnoreCase("FB-IP")) {
                                httpsURLConnection.addRequestProperty(str, strEncode);
                            }
                        }
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream.writeBytes("{}");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    httpsURLConnection.connect();
                    strA = d7q.a(httpsURLConnection.getInputStream());
                    httpsURLConnection.disconnect();
                } catch (Exception e) {
                    e = e;
                    LogUtil.e("feedbacke.feedbackc", "SendAndWaitResponse IOException:" + e);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    strA = null;
                    ?? r1 = 0;
                    if (strA != null) {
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
        ?? r12 = 0;
        if (strA != null) {
            z6q.b bVar = this.j;
            if (bVar != null) {
                bVar.onResult(false, "network failure", 0);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strA);
            boolean z = jSONObject.getBoolean("success");
            if (z) {
                r12 = z;
                numValueOf = Integer.valueOf(jSONObject.getInt("data"));
            } else {
                r12 = z;
                numValueOf = 0;
                message = jSONObject.getString("subMsg");
            }
        } catch (JSONException e3) {
            LogUtil.e("JsonParser", "exceptionInfo：", e3);
            message = e3.getMessage();
            numValueOf = Integer.valueOf((int) r12);
        }
        ?? r9 = this.j;
        if (r9 != 0) {
            r9.onResult(r12, message, numValueOf);
        }
    }
}
