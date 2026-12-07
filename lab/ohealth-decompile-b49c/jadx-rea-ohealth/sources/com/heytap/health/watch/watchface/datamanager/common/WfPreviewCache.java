package com.heytap.health.watch.watchface.datamanager.common;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.zji;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class WfPreviewCache {
    public final Map<String, List<zji>> a;

    public static class a {
        public static final WfPreviewCache a = new WfPreviewCache();
    }

    public static WfPreviewCache b() {
        return a.a;
    }

    public void a(String str) {
        hnp.a("WfPreviewCache", "clearCache" + d7b.a(str));
        this.a.remove(str);
        hnh.l().H("preview_list" + str);
    }

    public final List<zji> c(String str) {
        try {
            return (List) new Gson().fromJson(hnh.l().t("preview_list" + str), new TypeToken<List<zji>>() { // from class: com.heytap.health.watch.watchface.datamanager.common.WfPreviewCache.1
            }.getType());
        } catch (Exception e) {
            hnp.a("WfPreviewCache", "Exception " + e);
            return null;
        }
    }

    public synchronized List<zji> d(String str) {
        List<zji> listC;
        try {
            listC = this.a.get(str);
            if (listC == null) {
                listC = c(str);
            }
            hnp.a("WfPreviewCache", "getWfPreview from cache " + listC);
            this.a.put(str, listC);
        } catch (Throwable th) {
            throw th;
        }
        return listC;
    }

    public synchronized void e(String str, List<zji> list) {
        this.a.put(str, list);
        String json = new Gson().toJson(list);
        hnp.a("WfPreviewCache", "updateWfPreview json " + json);
        hnh.l().B("preview_list" + str, json);
    }

    public WfPreviewCache() {
        this.a = new HashMap();
    }
}
