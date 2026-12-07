package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class d8q {
    public Context a;

    public d8q(Context context) {
        this.a = context;
    }

    public byte[] a(String str, String str2) throws JSONException, IOException {
        if (str != null && str.length() > 0) {
            String str3 = c7q.b + c7q.c;
            File file = new File(str);
            try {
                if (!file.exists()) {
                    return null;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                LogUtil.d("feedbackc.feedbackh", "file buffer size is " + length);
                fileInputStream.read(bArr);
                fileInputStream.close();
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", file.getName());
                jSONObject.put("file", strEncodeToString);
                jSONObject.put("id", str2);
                jSONObject.put("pid", HeaderInfoHelper.getAppCode(this.a));
                return i7q.a(str3, jSONObject.toString());
            } catch (FileNotFoundException unused) {
                LogUtil.e("feedbackc.feedbackh", "FileNotFoundException");
            } catch (IOException unused2) {
                LogUtil.e("feedbackc.feedbackh", "IOException");
            } catch (Exception unused3) {
                LogUtil.e("feedbackc.feedbackh", "Exception");
            }
        }
        return null;
    }
}
