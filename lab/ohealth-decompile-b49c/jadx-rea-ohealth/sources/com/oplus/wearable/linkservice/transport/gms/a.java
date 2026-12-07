package com.oplus.wearable.linkservice.transport.gms;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.j0f;
import com.oplus.aiunit.vision.jq9;
import com.oplus.aiunit.vision.kz0;
import com.oplus.aiunit.vision.nb8;
import com.oplus.aiunit.vision.oy5;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.rp5;
import com.oplus.aiunit.vision.uv9;
import com.oplus.aiunit.vision.wo2;
import com.oplus.aiunit.vision.wz3;
import com.oplus.aiunit.vision.xq9;
import com.oplus.aiunit.vision.ysn;
import com.oplus.aiunit.vision.zb8;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.gms.c;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class a implements uv9 {
    public final String k;
    public c.f l;
    public c.e m;
    public zb8 o;
    public ModuleInfo p;
    public Context q;
    public String i = "BleW";
    public String j = "BleW";
    public Handler r = new Handler(Looper.getMainLooper());
    public xq9 s = new C0604a();
    public oy5 t = new b();
    public final j0f n = j0f.a();

    /* renamed from: com.oplus.wearable.linkservice.transport.gms.a$a, reason: collision with other inner class name */
    public class C0604a implements xq9 {
        public C0604a() {
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void a(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
            if (a.this.o == null) {
                r6p.b(a.this.j, "onMessageUnpacked: mGattDevice is Null");
            } else if (nb8.a(moduleInfo, a.this.p)) {
                a.this.o.y(bArr, wo2Var);
            } else {
                r6p.b(a.this.j, "onMessageUnpacked: ModuleInfo is not equals");
            }
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void b(@NonNull ModuleInfo moduleInfo, kz0 kz0Var) {
            if (a.this.l == null) {
                r6p.b(a.this.j, "onMessagePacked: mDataReceivedCallback == null");
            } else {
                a.this.l.b(moduleInfo, kz0Var);
            }
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void c(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
            if (a.this.o == null) {
                r6p.b(a.this.j, "onMessageUnpacked: mGattDevice is Null");
            } else if (nb8.a(moduleInfo, a.this.p)) {
                a.this.o.z(bArr, wo2Var);
            } else {
                r6p.b(a.this.j, "onMessageUnpacked: ModuleInfo is not equals");
            }
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void d(@NonNull ModuleInfo moduleInfo, kz0 kz0Var) {
            if (wz3.f().b(moduleInfo, kz0Var)) {
                return;
            }
            if (a.this.l == null) {
                r6p.b(a.this.j, "onMessagePacked: mDataReceivedCallback == null");
            } else {
                a.this.l.a(moduleInfo, kz0Var);
            }
        }
    }

    public class b implements oy5 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void a(rp5 rp5Var, int i) {
            if (rp5Var == null) {
                return;
            }
            r6p.a(a.this.j, "onDisconnected: device=" + rp5Var + " reason=" + i);
            a.this.o(rp5Var, i);
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void b(rp5 rp5Var) {
            if (rp5Var == null) {
                return;
            }
            r6p.a(a.this.j, "onConnected: device=" + rp5Var);
            a.this.v(rp5Var);
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void c(rp5 rp5Var) {
            r6p.a(a.this.j, "onConnecting: device=" + rp5Var);
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void d(rp5 rp5Var, byte[] bArr) {
            a.this.n.d(1, rp5Var.l(), bArr);
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void e(rp5 rp5Var, byte[] bArr) {
            a.this.n.d(2, rp5Var.l(), bArr);
        }
    }

    public class c implements jq9.a {
        public final /* synthetic */ rp5 a;

        public c(rp5 rp5Var) {
            this.a = rp5Var;
        }

        @Override // com.oplus.aiunit.vision.jq9.a
        public void a(int i) {
            r6p.b(a.this.j, "consult onFailed: " + i);
            a.this.o(this.a, i);
        }

        @Override // com.oplus.aiunit.vision.jq9.a
        public void b(ModuleInfo moduleInfo, ysn ysnVar) {
            r6p.a(a.this.j, "onSuccess: moduleInfo " + moduleInfo + ",transferConfig " + ysnVar);
            a.this.n(this.a);
        }
    }

    public a(@NonNull Context context, String str, ModuleInfo moduleInfo) {
        this.q = context;
        this.k = str;
        this.p = moduleInfo;
        y(moduleInfo);
    }

    @Override // com.oplus.aiunit.vision.uv9
    public boolean b() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.uv9
    public boolean c() {
        zb8 zb8Var = this.o;
        if (zb8Var == null) {
            return false;
        }
        boolean zC = zb8Var.c();
        r6p.d(this.j, "isNeedRetry: " + zC);
        return zC;
    }

    public void k(boolean z) {
        if (this.o == null) {
            r6p.b(this.j, "connect: mGattDevice is Null");
            return;
        }
        this.p.setState(1);
        this.o.A(false);
        this.o.g();
    }

    public void l() {
        if (this.o == null) {
            r6p.b(this.j, "disconnect: mGattDevice is Null");
        } else {
            this.p.setState(4);
            this.o.h();
        }
    }

    public void m() {
        r6p.a(this.j, "init:");
        ModuleInfo moduleInfo = this.p;
        if (moduleInfo != null) {
            zb8 zb8Var = new zb8(this.q, moduleInfo, DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT);
            this.o = zb8Var;
            zb8Var.v(this.t);
            this.n.e(this.p.getKey(), this.s);
        }
    }

    public final void n(rp5 rp5Var) {
        if (nb8.a(rp5Var.l(), this.p)) {
            this.r.removeCallbacksAndMessages(null);
            ModuleInfo moduleInfo = this.p;
            if (moduleInfo != null) {
                moduleInfo.setState(2);
            } else {
                r6p.b(this.j, "notifyConnected: mModuleInfo is null");
            }
            c.e eVar = this.m;
            if (eVar != null) {
                eVar.b(this.p, 2);
            } else {
                r6p.b(this.j, "notifyConnected: mConnectionChangedListener == null");
            }
        }
    }

    public final void o(rp5 rp5Var, int i) {
        if (nb8.a(rp5Var.l(), this.p)) {
            r6p.a(this.j, "notifyDisconnected: reason:" + i);
            this.r.removeCallbacksAndMessages(null);
            ModuleInfo moduleInfo = this.p;
            if (moduleInfo != null) {
                moduleInfo.setState(3);
            } else {
                r6p.b(this.j, "notifyConnected: mModuleInfo is null");
            }
            c.e eVar = this.m;
            if (eVar != null) {
                eVar.a(this.p, 2);
            } else {
                r6p.b(this.j, "notifyDisconnected: mConnectionChangedListener == null");
            }
            this.n.f(this.p);
            wz3.f().l(this.p);
        }
    }

    public void p(@NonNull c.f fVar) {
        this.l = fVar;
    }

    public void q() {
        r6p.d(this.j, "release:");
        zb8 zb8Var = this.o;
        if (zb8Var != null) {
            zb8Var.w();
        }
        ModuleInfo moduleInfo = this.p;
        if (moduleInfo != null) {
            this.n.i(moduleInfo.getKey());
        }
    }

    public void r(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        this.n.h(1, moduleInfo, kz0Var);
    }

    public void registerConnectionChangedListener(@NonNull c.e eVar) {
        this.m = eVar;
    }

    @Override // com.oplus.aiunit.vision.uv9
    public void retry() {
        zb8 zb8Var = this.o;
        if (zb8Var == null) {
            return;
        }
        zb8Var.retry();
    }

    public boolean s(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        return this.n.h(2, moduleInfo, kz0Var);
    }

    public void t(boolean z) {
        zb8 zb8Var = this.o;
        if (zb8Var != null) {
            zb8Var.A(z);
        }
    }

    public String toString() {
        return "BleConnectionWrapper{mModuleInfo=" + this.p + AbstractJsonLexerKt.END_OBJ;
    }

    public synchronized void u(ModuleInfo moduleInfo) {
        try {
            r6p.a(this.j, "setModuleInfo: ");
            if (this.o != null) {
                r6p.a(this.j, "setModuleInfo: mGattDevice is not null");
                this.o.w();
            }
            this.p = moduleInfo;
            y(moduleInfo);
            if (this.p == null) {
                r6p.d(this.j, "setModuleInfo: moduleInfo is null");
                this.o = null;
            } else {
                m();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void v(rp5 rp5Var) {
        jq9 jq9VarG = wz3.f().g(rp5Var.l());
        if (jq9VarG == null) {
            n(rp5Var);
        } else {
            jq9VarG.f(new c(rp5Var));
        }
    }

    public void w() {
        this.m = null;
    }

    public void x() {
        this.l = null;
    }

    public final void y(ModuleInfo moduleInfo) {
        String macAddress;
        if (moduleInfo == null) {
            r6p.d(this.j, "BleConnectionWrapper: moduleInfo is null  @" + Integer.toHexString(hashCode()));
            return;
        }
        if (!TextUtils.equals(this.j, this.i) || (macAddress = this.p.getMacAddress()) == null || macAddress.length() <= 5) {
            return;
        }
        this.j += ":" + macAddress.substring(macAddress.length() - 5);
        String str = this.j + "#" + Integer.toHexString(hashCode());
        this.j = str;
        r6p.d(str, "BleConnectionWrapper: " + moduleInfo);
    }
}
