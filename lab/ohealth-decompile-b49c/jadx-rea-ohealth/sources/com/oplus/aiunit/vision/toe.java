package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.do2;
import com.oplus.aiunit.vision.x74;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public class toe {
    public static final toe c = e();
    public final boolean a;
    public final Constructor<MethodHandles.Lookup> b;

    public static final class a extends toe {

        /* renamed from: com.oplus.aiunit.vision.toe$a$a, reason: collision with other inner class name */
        public static final class ExecutorC0564a implements Executor {
            public final Handler i = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.i.post(runnable);
            }
        }

        public a() {
            super(true);
        }

        @Override // com.oplus.aiunit.vision.toe
        public Executor b() {
            return new ExecutorC0564a();
        }

        @Override // com.oplus.aiunit.vision.toe
        public Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            return super.g(method, cls, obj, objArr);
        }
    }

    public toe(boolean z) throws NoSuchMethodException, SecurityException {
        this.a = z;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z) {
            try {
                declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.b = declaredConstructor;
    }

    public static toe e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new toe(true);
    }

    public static toe f() {
        return c;
    }

    public List<? extends do2.a> a(Executor executor) {
        lc5 lc5Var = new lc5(executor);
        return this.a ? Arrays.asList(zk3.a, lc5Var) : Collections.singletonList(lc5Var);
    }

    public Executor b() {
        return null;
    }

    public List<? extends x74.a> c() {
        return this.a ? Collections.singletonList(gpd.a) : Collections.EMPTY_LIST;
    }

    public int d() {
        return this.a ? 1 : 0;
    }

    public Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.b;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public boolean h(Method method) {
        return this.a && method.isDefault();
    }
}
