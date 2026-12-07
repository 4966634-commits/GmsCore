package com.oplus.accountsdk.base.account.ticket;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@Keep
/* loaded from: classes11.dex */
public class AcTicketParam {

    @Nullable
    private final String appK;

    @Nullable
    private final String deviceId;

    @NonNull
    private final String guid;

    @NonNull
    private final String source;

    @NonNull
    private final String userToken;

    public static class b {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public AcTicketParam f() {
            String str = this.d;
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("source is required");
            }
            String str2 = this.e;
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("guid is required");
            }
            return new AcTicketParam(this);
        }

        public b g(String str) {
            this.e = str;
            return this;
        }

        public b h(String str) {
            this.a = str;
            return this;
        }

        public b i(String str) {
            this.c = str;
            return this;
        }

        public b j(String str) {
            this.d = str;
            return this;
        }

        public b k(String str) {
            this.b = str;
            return this;
        }
    }

    public static b builder() {
        return new b();
    }

    @Nullable
    public String getAppK() {
        return this.appK;
    }

    @Nullable
    public String getDeviceId() {
        return this.deviceId;
    }

    @NonNull
    public String getGuid() {
        return this.guid;
    }

    @NonNull
    public String getSource() {
        return this.source;
    }

    @NonNull
    public String getUserToken() {
        return this.userToken;
    }

    private AcTicketParam(b bVar) {
        this.appK = bVar.a;
        this.userToken = bVar.b;
        this.deviceId = bVar.c;
        this.source = bVar.d;
        this.guid = bVar.e;
    }
}
