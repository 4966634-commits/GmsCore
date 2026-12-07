package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.widget.ImageView;
import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import com.support.appcompat.R$array;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.ws.WebSocketProtocol;
import oplus.content.res.OplusExtraConfiguration;

/* loaded from: classes9.dex */
public class jh2 {
    public static String c;
    public static int d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public SparseIntArray a = new SparseIntArray();
    public HashMap<String, WeakReference<Boolean>> b = new HashMap<>();

    public static class a {
        public static final jh2 a = new jh2();
    }

    static {
        c = d() ? "com.oplus.inner.content.res.ConfigurationWrapper" : yb2.c().b();
        e = p();
        g = r();
        f = q() && th2.c() > 0;
        d = g();
    }

    public static boolean d() throws ClassNotFoundException {
        try {
            Class.forName("com.oplus.inner.content.res.ConfigurationWrapper");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int g() throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            String str = (String) method.invoke(null, "ro.oplus.theme.version");
            int i = TextUtils.isEmpty(str) ? 0 : Integer.parseInt(str.trim());
            if (i != 0) {
                return i;
            }
            String str2 = (String) method.invoke(null, yb2.c().f());
            return !TextUtils.isEmpty(str2) ? Integer.parseInt(str2.trim()) : i;
        } catch (Exception e2) {
            sd2.c("COUIThemeOverlay", "getCompatVersion e: " + e2);
            return 0;
        }
    }

    public static jh2 i() {
        return a.a;
    }

    public static boolean p() {
        String str = Build.MANUFACTURER;
        return str.equals(String.valueOf(new char[]{'O', 'P', 'P', 'O'})) || str.equals(String.valueOf(new char[]{'O', 'p', 'p', 'o'}));
    }

    public static boolean q() {
        String str = Build.MANUFACTURER;
        return str.equals(String.valueOf(new char[]{'O', 'n', 'e', 'P', 'l', AbstractJsonLexerKt.UNICODE_ESC, 's'})) || str.equals(String.valueOf(new char[]{'O', 'N', 'E', 'P', 'L', 'U', 'S'})) || str.equals(String.valueOf(new char[]{'G', 'A', 'L', 'I', 'L', 'E', 'I'})) || str.equals(String.valueOf(new char[]{'g', 'a', 'l', 'i', 'l', 'e', 'i'})) || str.equals(String.valueOf(new char[]{'F', 'A', 'R', 'A', 'D', 'A', 'Y'})) || str.equals(String.valueOf(new char[]{'f', 'a', 'r', 'a', 'd', 'a', 'y'}));
    }

    public static boolean r() {
        String str = Build.MANUFACTURER;
        return str.equals(String.valueOf(new char[]{'R', 'E', 'A', 'L', 'M', 'E'})) || str.equals(String.valueOf(new char[]{'R', 'e', 'a', 'l', 'm', 'e'})) || str.equals(String.valueOf(new char[]{'r', 'e', 'a', 'l', 'm', 'e'}));
    }

    public void a(Context context, ImageView imageView, boolean z) {
        Drawable drawable;
        if (imageView == null || o(context)) {
            return;
        }
        if ((i().n(context) || z) && (drawable = imageView.getDrawable()) != null) {
            if (drawable instanceof LayerDrawable) {
                mh2.b(((LayerDrawable) drawable).getDrawable(0), zb2.a(context, com.support.appcompat.R$attr.couiColorPrimaryText));
            } else {
                mh2.b(drawable, zb2.a(context, com.support.appcompat.R$attr.couiColorPrimaryText));
            }
            cc2.c(imageView, false);
            imageView.setImageDrawable(drawable);
        }
    }

