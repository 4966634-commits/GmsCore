package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.v90;
import java.util.Locale;

/* loaded from: classes4.dex */
public class n94 implements v90.b {
    public ca0 a;
    public ca0 b;

    public static void b(@Nullable ca0 ca0Var, @NonNull String str, @NonNull Bundle bundle) {
        if (ca0Var == null) {
            return;
        }
        ca0Var.onEvent(str, bundle);
    }

    @Override // com.oplus.aiunit.vision.v90.b
    public void a(int i, @Nullable Bundle bundle) {
        String string;
        m2b.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(Constants.EXTRA_PARAMS);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public final void c(@NonNull String str, @NonNull Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.a : this.b, str, bundle);
    }

    public void d(@Nullable ca0 ca0Var) {
        this.b = ca0Var;
    }

    public void e(@Nullable ca0 ca0Var) {
        this.a = ca0Var;
    }
}
