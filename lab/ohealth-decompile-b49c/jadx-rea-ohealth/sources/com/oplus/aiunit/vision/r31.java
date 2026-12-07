package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.heytap.health.base.base.BaseActivity;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public interface r31 {
    default void configDensity(BaseActivity baseActivity) {
        if (isDisableDisplayDpiChange()) {
            lj5.a(baseActivity);
        }
    }

    default Resources getCustomResources(Resources resources, BaseActivity baseActivity) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (resources != null && isDisableDisplayDpiChange()) {
            Configuration configuration = resources.getConfiguration();
            if (lj5.e(resources.getDisplayMetrics().widthPixels, configuration, baseActivity, lj5.b())) {
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            }
        }
        return resources;
    }

    default boolean isDisableDisplayDpiChange() {
        return true;
    }
}
