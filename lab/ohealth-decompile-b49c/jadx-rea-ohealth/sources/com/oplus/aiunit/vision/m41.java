package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.UUID;

/* loaded from: classes12.dex */
public abstract class m41 extends rp5 {
    public static final UUID t = UUID.fromString("db764ac8-4b08-7f25-aafe-59d03c27bae3");
    public static final UUID u = UUID.fromString("db764ac8-4b08-7f25-aafe-59d03c27bae4");
    public hq9 s;

    public class a implements hq9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hq9
        public void a(k41 k41Var, BluetoothDevice bluetoothDevice) {
            m41.this.B(k41Var, bluetoothDevice);
        }

        @Override // com.oplus.aiunit.vision.hq9
        public void b(k41 k41Var, int i) {
            m41.this.C(k41Var, i);
        }
    }

    public m41(Context context, ModuleInfo moduleInfo) {
        super(context, moduleInfo);
        this.s = new a();
    }

    public abstract void B(k41 k41Var, BluetoothDevice bluetoothDevice);

    public abstract void C(k41 k41Var, int i);
}
