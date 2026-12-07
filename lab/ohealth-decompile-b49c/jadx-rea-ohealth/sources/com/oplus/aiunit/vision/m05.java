package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.settings.R$array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class m05 {
    public Context a;

    public m05(Context context) {
        this.a = context;
    }

    public List<k05> a() throws Resources.NotFoundException {
        if (k1f.a(this.a, c()) == null) {
            return null;
        }
        List<k05> listD = d(k1f.a(this.a, c()).getProperty("settingItems"));
        String[] stringArray = this.a.getResources().getStringArray(b());
        int size = listD.size();
        int length = stringArray.length;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (listD.get(i2).d() != 1 && (i = i + 1) < length) {
                f2b.o("DataShareRepository", "current length less than title size");
                listD.get(i2).m(stringArray[i]);
            }
        }
        return listD;
    }

    public final int b() {
        return nl0.f() ? R$array.settings_data_share_items_eu : i1f.c() ? R$array.settings_data_share_items_overseas : R$array.settings_data_share_items;
    }

    public final String c() {
        return nl0.f() ? "data_share_items_eu.properties" : i1f.c() ? "data_share_items_overseas.properties" : "data_share_items.properties";
    }

    public final List<k05> d(@Nullable String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(DBDataCollection.CONTENT);
                Objects.requireNonNull(jSONArrayOptJSONArray);
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    k05 k05Var = new k05();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("type");
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    String strOptString2 = jSONObjectOptJSONObject.optString("iconRes");
                    String strOptString3 = jSONObjectOptJSONObject.optString(DBHealthReviewPlan.TITLE);
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("redDot");
                    String strOptString4 = jSONObjectOptJSONObject.optString("subText");
                    boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("arrow");
                    k05Var.n(iOptInt);
                    k05Var.i(strOptString);
                    k05Var.h(strOptString2);
                    k05Var.m(strOptString3);
                    k05Var.k(zOptBoolean);
                    k05Var.l(strOptString4);
                    k05Var.f(zOptBoolean2);
                    arrayList.add(k05Var);
                }
            } catch (JSONException e) {
                f2b.g("DataShareRepository", e.getMessage());
            }
        }
        return arrayList;
    }
}
