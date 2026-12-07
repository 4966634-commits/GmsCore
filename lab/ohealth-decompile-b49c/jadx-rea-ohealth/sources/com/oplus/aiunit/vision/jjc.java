package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public interface jjc {

    public static class a {
        public final int a;
        public final MessageEvent b;
        public final MessageEvent c;
        public String d;

        public a(int i, MessageEvent messageEvent, MessageEvent messageEvent2) {
            this.a = i;
            this.b = messageEvent;
            this.c = messageEvent2;
        }

        public String a() {
            int i = this.a;
            return i == 1 ? "SUCCESS" : i == 2 ? "SEND_MSG_FAIL" : i == 3 ? "WAIT_RESPONSE_MSG_TIMEOUT" : "";
        }

        public String b() {
            return this.d;
        }

        @NonNull
        public MessageEvent c() {
            return this.b;
        }

        public MessageEvent d() {
            return this.c;
        }

        public boolean e() {
            return this.a == 1;
        }

        public boolean f() {
            return this.a == 3;
        }

        public void g(String str) {
            this.d = str;
        }

        public String toString() {
            return "MsgResult{code=" + this.a + ", respMsg=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }
    }

    void e(a aVar);
}
