package com.heytap.health.core.provider.auth;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Keep
/* loaded from: classes10.dex */
public class AuthScope {
    private static final String CALLER_SCOPES_GRANTED_LIST_SP_NAME = "health_caller_scopes_granted_list";
    public static final String READ_SCOPE = "READ_SPORT_DATA";
    public static final String TAG = "AuthScope";
    private static final Map<String, Configuration> callerListConfigMap = new HashMap();
    private static final Map<String, Configuration> callerWhiteListConfigMap = new HashMap();

    @Keep
    public static class Configuration {
        public String packageName;
        public List<String> scopes;
        public List<String> sha1;

        public Configuration(String str, List<String> list, List<String> list2) {
            this.packageName = str;
            this.sha1 = list;
            this.scopes = list2;
        }
    }

    public static Set<String> getCallerGrantScope(String str) {
        f2b.c("ContentScope", "getCallerGrantScope: " + str);
        return hnh.m(CALLER_SCOPES_GRANTED_LIST_SP_NAME).v(str, null);
    }

    public static Map<String, Configuration> getCallerListConfigMap() {
        return callerListConfigMap;
    }

    public static Map<String, Configuration> getCallerWhiteListConfigMap() {
        return callerWhiteListConfigMap;
    }

    private static Configuration getDebuggableConfiguration() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("40:1A:3E:B4:B6:FF:E7:B1:46:33:A1:04:84:AE:A2:AA:7A:D0:52:FD");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("READ_SPORT_DATA");
        return new Configuration("com.heytap.health.sdk.demo", arrayList, arrayList2);
    }

    public static void init(Context context) {
        try {
            JsonElement jsonElement = (JsonElement) new Gson().fromJson(uy6.a(context, tg0.h), JsonElement.class);
            JsonArray asJsonArray = jsonElement.getAsJsonObject().get("callerList").getAsJsonArray();
            JsonArray asJsonArray2 = jsonElement.getAsJsonObject().get("whiteCallerList").getAsJsonArray();
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    if (next != null) {
                        Configuration configuration = parseConfiguration(next);
                        callerListConfigMap.put(configuration.packageName, configuration);
                    }
                }
            }
            if (asJsonArray2 != null) {
                Iterator<JsonElement> it2 = asJsonArray2.iterator();
                while (it2.hasNext()) {
                    JsonElement next2 = it2.next();
                    if (next2 != null) {
                        Configuration configuration2 = parseConfiguration(next2);
                        callerWhiteListConfigMap.put(configuration2.packageName, configuration2);
                    }
                }
            }
        } catch (Exception e) {
            f2b.g(TAG, "init Exception: " + e.getMessage());
        }
    }

    private static Configuration parseConfiguration(JsonElement jsonElement) {
        String asString = jsonElement.getAsJsonObject().get("packageName").getAsString();
        JsonArray asJsonArray = jsonElement.getAsJsonObject().get("sha1").getAsJsonArray();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < asJsonArray.size(); i++) {
            arrayList.add(asJsonArray.get(i).getAsString());
        }
        JsonArray asJsonArray2 = jsonElement.getAsJsonObject().get("scopes").getAsJsonArray();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < asJsonArray2.size(); i2++) {
            arrayList2.add(asJsonArray2.get(i2).getAsString());
        }
        return new Configuration(asString, arrayList, arrayList2);
    }

    public static void saveCallerGrantScope(String str, Set<String> set) {
        f2b.c("ContentScope", "saveCallerGrantScope: " + str);
        hnh.m(CALLER_SCOPES_GRANTED_LIST_SP_NAME).C(str, set);
    }
}
