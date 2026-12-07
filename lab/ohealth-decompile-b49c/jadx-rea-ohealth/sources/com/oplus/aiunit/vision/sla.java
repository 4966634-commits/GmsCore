package com.oplus.aiunit.vision;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class sla {

    public class a implements Runnable {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            wn7 wn7Var = new wn7();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strG = cnh.a().g("cache-nx-dir");
            String strG2 = cnh.a().g("log-nx-dir");
            com.heytap.log.core.c cVar = new com.heytap.log.core.c();
            int[] iArr = com.heytap.log.a.s;
            cVar.logan_init(strG, strG2, 100, new String(ipl.b(iArr).getBytes()), new String(ipl.b(iArr).getBytes()), 768000);
            cVar.logan_debug(true);
            String strB = wn7Var.b("HLog_File_" + this.i + "_", jCurrentTimeMillis);
            File file = new File(strB);
            if (!file.exists()) {
                file.mkdirs();
            }
            cVar.logan_open(strB);
            cVar.logan_flush();
            cVar.logan_clean();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void a(String str) {
        Log.d("HLog_KitFlush", "ready to flush business : " + str);
        zbn.a(new a(str));
    }
}
