package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.fastjson.asm.Opcodes;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes9.dex */
public class j4b {
    public static final Map<String, t5b<x3b>> a = new HashMap();
    public static final Set<u5b> b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static t5b<x3b> A(Context context, @RawRes final int i, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return k(str, new Callable() { // from class: com.oplus.aiunit.vision.g4b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.a(weakReference, applicationContext, i, str);
            }
        }, null);
    }

    @WorkerThread
    public static q5b<x3b> B(Context context, @RawRes int i) {
        return C(context, i, P(context, i));
    }

    @WorkerThread
    public static q5b<x3b> C(Context context, @RawRes int i, @Nullable String str) {
        x3b x3bVarB = str == null ? null : y3b.c().b(str);
        if (x3bVarB != null) {
            return new q5b<>(x3bVarB);
        }
        try {
            y22 y22VarD = xed.d(xed.l(context.getResources().openRawResource(i)));
            if (M(y22VarD).booleanValue()) {
                return H(context, new ZipInputStream(y22VarD.j0()), str);
            }
            if (!K(y22VarD).booleanValue()) {
                return s(y22VarD.j0(), str);
            }
            try {
                return s(new GZIPInputStream(y22VarD.j0()), str);
            } catch (IOException e) {
                return new q5b<>((Throwable) e);
            }
        } catch (Resources.NotFoundException e2) {
            return new q5b<>((Throwable) e2);
        }
    }

    public static t5b<x3b> D(Context context, String str) {
        return E(context, str, "url_" + str);
    }

    public static t5b<x3b> E(final Context context, final String str, @Nullable final String str2) {
        return k(str2, new Callable() { // from class: com.oplus.aiunit.vision.z3b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.b(context, str, str2);
            }
        }, null);
    }

    public static t5b<x3b> F(final Context context, final ZipInputStream zipInputStream, @Nullable final String str) {
        return k(str, new Callable() { // from class: com.oplus.aiunit.vision.e4b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.H(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: com.oplus.aiunit.vision.f4b
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                t9o.c(zipInputStream);
            }
        });
    }

    public static t5b<x3b> G(ZipInputStream zipInputStream, @Nullable String str) {
        return F(null, zipInputStream, str);
    }

    @WorkerThread
    public static q5b<x3b> H(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str) {
        return I(context, zipInputStream, str, true);
    }

    @WorkerThread
    public static q5b<x3b> I(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str, boolean z) throws IOException {
        try {
            return J(context, zipInputStream, str);
        } finally {
            if (z) {
                t9o.c(zipInputStream);
            }
        }
    }

    @WorkerThread
    public static q5b<x3b> J(Context context, ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        x3b x3bVarB;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            x3bVarB = null;
        } else {
            try {
                x3bVarB = y3b.c().b(str);
            } catch (IOException e) {
                return new q5b<>((Throwable) e);
            }
        }
        if (x3bVarB != null) {
            return new q5b<>(x3bVarB);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        x3b x3bVarB2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                x3bVarB2 = w(JsonReader.m0(xed.d(xed.l(zipInputStream))), null, false).b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                File file = new File(context.getCacheDir(), str2);
                new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    t2b.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    t2b.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (x3bVarB2 == null) {
            return new q5b<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            j5b j5bVarM = m(x3bVarB2, (String) entry.getKey());
            if (j5bVarM != null) {
                j5bVarM.g(t9o.m((Bitmap) entry.getValue(), j5bVarM.f(), j5bVarM.d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (p38 p38Var : x3bVarB2.g().values()) {
                if (p38Var.a().equals(entry2.getKey())) {
                    p38Var.e((Typeface) entry2.getValue());
                    z = true;
                }
            }
            if (!z) {
                t2b.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, j5b>> it = x3bVarB2.j().entrySet().iterator();
            while (it.hasNext()) {
                j5b value = it.next().getValue();
                if (value == null) {
                    return null;
                }
                String strC = value.c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = Opcodes.IF_ICMPNE;
                if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                        value.g(t9o.m(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), value.f(), value.d()));
                    } catch (IllegalArgumentException e2) {
                        t2b.d("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            y3b.c().d(str, x3bVarB2);
        }
        return new q5b<>(x3bVarB2);
    }

    public static Boolean K(y22 y22Var) {
        return N(y22Var, d);
    }

    public static boolean L(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static Boolean M(y22 y22Var) {
        return N(y22Var, c);
    }

    public static Boolean N(y22 y22Var, byte[] bArr) {
        try {
            y22 y22VarPeek = y22Var.peek();
            for (byte b2 : bArr) {
                if (y22VarPeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            y22VarPeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            t2b.b("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static void O(boolean z) {
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < arrayList.size(); i++) {
            ((u5b) arrayList.get(i)).a(z);
        }
    }

    public static String P(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(L(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static /* synthetic */ q5b a(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return C(context, i, str);
    }

    public static /* synthetic */ q5b b(Context context, String str, String str2) {
        q5b<x3b> q5bVarC = vma.i(context).c(context, str, str2);
        if (str2 != null && q5bVarC.b() != null) {
            y3b.c().d(str2, q5bVarC.b());
        }
        return q5bVarC;
    }

    public static /* synthetic */ void e(String str, AtomicBoolean atomicBoolean, x3b x3bVar) {
        Map<String, t5b<x3b>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            O(true);
        }
    }

    public static /* synthetic */ void f(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map<String, t5b<x3b>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            O(true);
        }
    }

    public static t5b<x3b> k(@Nullable final String str, Callable<q5b<x3b>> callable, @Nullable Runnable runnable) {
        x3b x3bVarB = str == null ? null : y3b.c().b(str);
        t5b<x3b> t5bVar = x3bVarB != null ? new t5b<>(x3bVarB) : null;
        if (str != null) {
            Map<String, t5b<x3b>> map = a;
            if (map.containsKey(str)) {
                t5bVar = map.get(str);
            }
        }
        if (t5bVar != null) {
            if (runnable != null) {
                runnable.run();
            }
            return t5bVar;
        }
        t5b<x3b> t5bVar2 = new t5b<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            t5bVar2.d(new k5b() { // from class: com.oplus.aiunit.vision.h4b
                @Override // com.oplus.aiunit.vision.k5b
                public final void onResult(Object obj) {
                    j4b.e(str, atomicBoolean, (x3b) obj);
                }
            });
            t5bVar2.c(new k5b() { // from class: com.oplus.aiunit.vision.i4b
                @Override // com.oplus.aiunit.vision.k5b
                public final void onResult(Object obj) {
                    j4b.f(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, t5b<x3b>> map2 = a;
                map2.put(str, t5bVar2);
                if (map2.size() == 1) {
                    O(false);
                }
            }
        }
        return t5bVar2;
    }

    public static void l(Context context) {
        a.clear();
        y3b.c().a();
        arc arcVarH = vma.h(context);
        if (arcVarH != null) {
            arcVarH.a();
        }
    }

    @Nullable
    public static j5b m(x3b x3bVar, String str) {
        for (j5b j5bVar : x3bVar.j().values()) {
            if (j5bVar.c().equals(str)) {
                return j5bVar;
            }
        }
        return null;
    }

    public static t5b<x3b> n(Context context, String str) {
        return o(context, str, "asset_" + str);
    }

    public static t5b<x3b> o(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return k(str2, new Callable() { // from class: com.oplus.aiunit.vision.d4b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.q(applicationContext, str, str2);
            }
        }, null);
    }

    @WorkerThread
    public static q5b<x3b> p(Context context, String str) {
        return q(context, str, "asset_" + str);
    }

    @WorkerThread
    public static q5b<x3b> q(Context context, String str, @Nullable String str2) {
        x3b x3bVarB = str2 == null ? null : y3b.c().b(str2);
        if (x3bVarB != null) {
            return new q5b<>(x3bVarB);
        }
        try {
            y22 y22VarD = xed.d(xed.l(context.getAssets().open(str)));
            return M(y22VarD).booleanValue() ? H(context, new ZipInputStream(y22VarD.j0()), str2) : K(y22VarD).booleanValue() ? s(new GZIPInputStream(y22VarD.j0()), str2) : s(y22VarD.j0(), str2);
        } catch (IOException e) {
            return new q5b<>((Throwable) e);
        }
    }

    public static t5b<x3b> r(final InputStream inputStream, @Nullable final String str) {
        return k(str, new Callable() { // from class: com.oplus.aiunit.vision.a4b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.s(inputStream, str);
            }
        }, new Runnable() { // from class: com.oplus.aiunit.vision.b4b
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                t9o.c(inputStream);
            }
        });
    }

    @WorkerThread
    public static q5b<x3b> s(InputStream inputStream, @Nullable String str) {
        return t(inputStream, str, true);
    }

    @WorkerThread
    public static q5b<x3b> t(InputStream inputStream, @Nullable String str, boolean z) {
        return v(JsonReader.m0(xed.d(xed.l(inputStream))), str, z);
    }

    @WorkerThread
    public static q5b<x3b> u(JsonReader jsonReader, @Nullable String str) {
        return v(jsonReader, str, true);
    }

    @WorkerThread
    public static q5b<x3b> v(JsonReader jsonReader, @Nullable String str, boolean z) {
        return w(jsonReader, str, z);
    }

    public static q5b<x3b> w(JsonReader jsonReader, @Nullable String str, boolean z) throws IOException {
        x3b x3bVarB;
        try {
            if (str == null) {
                x3bVarB = null;
            } else {
                try {
                    x3bVarB = y3b.c().b(str);
                } catch (Exception e) {
                    q5b<x3b> q5bVar = new q5b<>(e);
                    if (z) {
                        t9o.c(jsonReader);
                    }
                    return q5bVar;
                }
            }
            if (x3bVarB != null) {
                q5b<x3b> q5bVar2 = new q5b<>(x3bVarB);
                if (z) {
                    t9o.c(jsonReader);
                }
                return q5bVar2;
            }
            x3b x3bVarA = k4b.a(jsonReader);
            if (str != null) {
                y3b.c().d(str, x3bVarA);
            }
            q5b<x3b> q5bVar3 = new q5b<>(x3bVarA);
            if (z) {
                t9o.c(jsonReader);
            }
            return q5bVar3;
        } catch (Throwable th) {
            if (z) {
                t9o.c(jsonReader);
            }
            throw th;
        }
    }

    public static t5b<x3b> x(final String str, @Nullable final String str2) {
        return k(str2, new Callable() { // from class: com.oplus.aiunit.vision.c4b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j4b.y(str, str2);
            }
        }, null);
    }

    @WorkerThread
    public static q5b<x3b> y(String str, @Nullable String str2) {
        return u(JsonReader.m0(xed.d(xed.l(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    public static t5b<x3b> z(Context context, @RawRes int i) {
        return A(context, i, P(context, i));
    }
}
