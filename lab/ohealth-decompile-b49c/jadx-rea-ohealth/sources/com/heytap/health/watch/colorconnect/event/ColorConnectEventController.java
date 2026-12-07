package com.heytap.health.watch.colorconnect.event;

import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.vki;
import io.reactivex.rxjava3.disposables.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ColorConnectEventController {
    private static final String TAG = "ColorController";
    private static final String VOID = "void";
    private Map<Object, List<MethodBean>> mEventCallbacks;

    public static class Holder {
        private static final ColorConnectEventController INSTANCE = new ColorConnectEventController();

        private Holder() {
        }
    }

    public static /* synthetic */ void a(MethodBean methodBean, Object obj, Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            methodBean.getMethod().invoke(obj, watchFaceMessage);
        } catch (Exception unused) {
            f2b.g(TAG, "[backgroundExecute] --> " + obj.toString() + " / " + methodBean.getMethod().getName());
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    private void backgroundExecute(final Object obj, final MethodBean methodBean, final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.lf3
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                ColorConnectEventController.a(methodBean, obj, watchFaceMessage, vkiVar);
            }
        }).y(mqh.f()).t(mqh.d()).v();
    }

    private void doInvoke(Object obj, MethodBean methodBean, Proto.WatchFaceMessage watchFaceMessage) {
        if (!methodBean.getClazz().isAssignableFrom(Proto.WatchFaceMessage.class)) {
            f2b.g(TAG, "[doInvoke] --> methodBean.getClazz() is not WatchFaceMessage.class");
        } else if (methodBean.getThreadMode() == ThreadMode.BACKGROUND_THREAD) {
            backgroundExecute(obj, methodBean, watchFaceMessage);
        } else {
            mainExecute(obj, methodBean, watchFaceMessage);
        }
    }

    private List<MethodBean> findMethod(Object obj) throws SecurityException {
        ArrayList arrayList = new ArrayList();
        for (Method method : obj.getClass().getDeclaredMethods()) {
            ColorConnectAnnotation colorConnectAnnotation = (ColorConnectAnnotation) method.getAnnotation(ColorConnectAnnotation.class);
            if (colorConnectAnnotation != null && VOID.equalsIgnoreCase(method.getGenericReturnType().toString())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].getName().equals(Proto.WatchFaceMessage.class.getName())) {
                    arrayList.add(new MethodBean(parameterTypes[0], colorConnectAnnotation.thread(), method));
                }
            }
        }
        return arrayList;
    }

    public static ColorConnectEventController getInstance() {
        return Holder.INSTANCE;
    }

    private void mainExecute(final Object obj, final MethodBean methodBean, final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.mf3
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                vkiVar.onSuccess(Boolean.TRUE);
            }
        }).y(mqh.f()).t(oc0.b()).a(new eli<Boolean>() { // from class: com.heytap.health.watch.colorconnect.event.ColorConnectEventController.1
            @Override // com.oplus.aiunit.vision.eli
            public void onError(Throwable th) {
                f2b.g(ColorConnectEventController.TAG, "[onError] --> mainExecute" + th.getMessage());
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSubscribe(a aVar) {
                f2b.c(ColorConnectEventController.TAG, "[onSubscribe] --> mainExecute " + obj.toString() + " / " + methodBean.getMethod().getName());
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSuccess(Boolean bool) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    methodBean.getMethod().invoke(obj, watchFaceMessage);
                } catch (Exception e) {
                    f2b.g(ColorConnectEventController.TAG, "[onSuccess] --> mainExecute " + e.getMessage());
                }
            }
        });
    }

    private void makeSureInit() {
        if (this.mEventCallbacks == null) {
            this.mEventCallbacks = new HashMap();
        }
    }

    public void postEvent(Proto.WatchFaceMessage watchFaceMessage) {
        makeSureInit();
        for (Object obj : this.mEventCallbacks.keySet()) {
            List<MethodBean> list = this.mEventCallbacks.get(obj);
            if (list != null) {
                Iterator<MethodBean> it = list.iterator();
                while (it.hasNext()) {
                    doInvoke(obj, it.next(), watchFaceMessage);
                }
            }
        }
    }

    public void register(Object obj) {
        if (obj == null) {
            return;
        }
        makeSureInit();
        if (this.mEventCallbacks.get(obj) == null) {
            this.mEventCallbacks.put(obj, findMethod(obj));
        }
        f2b.c(TAG, "[register] --> " + obj.getClass().toString() + "register success");
    }

    public void unregister(Object obj) {
        makeSureInit();
        this.mEventCallbacks.remove(obj);
        f2b.c(TAG, "[unregister] --> " + obj.getClass().toString() + "unregister success");
    }

    private ColorConnectEventController() {
        makeSureInit();
    }
}
