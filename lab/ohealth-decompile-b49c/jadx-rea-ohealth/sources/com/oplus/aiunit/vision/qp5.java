package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class qp5 {
    public final Context a;

    @Nullable
    public b b = null;

    public class b {

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        public b() throws Resources.NotFoundException {
            int iP = CommonUtils.p(qp5.this.a, "com.google.firebase.crashlytics.unity_version", TypedValues.Custom.S_STRING);
            if (iP == 0) {
                if (!qp5.this.c("flutter_assets/NOTICES.Z")) {
                    this.a = null;
                    this.b = null;
                    return;
                } else {
                    this.a = "Flutter";
                    this.b = null;
                    m2b.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.a = "Unity";
            String string = qp5.this.a.getResources().getString(iP);
            this.b = string;
            m2b.f().i("Unity Editor version is: " + string);
        }
    }

    public qp5(Context context) {
        this.a = context;
    }

    public final boolean c(String str) throws IOException {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Nullable
    public String d() {
        return f().a;
    }

    @Nullable
    public String e() {
        return f().b;
    }

    public final b f() {
        if (this.b == null) {
            this.b = new b();
        }
        return this.b;
    }
}
