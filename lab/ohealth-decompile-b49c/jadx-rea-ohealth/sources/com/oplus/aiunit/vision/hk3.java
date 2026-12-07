package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.oplus.aiunit.vision.a8c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public class hk3 extends iu9 {
    public final ReentrantLock g;
    public int h;
    public int i;
    public String j;

    public hk3(Context context, ju9 ju9Var, Bundle bundle) {
        this(context, ku9.a(ju9Var), ju9Var.targetComponentClass(), bundle);
    }

    @Override // com.oplus.aiunit.vision.iu9
    public IPCType b() {
        return IPCType.ACTIVITY;
    }

    @Override // com.oplus.aiunit.vision.iu9
    public String d() {
        return this.j;
    }

    public void i(int i, Object... objArr) throws IPCBridgeException {
        Object[] objArr2;
        Activity activity = null;
        Object[] objArr3 = null;
        if (objArr == null || objArr.length <= 0) {
            objArr2 = null;
        } else {
            Object obj = objArr[0];
            Activity activity2 = obj instanceof Activity ? (Activity) obj : null;
            if (objArr.length > 1) {
                objArr3 = new Object[objArr.length - 1];
                System.arraycopy(objArr, 1, objArr3, 0, objArr.length - 1);
            }
            objArr2 = objArr3;
            activity = activity2;
        }
        j(activity, d(), i, objArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Activity activity, String str, int i, Object... objArr) throws IPCBridgeException {
        jkm jkmVar;
        jkm jkmVarG;
        tjc.a("BaseActivityClient", "call --- activity:" + activity.getClass().getName() + ", targetClass:" + str + ", methodId:" + i);
        if (!a42.b(objArr)) {
            throw new IPCBridgeException("Invalid params", 101006);
        }
        a8c a8cVarA = new a8c.a().c(activity).b(activity.getPackageName()).d(this.d).f(str).e(i).a();
        tjc.g("BaseActivityClient", "call clientMethodInterceptors");
        Iterator<k93> it = this.e.iterator();
        if (it.hasNext()) {
            k93 next = it.next();
            next.a(a8cVarA);
            StringBuilder sb = new StringBuilder();
            sb.append("clientMethodInterceptor --- interceptor:");
            sb.append(next.getClass().getName());
            sb.append(", result:");
            throw null;
        }
        try {
            if (this.g.tryLock() || this.g.tryLock(this.h, TimeUnit.MILLISECONDS)) {
                jkmVarG = g(activity);
                try {
                    this.g.unlock();
                } catch (InterruptedException e) {
                    jkmVar = jkmVarG;
                    e = e;
                    tjc.c("BaseActivityClient", "lock", e);
                    try {
                        this.g.unlock();
                    } catch (Exception e2) {
                        tjc.c("BaseActivityClient", "unlock", e2);
                    }
                    jkmVarG = jkmVar;
                    if (jkmVarG != null) {
                    }
                }
            } else {
                tjc.a("BaseActivityClient", "lock fail");
                jkmVarG = null;
            }
        } catch (InterruptedException e3) {
            e = e3;
            jkmVar = null;
        }
        if (jkmVarG != null) {
            throw new IPCBridgeException("No target found", 101001);
        }
        tjc.a("BaseActivityClient", "use package:" + jkmVarG);
        Bundle bundleC = a42.c(str, null, i, objArr);
        Bundle bundle = this.d;
        if (bundle != null) {
            bundleC.putBundle("extras", bundle);
        }
        tjc.d("COMPONENT", "activity start src = " + activity.getPackageName() + " , dst = " + jkmVarG.b + ", cmp = " + d() + ", act = " + jkmVarG.d);
        activity.startActivityForResult(a(jkmVarG.b, d(), jkmVarG.d, bundleC), this.i);
    }

    public hk3(Context context, List<jkm> list, String str, Bundle bundle) {
        super(list);
        this.g = new ReentrantLock(true);
        this.h = 5000;
        this.i = 65244;
        this.a = context;
        this.d = bundle;
        this.j = str;
    }
}
