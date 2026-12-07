package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class czg {
    public ufl a;
    public Proto.DeviceInfo b;
    public ConfigHolder c;

    public czg(Proto.DeviceInfo deviceInfo, ConfigHolder configHolder, ufl uflVar) {
        this.b = deviceInfo;
        this.c = configHolder;
        this.a = uflVar;
    }

    public Bitmap a(String str, int i) {
        return in1.p(b(str, i));
    }

    public final Drawable b(String str, int i) {
        Resources resourcesG = g(str);
        return resourcesG == null ? new ColorDrawable(ViewCompat.MEASURED_STATE_MASK) : resourcesG.getDrawable(i);
    }

    public int c(Resources resources, String str, String str2) {
        if (resources != null) {
            return resources.getIdentifier(str, ResourcesUtil.ResourceType.DRAWABLE, str2);
        }
        return -1;
    }

    public int d(JSONObject jSONObject, String str) {
        return c(g(str), jSONObject.optString("mPreviewResName"), str);
    }

    public String e(String str, int i) {
        try {
            Resources resourcesG = g(str);
            return resourcesG == null ? "" : resourcesG.getString(i);
        } catch (Exception e) {
            hnp.b("ResCacheHelper", "[getWfName] --> " + e.getMessage());
            return "";
        }
    }

    public ufl f() {
        return this.a;
    }

    public Resources g(String str) {
        Context contextA = jf8.a();
        if (contextA == null) {
            hnp.b("ResCacheHelper", "[reflectResource] --> context == null");
            return null;
        }
        Resources resourcesC = a1h.d().c(str);
        if (resourcesC != null) {
            return resourcesC;
        }
        try {
            AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
            assetManager.getClass().getMethod("addAssetPath", String.class).invoke(assetManager, this.a.B() + str + ".res");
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
            a1h.d().a(str, resources2);
            return resources2;
        } catch (Exception e) {
            hnp.b("ResCacheHelper", "[reflectResource] --> " + e.getMessage());
            return null;
        }
    }
}
