package coconut;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class d extends GeneratedMessageV3 implements MessageOrBuilder {

    /* renamed from: coconut, reason: collision with root package name */
    public List<ByteString> f49coconut;

    /* renamed from: jackFruit, reason: collision with root package name */
    public byte f50jackFruit;
    public static final d prunes = new d();
    public static final coconut blueberry = new coconut();

    public class coconut extends AbstractParser<d> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = d.prunes.toBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
                return builder.buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builder.buildPartial());
            } catch (UninitializedMessageException e2) {
                throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            } catch (IOException e3) {
                throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builder.buildPartial());
            }
        }
    }

    public static final class jackFruit extends GeneratedMessageV3.Builder<jackFruit> implements MessageOrBuilder {

        /* renamed from: coconut, reason: collision with root package name */
        public int f51coconut;

        /* renamed from: jackFruit, reason: collision with root package name */
        public List<ByteString> f52jackFruit;

        public jackFruit() {
            this.f52jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder clear() {
            super.clear();
            this.f51coconut = 0;
            this.f52jackFruit = Collections.EMPTY_LIST;
            return this;
        }

        public final void coconut(ByteString byteString) {
            byteString.getClass();
            if ((this.f51coconut & 1) == 0) {
                this.f52jackFruit = new ArrayList(this.f52jackFruit);
                this.f51coconut |= 1;
            }
            this.f52jackFruit.add(byteString);
            onChanged();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return d.prunes;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.k;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.l.ensureFieldAccessorsInitialized(d.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final d buildPartial() {
            d dVar = new d(this);
            if ((this.f51coconut & 1) != 0) {
                this.f52jackFruit = Collections.unmodifiableList(this.f52jackFruit);
                this.f51coconut &= -2;
            }
            dVar.f49coconut = this.f52jackFruit;
            onBuilt();
            return dVar;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                ByteString bytes = codedInputStream.readBytes();
                                if ((this.f51coconut & 1) == 0) {
                                    this.f52jackFruit = new ArrayList(this.f52jackFruit);
                                    this.f51coconut = 1 | this.f51coconut;
                                }
                                this.f52jackFruit.add(bytes);
                            } else if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } catch (Throwable th) {
                    onChanged();
                    throw th;
                }
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            return d.prunes;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.f52jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder clear() {
            super.clear();
            this.f51coconut = 0;
            this.f52jackFruit = Collections.EMPTY_LIST;
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder clear() {
            super.clear();
            this.f51coconut = 0;
            this.f52jackFruit = Collections.EMPTY_LIST;
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final d build() {
            d dVarBuildPartial = buildPartial();
            if (dVarBuildPartial.isInitialized()) {
                return dVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) dVarBuildPartial);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite.Builder clear() {
            super.clear();
            this.f51coconut = 0;
            this.f52jackFruit = Collections.EMPTY_LIST;
            return this;
        }

        public final jackFruit coconut(d dVar) {
            if (dVar == d.prunes) {
                return this;
            }
            if (!dVar.f49coconut.isEmpty()) {
                if (this.f52jackFruit.isEmpty()) {
                    this.f52jackFruit = dVar.f49coconut;
                    this.f51coconut &= -2;
                } else {
                    if ((this.f51coconut & 1) == 0) {
                        this.f52jackFruit = new ArrayList(this.f52jackFruit);
                        this.f51coconut |= 1;
                    }
                    this.f52jackFruit.addAll(dVar.f49coconut);
                }
                onChanged();
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof d) {
                return coconut((d) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof d) {
                return coconut((d) message);
            }
            super.mergeFrom(message);
            return this;
        }
    }

    public d() {
        this.f50jackFruit = (byte) -1;
        this.f49coconut = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == prunes ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return super.equals(obj);
        }
        d dVar = (d) obj;
        return this.f49coconut.equals(dVar.f49coconut) && getUnknownFields().equals(dVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return prunes;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<d> getParserForType() {
        return blueberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeBytesSizeNoTag = 0;
        for (int i2 = 0; i2 < this.f49coconut.size(); i2++) {
            iComputeBytesSizeNoTag += CodedOutputStream.computeBytesSizeNoTag(this.f49coconut.get(i2));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + this.f49coconut.size() + iComputeBytesSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = u5q.k.hashCode() + 779;
        if (this.f49coconut.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f49coconut.hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.l.ensureFieldAccessorsInitialized(d.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.f50jackFruit;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.f50jackFruit = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return prunes.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.f49coconut.size(); i++) {
            codedOutputStream.writeBytes(1, this.f49coconut.get(i));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        return prunes;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return prunes.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new jackFruit(builderParent);
    }

    public d(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f50jackFruit = (byte) -1;
    }
}
