package com.opos.process.bridge.server;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.aiunit.vision.b8c;
import com.oplus.aiunit.vision.fb6;
import com.oplus.aiunit.vision.jze;
import com.oplus.aiunit.vision.r2i;
import com.oplus.aiunit.vision.s2i;
import com.oplus.aiunit.vision.t2i;
import com.opos.process.bridge.IBridgeInterface;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public class ProcessBridgeBinder extends IBridgeInterface.Stub {
    private static final String TAG = "ProcessBridgeBinder";
    private final Context mContext;
    private Map<String, Object> mData;

    public ProcessBridgeBinder(Context context, Map<String, Object> map) {
        this.mContext = context;
        this.mData = map;
    }

    @Override // com.opos.process.bridge.IBridgeInterface
    public Bundle executeSync(Bundle bundle) throws RemoteException {
        String str;
        String[] packagesForUid = this.mContext.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid == null || packagesForUid.length != 1) {
            ProcessBridgeLog.e(TAG, "could not find correct package name");
            str = "";
        } else {
            str = packagesForUid[0];
            ProcessBridgeLog.d(TAG, "callingPackage:" + str);
        }
        String str2 = str;
        bundle.setClassLoader(ProcessBridgeProvider.class.getClassLoader());
        Bundle bundle2 = bundle.getBundle("extras");
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(bundle);
        s2i s2iVarA = new s2i.a().c(this.mContext).b(str2).f(strDecodeParamsGetTargetClass).d(bundle2).e(this.mData).a();
        Iterator<r2i> it = jze.a().c().iterator();
        if (it.hasNext()) {
            r2i next = it.next();
            next.a(s2iVarA);
            ProcessBridgeLog.d(TAG, "ServerInterceptor: " + next.getClass().getName() + ", result:" + ((Object) null));
            throw null;
        }
        IBridgeTargetIdentify iBridgeTargetIdentifyDecodeParamsGetIdentify = BundleUtil.decodeParamsGetIdentify(bundle);
        int iDecodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(bundle);
        b8c b8cVarA = new b8c.a().c(this.mContext).b(str2).d(bundle2).f(strDecodeParamsGetTargetClass).g(iBridgeTargetIdentifyDecodeParamsGetIdentify).e(iDecodeParamsGetMethodId).a();
        Iterator<t2i> it2 = jze.a().d().iterator();
        if (!it2.hasNext()) {
            try {
                Object[] objArrDecodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(bundle);
                ThreadLocalUtil.put(this.mData);
                Bundle bundleA = fb6.b().a(this.mContext, str2, strDecodeParamsGetTargetClass, iBridgeTargetIdentifyDecodeParamsGetIdentify, iDecodeParamsGetMethodId, objArrDecodeParamsGetArgs);
                ThreadLocalUtil.remove(this.mData.keySet());
                return bundleA;
            } catch (Exception e) {
                jze.a().e(strDecodeParamsGetTargetClass, str2, 101008, e.getMessage());
                return BundleUtil.makeExceptionBundle(e);
            }
        }
        t2i next2 = it2.next();
        next2.a(b8cVarA);
        ProcessBridgeLog.d(TAG, "ServerMethodInterceptor: " + next2.getClass().getName() + ", result:" + ((Object) null));
        throw null;
    }
}
