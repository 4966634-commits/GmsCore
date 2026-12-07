package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitImgsConfig;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitTimeConfig;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitVideoConfig;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class bsd {
    public static OutfitImgsConfig a(String str, int i) throws Throwable {
        List listB = b(str + OutfitImgsConfig.CONFIG, OutfitImgsConfig.class);
        if (listB == null) {
            return null;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (((OutfitImgsConfig) it.next()).getBackgroundCategory() != i) {
                it.remove();
            }
        }
        OutfitImgsConfig outfitImgsConfig = (OutfitImgsConfig) listB.get(0);
        if (outfitImgsConfig == null) {
            hnp.b("OutfitConfigUtil", "[getImgsConfig] --> error, config is null");
        }
        hnp.a("OutfitConfigUtil", "[getImgsConfig] --> imgsConfig=" + outfitImgsConfig);
        return outfitImgsConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static <T> List<T> b(String str, Class<T> cls) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        ?? bufferedReader;
        StringBuilder sb = new StringBuilder();
        Closeable closeable = null;
        try {
            fileInputStream = new FileInputStream(new File(str));
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
            inputStreamReader = null;
        }
        try {
            inputStreamReader = new InputStreamReader(fileInputStream);
        } catch (Exception e2) {
            e = e2;
            inputStreamReader = null;
            bufferedReader = inputStreamReader;
            hnp.b("OutfitConfigUtil", "[getOutfitConfig] --> " + e.getMessage());
            ot9.a(bufferedReader, "OutfitConfigUtil");
            ot9.a(inputStreamReader, "OutfitConfigUtil");
            ot9.a(fileInputStream, "OutfitConfigUtil");
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader = null;
        }
        try {
            bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader = bufferedReader;
                        hnp.b("OutfitConfigUtil", "[getOutfitConfig] --> " + e.getMessage());
                        ot9.a(bufferedReader, "OutfitConfigUtil");
                        ot9.a(inputStreamReader, "OutfitConfigUtil");
                        ot9.a(fileInputStream, "OutfitConfigUtil");
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    closeable = bufferedReader;
                    ot9.a(closeable, "OutfitConfigUtil");
                    ot9.a(inputStreamReader, "OutfitConfigUtil");
                    ot9.a(fileInputStream, "OutfitConfigUtil");
                    throw th;
                }
            }
            String string = sb.toString();
            ArrayList arrayList = new ArrayList();
            Gson gson = new Gson();
            Iterator<JsonElement> it = new JsonParser().parse(string).getAsJsonArray().iterator();
            while (it.hasNext()) {
                arrayList.add(gson.fromJson(it.next(), (Class) cls));
            }
            bufferedReader.close();
            fileInputStream.close();
            ot9.a(bufferedReader, "OutfitConfigUtil");
            ot9.a(inputStreamReader, "OutfitConfigUtil");
            ot9.a(fileInputStream, "OutfitConfigUtil");
            return arrayList;
        } catch (Exception e4) {
            e = e4;
            bufferedReader = 0;
        } catch (Throwable th4) {
            th = th4;
            ot9.a(closeable, "OutfitConfigUtil");
            ot9.a(inputStreamReader, "OutfitConfigUtil");
            ot9.a(fileInputStream, "OutfitConfigUtil");
            throw th;
        }
    }

    public static List<OutfitTimeConfig> c(String str) {
        return b(str + OutfitTimeConfig.CONFIG, OutfitTimeConfig.class);
    }

    public static OutfitVideoConfig d(String str, int i) throws Throwable {
        List listB = b(str + OutfitVideoConfig.CONFIG, OutfitVideoConfig.class);
        if (listB == null) {
            return null;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (((OutfitVideoConfig) it.next()).getBackgroundCategory() != i) {
                it.remove();
            }
        }
        OutfitVideoConfig outfitVideoConfig = (OutfitVideoConfig) listB.get(0);
        if (outfitVideoConfig == null) {
            hnp.b("OutfitConfigUtil", "[getVideoConfig] --> error, config is null");
        }
        hnp.a("OutfitConfigUtil", "[getVideoConfig] --> getVideoConfig=" + outfitVideoConfig);
        return (OutfitVideoConfig) listB.get(0);
    }
}
