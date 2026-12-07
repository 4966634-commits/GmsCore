package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.oplus.aiunit.vision.c9b;
import com.oplus.aiunit.vision.d3b;
import com.oplus.aiunit.vision.gso;
import com.oplus.aiunit.vision.ht2;
import com.oplus.aiunit.vision.u1;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Route(path = "/arouter/service/interceptor")
/* loaded from: classes9.dex */
public class InterceptorServiceImpl implements InterceptorService {
    public static boolean i;
    public static final Object j = new Object();

    public class a implements Runnable {
        public final /* synthetic */ Postcard i;
        public final /* synthetic */ InterceptorCallback j;

        public a(Postcard postcard, InterceptorCallback interceptorCallback) {
            this.i = postcard;
            this.j = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            ht2 ht2Var = new ht2(gso.f.size());
            try {
                InterceptorServiceImpl.R(0, ht2Var, this.i);
                ht2Var.await(this.i.getTimeout(), TimeUnit.SECONDS);
                if (ht2Var.getCount() > 0) {
                    this.j.onInterrupt(new HandlerException("The interceptor processing timed out."));
                } else if (this.i.getTag() != null) {
                    this.j.onInterrupt((Throwable) this.i.getTag());
                } else {
                    this.j.onContinue(this.i);
                }
            } catch (Exception e) {
                this.j.onInterrupt(e);
            }
        }
    }

    public static class b implements InterceptorCallback {
        public final /* synthetic */ ht2 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Postcard c;

        public b(ht2 ht2Var, int i, Postcard postcard) {
            this.a = ht2Var;
            this.b = i;
            this.c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.a.countDown();
            InterceptorServiceImpl.R(this.b + 1, this.a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            Postcard postcard = this.c;
            if (th == null) {
                th = new HandlerException("No message.");
            }
            postcard.setTag(th);
            this.a.a();
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Context i;

        public c(Context context) {
            this.i = context;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if (c9b.b(gso.e)) {
                Iterator<Map.Entry<Integer, Class<? extends IInterceptor>>> it = gso.e.entrySet().iterator();
                while (it.hasNext()) {
                    Class<? extends IInterceptor> value = it.next().getValue();
                    try {
                        IInterceptor iInterceptorNewInstance = value.getConstructor(null).newInstance(null);
                        iInterceptorNewInstance.init(this.i);
                        gso.f.add(iInterceptorNewInstance);
                    } catch (Exception e) {
                        throw new HandlerException("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e.getMessage() + "]");
                    }
                }
                boolean unused = InterceptorServiceImpl.i = true;
                u1.c.info(ILogger.defaultTag, "ARouter interceptors init over.");
                synchronized (InterceptorServiceImpl.j) {
                    InterceptorServiceImpl.j.notifyAll();
                }
            }
        }
    }

    public static void R(int i2, ht2 ht2Var, Postcard postcard) {
        if (i2 < gso.f.size()) {
            gso.f.get(i2).process(postcard, new b(ht2Var, i2, postcard));
        }
    }

    public static void f4() {
        synchronized (j) {
            while (!i) {
                try {
                    j.wait(10000L);
                } catch (InterruptedException e) {
                    throw new HandlerException("ARouter::Interceptor init cost too much time error! reason = [" + e.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!c9b.b(gso.e)) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        f4();
        if (i) {
            d3b.b.execute(new a(postcard, interceptorCallback));
        } else {
            interceptorCallback.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        d3b.b.execute(new c(context));
    }
}
