package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.pb3;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes12.dex */
public final class s85 {
    public static final aia c = aia.g(AbstractJsonLexerKt.COMMA);
    public static final s85 d = a().e(new pb3.a(), true).e(pb3.b.a, false);
    public final Map<String, a> a;
    public final byte[] b;

    public static final class a {
        public final r85 a;
        public final boolean b;

        public a(r85 r85Var, boolean z) {
            this.a = (r85) jse.t(r85Var, "decompressor");
            this.b = z;
        }
    }

    public s85(r85 r85Var, boolean z, s85 s85Var) {
        String messageEncoding = r85Var.getMessageEncoding();
        jse.e(!messageEncoding.contains(Consistents.CONTACT_DOS), "Comma is currently not allowed in message encoding");
        int size = s85Var.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(s85Var.a.containsKey(r85Var.getMessageEncoding()) ? size : size + 1);
        for (a aVar : s85Var.a.values()) {
            String messageEncoding2 = aVar.a.getMessageEncoding();
            if (!messageEncoding2.equals(messageEncoding)) {
                linkedHashMap.put(messageEncoding2, new a(aVar.a, aVar.b));
            }
        }
        linkedHashMap.put(messageEncoding, new a(r85Var, z));
        this.a = Collections.unmodifiableMap(linkedHashMap);
        this.b = c.d(b()).getBytes(Charset.forName(CharEncoding.US_ASCII));
    }

    public static s85 a() {
        return new s85();
    }

    public static s85 c() {
        return d;
    }

    public Set<String> b() {
        HashSet hashSet = new HashSet(this.a.size());
        for (Map.Entry<String, a> entry : this.a.entrySet()) {
            if (entry.getValue().b) {
                hashSet.add(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public byte[] d() {
        return this.b;
    }

    public s85 e(r85 r85Var, boolean z) {
        return new s85(r85Var, z, this);
    }

    public s85() {
        this.a = new LinkedHashMap(0);
        this.b = new byte[0];
    }
}
