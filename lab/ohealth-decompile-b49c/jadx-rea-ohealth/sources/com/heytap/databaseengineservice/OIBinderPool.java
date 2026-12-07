package com.heytap.databaseengineservice;

import android.os.IBinder;
import com.heytap.databaseengine.IBinderPool;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.km8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class OIBinderPool extends IBinderPool.Stub {
    private static final String TAG = "OIBinderPool";
    private final HashMap<String, IBinder> binderPool = new HashMap<>();

    private synchronized IBinder getOrDefault(String str, Class<? extends IBinder> cls) {
        try {
            try {
                if (!this.binderPool.containsKey(str)) {
                    this.binderPool.put(str, cls.newInstance());
                }
            } catch (IllegalAccessException | InstantiationException e) {
                km8.b(TAG, e.toString());
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.binderPool.get(str);
    }

    @Override // com.heytap.databaseengine.IBinderPool
    public IBinder queryBinder(String str) {
        f2b.o(TAG, "queryBinder enter..");
        str.getClass();
        switch (str) {
            case "IDeviceInfoManager":
                return getOrDefault(str, OIDeviceInfoManager.class);
            case "IUserInfoManager":
                return getOrDefault(str, OIUserInfoManager.class);
            case "IAuthorityManager":
                return getOrDefault(str, OIAuthorityManager.class);
            case "ISportHealthManager":
                return getOrDefault(str, OISportHealthManager.class);
            default:
                return getOrDefault(str, OIHealthManager.class);
        }
    }
}
