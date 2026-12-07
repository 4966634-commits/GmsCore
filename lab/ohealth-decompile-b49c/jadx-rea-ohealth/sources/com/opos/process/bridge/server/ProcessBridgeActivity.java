package com.opos.process.bridge.server;

import android.app.Activity;
import android.os.Bundle;
import android.util.LruCache;
import com.oplus.aiunit.vision.jze;
import com.opos.process.bridge.dispatch.IActivityDispatcher;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;

/* loaded from: classes12.dex */
public class ProcessBridgeActivity extends Activity {
    public static final LruCache<String, IActivityDispatcher> i;

    static {
        b();
        i = new LruCache<>(1000);
    }

    public static void a(Activity activity, String str) throws ClassNotFoundException {
        LruCache<String, IActivityDispatcher> lruCache = i;
        IActivityDispatcher iActivityDispatcher = lruCache.get(str);
        if (iActivityDispatcher != null) {
            iActivityDispatcher.dispatch(activity);
            return;
        }
        String str2 = "com.opos.process.bridge.dispatch." + str.substring(str.lastIndexOf(".") + 1) + "$Dispatcher";
        try {
            Class<?> cls = Class.forName(str2);
            if (IActivityDispatcher.class.isAssignableFrom(cls)) {
                IActivityDispatcher iActivityDispatcher2 = (IActivityDispatcher) cls.newInstance();
                lruCache.put(str, iActivityDispatcher2);
                iActivityDispatcher2.dispatch(activity);
            }
        } catch (ClassNotFoundException e) {
            ProcessBridgeLog.e("ProcessBridgeActivity", "dispatcher:" + str2, e);
            jze.a().e(activity.getClass().getName(), activity.getCallingPackage(), 102001, e.getMessage());
        } catch (Exception e2) {
            ProcessBridgeLog.e("ProcessBridgeActivity", "dispatcher:" + str2, e2);
            jze.a().e(activity.getClass().getName(), activity.getCallingPackage(), 101008, e2.getMessage());
        }
    }

    public static void b() {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        if (getIntent() == null || getIntent().getExtras() == null) {
            finish();
        } else {
            a(this, BundleUtil.decodeParamsGetTargetClass(getIntent().getExtras()));
        }
    }
}
