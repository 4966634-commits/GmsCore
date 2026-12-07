package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.log.core.LoganModel;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes2.dex */
public class dpc implements us9 {
    public com.heytap.log.core.a a = null;
    public com.heytap.log.a b;

    public class a implements xfd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xfd
        public void a(String str, int i) {
            Log.i("NLogWriter", "loganProtocolStatus: " + str + Consistents.CONTACT_DOS + i);
        }
    }

    public dpc(com.heytap.log.a aVar) {
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.us9
    public void a(String str, String str2, byte b, int i) {
        try {
            this.a.e(str, str2, b, i);
        } catch (Exception e) {
            Log.e("NLogWriter", "append : " + e.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.us9
    public void b() {
        try {
            this.a.a();
        } catch (Exception e) {
            Log.e("NLogWriter", "flushSync : " + e.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.us9
    public void c(b92 b92Var) {
        try {
            this.a.d(b92Var);
        } catch (Exception e) {
            Log.e("NLogWriter", "append : " + e.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.us9
    public long d() {
        com.heytap.log.core.a aVar = this.a;
        if (aVar != null) {
            return aVar.b();
        }
        return 0L;
    }

    @Override // com.oplus.aiunit.vision.us9
    public void e(g2b g2bVar) {
        try {
            com.heytap.log.core.a aVar = new com.heytap.log.core.a(this.b);
            this.a = aVar;
            aVar.c(new a());
        } catch (Throwable th) {
            Log.e("NLogWriter", "init : " + th.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.us9
    public void flush(LoganModel.a aVar) {
        try {
            this.a.flush(aVar);
        } catch (Exception e) {
            Log.e("NLogWriter", "flush : " + e.toString());
        }
    }
}
