package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class bf3 implements aq9 {
    public final ss9 a;

    public bf3(ss9 ss9Var) {
        this.a = ss9Var;
    }

    @Override // com.oplus.aiunit.vision.aq9
    public void a(y2b y2bVar, int i) {
        if (y2bVar == null || this.a == null || !(y2bVar.b() instanceof String)) {
            return;
        }
        this.a.a(y2bVar.d(), c(y2bVar), y2bVar.c(), i);
    }

    @Override // com.oplus.aiunit.vision.aq9
    public void b(y2b y2bVar, int i) {
        if (y2bVar == null || this.a == null || !(y2bVar.b() instanceof String)) {
            return;
        }
        this.a.a(y2bVar.d(), c(y2bVar), y2bVar.c(), i);
    }

    public final String c(y2b y2bVar) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(y2bVar.e())) {
            sb.append(y2bVar.e());
            sb.append("|");
        }
        sb.append(d(y2bVar));
        sb.append(y2bVar.b());
        return sb.toString();
    }

    public final String d(y2b y2bVar) {
        String key;
        StringBuilder sb = new StringBuilder();
        if (y2bVar.a() != null) {
            Iterator<Map.Entry<String, String>> it = y2bVar.a().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                String value = null;
                try {
                    key = next.getKey();
                    try {
                        value = next.getValue();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    key = null;
                }
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    if ("RAMSize".equals(key)) {
                        value = e(value) + "GB";
                    }
                    if ("InternalFreeSpace".equals(key)) {
                        value = e(value) + "GB";
                    }
                    sb.append(key);
                    sb.append(":");
                    sb.append(value);
                    if (it.hasNext()) {
                        sb.append(Consistents.SPLIT_DOS);
                    }
                }
            }
            sb.append("|");
        }
        return sb.toString();
    }

    public final String e(String str) {
        long j;
        try {
            j = Long.parseLong(str);
        } catch (Throwable unused) {
            j = 0;
        }
        return new DecimalFormat("##.##").format(j / 1048576.0f);
    }
}
