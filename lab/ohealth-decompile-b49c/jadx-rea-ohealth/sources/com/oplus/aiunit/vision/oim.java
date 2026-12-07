package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/oim;", "", "<init>", "()V", "", "key", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "defValue", "c", "(Ljava/lang/String;Z)Z", "clazz", "Ljava/lang/Class;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Class;", "Ljava/lang/Class;", "sClassSystemProperties", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class oim {

    /* renamed from: a, reason: from kotlin metadata */
    public static Class<?> sClassSystemProperties;
    public static final oim b;

    static {
        oim oimVar = new oim();
        b = oimVar;
        sClassSystemProperties = oimVar.a("android.os.SystemProperties");
    }

    public final Class<?> a(String clazz) {
        try {
            return Class.forName(clazz);
        } catch (ClassNotFoundException e) {
            b2b b2bVar = b2b.b;
            String message = e.getMessage();
            if (message == null) {
                message = "findClassError";
            }
            b2bVar.h("SysteProperty", message, e, new Object[0]);
            return null;
        }
    }

    @Nullable
    public final String b(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return null;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                b2b b2bVar = b2b.b;
                String message = th.getMessage();
                if (message == null) {
                    message = "getError";
                }
                b2bVar.h("SysteProperty", message, th, new Object[0]);
                return null;
            }
        }
        Object objInvoke = cls.getMethod("get", String.class).invoke(null, key);
        if (objInvoke != null) {
            return (String) objInvoke;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public final boolean c(@NotNull String key, boolean defValue) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return false;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                b2b b2bVar = b2b.b;
                String message = th.getMessage();
                if (message == null) {
                    message = "getBooleanError";
                }
                b2bVar.h("SysteProperty", message, th, new Object[0]);
                return false;
            }
        }
        Object objInvoke = cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, key, Boolean.valueOf(defValue));
        if (objInvoke != null) {
            return ((Boolean) objInvoke).booleanValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
