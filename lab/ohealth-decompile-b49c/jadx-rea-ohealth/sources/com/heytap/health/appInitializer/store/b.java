package com.heytap.health.appInitializer.store;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.aiunit.vision.f2b;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b {
    public static List<Configuration> a(Context context, String str) throws JSONException, IOException {
        String strC = c(context, str);
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(strC)) {
            return new ArrayList();
        }
        try {
            JSONArray jSONArray = new JSONArray(strC);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Configuration configuration = new Configuration();
                configuration.setClassName(jSONObject.getString("clazz_name"));
                arrayList.add(configuration);
            }
            f2b.o("JsonLoader", "getItems | size = " + arrayList.size());
            return arrayList;
        } catch (JSONException e) {
            f2b.g("JsonLoader", "getItems | e is " + e.getMessage());
            return arrayList;
        }
    }

    public static List<Configuration> b(Context context, String str) {
        return a(context, str);
    }

    public static String c(Context context, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            f2b.v("JsonLoader", "getJsonFromAssets fileName is null");
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        if (context == null || context.getResources() == null) {
            f2b.v("JsonLoader", "getJsonFromAssets: context is " + context);
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e) {
            f2b.h("JsonLoader", "getJsonFromAssets: ", e);
        }
        return sb.toString();
    }
}
