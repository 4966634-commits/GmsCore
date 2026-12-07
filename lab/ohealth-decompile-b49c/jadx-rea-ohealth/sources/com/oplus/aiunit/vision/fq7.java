package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.commonsync.util.RingtoneUtil;
import java.io.IOException;

/* loaded from: classes2.dex */
public class fq7 {
    public Context a;

    public fq7(Context context) {
        this.a = context;
    }

    public void a() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (kq7.d().e()) {
            p75.a("FindPhoneHandler", "mark next playing");
            kq7.d().j(true);
        } else {
            p75.a("FindPhoneHandler", "start playing");
            kq7.d().i();
        }
    }

    public void b() throws IllegalArgumentException {
        p75.a("FindPhoneHandler", "startRingtone");
        RingtoneUtil.a.r();
    }

    public void c() {
        p75.a("FindPhoneHandler", "stopRingtone");
        RingtoneUtil.a.s();
    }
}
