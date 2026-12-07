package com.opos.process.bridge.server;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.b8c;
import com.oplus.aiunit.vision.fb6;
import com.oplus.aiunit.vision.jze;
import com.oplus.aiunit.vision.r2i;
import com.oplus.aiunit.vision.s2i;
import com.oplus.aiunit.vision.t2i;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes12.dex */
public class ProcessBridgeProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        bundle.setClassLoader(ProcessBridgeProvider.class.getClassLoader());
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(bundle);
        Bundle bundle2 = bundle.getBundle("extras");
        HashMap map = new HashMap();
        if (!"dispatch".equals(str)) {
            jze.a().e(strDecodeParamsGetTargetClass, getCallingPackage(), 102000, "only support method [dispatch]");
            return BundleUtil.makeBundle(102000, "only support method [dispatch]");
        }
        s2i s2iVarA = new s2i.a().c(getContext()).b(getCallingPackage()).f(strDecodeParamsGetTargetClass).d(bundle2).e(map).a();
        Iterator<r2i> it = jze.a().c().iterator();
        if (it.hasNext()) {
            r2i next = it.next();
            next.a(s2iVarA);
            ProcessBridgeLog.d("ProcessBridgeProvider", "ServerInterceptor: " + next.getClass().getName() + ", result:" + ((Object) null));
            throw null;
        }
        IBridgeTargetIdentify iBridgeTargetIdentifyDecodeParamsGetIdentify = BundleUtil.decodeParamsGetIdentify(bundle);
        int iDecodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(bundle);
        b8c b8cVarA = new b8c.a().c(getContext()).b(getCallingPackage()).d(bundle2).f(strDecodeParamsGetTargetClass).g(iBridgeTargetIdentifyDecodeParamsGetIdentify).e(iDecodeParamsGetMethodId).a();
        Iterator<t2i> it2 = jze.a().d().iterator();
        if (!it2.hasNext()) {
            try {
                Object[] objArrDecodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(bundle);
                ThreadLocalUtil.put(map);
                Bundle bundleA = fb6.b().a(getContext(), getCallingPackage(), strDecodeParamsGetTargetClass, iBridgeTargetIdentifyDecodeParamsGetIdentify, iDecodeParamsGetMethodId, objArrDecodeParamsGetArgs);
                ThreadLocalUtil.remove((Set<String>) map.keySet());
                return bundleA;
            } catch (Exception e) {
                jze.a().e(strDecodeParamsGetTargetClass, getCallingPackage(), 101008, e.getMessage());
                return BundleUtil.makeExceptionBundle(e);
            }
        }
        t2i next2 = it2.next();
        next2.a(b8cVarA);
        ProcessBridgeLog.d("ProcessBridgeProvider", "ServerMethodInterceptor: " + next2.getClass().getName() + ", result:" + ((Object) null));
        throw null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
