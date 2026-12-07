package io.protostuff.runtime;

import com.oplus.aiunit.vision.loe;
import com.oplus.aiunit.vision.rqh;

/* loaded from: classes12.dex */
public abstract class f extends i {
    public final loe<Object> b;

    public class a extends loe<Object> {
        public a(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public f(IdStrategy idStrategy) {
        super(idStrategy);
        this.b = new a(this);
    }
}
