package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p6c {
    public static final Charset b = Charset.forName("UTF-8");
    public final vn7 a;

    public class a extends JSONObject {
        public final /* synthetic */ String a;

        public a(String str) throws JSONException {
            this.a = str;
            put("userId", str);
        }
    }

    public p6c(vn7 vn7Var) {
        this.a = vn7Var;
    }

    public static Map<String, String> e(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, o(jSONObject, next));
        }
        return map;
    }

    public static List<a5h> f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(a5h.a(string));
            } catch (Exception e) {
                m2b.f().l("Failed de-serializing rollouts state. " + string, e);
            }
        }
        return arrayList;
    }

    public static String h(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    public static String l(List<a5h> list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(new JSONObject(a5h.a.encode(list.get(i))));
            } catch (JSONException e) {
                m2b.f().l("Exception parsing rollout assignment!", e);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    public static void m(File file) {
        if (file.exists() && file.delete()) {
            m2b.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    public static String n(String str) throws JSONException {
        return new a(str).toString();
    }

    public static String o(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    @NonNull
    public File a(String str) {
        return this.a.o(str, "internal-keys");
    }

    @NonNull
    public File b(String str) {
        return this.a.o(str, "keys");
    }

    @NonNull
    public File c(String str) {
        return this.a.o(str, "rollouts-state");
    }

    @NonNull
    public File d(String str) {
        return this.a.o(str, "user-data");
    }

    @Nullable
    public final String g(String str) throws JSONException {
        return o(new JSONObject(str), "userId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, String> i(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        Exception e;
        File fileA = z != 0 ? a(str) : b(str);
        if (!fileA.exists() || fileA.length() == 0) {
            m(fileA);
            return Collections.EMPTY_MAP;
        }
        Closeable closeable = null;
        try {
            try {
                fileInputStream = new FileInputStream(fileA);
                try {
                    Map<String, String> mapE = e(CommonUtils.A(fileInputStream));
                    CommonUtils.f(fileInputStream, "Failed to close user metadata file.");
                    return mapE;
                } catch (Exception e2) {
                    e = e2;
                    m2b.f().l("Error deserializing user metadata.", e);
                    m(fileA);
                    CommonUtils.f(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th) {
                th = th;
                closeable = z;
                CommonUtils.f(closeable, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            fileInputStream = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.f(closeable, "Failed to close user metadata file.");
            throw th;
        }
    }

    public List<a5h> j(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        if (!fileC.exists() || fileC.length() == 0) {
            m(fileC);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(fileC);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            List<a5h> listF = f(CommonUtils.A(fileInputStream));
            m2b.f().b("Loaded rollouts state:\n" + listF + "\nfor session " + str);
            CommonUtils.f(fileInputStream, "Failed to close rollouts state file.");
            return listF;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            m2b.f().l("Error deserializing rollouts state.", e);
            m(fileC);
            CommonUtils.f(fileInputStream2, "Failed to close rollouts state file.");
            return Collections.EMPTY_LIST;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            CommonUtils.f(fileInputStream2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    @Nullable
    public String k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileD = d(str);
        FileInputStream fileInputStream2 = null;
        if (!fileD.exists() || fileD.length() == 0) {
            m2b.f().b("No userId set for session " + str);
            m(fileD);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileD);
            try {
                try {
                    String strG = g(CommonUtils.A(fileInputStream));
                    m2b.f().b("Loaded userId " + strG + " for session " + str);
                    CommonUtils.f(fileInputStream, "Failed to close user metadata file.");
                    return strG;
                } catch (Exception e) {
                    e = e;
                    m2b.f().l("Error deserializing user metadata.", e);
                    m(fileD);
                    CommonUtils.f(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                CommonUtils.f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void p(String str, Map<String, String> map) {
        q(str, map, false);
    }

    public void q(String str, Map<String, String> map, boolean z) {
        BufferedWriter bufferedWriter;
        Exception e;
        File fileA = z ? a(str) : b(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            String strH = h(map);
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), b));
            try {
                try {
                    bufferedWriter.write(strH);
                    bufferedWriter.flush();
                    CommonUtils.f(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    m2b.f().l("Error serializing key/value metadata.", e);
                    m(fileA);
                    CommonUtils.f(bufferedWriter, "Failed to close key/value metadata file.");
                }
            } catch (Throwable th) {
                th = th;
                bufferedWriter2 = bufferedWriter;
                CommonUtils.f(bufferedWriter2, "Failed to close key/value metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            bufferedWriter = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.f(bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0031: MOVE (r6 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:12:0x0031 */
    public void r(String str, List<a5h> list) throws Throwable {
        BufferedWriter bufferedWriter;
        Exception e;
        Closeable closeable;
        File fileC = c(str);
        if (list.isEmpty()) {
            m(fileC);
            return;
        }
        Closeable closeable2 = null;
        try {
            try {
                String strL = l(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), b));
                try {
                    bufferedWriter.write(strL);
                    bufferedWriter.flush();
                    CommonUtils.f(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Exception e2) {
                    e = e2;
                    m2b.f().l("Error serializing rollouts state.", e);
                    m(fileC);
                    CommonUtils.f(bufferedWriter, "Failed to close rollouts state file.");
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                CommonUtils.f(closeable2, "Failed to close rollouts state file.");
                throw th;
            }
        } catch (Exception e3) {
            bufferedWriter = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.f(closeable2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public void s(String str, String str2) {
        String strN;
        BufferedWriter bufferedWriter;
        File fileD = d(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                strN = n(str2);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileD), b));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(strN);
            bufferedWriter.flush();
            CommonUtils.f(bufferedWriter, "Failed to close user metadata file.");
        } catch (Exception e2) {
            e = e2;
            bufferedWriter2 = bufferedWriter;
            m2b.f().l("Error serializing user metadata.", e);
            CommonUtils.f(bufferedWriter2, "Failed to close user metadata file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.f(bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }
}
