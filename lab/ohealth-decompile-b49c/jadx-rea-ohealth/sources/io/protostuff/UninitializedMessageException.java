package io.protostuff;

import com.oplus.aiunit.vision.r4c;
import com.oplus.aiunit.vision.rqh;

/* loaded from: classes12.dex */
public final class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    public final Object targetMessage;
    public final rqh<?> targetSchema;

    public UninitializedMessageException(r4c<?> r4cVar) {
        this(r4cVar, r4cVar.a());
    }

    public <T> T getTargetMessage() {
        return (T) this.targetMessage;
    }

    public <T> rqh<T> getTargetSchema() {
        return (rqh<T>) this.targetSchema;
    }

    public UninitializedMessageException(Object obj, rqh<?> rqhVar) {
        this.targetMessage = obj;
        this.targetSchema = rqhVar;
    }

    public UninitializedMessageException(String str, r4c<?> r4cVar) {
        this(str, r4cVar, r4cVar.a());
    }

    public UninitializedMessageException(String str, Object obj, rqh<?> rqhVar) {
        super(str);
        this.targetMessage = obj;
        this.targetSchema = rqhVar;
    }
}