    public void b(Context context) {
        synchronized (this.a) {
            try {
                e();
                s(context);
                for (int i = 0; i < this.a.size(); i++) {
                    context.setTheme(this.a.valueAt(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() throws ClassNotFoundException {
        try {
            Class.forName("android.content.res.OplusBaseConfiguration");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void e() {
        synchronized (this.a) {
            this.a.clear();
        }
    }

    public long f(Configuration configuration) throws ClassNotFoundException {
        if (!c()) {
            return 0L;
        }
        OplusExtraConfiguration oplusExtraConfigurationH = h(configuration);
        if (oplusExtraConfigurationH != null) {
            return oplusExtraConfigurationH.mMaterialColor;
        }
        try {
            Class<?> cls = Class.forName(c);
            if (cls.getDeclaredConstructor(null).newInstance(null) != null) {
                return ((Long) cls.getMethod("getMaterialColor", Configuration.class).invoke(null, configuration)).longValue();
            }
            return 0L;
        } catch (Exception e2) {
            sd2.c("COUIThemeOverlay", "getCOUITheme e: " + e2);
            return 0L;
        }
    }

    public final OplusExtraConfiguration h(Configuration configuration) {
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) u(OplusBaseConfiguration.class, configuration);
        if (oplusBaseConfiguration == null) {
            return null;
        }
        return oplusBaseConfiguration.mOplusExtraConfiguration;
    }

    public final int j(Context context, String str, String str2) {
        if (context.getResources() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(context.getPackageName())) {
            return 0;
        }
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    public final int k(Context context, int i, int i2) throws Resources.NotFoundException {
        if (i > 0 && context.getResources() != null) {
            Resources resources = context.getResources();
            int i3 = d;
            if (i3 > 12000) {
                TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R$array.coui_theme_arrays_ids);
                resourceId = typedArrayObtainTypedArray.length() >= i ? typedArrayObtainTypedArray.getResourceId(i - 1, 0) : 0;
                typedArrayObtainTypedArray.recycle();
                return resourceId;
            }
            if (i3 == 12000) {
                int iJ = j(context, g ? "coui_theme_arrays_ids_patch_r" : "coui_theme_arrays_ids_patch_o", "array");
                if (e && i2 == 1048576) {
                    iJ = R$array.coui_theme_arrays_ids;
                }
                if (iJ != 0) {
                    TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(iJ);
                    resourceId = typedArrayObtainTypedArray2.length() >= i ? typedArrayObtainTypedArray2.getResourceId(i - 1, 0) : 0;
                    typedArrayObtainTypedArray2.recycle();
                    return resourceId;
                }
            } else {
                int iJ2 = j(context, g ? "coui_theme_arrays_ids_repatch_r" : "coui_theme_arrays_ids_repatch_o", "array");
                if (iJ2 != 0) {
                    TypedArray typedArrayObtainTypedArray3 = resources.obtainTypedArray(iJ2);
                    resourceId = typedArrayObtainTypedArray3.length() >= i ? typedArrayObtainTypedArray3.getResourceId(i - 1, 0) : 0;
                    typedArrayObtainTypedArray3.recycle();
                }
            }
        }
        return resourceId;
    }

    public final boolean l(Context context) {
        String packageName = context.getPackageName();
        File file = new File("my_company/media/theme/");
        if (file.exists() && !TextUtils.isEmpty(packageName)) {
            if (new File(file, packageName).exists()) {
                return true;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                String string = Settings.System.getString(context.getContentResolver(), "custom_theme_path_setting");
                if (!TextUtils.isEmpty(string)) {
                    return new File(string, packageName).exists();
                }
            }
        }
        return false;
    }

    public final boolean m(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        OplusExtraConfiguration oplusExtraConfigurationH = h(context.getResources().getConfiguration());
        int i = oplusExtraConfigurationH != null ? oplusExtraConfigurationH.mUserId : 0;
        String str = "data/theme/";
        if (i > 0) {
            str = "data/theme/" + i;
        }
        return new File(str, packageName).exists();
    }

    public boolean n(Context context) throws ClassNotFoundException {
        long jF = f(context.getResources().getConfiguration());
        return jF > 0 && (jF & 2147483647L) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean o(Context context) throws ClassNotFoundException {
        OplusExtraConfiguration oplusExtraConfigurationH;
        long jLongValue;
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration == null || !c()) {
            return false;
        }
        try {
            oplusExtraConfigurationH = h(context.getResources().getConfiguration());
        } catch (Exception e2) {
            e = e2;
            oplusExtraConfigurationH = null;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            Log.d("COUIThemeOverlay", "get extra config failed : " + e.getMessage());
            jLongValue = 0;
            if (oplusExtraConfigurationH == null) {
            }
            return !(((1 & jLongValue) > 0L ? 1 : ((1 & jLongValue) == 0L ? 0 : -1)) == 0 ? ((jLongValue & 256) > 0L ? 1 : ((jLongValue & 256) == 0L ? 0 : -1)) != 0 ? l(context) : m(context) : false) ? false : false;
        }
        if (oplusExtraConfigurationH instanceof OplusExtraConfiguration) {
            OplusExtraConfiguration oplusExtraConfiguration = oplusExtraConfigurationH;
            jLongValue = oplusExtraConfigurationH.mThemeChangedFlags;
        } else {
            jLongValue = 0;
        }
        if (oplusExtraConfigurationH == null) {
            try {
                Class<?> cls = Class.forName(c);
                if (cls.newInstance() != null) {
                    jLongValue = ((Long) cls.getMethod("getThemeChangedFlags", Configuration.class).invoke(null, configuration)).longValue();
                }
            } catch (Exception e4) {
                sd2.c("COUIThemeOverlay", "isRejectTheme e: " + e4);
            }
        }
        if (!(((1 & jLongValue) > 0L ? 1 : ((1 & jLongValue) == 0L ? 0 : -1)) == 0 ? ((jLongValue & 256) > 0L ? 1 : ((jLongValue & 256) == 0L ? 0 : -1)) != 0 ? l(context) : m(context) : false) && (configuration.uiMode & 48) != 32) {
            return true;
        }
    }

    public final void s(Context context) throws Resources.NotFoundException, ClassNotFoundException {
        int iK;
        int iJ;
        if (context == null || o(context)) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{com.support.appcompat.R$attr.couiThemeIdentifier});
        int integer = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        long jF = f(context.getResources().getConfiguration());
        int i = (int) (WebSocketProtocol.PAYLOAD_SHORT_MAX & jF);
        int i2 = (int) (16711680 & jF);
        boolean z = d < 12000;
        if (jF != 0) {
            if (i == 0 && i2 == 0) {
                return;
            }
            if (i2 == 131072) {
                t(com.support.appcompat.R$id.coui_global_theme, com.support.appcompat.R$style.COUIOverlay_Theme_Single_First);
                return;
            }
            if (i2 != 65536) {
                if (i2 == 262144) {
                    iK = R$array.coui_theme_arrays_default_patch;
                } else if (i2 == 0 || i2 == 1048576) {
                    iK = k(context, i, i2);
                } else {
                    iJ = 0;
                    i = -1;
                }
                int i3 = integer - 1;
                iJ = iK;
                i = i3;
            } else if (f) {
                iJ = j(context, z ? "coui_theme_arrays_single_repatch_p" : "coui_theme_arrays_single_patch_p", "array");
            } else {
                iJ = R$array.coui_theme_arrays_single;
            }
            if (iJ == 0 || i == -1) {
                return;
            }
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(iJ);
            if (typedArrayObtainTypedArray.length() > i) {
                t(com.support.appcompat.R$id.coui_global_theme, typedArrayObtainTypedArray.getResourceId(i, 0));
            }
            typedArrayObtainTypedArray.recycle();
        }
    }

    public void t(@IdRes int i, @StyleRes int i2) {
        synchronized (this.a) {
            this.a.put(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T u(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }
}
