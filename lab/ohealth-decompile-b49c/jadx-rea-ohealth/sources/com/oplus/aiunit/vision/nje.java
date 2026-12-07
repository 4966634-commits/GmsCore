package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import com.oplus.gallery.openapi.OpenApiConstants;

/* loaded from: classes8.dex */
public class nje {
    public static boolean a(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return false;
        }
        try {
            context.getApplicationContext().getPackageManager().getApplicationInfo(OpenApiConstants.GALLERY_PACKAGE_NAME, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
