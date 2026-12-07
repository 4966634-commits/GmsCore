package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public interface hca {

    public static abstract class a {
        public static a a(String str, FirebaseInstallationId xr7Var) {
            return new hx0(str, xr7Var.getFid(), xr7Var.getAuthToken());
        }

        public static a b(String str) {
            return new hx0(str, null, null);
        }

        @NonNull
        public abstract String c();

        @Nullable
        public abstract String d();

        @Nullable
        public abstract String e();
    }

    a a();
}
