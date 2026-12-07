package com.oplus.aiunit.vision;

import android.os.Process;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes2.dex */
public class lji {
    public final Gson a = new Gson();

    public String a(String str, String str2, byte b, StackTraceElement stackTraceElement) {
        JsonObject jsonObject = new JsonObject();
        try {
            String strU = ll0.u(ll0.b());
            jsonObject.addProperty(CmcdData.OBJECT_TYPE_MANIFEST, str2);
            jsonObject.addProperty("t", str);
            jsonObject.addProperty(CmcdData.STREAM_TYPE_LIVE, Byte.valueOf(b));
            jsonObject.addProperty(TtmlNode.TAG_P, strU);
            jsonObject.addProperty("pid", Integer.valueOf(Process.myPid()));
            return this.a.toJson((JsonElement) jsonObject);
        } catch (Exception e) {
            Log.e("SimpleLogFormatter", "format : " + e);
            return "";
        }
    }
}
