package com.oplus.aiunit.vision;

import com.google.firebase.encoders.proto.Protobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;

/* loaded from: classes4.dex */
public final class m6c {
    public static final m6c b = new a().a();
    public final MessagingClientEvent a;

    public static final class a {
        public MessagingClientEvent a = null;

        public m6c a() {
            return new m6c(this.a);
        }

        public a b(MessagingClientEvent messagingClientEvent) {
            this.a = messagingClientEvent;
            return this;
        }
    }

    public m6c(MessagingClientEvent messagingClientEvent) {
        this.a = messagingClientEvent;
    }

    public static a b() {
        return new a();
    }

    @Protobuf(tag = 1)
    public MessagingClientEvent a() {
        return this.a;
    }

    public byte[] c() {
        return r1f.a(this);
    }
}
