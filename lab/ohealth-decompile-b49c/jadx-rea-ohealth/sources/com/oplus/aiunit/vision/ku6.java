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
import com.alibaba.fastjson.asm.Opcodes;
import com.oplus.anim.parser.moshi.JsonReader;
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
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes7.dex */
public class ku6 {
    public static final Map<String, wt6<et6>> a = new HashMap();
    public static final Set<xt6> b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};

    public static boolean A(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static Boolean B(y22 y22Var) {
        try {
            y22 y22VarPeek = y22Var.peek();
            for (byte b2 : c) {
                if (y22VarPeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            y22VarPeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            p2b.b("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static void C(boolean z) {
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < arrayList.size(); i++) {
            ((xt6) arrayList.get(i)).a(z);
        }
    }

    public static String D(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(A(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static /* synthetic */ void a(String str, AtomicBoolean atomicBoolean, et6 et6Var) {
        Map<String, wt6<et6>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            C(true);
        }
    }

    public static /* synthetic */ ut6 b(et6 et6Var) {
        return new ut6(et6Var);
    }

    public static /* synthetic */ void c(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map<String, wt6<et6>> map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            C(true);
        }
    }

    public static /* synthetic */ ut6 e(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return v(context, i, str);
    }

    public static /* synthetic */ ut6 g(Context context, String str, String str2) {
        ut6<et6> ut6VarC = ima.d(context).c(context, str, str2);
        if (str2 != null && ut6VarC.b() != null) {
            cu6.b().c(str2, ut6VarC.b());
        }
        return ut6VarC;
    }

    public static wt6<et6> h(@Nullable final String str, Callable<ut6<et6>> callable) {
        final et6 et6VarA = str == null ? null : cu6.b().a(str);
        if (et6VarA != null) {
            return new wt6<>(new Callable() { // from class: com.oplus.aiunit.vision.hu6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ku6.b(et6VarA);
                }
            });
        }
        if (str != null) {
            Map<String, wt6<et6>> map = a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        wt6<et6> wt6Var = new wt6<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            wt6Var.d(new st6() { // from class: com.oplus.aiunit.vision.iu6
                @Override // com.oplus.aiunit.vision.st6
                public final void onResult(Object obj) {
                    ku6.a(str, atomicBoolean, (et6) obj);
                }
            });
            wt6Var.c(new st6() { // from class: com.oplus.aiunit.vision.ju6
                @Override // com.oplus.aiunit.vision.st6
                public final void onResult(Object obj) {
                    ku6.c(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, wt6<et6>> map2 = a;
                map2.put(str, wt6Var);
                if (map2.size() == 1) {
                    C(false);
                }
            }
        }
        return wt6Var;
    }

    @Nullable
    public static ou6 i(et6 et6Var, String str) {
        for (ou6 ou6Var : et6Var.j().values()) {
            if (ou6Var.b().equals(str)) {
                return ou6Var;
            }
        }
        return null;
    }

    public static wt6<et6> j(Context context, String str) {
        return k(context, str, "asset_" + str);
    }

    public static wt6<et6> k(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return h(str2, new Callable() { // from class: com.oplus.aiunit.vision.gu6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ku6.m(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    public static ut6<et6> l(Context context, String str) {
        return m(context, str, "asset_" + str);
    }

    @WorkerThread
    public static ut6<et6> m(Context context, String str, @Nullable String str2) {
        try {
            if (!fao.n(str, ".zip") && !fao.n(str, ".lottie")) {
                return o(context.getAssets().open(str), str2);
            }
            return y(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new ut6<>((Throwable) e);
        }
    }

    public static wt6<et6> n(final InputStream inputStream, @Nullable final String str) {
        return h(str, new Callable() { // from class: com.oplus.aiunit.vision.du6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ku6.o(inputStream, str);
            }
        });
    }

    @WorkerThread
    public static ut6<et6> o(InputStream inputStream, @Nullable String str) {
        return p(inputStream, str, true);
    }

    @WorkerThread
    public static ut6<et6> p(InputStream inputStream, @Nullable String str, boolean z) throws IOException {
        try {
            return q(JsonReader.m0(xed.d(xed.l(inputStream))), str);
        } finally {
            if (z) {
                fao.c(inputStream);
            }
        }
    }

    @WorkerThread
    public static ut6<et6> q(JsonReader jsonReader, @Nullable String str) {
        return r(jsonReader, str, true);
    }

    public static ut6<et6> r(JsonReader jsonReader, @Nullable String str, boolean z) throws IOException {
        try {
            try {
                et6 et6VarA = lu6.a(jsonReader);
                if (str != null) {
                    cu6.b().c(str, et6VarA);
                }
                ut6<et6> ut6Var = new ut6<>(et6VarA);
                if (z) {
                    fao.c(jsonReader);
                }
                return ut6Var;
            } catch (Exception e) {
                ut6<et6> ut6Var2 = new ut6<>(e);
                if (z) {
                    fao.c(jsonReader);
                }
                return ut6Var2;
            }
        } catch (Throwable th) {
            if (z) {
                fao.c(jsonReader);
            }
            throw th;
        }
    }

    public static wt6<et6> s(Context context, @RawRes int i) {
        return t(context, i, D(context, i));
    }

    public static wt6<et6> t(Context context, @RawRes final int i, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return h(str, new Callable() { // from class: com.oplus.aiunit.vision.fu6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ku6.e(weakReference, applicationContext, i, str);
            }
        });
    }

    @WorkerThread
    public static ut6<et6> u(Context context, @RawRes int i) {
        return v(context, i, D(context, i));
    }

    @WorkerThread
    public static ut6<et6> v(Context context, @RawRes int i, @Nullable String str) {
        try {
            y22 y22VarD = xed.d(xed.l(context.getResources().openRawResource(i)));
            return B(y22VarD).booleanValue() ? y(context, new ZipInputStream(y22VarD.j0()), str) : o(y22VarD.j0(), str);
        } catch (Resources.NotFoundException e) {
            return new ut6<>((Throwable) e);
        }
    }

    public static wt6<et6> w(Context context, String str) {
        return x(context, str, "url_" + str);
    }

    public static wt6<et6> x(final Context context, final String str, @Nullable final String str2) {
        return h(str2, new Callable() { // from class: com.oplus.aiunit.vision.eu6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ku6.g(context, str, str2);
            }
        });
    }

    @WorkerThread
    public static ut6<et6> y(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        try {
            return z(context, zipInputStream, str);
        } finally {
            fao.c(zipInputStream);
        }
    }

    @WorkerThread
    public static ut6<et6> z(Context context, ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            et6 et6VarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    et6VarB = r(JsonReader.m0(xed.d(xed.l(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th) {
                        p2b.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                    }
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
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            p2b.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile);
                        fileOutputStream2.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (et6VarB == null) {
                return new ut6<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                ou6 ou6VarI = i(et6VarB, (String) entry.getKey());
                if (ou6VarI != null) {
                    ou6VarI.f(fao.m((Bitmap) entry.getValue(), ou6VarI.e(), ou6VarI.c()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (o38 o38Var : et6VarB.g().values()) {
                    if (o38Var.a().equals(entry2.getKey())) {
                        o38Var.e((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    p2b.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, ou6>> it = et6VarB.j().entrySet().iterator();
                while (it.hasNext()) {
                    ou6 value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strB = value.b();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = Opcodes.IF_ICMPNE;
                    if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                            value.f(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e) {
                            p2b.d("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, ou6> entry3 : et6VarB.j().entrySet()) {
                if (entry3.getValue().a() == null) {
                    return new ut6<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().b()));
                }
            }
            if (str != null) {
                cu6.b().c(str, et6VarB);
            }
            return new ut6<>(et6VarB);
        } catch (IOException e2) {
            return new ut6<>((Throwable) e2);
        }
    }
}
