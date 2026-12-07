package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.util.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes12.dex */
public class u7q implements Runnable {
    public final /* synthetic */ x7q i;

    public u7q(x7q x7qVar) {
        this.i = x7qVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        while (true) {
            try {
                n7q n7qVarTake = this.i.c.take();
                synchronized (x7q.d) {
                    String str = n7qVarTake.a() + "\n";
                    String str2 = this.i.a;
                    long j = n7qVarTake.a;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
                    s7q.c(str, str2, simpleDateFormat.format(new Date(j)), true);
                }
            } catch (InterruptedException e) {
                LogUtil.e("FbLogUpdater", "exceptionInfo：" + e);
            }
        }
    }
}
