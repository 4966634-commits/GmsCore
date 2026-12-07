package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/qim;", "", "<init>", "()V", "", "key", "def", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "clazz", "Ljava/lang/Class;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Class;", "Ljava/lang/Class;", "sClassSystemProperties", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class qim {

    /* renamed from: a, reason: from kotlin metadata */
    public static Class<?> sClassSystemProperties;
    public static final qim b;

    static {
        qim qimVar = new qim();
        b = qimVar;
        sClassSystemProperties = qimVar.a("android.os.SystemProperties");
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
            b2bVar.h("SystemPropertyReflect", message, e, new Object[0]);
            return null;
        }
    }

    @NotNull
    public final String b(@NotNull String key, @NotNull String def) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(def, "def");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return def;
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
                b2bVar.h("SystemPropertyReflect", message, th, new Object[0]);
                return def;
            }
        }
        Object objInvoke = cls.getMethod("get", String.class, String.class).invoke(null, key, def);
        if (objInvoke != null) {
            return (String) objInvoke;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }
}
