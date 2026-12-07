package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.common.exception.IPCBridgeDispatchException;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.common.exception.IPCBridgeExecuteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public abstract class vd1 extends iu9 {
    public Parcelable g;
    public String h;
    public String i;
    public final ReentrantLock j;
    public int k;

    public vd1(List<jkm> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list);
        this.j = new ReentrantLock(true);
        this.k = 5000;
        this.i = str;
        this.h = str2;
        this.g = parcelable;
        this.d = bundle;
    }

    @Override // com.oplus.aiunit.vision.iu9
    public String d() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.iu9
    public List<jkm> e(List<jkm> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<jkm> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new jkm(it.next()));
        }
        return arrayList;
    }

    public Object i(int i, Object... objArr) throws IPCBridgeException {
        return j(this.a, l(), this.g, i, objArr);
    }

    public Object j(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        tjc.a("BaseClient", "callForResult");
        Bundle bundleK = k(context, str, parcelable, i, objArr);
        tjc.g("BaseClient", "callRemote --- resultBundle:" + bundleK);
        if (bundleK == null) {
            tjc.b("BaseClient", "remote response is NULL");
            throw new IPCBridgeException("remote response is NULL", 102004);
        }
        bundleK.setClassLoader(getClass().getClassLoader());
        int i2 = bundleK.getInt("resultCode");
        if (i2 == 0) {
            return bundleK.get("resultData");
        }
        String string = bundleK.getString("resultMsg");
        tjc.b("BaseClient", "error code:" + i2 + ", message:" + string);
        if (i2 == 101008) {
            Exception exc = (Exception) bundleK.getSerializable("resultException");
            tjc.c("BaseClient", "code:" + i2, exc);
            throw new IPCBridgeException(exc, i2);
        }
        if (i2 < 102000) {
            throw new IPCBridgeException(string, i2);
        }
        if (i2 < 103000) {
            throw new IPCBridgeDispatchException(string, i2);
        }
        if (i2 != 103000) {
            throw new IPCBridgeException(string, i2);
        }
        int i3 = bundleK.getInt("interceptorCode");
        String string2 = bundleK.getString("interceptorMsg");
        tjc.b("BaseClient", "interceptor error code:" + i2 + ", message:" + string);
        throw new IPCBridgeExecuteException(string2, i3);
    }

    public abstract Bundle k(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException;

    public String l() {
        return this.h;
    }

    public void m(p2i p2iVar) {
        tjc.a("BaseClient", "setServerFilter:" + p2iVar.getClass().getName());
        this.b = p2iVar;
    }
}
