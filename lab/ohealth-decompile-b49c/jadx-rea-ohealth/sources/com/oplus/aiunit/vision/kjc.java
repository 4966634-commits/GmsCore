package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public interface kjc {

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

        public int a() {
            return this.a;
        }

        public String b() {
            int i = this.a;
            return i == 1 ? "SUCCESS" : i == 2 ? "SEND_MSG_FAIL" : i == 3 ? "WAIT_RESPONSE_MSG_TIMEOUT" : "";
        }

        public MessageEvent c() {
            return this.c;
        }

        public boolean d() {
            return this.a == 1;
        }

        public boolean e() {
            return this.a == 3;
        }

        public void f(String str) {
            this.d = str;
        }

        public String toString() {
            return "MsgResult{code=" + this.a + ", respMsg=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }
    }

    void a(a aVar);
}
