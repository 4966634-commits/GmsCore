package com.oplus.aiunit.vision;

import com.heytap.health.band.bean.DialTypeBean;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import java.util.List;

/* loaded from: classes8.dex */
public class t86 implements bd1 {
    public BaseActivity i;
    public s86 j;

    public class a implements xv5 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xv5
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (dMProto$ConnectDeviceInfo != null) {
                t86.this.u(dMProto$ConnectDeviceInfo);
            } else {
                t86.this.j.W1(1);
            }
        }
    }

    public class b implements u86 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.u86
        public void a() {
            t86.this.j.W1(0);
        }

        @Override // com.oplus.aiunit.vision.u86
        public void b(List<DialTypeBean> list) {
            t86.this.j.i3(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t86(s86 s86Var) {
        this.j = s86Var;
        this.i = (BaseActivity) s86Var;
    }

    public void O(String str) {
        lx5.z(str).A(new a());
    }

    public void u(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        e86.a().a(this.i, dMProto$ConnectDeviceInfo, new b());
    }
}
