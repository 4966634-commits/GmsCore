package com.oplus.coreapp.appfeature;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class a {
    public static final List<c> a = new ArrayList();
    public static final List<c> b = new ArrayList();
    public static final List<c> c = new ArrayList();
    public static final Uri d = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();
    public static boolean e = false;
    public static AppFeatureProviderUtils.CACHE_MODE f;
    public static AppFeatureProviderUtils.CACHE_MODE g;
    public static AppFeatureProviderUtils.CACHE_MODE h;

    /* renamed from: com.oplus.coreapp.appfeature.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0593a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AppFeatureProviderUtils.FeatureID.values().length];
            a = iArr;
            try {
                iArr[AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AppFeatureProviderUtils.FeatureID.DYNAMIC_SIMSLOT_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AppFeatureProviderUtils.FeatureID.DYNAMIC_SIMSLOT_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b {
        public static final a a = new a();
    }

    public static class c {
        public Integer a;
        public String b;
        public String c;
        public String d;

        public String a() {
            return this.b;
        }

        public Integer b() {
            return this.a;
        }

        public String c() {
            return this.d;
        }

        public String d() {
            return this.c;
        }

        public String toString() {
            return "AppFeatureData{_id='" + this.a + "'featureName='" + this.b + "', parameters='" + this.c + "', jasonStr='" + this.d + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    static {
        AppFeatureProviderUtils.CACHE_MODE cache_mode = AppFeatureProviderUtils.CACHE_MODE.CACHE_AND_DB;
        f = cache_mode;
        g = cache_mode;
        h = cache_mode;
    }

    public static AppFeatureProviderUtils.CACHE_MODE a(AppFeatureProviderUtils.FeatureID featureID) {
        int i = C0593a.a[featureID.ordinal()];
        if (i == 1) {
            return f;
        }
        if (i == 2) {
            return g;
        }
        if (i == 3) {
            return h;
        }
        throw new IllegalArgumentException("getListFromSlot simSlot is not support");
    }

    public static a d() {
        return b.a;
    }

    public Cursor b(AppFeatureProviderUtils.FeatureID featureID, String str) {
        if (g(a)) {
            return null;
        }
        return c(e(featureID), str);
    }

    public final Cursor c(List<c> list, String str) {
        MatrixCursor matrixCursorF = f();
        synchronized (a.class) {
            try {
                for (c cVar : list) {
                    if (cVar != null && cVar.a() != null && cVar.a().equals(str)) {
                        matrixCursorF.addRow(new Object[]{cVar.b(), cVar.a(), cVar.d(), cVar.c()});
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (matrixCursorF.getCount() != 0) {
            return matrixCursorF;
        }
        matrixCursorF.close();
        return null;
    }

    public final List<c> e(AppFeatureProviderUtils.FeatureID featureID) {
        int i = C0593a.a[featureID.ordinal()];
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 3) {
            return c;
        }
        throw new IllegalArgumentException("getListFromSlot simSlot is not support");
    }

    public final MatrixCursor f() {
        return new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
    }

    public final boolean g(List list) {
        return list != null && list.size() == 0;
    }
}
