package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import androidx.health.connect.client.records.CervicalMucusRecord;
import com.google.android.gms.internal.wear_companion.zzfjs;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class mzs {
    public final bur a;

    public mzs(bur burVar) {
        this.a = burVar;
    }

    @WorkerThread
    public final void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.a.zzl().i();
        if (d()) {
            if (e()) {
                this.a.A().y.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString(CervicalMucusRecord.Sensation.MEDIUM, "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.a.C().T0("auto", "_cmpx", bundle);
            } else {
                String strA = this.a.A().y.a();
                if (TextUtils.isEmpty(strA)) {
                    this.a.zzj().D().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.a.A().z.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    Object obj = pair.first;
                    this.a.C().T0(obj == null ? zzfjs.zzaA : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.a.A().y.b(null);
            }
            this.a.A().z.b(0L);
        }
    }

    @WorkerThread
    public final void b(String str, Bundle bundle) {
        String string;
        this.a.zzl().i();
        if (this.a.k()) {
            return;
        }
        if (bundle == null || bundle.isEmpty()) {
            string = null;
        } else {
            if (str == null || str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.a.A().y.b(string);
        this.a.A().z.b(this.a.zzb().currentTimeMillis());
    }

    public final void c() {
        if (d() && e()) {
            this.a.A().y.b(null);
        }
    }

    public final boolean d() {
        return this.a.A().z.a() > 0;
    }

    public final boolean e() {
        return d() && this.a.zzb().currentTimeMillis() - this.a.A().z.a() > this.a.u().u(null, cuq.U);
    }
}
