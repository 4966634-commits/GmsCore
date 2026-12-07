package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsEngineBackgroundBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsWatchFaceBean;
import com.heytap.health.watch.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class bz {

    public static class a {
        public static final bz a = new bz();
    }

    public static bz f() {
        return a.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0074: MOVE (r4 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:19:0x0074 */
    public OutfitsWatchFaceBean a() throws Throwable {
        Closeable closeable;
        OutfitsWatchFaceBean outfitsWatchFaceBean;
        BufferedReader bufferedReader;
        Closeable closeable2;
        JSONArray jSONArray;
        bz bzVar = this;
        ComponentName componentNameB = cvo.b(hto.k().m());
        Closeable closeable3 = null;
        try {
            if (componentNameB == null) {
                return null;
            }
            try {
                String packageName = componentNameB.getPackageName();
                String className = componentNameB.getClassName();
                Resources resourcesG = bzVar.g();
                if (resourcesG != null) {
                    StringBuilder sb = new StringBuilder();
                    f2b.c("WatchFaceResourcesManager", "[convertToOutfitsBean] packageName " + packageName + " serviceName " + className);
                    bufferedReader = new BufferedReader(new InputStreamReader(zo0.c().a(resourcesG, className)));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (Exception e) {
                            e = e;
                            outfitsWatchFaceBean = closeable3;
                        }
                    }
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mGlobal");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mStyles");
                    if (jSONObjectOptJSONObject == null || jSONArrayOptJSONArray == null) {
                        ot9.a(bufferedReader, "WatchFaceResourcesManager");
                        return null;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("mBackgroundList");
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("mTimeCategoryList");
                    OutfitsWatchFaceBean outfitsWatchFaceBean2 = new OutfitsWatchFaceBean();
                    outfitsWatchFaceBean2.setResourcesPath(hto.k().o() + packageName + "watchface-outfit.res");
                    outfitsWatchFaceBean2.setPackageName(packageName);
                    outfitsWatchFaceBean2.setServiceName(className);
                    outfitsWatchFaceBean2.setStyleCount(jSONArrayOptJSONArray.length());
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < jSONArrayOptJSONArray2.length()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i);
                        String strOptString = jSONObjectOptJSONObject2.optString("mEngineBackgroundName");
                        closeable2 = closeable3;
                        try {
                            String strOptString2 = jSONObjectOptJSONObject2.optString("mSupportTimeCategory");
                            int iOptInt = jSONObjectOptJSONObject2.optInt("mBackgroundCategory");
                            int iE = bzVar.e(resourcesG, strOptString, packageName);
                            if (iE > 0) {
                                jSONArray = jSONArrayOptJSONArray2;
                                arrayList.add(new OutfitsEngineBackgroundBean(iE, strOptString, iOptInt, strOptString2));
                            } else {
                                jSONArray = jSONArrayOptJSONArray2;
                            }
                            i++;
                            closeable3 = closeable2;
                            jSONArrayOptJSONArray2 = jSONArray;
                        } catch (Exception e2) {
                            e = e2;
                            outfitsWatchFaceBean = closeable2;
                        }
                    }
                    closeable2 = closeable3;
                    outfitsWatchFaceBean2.setBackgroundBeans(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    int i2 = 0;
                    while (i2 < jSONArrayOptJSONArray3.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i2);
                        String strOptString3 = jSONObject2.optString("mTimeCategory", "-1");
                        String strOptString4 = jSONObject2.optString("mTimePreView");
                        int iE2 = bzVar.e(resourcesG, strOptString4, packageName);
                        OutfitsTimeCategory outfitsTimeCategory = new OutfitsTimeCategory();
                        outfitsTimeCategory.setResourcesPath(hto.k().b() + "/watchface-outfit.res");
                        outfitsTimeCategory.setPackageName(packageName);
                        outfitsTimeCategory.setServiceName(className);
                        outfitsTimeCategory.setTimeCategory(strOptString3);
                        outfitsTimeCategory.setTimePreViewResName(strOptString4);
                        outfitsTimeCategory.setTimePreViewId(iE2);
                        outfitsTimeCategory.setDetailConfig(jSONObject2.toString());
                        arrayList2.add(outfitsTimeCategory);
                        i2++;
                        bzVar = this;
                        resourcesG = resourcesG;
                    }
                    outfitsWatchFaceBean2.setOutfitsTimeCategories(arrayList2);
                    ot9.a(bufferedReader, "WatchFaceResourcesManager");
                    return outfitsWatchFaceBean2;
                }
                try {
                    f2b.g("WatchFaceResourcesManager", "[convertToOutfitsBean] resources = null ");
                    ot9.a(null, "WatchFaceResourcesManager");
                    return null;
                } catch (Exception e3) {
                    e = e3;
                    bufferedReader = null;
                    outfitsWatchFaceBean = 0;
                } catch (Throwable th) {
                    th = th;
                    ot9.a(closeable3, "WatchFaceResourcesManager");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                outfitsWatchFaceBean = 0;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
            f2b.g("WatchFaceResourcesManager", "[convertToOutfitsBean] --> " + e.getMessage());
            ot9.a(bufferedReader, "WatchFaceResourcesManager");
            return outfitsWatchFaceBean;
        } catch (Throwable th3) {
            th = th3;
            closeable3 = closeable;
        }
    }

    public Bitmap b(int i) {
        return in1.p(c(i));
    }

    public final Drawable c(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Resources resourcesG = g();
        return resourcesG == null ? new ColorDrawable(ViewCompat.MEASURED_STATE_MASK) : resourcesG.getDrawable(i);
    }

    public VectorDrawableCompatLocal d(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Resources resourcesG = g();
        if (resourcesG == null) {
            return null;
        }
        return VectorDrawableCompatLocal.create(resourcesG, i, null);
    }

    public int e(Resources resources, String str, String str2) {
        if (resources != null) {
            return resources.getIdentifier(str, ResourcesUtil.ResourceType.DRAWABLE, str2);
        }
        return -1;
    }

    public Resources g() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Context contextA = jf8.a();
        if (contextA == null) {
            f2b.g("WatchFaceResourcesManager", "[reflectAiResource] --> context == null");
            return null;
        }
        Resources resourcesC = a1h.d().c("watchface-outfit.res");
        if (resourcesC != null) {
            return resourcesC;
        }
        try {
            AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
            assetManager.getClass().getMethod("addAssetPath", String.class).invoke(assetManager, hto.k().b() + "/watchface-outfit.res");
            Resources resources = contextA.getResources();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayMetrics.setTo(resources.getDisplayMetrics());
            Configuration configuration = new Configuration();
            configuration.setTo(resources.getConfiguration());
            displayMetrics.widthPixels = 402;
            displayMetrics.heightPixels = 476;
            displayMetrics.densityDpi = y6a.PRIORITY_HIGH_20;
            displayMetrics.density = 2.0f;
            displayMetrics.scaledDensity = 2.0f;
            configuration.densityDpi = y6a.PRIORITY_HIGH_20;
            f2b.g("WatchFaceResourcesManager", "[reflectAiResource] --> displayMetrics = " + displayMetrics);
            Resources resources2 = new Resources(assetManager, displayMetrics, configuration);
            a1h.d().a("watchface-outfit.res", resources2);
            return resources2;
        } catch (Exception e) {
            f2b.g("WatchFaceResourcesManager", "[reflectAiResource] --> " + e.getMessage());
            return null;
        }
    }

    public bz() {
    }
}
