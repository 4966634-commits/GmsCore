package com.oplus.aiunit.vision;

import android.os.Handler;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes7.dex */
public class r3q extends n3q {
    public static r3q e;
    public Map d = new ConcurrentSkipListMap();

    public static synchronized r3q o() {
        r3q r3qVar = e;
        if (r3qVar != null) {
            return r3qVar;
        }
        r3q r3qVar2 = new r3q();
        e = r3qVar2;
        return r3qVar2;
    }

    public l6q p(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (l6q) this.d.get(d5q.g(str).replace(":", ""));
    }

    public void q(String str, Handler handler) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = d5q.g(str).replace(":", "");
        if (this.d.containsKey(strReplace)) {
            this.d.remove(strReplace);
        }
        this.d.put(strReplace, new l6q(str, handler));
    }
}
