package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.sporthealth.blib.Consistents;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n7q {
    public long a;
    public int b;
    public String c;
    public String d;

    public n7q(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = ((Long) jSONObject.get("t")).longValue();
            this.b = ((Integer) jSONObject.get(CmcdData.STREAM_TYPE_LIVE)).intValue();
            this.c = (String) jSONObject.get("n");
            this.d = (String) jSONObject.get("c");
        } catch (JSONException e) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e);
        }
    }

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.a);
            jSONObject.put(CmcdData.STREAM_TYPE_LIVE, this.b);
            jSONObject.put("n", this.c);
            jSONObject.put("c", this.d);
        } catch (JSONException e) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e);
        }
        return jSONObject.toString();
    }

    public final String b(String str) {
        str.replace("\r\n", "  ");
        str.replace("\n", "  ");
        str.replace("\r", "  ");
        return str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        long j = this.a;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        sb.append(simpleDateFormat.format(new Date(j)));
        sb.append(Consistents.CONTACT_DOS);
        String str = "[I]";
        switch (this.b) {
            case 2:
                str = "[V]";
                break;
            case 3:
                str = "[D]";
                break;
            case 5:
                str = "[W]";
                break;
            case 6:
                str = "[E]";
                break;
            case 7:
                str = "[A]";
                break;
        }
        sb.append(str);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(this.c);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(this.d);
        sb.append(Consistents.CONTACT_DOS);
        return sb.toString();
    }

    public n7q(long j, int i, String str, String str2) {
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = b(str2);
    }
}
