package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.Message.a;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.x22;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.ByteString;

/* loaded from: classes8.dex */
public abstract class Message<M extends Message<M, B>, B extends a<M, B>> implements Serializable {
    private static final long serialVersionUID = 0;
    private final transient ProtoAdapter<M> adapter;
    transient int cachedSerializedSize = 0;
    protected transient int hashCode = 0;
    private final transient ByteString unknownFields;

    public static abstract class a<T extends Message<T, B>, B extends a<T, B>> {
        public l22 a;
        public com.heytap.nearx.protobuff.wire.a b;

        public abstract T a();

        public final a<T, B> b() {
            this.b = null;
            this.a = null;
            return this;
        }
    }

    public Message(ProtoAdapter<M> protoAdapter, ByteString byteString) {
        if (protoAdapter == null) {
            throw new NullPointerException("adapter == null");
        }
        if (byteString == null) {
            throw new NullPointerException("unknownFields == null");
        }
        this.adapter = protoAdapter;
        this.unknownFields = byteString;
    }

    public final ProtoAdapter<M> adapter() {
        return this.adapter;
    }

    public final void encode(x22 x22Var) throws IOException {
        this.adapter.g(x22Var, this);
    }

    public abstract a<M, B> newBuilder();

    public String toString() {
        return this.adapter.o(this);
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.unknownFields;
        return byteString != null ? byteString : ByteString.EMPTY;
    }

    public final M withoutUnknownFields() {
        return (M) newBuilder().b().a();
    }

    public final Object writeReplace() throws ObjectStreamException {
        return new MessageSerializedForm(encode(), getClass());
    }

    public final void encode(OutputStream outputStream) throws IOException {
        this.adapter.h(outputStream, this);
    }

    public final byte[] encode() {
        return this.adapter.i(this);
    }
}
