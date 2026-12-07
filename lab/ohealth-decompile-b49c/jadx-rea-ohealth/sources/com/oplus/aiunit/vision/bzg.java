package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsEngineBackgroundBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsWatchFaceBean;
import com.heytap.health.watch0.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class bzg {
    public vfl a;
    public Proto.DeviceInfo b;
    public ConfigHolder c;

    public bzg(Proto.DeviceInfo deviceInfo, ConfigHolder configHolder, vfl vflVar) {
        this.b = deviceInfo;
        this.c = configHolder;
        this.a = vflVar;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0054: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:20:0x0054 */
    @Nullable
    public WatchFaceBean a(String str, String str2, int i, int i2) throws Throwable {
        BufferedReader bufferedReader;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                Resources resourcesM = m(str);
                if (resourcesM == null) {
                    hnp.b("ResCacheHelper", "[convert] resources = null ");
                    pt9.a(null, "ResCacheHelper");
                    return null;
                }
                if (str2.startsWith(".")) {
                    str2 = str + str2;
                }
                StringBuilder sb = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(cp0.c().a(resourcesM, str2, this.b)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    } catch (Exception e) {
                        e = e;
                        hnp.b("ResCacheHelper", "[convertToBean] --> exception message = " + e.getMessage());
                        pt9.a(bufferedReader, "ResCacheHelper");
                        return null;
                    }
                }
                JSONObject jSONObject = new JSONObject(sb.toString());
                String strOptString = jSONObject.optJSONObject("mGlobal").optString("mWatchFaceName");
                WatchFaceBean watchFaceBean = new WatchFaceBean(this, this.a, this.b);
                watchFaceBean.setPackageName(str);
                watchFaceBean.setServiceName(str2);
                watchFaceBean.setPositionIndex(i);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mStyles");
                int length = jSONArrayOptJSONArray.length();
                if (TextUtils.equals(this.c.getOutfitWfUnique(), str + "/" + str2)) {
                    try {
                        JSONObject jSONObjectL = jp7.l(this.a.s(), str, str2);
                        if (jSONObjectL != null) {
                            jSONArrayOptJSONArray.put(length, jSONObjectL);
                        }
                    } catch (Exception e2) {
                        hnp.b("ResCacheHelper", "[convertToBean] --> outfits add sdcard failed, exception is " + e2.getMessage());
                    }
                }
                watchFaceBean.setStyles(jSONArrayOptJSONArray);
                watchFaceBean.setStyleCount(jSONArrayOptJSONArray.length());
                watchFaceBean.setCurrentStyleIndex(i2);
                watchFaceBean.setNameId(k(resourcesM, strOptString, str));
                pt9.a(bufferedReader, "ResCacheHelper");
                return watchFaceBean;
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                pt9.a(closeable2, "ResCacheHelper");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            pt9.a(closeable2, "ResCacheHelper");
            throw th;
        }
    }

    public WatchFaceBean b(Proto.WatchFace watchFace) {
        ComponentName componentNameB = bvo.b(watchFace.getWatchFaceKey());
        if (componentNameB != null) {
            return c(watchFace, componentNameB.getPackageName(), componentNameB.getClassName());
        }
        hnp.b("ResCacheHelper", "[convertToBean] --> componentName == null");
        return null;
    }

    public WatchFaceBean c(Proto.WatchFace watchFace, String str, String str2) {
        return a(str, str2, watchFace.getPositionIndex(), watchFace.getStyleIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0066: MOVE (r3 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:24:0x0066 */
    public OutfitsWatchFaceBean d() throws Throwable {
        Closeable closeable;
        OutfitsWatchFaceBean outfitsWatchFaceBean;
        BufferedReader bufferedReader;
        Closeable closeable2;
        JSONArray jSONArray;
        ComponentName componentNameB = bvo.b(bt3.c() ? "com.heytap.wearable.watchface/com.heytap.wearable.watchface.impl.outfit.WatchFaceServiceImpl" : this.c.getOutfitWfUnique());
        Closeable closeable3 = null;
        try {
            if (componentNameB == null) {
                hnp.b("ResCacheHelper", "[convertToOutfitsBean] --> componentName == null");
                return null;
            }
            try {
                String packageName = componentNameB.getPackageName();
                String className = componentNameB.getClassName();
                Resources resourcesM = m(packageName);
                if (resourcesM != null) {
                    StringBuilder sb = new StringBuilder();
                    bufferedReader = new BufferedReader(new InputStreamReader(cp0.c().a(resourcesM, className, this.b)));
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
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("mBackgroundList");
                    OutfitsWatchFaceBean outfitsWatchFaceBean2 = new OutfitsWatchFaceBean();
                    outfitsWatchFaceBean2.setResourcesPath(this.a.s() + packageName + ".res");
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
                            int iH = h(resourcesM, strOptString, packageName);
                            if (iH > 0) {
                                jSONArray = jSONArrayOptJSONArray2;
                                arrayList.add(new OutfitsEngineBackgroundBean(iH, strOptString, iOptInt, strOptString2));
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
                    for (JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("mTimeCategoryList"); i2 < jSONArrayOptJSONArray3.length(); jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i2);
                        String strOptString3 = jSONObject2.optString("mTimeCategory", "-1");
                        String strOptString4 = jSONObject2.optString("mTimePreView");
                        int iH2 = h(resourcesM, strOptString4, packageName);
                        OutfitsTimeCategory outfitsTimeCategory = new OutfitsTimeCategory();
                        outfitsTimeCategory.setResourcesPath(this.a.s() + packageName + ".res");
                        outfitsTimeCategory.setPackageName(packageName);
                        outfitsTimeCategory.setServiceName(className);
                        outfitsTimeCategory.setTimeCategory(strOptString3);
                        outfitsTimeCategory.setTimePreViewResName(strOptString4);
                        outfitsTimeCategory.setTimePreViewId(iH2);
                        outfitsTimeCategory.setDetailConfig(jSONObject2.toString());
                        arrayList2.add(outfitsTimeCategory);
                        i2++;
                        resourcesM = resourcesM;
                    }
                    outfitsWatchFaceBean2.setOutfitsTimeCategories(arrayList2);
                    pt9.a(bufferedReader, "ResCacheHelper");
                    return outfitsWatchFaceBean2;
                }
                try {
                    hnp.b("ResCacheHelper", "[convertToOutfitsBean] resources = null ");
                    pt9.a(null, "ResCacheHelper");
                    return null;
                } catch (Exception e3) {
                    e = e3;
                    bufferedReader = null;
                    outfitsWatchFaceBean = 0;
                } catch (Throwable th) {
                    th = th;
                    pt9.a(closeable3, "ResCacheHelper");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                outfitsWatchFaceBean = 0;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
            hnp.b("ResCacheHelper", "[convertToOutfitsBean] --> " + e.getMessage());
            pt9.a(bufferedReader, "ResCacheHelper");
            return outfitsWatchFaceBean;
        } catch (Throwable th3) {
            th = th3;
            closeable3 = closeable;
        }
    }

    public List<WatchFaceBean> e(Proto.WatchFaceMessage watchFaceMessage) {
        ArrayList arrayList = new ArrayList();
        Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
        List<Proto.WatchFace> watchFacesList = statusSync.getWatchFacesList();
        String present = statusSync.getPresent();
        int size = watchFacesList.size();
        for (int i = 0; i < size; i++) {
            Proto.WatchFace watchFace = watchFacesList.get(i);
            int positionIndex = watchFace.getPositionIndex();
            WatchFaceBean watchFaceBeanB = b(watchFace);
            if (watchFaceBeanB != null) {
                if (watchFaceBeanB.getWfUnique().equals(present)) {
                    watchFaceBeanB.setCurrent(true);
                }
                watchFaceBeanB.setPositionIndex(positionIndex);
                arrayList.add(watchFaceBeanB);
            } else {
                hnp.b("ResCacheHelper", "[convertWatchFaceList] --> " + watchFace.getWatchFaceKey() + "  convertToBean null");
            }
        }
        return arrayList;
    }

    public Bitmap f(String str, int i) {
        return jn1.h(g(str, i));
    }

    public final Drawable g(String str, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Resources resourcesM = m(str);
        return resourcesM == null ? new ColorDrawable(ViewCompat.MEASURED_STATE_MASK) : resourcesM.getDrawable(i);
    }

    public int h(Resources resources, String str, String str2) {
        if (resources != null) {
            return resources.getIdentifier(str, ResourcesUtil.ResourceType.DRAWABLE, str2);
        }
        return -1;
    }

    public int i(JSONObject jSONObject, String str) {
        return h(m(str), jSONObject.optString("mPreviewResName"), str);
    }

    public String j(String str, int i) {
        try {
            Resources resourcesM = m(str);
            return resourcesM == null ? "" : resourcesM.getString(i);
        } catch (Exception e) {
            hnp.b("ResCacheHelper", "[getWfName] --> " + e.getMessage());
            return "";
        }
    }

    public final int k(Resources resources, String str, String str2) {
        if (resources != null) {
            return resources.getIdentifier(str, TypedValues.Custom.S_STRING, str2);
        }
        return -1;
    }

    public VectorDrawableCompatLocal l(String str, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Resources resourcesM = m(str);
        if (resourcesM == null) {
            return null;
        }
        return VectorDrawableCompatLocal.create(resourcesM, i, null);
    }

    public Resources m(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Context contextA = jf8.a();
        if (contextA == null) {
            hnp.b("ResCacheHelper", "[reflectResource] --> context == null");
            return null;
        }
        Resources resourcesC = d1h.d().c(str);
        if (resourcesC != null) {
            return resourcesC;
        }
        try {
            AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
            Method method = assetManager.getClass().getMethod("addAssetPath", String.class);
            String str2 = LocalWatchFaceManager.e().g() + "outfitsRes/" + str + ".res";
            hnp.a("ResCacheHelper", "reflectResource resPath " + str2);
            method.invoke(assetManager, str2);
            Resources resources = contextA.getResources();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Configuration configuration = new Configuration();
            configuration.setTo(resources.getConfiguration());
            displayMetrics.widthPixels = this.b.getScreenWidth();
            displayMetrics.heightPixels = this.b.getScreenHeight();
            float density = this.b.getDensity() > 0.0f ? this.b.getDensity() : 2.0f;
            displayMetrics.density = density;
            displayMetrics.densityDpi = (int) (density * 160.0f);
            float scaledDensity = this.b.getScaledDensity() > 0.0f ? this.b.getScaledDensity() : 1.0f;
            displayMetrics.scaledDensity = scaledDensity;
            configuration.densityDpi = (int) (scaledDensity * 160.0f);
            hnp.d("ResCacheHelper", "[reflectResource] --> displayMetrics = " + displayMetrics);
            Resources resources2 = new Resources(assetManager, displayMetrics, configuration);
            d1h.d().a(str, resources2);
            return resources2;
        } catch (Exception e) {
            hnp.b("ResCacheHelper", "[reflectResource] --> " + e.getMessage());
            return null;
        }
    }
}
