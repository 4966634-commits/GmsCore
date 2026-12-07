package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watchpair.controller.BTDevice;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class tc1 implements qu9 {
    public pu9 a;
    public ou9 b;
    public Handler c = g();
    public WeakReference<BaseActivity> d;

    public static class a extends Handler {
        public final WeakReference<tc1> a;

        public a(tc1 tc1Var) {
            this.a = new WeakReference<>(tc1Var);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            tc1 tc1Var = this.a.get();
            if (tc1Var == null) {
                gp4.d("BasePairServerImpl", "presenter is null");
            }
            ou9 ou9Var = tc1Var.b;
            int i = message.what;
            gp4.d("BasePairServerImpl", "[pair handler state] :" + i);
            if (i == 132) {
                tc1Var.a.a(128);
                return;
            }
            if (i == 200) {
                ou9Var.k();
                tc1Var.a();
                return;
            }
            if (i == 201) {
                ou9Var.d();
                tc1Var.b();
                return;
            }
            switch (i) {
                case 122:
                    Object obj = message.obj;
                    if (!(obj instanceof BTDevice)) {
                        gp4.d("BasePairServerImpl", "MSG_CONNECT_CURRENT_NODE cast error");
                        tc1Var.j(122);
                        break;
                    } else {
                        ou9Var.i((BTDevice) obj);
                        break;
                    }
                case 123:
                    ou9Var.j();
                    break;
                case 124:
                    ou9Var.e();
                    break;
                case 125:
                    ou9Var.g();
                    break;
                case 126:
                    ou9Var.a();
                    break;
                case 127:
                    ou9Var.h();
                    break;
                case 128:
                    ou9Var.l();
                    break;
                default:
                    switch (i) {
                        case 142:
                            ou9Var.b();
                            break;
                        case 143:
                            tc1Var.d();
                            break;
                        case CID_NTF_SYNC_NEED_ICON_VALUE:
                            ou9Var.c();
                            break;
                        case CID_NTF_SYNC_NEED_ALL_ICON_VALUE:
                            ou9Var.f();
                            tc1Var.a.a(125);
                            break;
                    }
            }
        }
    }

    public tc1(pu9 pu9Var) {
        this.a = pu9Var;
        this.d = new WeakReference<>(pu9Var.getContext());
    }

    @Override // com.oplus.aiunit.vision.qu9
    public void e(BTDevice bTDevice) {
        gp4.d("BasePairServerImpl", "[onAddNewDevice] " + d7b.a(bTDevice.getMac()));
        this.c.removeCallbacksAndMessages(null);
        ou9 ou9Var = this.b;
        if (ou9Var != null) {
            ou9Var.onDestroy();
            this.b = null;
        }
        ou9 ou9VarF = f();
        this.b = ou9VarF;
        if (ou9VarF == null) {
            gp4.d("BasePairServerImpl", "[onAddNewDevice] pairDataHandle is null");
        } else {
            i(121, bTDevice);
        }
    }

    public final ou9 f() {
        if (this.d.get() != null) {
            return new j6e(this, this.d.get());
        }
        gp4.e("BasePairServerImpl", "[getDataHandle] context is null");
        return null;
    }

    public Handler g() {
        return new a(this);
    }

    public void h(int i) {
        i(i, null);
    }

    public abstract void i(int i, Object obj);

    public abstract void j(int i);

    @Override // com.oplus.aiunit.vision.qu9
    public void onDestroy() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ou9 ou9Var = this.b;
        if (ou9Var != null) {
            ou9Var.onDestroy();
        }
        this.a = null;
    }
}
