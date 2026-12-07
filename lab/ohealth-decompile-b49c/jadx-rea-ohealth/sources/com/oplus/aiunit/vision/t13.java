package com.oplus.aiunit.vision;

import android.content.pm.PackageManager;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.discovery.CentralManager;
import com.heytap.accessory.discovery.IManagerCallback;

/* loaded from: classes10.dex */
public class t13 {
    public static t13 a;

    public class a implements IManagerCallback {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ byte[] b;
        public final /* synthetic */ byte[] c;

        public a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.a = bArr;
            this.b = bArr2;
            this.c = bArr3;
        }

        @Override // com.heytap.accessory.discovery.IManagerCallback
        public void onInited() {
            CentralManager.getInstance().saveModelId(this.a, this.b, this.c);
            r6p.d("CentralManagerHelper", "saveModelId onInited save success");
        }

        @Override // com.heytap.accessory.discovery.IManagerCallback
        public void onReleased() {
            r6p.k("CentralManagerHelper", "saveModelId onReleased");
        }
    }

    public static synchronized t13 a() {
        try {
            if (a == null) {
                a = new t13();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public void b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws PackageManager.NameNotFoundException {
        if (Initializer.useOAFApp(jf8.a())) {
            try {
                CentralManager.getInstance().initAsync(jf8.a(), new a(bArr, bArr2, bArr3));
            } catch (SdkUnsupportedException e) {
                r6p.k("CentralManagerHelper", "saveModelId failed " + e);
            }
        }
    }
}
