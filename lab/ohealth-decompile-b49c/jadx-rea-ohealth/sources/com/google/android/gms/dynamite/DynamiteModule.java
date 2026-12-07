package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.oplus.aiunit.vision.als;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ksq;
import com.oplus.aiunit.vision.m94;
import com.oplus.aiunit.vision.par;
import com.oplus.aiunit.vision.zoe;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class DynamiteModule {
    public static Boolean h = null;
    public static String i = null;
    public static boolean j = false;
    public static int k = -1;
    public static Boolean l;
    public static zzp r;
    public static zzq s;
    public final Context a;
    public static final ThreadLocal m = new ThreadLocal();
    public static final ThreadLocal n = new par();
    public static final a.InterfaceC0202a o = new b();

    @NonNull
    public static final a b = new c();

    @NonNull
    public static final a c = new d();

    @NonNull
    public static final a d = new e();

    @NonNull
    public static final a e = new f();

    @NonNull
    public static final a f = new g();

    @NonNull
    public static final a g = new h();

    @NonNull
    public static final a p = new i();

    @NonNull
    public static final a q = new com.google.android.gms.dynamite.a();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @NonNull
        public static ClassLoader sClassLoader;
    }

    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        public /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    public interface a {

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        public interface InterfaceC0202a {
            int a(@NonNull Context context, @NonNull String str);

            int b(@NonNull Context context, @NonNull String str, boolean z) throws LoadingException;
        }

        public static class b {
            public int a = 0;
            public int b = 0;
            public int c = 0;
        }

        @NonNull
        b a(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0202a interfaceC0202a) throws LoadingException;
    }

    public DynamiteModule(Context context) {
        ise.l(context);
        this.a = context;
    }

    public static int a(@NonNull Context context, @NonNull String str) throws NoSuchFieldException, ClassNotFoundException {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (icd.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int c(@NonNull Context context, @NonNull String str) {
        return f(context, str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02dd A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:5:0x0045, B:9:0x00bc, B:16:0x00c8, B:19:0x00ce, B:32:0x00ec, B:109:0x027d, B:110:0x0288, B:118:0x0298, B:120:0x02c0, B:122:0x02cf, B:132:0x02ef, B:133:0x02f7, B:113:0x028b, B:114:0x028c, B:115:0x0294, B:134:0x02f8, B:135:0x0319, B:136:0x031a, B:137:0x036c), top: B:150:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DynamiteModule e(@NonNull Context context, @NonNull a aVar, @NonNull String str) throws LoadingException {
        Context context2;
        int i2;
        DynamiteModule dynamiteModuleJ;
        int i3;
        Boolean bool;
        IObjectWrapper iObjectWrapperZze;
        zzq zzqVar;
        boolean z;
        IObjectWrapper iObjectWrapperZze2;
        ?? r4 = ":";
        Context applicationContext = context.getApplicationContext();
        byte[] bArr = null;
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = m;
        als alsVar = (als) threadLocal.get();
        als alsVar2 = new als(null);
        threadLocal.set(alsVar2);
        ThreadLocal threadLocal2 = n;
        Long l2 = (Long) threadLocal2.get();
        long jLongValue = l2.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            a.b bVarA = aVar.a(context, str, o);
            int i4 = bVarA.a;
            int i5 = bVarA.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i4).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = bVarA.c;
            if (i6 != 0) {
                if (i6 != -1) {
                    if (i6 == 1 || bVarA.b != 0) {
                        if (i6 != -1) {
                            DynamiteModule dynamiteModuleJ2 = j(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l2);
                            }
                            Cursor cursor = alsVar2.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            threadLocal.set(alsVar);
                            return dynamiteModuleJ2;
                        }
                        if (i6 != 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i6);
                            throw new LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i3 = bVarA.b;
                            } catch (LoadingException e2) {
                                e = e2;
                                context2 = context;
                                String message = e.getMessage();
                                StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb3.append("Failed to load remote module: ");
                                sb3.append(message);
                                Log.w("DynamiteModule", sb3.toString());
                                i2 = bVarA.a;
                                if (i2 != 0 || aVar.a(context2, str, new j(i2, 0)).c != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                dynamiteModuleJ = j(applicationContext, str);
                                return dynamiteModuleJ;
                            }
                        } catch (LoadingException e3) {
                            e = e3;
                            context2 = r4;
                            String message2 = e.getMessage();
                            StringBuilder sb32 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb32.append("Failed to load remote module: ");
                            sb32.append(message2);
                            Log.w("DynamiteModule", sb32.toString());
                            i2 = bVarA.a;
                            if (i2 != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                        try {
                            synchronized (DynamiteModule.class) {
                                if (!g(context)) {
                                    throw new LoadingException("Remote loading disabled", null);
                                }
                                bool = h;
                            }
                            if (bool == null) {
                                throw new LoadingException("Failed to determine which loading route to use.", null);
                            }
                            if (bool.booleanValue()) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                sb4.append("Selected remote version of ");
                                sb4.append(str);
                                sb4.append(", version >= ");
                                sb4.append(i3);
                                Log.i("DynamiteModule", sb4.toString());
                                synchronized (DynamiteModule.class) {
                                    zzqVar = s;
                                }
                                if (zzqVar == null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                als alsVar3 = (als) threadLocal.get();
                                if (alsVar3 == null || alsVar3.a == null) {
                                    throw new LoadingException("No result cursor", null);
                                }
                                Context applicationContext2 = context.getApplicationContext();
                                Cursor cursor2 = alsVar3.a;
                                ObjectWrapper.wrap(null);
                                synchronized (DynamiteModule.class) {
                                    z = k >= 2;
                                }
                                if (z) {
                                    Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                    iObjectWrapperZze2 = zzqVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor2));
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                    iObjectWrapperZze2 = zzqVar.zze(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor2));
                                }
                                Context context3 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze2);
                                if (context3 == null) {
                                    throw new LoadingException("Failed to get module context", bArr);
                                }
                                dynamiteModuleJ = new DynamiteModule(context3);
                            } else {
                                StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                sb5.append("Selected remote version of ");
                                sb5.append(str);
                                sb5.append(", version >= ");
                                sb5.append(i3);
                                Log.i("DynamiteModule", sb5.toString());
                                zzp zzpVarL = l(context);
                                if (zzpVarL == null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                int iZzi = zzpVarL.zzi();
                                if (iZzi >= 3) {
                                    als alsVar4 = (als) threadLocal.get();
                                    if (alsVar4 == null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    iObjectWrapperZze = zzpVarL.zzk(ObjectWrapper.wrap(context), str, i3, ObjectWrapper.wrap(alsVar4.a));
                                } else if (iZzi == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    iObjectWrapperZze = zzpVarL.zzg(ObjectWrapper.wrap(context), str, i3);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    iObjectWrapperZze = zzpVarL.zze(ObjectWrapper.wrap(context), str, i3);
                                }
                                Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                                if (objUnwrap == null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModuleJ = new DynamiteModule((Context) objUnwrap);
                            }
                            return dynamiteModuleJ;
                        } catch (RemoteException e4) {
                            throw new LoadingException("Failed to load remote module.", e4, null);
                        } catch (LoadingException e5) {
                            throw e5;
                        } catch (Throwable th) {
                            m94.a(context, th);
                            throw new LoadingException("Failed to load remote module.", th, null);
                        }
                    }
                } else if (bVarA.a != 0) {
                    i6 = -1;
                    if (i6 == 1) {
                    }
                    if (i6 != -1) {
                    }
                }
            }
            int i7 = bVarA.a;
            int i8 = bVarA.b;
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb6.append("No acceptable module ");
            sb6.append(str);
            sb6.append(" found. Local version is ");
            sb6.append(i7);
            sb6.append(" and remote version is ");
            sb6.append(i8);
            sb6.append(".");
            throw new LoadingException(sb6.toString(), null);
        } finally {
            if (jLongValue == 0) {
                n.remove();
            } else {
                n.set(l2);
            }
            Cursor cursor3 = alsVar2.a;
            if (cursor3 != null) {
                cursor3.close();
            }
            m.set(alsVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0173 A[Catch: all -> 0x00d8, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00d8, blocks: (B:4:0x0006, B:58:0x00cd, B:60:0x00d3, B:68:0x0101, B:96:0x0165, B:100:0x0173, B:118:0x01d0, B:119:0x01d3, B:113:0x01c7, B:66:0x00de, B:121:0x01d5, B:5:0x0007, B:8:0x000d, B:9:0x0029, B:56:0x00ca, B:22:0x004c, B:43:0x008d, B:46:0x0090, B:53:0x00a8, B:57:0x00cc, B:55:0x00aa), top: B:131:0x0006, inners: #0, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c A[Catch: all -> 0x003a, TryCatch #5 {, blocks: (B:10:0x002a, B:12:0x0036, B:50:0x00a5, B:17:0x003f, B:19:0x0045, B:21:0x004b, B:26:0x0052, B:28:0x0056, B:32:0x0060, B:34:0x0068, B:37:0x006f, B:41:0x0084, B:42:0x008c, B:40:0x0076, B:45:0x008f, B:48:0x0092, B:49:0x009c, B:18:0x0042), top: B:132:0x002a, inners: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x01c5 -> B:135:0x01ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x01c7 -> B:135:0x01ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(@NonNull Context context, @NonNull String str, boolean z) {
        Field declaredField;
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = h;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                k(classLoader);
                            } catch (LoadingException unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!g(context)) {
                                return 0;
                            }
                            if (!j) {
                                Boolean bool2 = Boolean.TRUE;
                                if (bool2.equals(null)) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    try {
                                        int iH = h(context, str, z, true);
                                        String str2 = i;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader classLoaderA = ksq.a();
                                            if (classLoaderA == null) {
                                                String str3 = i;
                                                ise.l(str3);
                                                classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                            }
                                            k(classLoaderA);
                                            declaredField.set(null, classLoaderA);
                                            h = bool2;
                                            return iH;
                                        }
                                        return iH;
                                    } catch (LoadingException unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        }
                        h = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return h(context, str, z, false);
                    } catch (LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                zzp zzpVarL = l(context);
                try {
                    if (zzpVarL != null) {
                        try {
                            int iZzi = zzpVarL.zzi();
                            if (iZzi >= 3) {
                                als alsVar = (als) m.get();
                                if (alsVar == null || (cursor = alsVar.a) == null) {
                                    Cursor cursor2 = (Cursor) ObjectWrapper.unwrap(zzpVarL.zzj(ObjectWrapper.wrap(context), str, z, ((Long) n.get()).longValue()));
                                    if (cursor2 != null) {
                                        try {
                                            if (cursor2.moveToFirst()) {
                                                int i2 = cursor2.getInt(0);
                                                cursor = (i2 <= 0 || !i(cursor2)) ? cursor2 : null;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                iZzf = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor = cursor2;
                                            String message2 = remoteException.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            return iZzf;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursor2;
                                            if (cursor == null) {
                                                throw th;
                                            }
                                            cursor.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor2 != null) {
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                }
                            } else if (iZzi == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzpVarL.zzh(ObjectWrapper.wrap(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzpVarL.zzf(ObjectWrapper.wrap(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    }
                    return iZzf;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            m94.a(context, th4);
            throw th4;
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(l)) {
            return true;
        }
        boolean z = false;
        if (l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != zoe.g() ? 0 : 268435456);
            if (com.google.android.gms.common.b.f().h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            l = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                j = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:92:0x0147 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int h(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                boolean z3 = true;
                Uri uriBuild = new Uri.Builder().scheme(DBDataCollection.CONTENT).authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) n.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z4 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                    if (matrixCursor != null) {
                        try {
                            if (matrixCursor.moveToFirst()) {
                                int i2 = matrixCursor.getInt(0);
                                if (i2 > 0) {
                                    synchronized (DynamiteModule.class) {
                                        try {
                                            i = matrixCursor.getString(2);
                                            int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                            if (columnIndex >= 0) {
                                                k = matrixCursor.getInt(columnIndex);
                                            }
                                            int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                            if (columnIndex2 >= 0) {
                                                if (matrixCursor.getInt(columnIndex2) == 0) {
                                                    z3 = false;
                                                }
                                                j = z3;
                                                z4 = z3;
                                            }
                                        } finally {
                                        }
                                    }
                                    if (i(matrixCursor)) {
                                        matrixCursor = null;
                                    }
                                }
                                if (z2 && z4) {
                                    throw new LoadingException("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                                }
                                if (matrixCursor != null) {
                                    matrixCursor.close();
                                }
                                return i2;
                            }
                        } catch (Exception e2) {
                            exc = e2;
                        }
                    }
                    Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                    throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
                }
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                } catch (RemoteException unused) {
                } catch (Throwable th2) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    throw th2;
                }
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        int columnCount = cursorQuery.getColumnCount();
                        matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                        for (int i3 = 0; i3 < count; i3++) {
                            if (!cursorQuery.moveToPosition(i3)) {
                                throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                            }
                            Object[] objArr4 = new Object[columnCount];
                            for (int i4 = 0; i4 < columnCount; i4++) {
                                int type = cursorQuery.getType(i4);
                                if (type == 0) {
                                    objArr4[i4] = null;
                                } else if (type == 1) {
                                    objArr4[i4] = Long.valueOf(cursorQuery.getLong(i4));
                                } else if (type == 2) {
                                    objArr4[i4] = Double.valueOf(cursorQuery.getDouble(i4));
                                } else if (type == 3) {
                                    objArr4[i4] = cursorQuery.getString(i4);
                                } else {
                                    if (type != 4) {
                                        throw new RemoteException("Unknown column type");
                                    }
                                    objArr4[i4] = cursorQuery.getBlob(i4);
                                }
                            }
                            matrixCursor.addRow(objArr4);
                        }
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        if (matrixCursor != null) {
                        }
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
                    } finally {
                    }
                }
                contentProviderClientAcquireUnstableContentProviderClient.release();
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
        } catch (Throwable th4) {
            th = th4;
            if (cursor2 != null) {
            }
        }
        if (exc instanceof LoadingException) {
            throw exc;
        }
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
        sb.append("V2 version check failed: ");
        sb.append(message);
        throw new LoadingException(sb.toString(), exc, objArr == true ? 1 : 0);
    }

    public static boolean i(Cursor cursor) {
        als alsVar = (als) m.get();
        if (alsVar == null || alsVar.a != null) {
            return false;
        }
        alsVar.a = cursor;
        return true;
    }

    public static DynamiteModule j(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    public static void k(ClassLoader classLoader) throws LoadingException {
        zzq zzqVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
            }
            s = zzqVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2, bArr);
        }
    }

    public static zzp l(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = r;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
                }
                if (zzpVar != null) {
                    r = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    @NonNull
    public Context b() {
        return this.a;
    }

    @NonNull
    public IBinder d(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }
}
