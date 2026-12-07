package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.ActivityCompat;
import android.widget.Toast;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes9.dex */
public final class j2q {
    public static ILogger a = new pd5(ILogger.defaultTag);
    public static volatile boolean b = false;
    public static volatile boolean c = false;
    public static volatile boolean d = false;
    public static volatile j2q e = null;
    public static volatile boolean f = false;
    public static volatile ThreadPoolExecutor g = he5.h();
    public static Handler h;
    public static Context i;
    public static InterceptorService j;

    public class a implements Runnable {
        public final /* synthetic */ Postcard i;

        public a(Postcard postcard) {
            this.i = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(j2q.i, "There's no route matched!\n Path = [" + this.i.getPath() + "]\n Group = [" + this.i.getGroup() + "]", 1).show();
        }
    }

    public class b implements InterceptorCallback {
        public final /* synthetic */ int a;
        public final /* synthetic */ NavigationCallback b;
        public final /* synthetic */ Postcard c;

        public b(int i, NavigationCallback navigationCallback, Postcard postcard) {
            this.a = i;
            this.b = navigationCallback;
            this.c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            j2q.this.a(postcard, this.a, this.b);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            NavigationCallback navigationCallback = this.b;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.c);
            }
            j2q.a.info(ILogger.defaultTag, "Navigation failed, termination by interceptor : " + th.getMessage());
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ Context j;
        public final /* synthetic */ Intent k;
        public final /* synthetic */ Postcard l;
        public final /* synthetic */ NavigationCallback m;

        public c(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.i = i;
            this.j = context;
            this.k = intent;
            this.l = postcard;
            this.m = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            j2q.this.p(this.i, this.j, this.k, this.l, this.m);
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RouteType.values().length];
            a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static void e() {
        j = (InterceptorService) u1.c().a("/arouter/service/interceptor").navigation();
    }

    public static boolean h() {
        return c;
    }

    public static j2q j() {
        if (!f) {
            throw new InitException("ARouterCore::Init::Invoke init(context) first!");
        }
        if (e == null) {
            synchronized (j2q.class) {
                try {
                    if (e == null) {
                        e = new j2q();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public static synchronized boolean k(Application application) {
        i = application;
        d3b.d(application, g);
        a.info(ILogger.defaultTag, "ARouter init success!");
        f = true;
        h = new Handler(Looper.getMainLooper());
        return true;
    }

    public static void l(Object obj) {
        AutowiredService autowiredService = (AutowiredService) u1.c().a("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    public final Object a(Postcard postcard, int i2, NavigationCallback navigationCallback) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Context context = postcard.getContext();
        int i3 = d.a[postcard.getType().ordinal()];
        if (i3 == 1) {
            Intent intent = new Intent(context, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (flags != 0) {
                intent.setFlags(flags);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            String action = postcard.getAction();
            if (!t8n.b(action)) {
                intent.setAction(action);
            }
            o(new c(i2, context, intent, postcard, navigationCallback));
            return null;
        }
        if (i3 == 2) {
            return postcard.getProvider();
        }
        if (i3 == 3 || i3 == 4 || i3 == 5) {
            try {
                Object objNewInstance = postcard.getDestination().getConstructor(null).newInstance(null);
                if (objNewInstance instanceof Fragment) {
                    ((Fragment) objNewInstance).setArguments(postcard.getExtras());
                    return objNewInstance;
                }
                if (objNewInstance instanceof android.support.v4.app.Fragment) {
                    ((android.support.v4.app.Fragment) objNewInstance).setArguments(postcard.getExtras());
                }
                return objNewInstance;
            } catch (Exception e2) {
                a.error(ILogger.defaultTag, "Fetch fragment instance error, " + t8n.a(e2.getStackTrace()));
            }
        }
        return null;
    }

    public Postcard f(String str) {
        if (t8n.b(str)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) u1.c().g(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return g(str, i(str), Boolean.TRUE);
    }

    public Postcard g(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (t8n.b(str) || t8n.b(str2)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) u1.c().g(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    public final String i(String str) {
        if (t8n.b(str) || !str.startsWith("/")) {
            throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String strSubstring = str.substring(1, str.indexOf("/", 1));
            if (t8n.b(strSubstring)) {
                throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
            }
            return strSubstring;
        } catch (Exception e2) {
            a.warning(ILogger.defaultTag, "Failed to extract default group! " + e2.getMessage());
            return null;
        }
    }

    public Object m(Context context, Postcard postcard, int i2, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) u1.c().g(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        postcard.setContext(context == null ? i : context);
        try {
            d3b.c(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (postcard.isGreenChannel()) {
                return a(postcard, i2, navigationCallback);
            }
            j.doInterceptions(postcard, new b(i2, navigationCallback, postcard));
            return null;
        } catch (NoRouteFoundException e2) {
            a.warning(ILogger.defaultTag, e2.getMessage());
            if (h()) {
                o(new a(postcard));
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) u1.c().g(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    public <T> T n(Class<? extends T> cls) {
        try {
            Postcard postcardB = d3b.b(cls.getName());
            if (postcardB == null) {
                postcardB = d3b.b(cls.getSimpleName());
            }
            if (postcardB == null) {
                return null;
            }
            postcardB.setContext(i);
            d3b.c(postcardB);
            return (T) postcardB.getProvider();
        } catch (NoRouteFoundException e2) {
            a.warning(ILogger.defaultTag, e2.getMessage());
            return null;
        }
    }

    public final void o(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            h.post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void p(int i2, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i2 < 0) {
            ActivityCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i2, postcard.getOptionsBundle());
        } else {
            a.warning(ILogger.defaultTag, "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (-1 != postcard.getEnterAnim() && -1 != postcard.getExitAnim() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }
}
