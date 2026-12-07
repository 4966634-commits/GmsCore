package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0006J\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/xio;", "", "<init>", "()V", "", "e", "()Z", "Landroid/content/Context;", "context", "", "nativeLibDirPath", "", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "b", "nativeDirPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ldalvik/system/PathClassLoader;", "pathClassLoader", "c", "(Ldalvik/system/PathClassLoader;)Ljava/lang/Object;", "Z", "mInitOnce", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xio {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean mInitOnce;

    @NotNull
    public static final xio a = new xio();
    public static final int c = 8;

    public final void a(Context context, String nativeDirPath) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException, InvocationTargetException {
        ClassLoader classLoader = context.getClassLoader();
        Intrinsics.checkNotNull(classLoader, "null cannot be cast to non-null type dalvik.system.PathClassLoader");
        Object objC = c((PathClassLoader) classLoader);
        Field declaredField = objC != null ? objC.getClass().getDeclaredField("systemNativeLibraryDirectories") : null;
        Intrinsics.checkNotNull(declaredField, "null cannot be cast to non-null type java.lang.reflect.Field");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(objC);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<java.io.File>");
        List listAsMutableList = TypeIntrinsics.asMutableList(obj);
        listAsMutableList.add(new File(nativeDirPath));
        declaredField.set(objC, listAsMutableList);
        Field declaredField2 = objC.getClass().getDeclaredField("nativeLibraryDirectories");
        Intrinsics.checkNotNull(declaredField2, "null cannot be cast to non-null type java.lang.reflect.Field");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(objC);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.ArrayList<java.io.File>");
        ArrayList arrayList = (ArrayList) obj2;
        arrayList.add(new File(nativeDirPath));
        declaredField2.set(objC, arrayList);
        Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
        Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
        Field declaredField3 = objC.getClass().getDeclaredField("nativeLibraryPathElements");
        Intrinsics.checkNotNull(declaredField3, "null cannot be cast to non-null type java.lang.reflect.Field");
        declaredField3.setAccessible(true);
        Object obj3 = declaredField3.get(objC);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
        Object[] objArr = (Object[]) obj3;
        Object objNewInstance = Array.newInstance(cls, objArr.length + 1);
        if (constructor != null) {
            try {
                Array.set(objNewInstance, 0, constructor.newInstance(new File(nativeDirPath), Boolean.TRUE, null, null));
                int length = objArr.length + 1;
                for (int i = 1; i < length; i++) {
                    Array.set(objNewInstance, i, objArr[i - 1]);
                }
                declaredField3.set(objC, objNewInstance);
            } catch (IllegalArgumentException e) {
                Method declaredMethod = objC.getClass().getDeclaredMethod("makePathElements", List.class);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, arrayList);
                Field declaredField4 = objC.getClass().getDeclaredField("nativeLibraryPathElements");
                Intrinsics.checkNotNull(declaredField4, "null cannot be cast to non-null type java.lang.reflect.Field");
                declaredField4.setAccessible(true);
                declaredField4.set(objC, objInvoke);
                f2b.g("VideoSoLoadHelper", "createNativeDirAboveApi21 e1: " + e.getMessage());
            } catch (InstantiationException e2) {
                f2b.g("VideoSoLoadHelper", "createNativeDirAboveApi21 e2: " + e2.getMessage());
            } catch (InvocationTargetException e3) {
                f2b.g("VideoSoLoadHelper", "createNativeDirAboveApi21 e3: " + e3.getMessage());
            }
        }
        f2b.o("VideoSoLoadHelper", "createNativeDirAboveApi21: load " + nativeDirPath + " finish");
    }

    public final boolean b() {
        if (!e()) {
            hnp.a("VideoSoLoadHelper", "ensureVideoSoLoaded: loading video SO on demand");
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            String SO_DIR = trj.a;
            Intrinsics.checkNotNullExpressionValue(SO_DIR, "SO_DIR");
            d(contextA, SO_DIR);
        }
        return e();
    }

    public final Object c(PathClassLoader pathClassLoader) throws IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException {
        Field declaredField = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
        declaredField.setAccessible(true);
        return declaredField.get(pathClassLoader);
    }

    public final void d(@NotNull Context context, @NotNull String nativeLibDirPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nativeLibDirPath, "nativeLibDirPath");
        if (mInitOnce) {
            return;
        }
        try {
            a(context, nativeLibDirPath);
        } catch (Exception e) {
            f2b.g("VideoSoLoadHelper", "initNativeLibraryDirPath: " + e.getMessage());
        }
        try {
            System.loadLibrary("ffmpeg");
            System.loadLibrary("yuv");
            System.loadLibrary("videosdk");
            mInitOnce = true;
        } catch (Exception e2) {
            f2b.g("VideoSoLoadHelper", "loadLibrary: " + e2.getMessage());
        }
    }

    public final boolean e() {
        return mInitOnce;
    }
}
