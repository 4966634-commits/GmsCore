package com.opos.process.bridge.dispatch;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.b8c;
import com.oplus.aiunit.vision.jze;
import com.oplus.aiunit.vision.r2i;
import com.oplus.aiunit.vision.s2i;
import com.oplus.aiunit.vision.t2i;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes12.dex */
public abstract class BaseActivityDispatcher implements IActivityDispatcher {
    private static final String TAG = "BaseActivityDispatcher";

    @Override // com.opos.process.bridge.dispatch.IActivityDispatcher
    public void dispatch(Activity activity) {
        ProcessBridgeLog.d(TAG, "dispatch this");
        if (activity.getIntent() == null || activity.getIntent().getExtras() == null) {
            activity.finish();
            return;
        }
        Bundle bundle = activity.getIntent().getExtras().getBundle("extras");
        HashMap map = new HashMap();
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(activity.getIntent().getExtras());
        s2i s2iVarA = new s2i.a().c(activity).b(activity.getCallingPackage()).f(strDecodeParamsGetTargetClass).d(bundle).e(map).a();
        Iterator<r2i> it = jze.a().c().iterator();
        if (it.hasNext()) {
            r2i next = it.next();
            next.a(s2iVarA);
            ProcessBridgeLog.d(TAG, "ServerInterceptor: " + next.getClass().getName() + ", result:" + ((Object) null));
            throw null;
        }
        int iDecodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(activity.getIntent().getExtras());
        ProcessBridgeLog.d(TAG, "targetClass:" + strDecodeParamsGetTargetClass + ", methodId:" + iDecodeParamsGetMethodId);
        b8c b8cVarA = new b8c.a().c(activity).b(activity.getCallingPackage()).d(bundle).f(strDecodeParamsGetTargetClass).e(iDecodeParamsGetMethodId).a();
        Iterator<t2i> it2 = jze.a().d().iterator();
        if (it2.hasNext()) {
            t2i next2 = it2.next();
            next2.a(b8cVarA);
            ProcessBridgeLog.d(TAG, "ServerMethodInterceptor: " + next2.getClass().getName() + ", result:" + ((Object) null));
            throw null;
        }
        try {
            Object[] objArrDecodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(activity.getIntent().getExtras());
            ThreadLocalUtil.put(map);
            ProcessBridgeLog.d(TAG, "dispatch ");
            dispatch(activity, strDecodeParamsGetTargetClass, iDecodeParamsGetMethodId, objArrDecodeParamsGetArgs);
            ThreadLocalUtil.remove((Set<String>) map.keySet());
        } catch (Exception e) {
            jze.a().e(activity.getClass().getName(), activity.getCallingPackage(), 101008, e.getMessage());
        }
    }

    public abstract void dispatch(Activity activity, String str, int i, Object[] objArr);
}
