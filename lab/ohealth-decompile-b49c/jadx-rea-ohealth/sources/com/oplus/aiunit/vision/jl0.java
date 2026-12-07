package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.disturb.bean.AppTypeRspItem;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class jl0 {
    public static final Integer[] a;
    public static final List<Integer> b;
    public static final Map<String, Integer> c = new HashMap();

    static {
        Integer[] numArr = {0, 6762, 6786, 460, 74, 6792, 78, 77, 8, 463, 79, 6761, 6795, 6796, 80, 462, 465, 6878, 0};
        a = numArr;
        b = Arrays.asList(numArr);
        e();
    }

    public static Map<String, Integer> a() {
        List<AppTypeRspItem> listD = nk8.d(hnh.l().t("disturb_app_type"), AppTypeRspItem.class);
        if (listD == null || listD.isEmpty()) {
            return c;
        }
        jd6.c("AppTypeUtil", "getAppTypes currentDatum : " + listD.toString());
        HashMap map = new HashMap(c);
        for (AppTypeRspItem appTypeRspItem : listD) {
            if (!map.containsKey(appTypeRspItem.getPkgName())) {
                map.put(appTypeRspItem.getPkgName(), Integer.valueOf(appTypeRspItem.getSecondCategoryId()));
            }
        }
        return map;
    }

    public static int b(int i) {
        int iIndexOf = b.indexOf(Integer.valueOf(i));
        if (iIndexOf == -1) {
            return 0;
        }
        return iIndexOf;
    }

    public static Drawable c(int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = jf8.a().getResources().obtainTypedArray(R$array.health_sleep_array_app_type);
        Drawable drawable = typedArrayObtainTypedArray.getDrawable(i);
        typedArrayObtainTypedArray.recycle();
        return drawable;
    }

    public static String d(int i) {
        return jf8.a().getResources().getStringArray(R$array.health_sleep_array_app_type_name)[i];
    }

    public static void e() throws Throwable {
        Properties propertiesA = l1f.a(jf8.a(), "top_app_type.properties");
        String property = propertiesA != null ? propertiesA.getProperty("topApps") : null;
        c.clear();
        if (TextUtils.isEmpty(property)) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(property).optJSONArray(DBDataCollection.CONTENT);
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                c.put(jSONObjectOptJSONObject.optString("name"), Integer.valueOf(jSONObjectOptJSONObject.optInt("type")));
            }
        } catch (JSONException e) {
            jd6.b("AppTypeUtil", e.getMessage());
        }
    }
}
