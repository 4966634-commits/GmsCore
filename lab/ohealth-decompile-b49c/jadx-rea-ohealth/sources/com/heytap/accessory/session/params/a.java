package com.heytap.accessory.session.params;

import com.heytap.accessory.utils.buffer.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class a {
    public int a;
    public Buffer b;
    public List<C0295a> c = new ArrayList();
    public List<Long> d = new ArrayList();
    public int e;
    public byte f;
    public int g;
    public byte[] h;
    public byte i;
    public byte j;

    /* renamed from: com.heytap.accessory.session.params.a$a, reason: collision with other inner class name */
    public static class C0295a {
        public int a;
        public byte b;
        public C0296a c = new C0296a();

        /* renamed from: com.heytap.accessory.session.params.a$a$a, reason: collision with other inner class name */
        public static final class C0296a {
            public byte a;
            public byte b;

            public String toString() {
                return "QosParams{classType=" + ((int) this.a) + ", type=" + ((int) this.b) + AbstractJsonLexerKt.END_OBJ;
            }
        }

        public String toString() {
            return "ChannelRecord{channelId=" + this.a + ", payloadType=" + ((int) this.b) + ", qosParams=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public List<Integer> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0295a> it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().a));
        }
        return arrayList;
    }

    public String toString() {
        return "ProtocolMessageParams{remoteAgentId=" + this.a + ", certificate=" + this.b + ", channelInfoRecords=" + this.c + ", localAgentId=" + this.e + ", messageType=" + ((int) this.f) + ", nSessions=" + this.g + ", profileId=" + Arrays.toString(this.h) + ", sessionIds=" + this.d + ", statusCode=" + ((int) this.i) + ", runningState=" + ((int) this.j) + AbstractJsonLexerKt.END_OBJ;
    }
}
