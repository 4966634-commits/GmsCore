package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes9.dex */
public class d3b {
    public static Context a;
    public static ThreadPoolExecutor b;
    public static boolean c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RouteType.values().length];
            a = iArr;
            try {
                iArr[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static synchronized void a(String str, IRouteGroup iRouteGroup) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        try {
            if (gso.a.containsKey(str)) {
                gso.a.get(str).getConstructor(null).newInstance(null).loadInto(gso.b);
                gso.a.remove(str);
            }
            if (iRouteGroup != null) {
                iRouteGroup.loadInto(gso.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Postcard b(String str) {
        RouteMeta routeMeta = gso.d.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    public static synchronized void c(Postcard postcard) {
        try {
            if (postcard == null) {
                throw new NoRouteFoundException("ARouter::No postcard!");
            }
            RouteMeta routeMeta = gso.b.get(postcard.getPath());
            if (routeMeta != null) {
                postcard.setDestination(routeMeta.getDestination());
                postcard.setType(routeMeta.getType());
                postcard.setPriority(routeMeta.getPriority());
                postcard.setExtra(routeMeta.getExtra());
                Uri uri = postcard.getUri();
                if (uri != null) {
                    Map<String, String> mapC = t8n.c(uri);
                    Map<String, Integer> paramsType = routeMeta.getParamsType();
                    if (c9b.b(paramsType)) {
                        for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                            k(postcard, entry.getValue(), entry.getKey(), mapC.get(entry.getKey()));
                        }
                        postcard.getExtras().putStringArray("wmHzgD4lOj5o4241", (String[]) paramsType.keySet().toArray(new String[0]));
                    }
                    postcard.withString("NTeRQWvye18AkPd6G", uri.toString());
                }
                int i = a.a[routeMeta.getType().ordinal()];
                if (i == 1) {
                    Class<?> destination = routeMeta.getDestination();
                    IProvider iProvider = gso.c.get(destination);
                    if (iProvider == null) {
                        try {
                            iProvider = (IProvider) destination.getConstructor(null).newInstance(null);
                            iProvider.init(a);
                            gso.c.put(destination, iProvider);
                        } catch (Exception e) {
                            u1.c.error(ILogger.defaultTag, "Init provider failed!", e);
                            throw new HandlerException("Init provider failed!");
                        }
                    }
                    postcard.setProvider(iProvider);
                    postcard.greenChannel();
                } else if (i == 2) {
                    postcard.greenChannel();
                }
            } else {
                if (!gso.a.containsKey(postcard.getGroup())) {
                    throw new NoRouteFoundException("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
                }
                try {
                    if (u1.b()) {
                        u1.c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    a(postcard.getGroup(), null);
                    if (u1.b()) {
                        u1.c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    c(postcard);
                } catch (Exception e2) {
                    throw new HandlerException("ARouter::Fatal exception when loading group meta. [" + e2.getMessage() + "]");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void d(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        Set<String> setA;
        try {
            a = context;
            b = threadPoolExecutor;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                e();
                if (c) {
                    u1.c.info(ILogger.defaultTag, "Load router map by arouter-auto-register plugin.");
                } else {
                    if (u1.b() || g4e.b(context)) {
                        u1.c.info(ILogger.defaultTag, "Run with debug mode or new install, rebuild router map.");
                        setA = l73.a(a, "com.alibaba.android.arouter.routes");
                        if (!setA.isEmpty()) {
                            context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putStringSet("ROUTER_MAP", setA).apply();
                        }
                        g4e.c(context);
                    } else {
                        u1.c.info(ILogger.defaultTag, "Load router map from cache.");
                        setA = new HashSet<>(context.getSharedPreferences("SP_AROUTER_CACHE", 0).getStringSet("ROUTER_MAP", new HashSet()));
                    }
                    u1.c.info(ILogger.defaultTag, "Find router map finished, map size = " + setA.size() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                    jCurrentTimeMillis = System.currentTimeMillis();
                    for (String str : setA) {
                        if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                            ((IRouteRoot) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(gso.a);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                            ((IInterceptorGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(gso.e);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                            ((IProviderGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(gso.d);
                        }
                    }
                }
                u1.c.info(ILogger.defaultTag, "Load root element finished, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                if (gso.a.size() == 0) {
                    u1.c.error(ILogger.defaultTag, "No mapping files were found, check your configuration please!");
                }
                if (u1.b()) {
                    u1.c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(gso.a.size()), Integer.valueOf(gso.e.size()), Integer.valueOf(gso.d.size())));
                }
            } catch (Exception e) {
                throw new HandlerException("ARouter::ARouter init logistics center exception! [" + e.getMessage() + "]");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void e() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        c = false;
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$sunshine");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$band");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_app_store_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$interconnection");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$music_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$cardiovascular");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$cervical_vertebra");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$wearableservice_overseas");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$deviceota_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Interceptors$$app");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$step");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$relax");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$lib_photo");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$account_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_settings_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$sleep");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_settings_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$commonsync");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_main");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_data_sync");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$lib_photo");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$menstrual_period_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$stress");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$home_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_main");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$account_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_data_sync");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$walletmain");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$sport_cast");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$recommend");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$step");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$heartrate");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_notification_impl2");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$health_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$operation");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_pair");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$hrv");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_manager_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$daily");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$music_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$hrv");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$sport_cast");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$health_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$recommend");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_pair");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$app");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_manager_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$walletmain");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$app");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$telecom");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$telecom");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$watchface");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$device_app_store_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$recordfilemanager_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$home_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$deviceota_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$sport_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$data_migration");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$cardiovascular");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$band");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$commonsync");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$contactsync");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$wearableservice_overseas");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$firebase_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$settings");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$cervical_vertebra");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$operation");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$blood_oxygen");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$recordfilemanager_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$sleep");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$sport_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$firebase_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$watchface");
        g("com.alibaba.android.arouter.routes.ARouter$$Interceptors$$lib_base");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$settings");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$wrist_temperature");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$menstrual_period_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$interconnection");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$device_notification_impl2");
        g("com.alibaba.android.arouter.routes.ARouter$$Interceptors$$watchface");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$calendar_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Providers$$calendar_impl");
        g("com.alibaba.android.arouter.routes.ARouter$$Root$$contactsync");
    }

    public static void f() {
        if (c) {
            return;
        }
        c = true;
    }

    public static void g(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (t8n.b(str)) {
            return;
        }
        try {
            Object objNewInstance = Class.forName(str).getConstructor(null).newInstance(null);
            if (objNewInstance instanceof IRouteRoot) {
                j((IRouteRoot) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IProviderGroup) {
                i((IProviderGroup) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IInterceptorGroup) {
                h((IInterceptorGroup) objNewInstance);
                return;
            }
            u1.c.info(ILogger.defaultTag, "register failed, class name: " + str + " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
        } catch (Exception e) {
            u1.c.error(ILogger.defaultTag, "register class error:" + str, e);
        }
    }

    public static void h(IInterceptorGroup iInterceptorGroup) {
        f();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(gso.e);
        }
    }

    public static void i(IProviderGroup iProviderGroup) {
        f();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(gso.d);
        }
    }

    public static void j(IRouteRoot iRouteRoot) {
        f();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(gso.a);
        }
    }

    public static void k(Postcard postcard, Integer num, String str, String str2) {
        if (t8n.b(str) || t8n.b(str2)) {
            return;
        }
        try {
            if (num == null) {
                postcard.withString(str, str2);
                return;
            }
            if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                postcard.withBoolean(str, Boolean.parseBoolean(str2));
                return;
            }
            if (num.intValue() == TypeKind.BYTE.ordinal()) {
                postcard.withByte(str, Byte.parseByte(str2));
                return;
            }
            if (num.intValue() == TypeKind.SHORT.ordinal()) {
                postcard.withShort(str, Short.parseShort(str2));
                return;
            }
            if (num.intValue() == TypeKind.INT.ordinal()) {
                postcard.withInt(str, Integer.parseInt(str2));
                return;
            }
            if (num.intValue() == TypeKind.LONG.ordinal()) {
                postcard.withLong(str, Long.parseLong(str2));
                return;
            }
            if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                postcard.withFloat(str, Float.parseFloat(str2));
                return;
            }
            if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                postcard.withDouble(str, Double.parseDouble(str2));
                return;
            }
            if (num.intValue() == TypeKind.STRING.ordinal()) {
                postcard.withString(str, str2);
            } else {
                if (num.intValue() == TypeKind.PARCELABLE.ordinal()) {
                    return;
                }
                if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                    postcard.withString(str, str2);
                } else {
                    postcard.withString(str, str2);
                }
            }
        } catch (Throwable th) {
            u1.c.warning(ILogger.defaultTag, "LogisticsCenter setValue failed! " + th.getMessage());
        }
    }
}
