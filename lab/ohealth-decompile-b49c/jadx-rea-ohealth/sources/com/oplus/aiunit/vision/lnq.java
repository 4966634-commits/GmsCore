package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class lnq implements nw6 {
    public static final dcd d = new dcd() { // from class: com.oplus.aiunit.vision.inq
        @Override // com.oplus.aiunit.vision.lw6
        public final void a(Object obj, ecd ecdVar) {
            dcd dcdVar = lnq.d;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final dcd c = d;

    @Override // com.oplus.aiunit.vision.nw6
    @NonNull
    public final /* bridge */ /* synthetic */ nw6 a(@NonNull Class cls, @NonNull dcd dcdVar) {
        this.a.put(cls, dcdVar);
        this.b.remove(cls);
        return this;
    }

    public final qnq b() {
        return new qnq(new HashMap(this.a), new HashMap(this.b), this.c);
    }
}
