package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.mspsdk.exception.MspUnHandledException;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.iu9;
import com.oplus.aiunit.vision.ok3;
import com.opos.process.bridge.client.BaseServiceClient;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes9.dex */
public class a {
    public final ConcurrentHashMap<Long, CountDownLatch> a;
    public final Map<Object, d> b;
    public final Object c;

    public static class b {
        public static final a a = new a();
    }

    public static a b() {
        return b.a;
    }

    public ConcurrentHashMap<Long, CountDownLatch> a() {
        return this.a;
    }

    public <T> T c(Class<T> cls, Parcelable parcelable, Bundle bundle) {
        return (T) f(cls, null, parcelable, bundle);
    }

    public <T> T d(T t, com.heytap.mspsdk.event.b bVar) {
        return (T) e(t, null, bVar, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object obj, Class<T> cls, com.heytap.mspsdk.event.b bVar, Parcelable parcelable, Bundle bundle) {
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        d dVar;
        a aVar;
        if (obj == null && cls == 0) {
            throw new RuntimeException("The instance of 'target' and 'class' is null");
        }
        try {
            if (cls != 0) {
                aVar = this;
                cls2 = cls;
                dVar = new d(aVar, cls2, parcelable, bundle, bVar);
                cls4 = cls2;
                cls3 = cls4;
            } else {
                cls2 = cls;
                cls3 = obj.getClass();
                Class<?>[] interfaces = obj.getClass().getInterfaces();
                if (interfaces == null || interfaces.length <= 0) {
                    throw new RuntimeException("The instance of 'target' doesn't implement an interface, please add 'makeInterface=true' at your moudle's BridgeTarget annotation");
                }
                MspLog.iIgnore("ApiProxy", "interfaces length " + interfaces.length);
                int length = interfaces.length;
                for (int i = 0; i < length; i++) {
                    MspLog.iIgnore("ApiProxy", "interfaces clazz name is " + interfaces[i].getSimpleName());
                }
                cls4 = interfaces[0];
                dVar = new d(this, obj, parcelable, bundle, bVar);
                aVar = this;
            }
            T t = (T) Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls4}, dVar);
            if (cls2 != null) {
                aVar.b.put(t, dVar);
            }
            return t;
        } catch (Throwable th) {
            throw new MspUnHandledException(th);
        }
    }

    public final <T> T f(Class<T> cls, com.heytap.mspsdk.event.b bVar, Parcelable parcelable, Bundle bundle) {
        return (T) e(null, cls, bVar, parcelable, bundle);
    }

    public Object g() {
        return this.c;
    }

    public void h(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof BaseServiceClient) {
                ((BaseServiceClient) obj).destroyClient();
                return;
            }
            if (obj instanceof ok3) {
                ((ok3) obj).p();
                return;
            }
            d dVarRemove = this.b.remove(obj);
            if (dVarRemove != null) {
                iu9 iu9VarA = dVarRemove.a();
                if (iu9VarA instanceof ok3) {
                    ((ok3) iu9VarA).p();
                }
            }
        } catch (Throwable th) {
            MspLog.w("ApiProxy", th.getMessage());
        }
    }

    public a() {
        this.a = new ConcurrentHashMap<>();
        this.b = Collections.synchronizedMap(new WeakHashMap());
        this.c = new Object();
    }
}
