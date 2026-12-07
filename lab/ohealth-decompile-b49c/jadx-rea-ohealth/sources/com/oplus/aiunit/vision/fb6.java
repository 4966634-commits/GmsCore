package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.LruCache;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.dispatch.IDispatcher;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public class fb6 {
    public final LruCache<String, IDispatcher> a;
    public final AtomicBoolean b;

    public static class b {
        public static final fb6 a = new fb6();
    }

    public static fb6 b() {
        return b.a;
    }

    public Bundle a(Context context, String str, String str2, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object[] objArr) throws ClassNotFoundException {
        ProcessBridgeLog.d("Dispatcher", "dispatch:" + str + ", targetClassName:" + str2 + ", methodId:" + i);
        IDispatcher iDispatcher = this.a.get(str2);
        if (iDispatcher != null) {
            ProcessBridgeLog.e("Dispatcher", "getDispathcer");
            try {
                return iDispatcher.dispatch(context, str, iBridgeTargetIdentify, i, objArr);
            } catch (Exception e) {
                ProcessBridgeLog.e("Dispatcher", "dispatcher:" + iDispatcher.getClass().getName(), e);
                jze.a().e(str2, str, 101008, e.getMessage());
                return BundleUtil.makeBundle(101008, "targetClassName:" + str2);
            }
        }
        ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str2 + " not found");
        String str3 = "com.opos.process.bridge.dispatch." + str2.substring(str2.lastIndexOf(".") + 1) + "$Dispatcher";
        try {
            Class<?> cls = Class.forName(str3);
            if (!IDispatcher.class.isAssignableFrom(cls)) {
                return BundleUtil.makeBundle(101007, "dispatch");
            }
            IDispatcher iDispatcher2 = (IDispatcher) cls.newInstance();
            ProcessBridgeLog.e("Dispatcher", "Reflect");
            this.a.put(str2, iDispatcher2);
            return iDispatcher2.dispatch(context, str, iBridgeTargetIdentify, i, objArr);
        } catch (ClassNotFoundException e2) {
            ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str3, e2);
            jze.a().e(str2, str, 102001, e2.getMessage());
            return BundleUtil.makeBundle(102001, "targetClassName:" + str2);
        } catch (Exception e3) {
            ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str3, e3);
            jze.a().e(str2, str, 101008, e3.getMessage());
            return BundleUtil.makeBundle(101008, "targetClassName:" + str2);
        }
    }

    public void c() {
        if (this.b.get()) {
            return;
        }
        this.b.set(true);
    }

    public void d(String str, IDispatcher iDispatcher) {
        this.a.put(str, iDispatcher);
    }

    public fb6() {
        this.a = new LruCache<>(1000);
        this.b = new AtomicBoolean(false);
    }
}
