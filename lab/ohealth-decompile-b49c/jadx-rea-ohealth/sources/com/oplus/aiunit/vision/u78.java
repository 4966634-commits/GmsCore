package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class u78 {
    public Integer a;
    public Integer b;
    public String c;
    public String d;
    public List<a> e = new ArrayList();

    public static class a {
        public Integer a;
        public Integer b;
        public Integer c;
        public Integer d;
        public String e;
        public long f;

        public static a a(String str) {
            a aVar = new a();
            try {
                JSONObject jSONObject = new JSONObject(str);
                aVar.a = Integer.valueOf(jSONObject.getInt("width"));
                aVar.b = Integer.valueOf(jSONObject.getInt(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT));
                aVar.c = Integer.valueOf(jSONObject.getInt(AppConfig.CHANNEL));
                aVar.d = Integer.valueOf(jSONObject.getInt("imageFormat"));
                aVar.e = jSONObject.getString("tag");
                aVar.f = jSONObject.getLong(TtmlNode.START);
                return aVar;
            } catch (Exception unused) {
                return null;
            }
        }

        public Integer b() {
            return this.c;
        }

        public Integer c() {
            return this.b;
        }

        public Integer d() {
            return this.d;
        }

        public long e() {
            return this.f;
        }

        public String f() {
            return this.e;
        }

        public Integer g() {
            return this.a;
        }

        public JSONObject h() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", this.a);
                jSONObject.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, this.b);
                jSONObject.put(AppConfig.CHANNEL, this.c);
                jSONObject.put("imageFormat", this.d);
                jSONObject.put("tag", this.e);
                jSONObject.put(TtmlNode.START, this.f);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public u78() {
    }

    public static u78 b(String str) throws JSONException {
        u78 u78Var = new u78();
        try {
            JSONObject jSONObject = new JSONObject(str);
            u78Var.a = Integer.valueOf(jSONObject.getInt("packageOrder"));
            u78Var.b = Integer.valueOf(jSONObject.getInt("slotOrder"));
            u78Var.c = jSONObject.getString("type");
            u78Var.d = jSONObject.getString("tag");
            if (jSONObject.has("fragments")) {
                JSONArray jSONArray = jSONObject.getJSONArray("fragments");
                for (int i = 0; i < jSONArray.length(); i++) {
                    u78Var.e.add(a.a(jSONArray.getString(i)));
                }
            }
            return u78Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map<Integer, u78> d(String str) {
        return g(str, "output");
    }

    public static Map<Integer, u78> g(String str, String str2) throws JSONException {
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("frameTagList");
            for (int i = 0; i < jSONArray.length(); i++) {
                u78 u78VarB = b(jSONArray.getString(i));
                if (u78VarB != null && str2.equals(u78VarB.h())) {
                    map.put(u78VarB.f(), u78VarB);
                }
            }
        } catch (Exception unused) {
            o1.c("FrameTag", "invalid json is " + str);
            map.clear();
        }
        return map;
    }

    public static JSONObject i(List<u78> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<u78> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().j());
        }
        try {
            jSONObject.put("frameTagList", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void a(FrameUnit frameUnit, int i) {
        if (frameUnit == null) {
            o1.n("FrameTag", "child frame unit is null.");
            return;
        }
        a aVar = new a();
        aVar.a = Integer.valueOf(frameUnit.getWidth());
        aVar.b = Integer.valueOf(frameUnit.getHeight());
        aVar.c = Integer.valueOf(frameUnit.getChannel());
        aVar.d = Integer.valueOf(frameUnit.getImageFormat());
        aVar.e = frameUnit.getTag();
        aVar.f = i;
        this.e.add(aVar);
    }

    public List<a> c() {
        return this.e;
    }

    public Integer e() {
        return this.a;
    }

    public Integer f() {
        return this.b;
    }

    public String h() {
        return this.c;
    }

    public JSONObject j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("packageOrder", this.a);
            jSONObject.put("slotOrder", this.b);
            jSONObject.put("type", this.c);
            jSONObject.put("tag", this.d);
            if (!this.e.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<a> it = this.e.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().h());
                }
                jSONObject.put("fragments", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @NonNull
    public String toString() {
        try {
            return j().toString(0);
        } catch (JSONException unused) {
            return "";
        }
    }

    public u78(Integer num, Integer num2, String str, String str2) {
        this.a = num;
        this.b = num2;
        this.c = str;
        this.d = str2;
    }
}
