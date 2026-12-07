package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.UUID;

/* loaded from: classes4.dex */
public class hfi {

    @NonNull
    public static final tl3<?> b = tl3.e(hfi.class).b(nj5.l(hac.class)).b(nj5.l(Context.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.bxs
        @Override // com.oplus.aiunit.vision.hm3
        public final Object a(cm3 cm3Var) {
            return new hfi((Context) cm3Var.a(Context.class));
        }
    }).d();

    @NonNull
    public final Context a;

    public hfi(@NonNull Context context) {
        this.a = context;
    }

    @NonNull
    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    @NonNull
    public final SharedPreferences b() {
        return this.a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
