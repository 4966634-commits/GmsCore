package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.remote.b;

/* loaded from: classes4.dex */
public abstract class TokenResult {

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static abstract class a {
        @NonNull
        public abstract TokenResult a();

        @NonNull
        public abstract a b(@NonNull ResponseCode responseCode);

        @NonNull
        public abstract a c(@NonNull String str);

        @NonNull
        public abstract a d(long j);
    }

    @NonNull
    public static a a() {
        return new b.C0254b().d(0L);
    }

    @Nullable
    public abstract ResponseCode b();

    @Nullable
    public abstract String c();

    @NonNull
    public abstract long d();
}
