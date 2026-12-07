package coconut;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class blueberry extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final blueberry cranberry = new blueberry();
    public static final coconut raspberry = new coconut();
    public byte blueberry;

    /* renamed from: coconut, reason: collision with root package name */
    public int f39coconut;

    /* renamed from: jackFruit, reason: collision with root package name */
    public boolean f40jackFruit;
    public long prunes;

    public class coconut extends AbstractParser<blueberry> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = blueberry.cranberry.toBuilder();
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
        public long blueberry;

        /* renamed from: coconut, reason: collision with root package name */
        public int f41coconut;

        /* renamed from: jackFruit, reason: collision with root package name */
        public int f42jackFruit;
        public boolean prunes;

        public jackFruit() {
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder clear() {
            super.clear();
            this.f41coconut = 0;
            this.f42jackFruit = 0;
            this.prunes = false;
            this.blueberry = 0L;
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final blueberry build() {
            blueberry blueberryVarBuildPartial = buildPartial();
            if (blueberryVarBuildPartial.isInitialized()) {
                return blueberryVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) blueberryVarBuildPartial);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return blueberry.cranberry;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.i;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.j.ensureFieldAccessorsInitialized(blueberry.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final blueberry buildPartial() {
            blueberry blueberryVar = new blueberry(this);
            int i = this.f41coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    blueberryVar.f39coconut = this.f42jackFruit;
                }
                if ((i & 2) != 0) {
                    blueberryVar.f40jackFruit = this.prunes;
                }
                if ((i & 4) != 0) {
                    blueberryVar.prunes = this.blueberry;
                }
            }
            onBuilt();
            return blueberryVar;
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
                            if (tag == 8) {
                                this.f42jackFruit = codedInputStream.readInt32();
                                this.f41coconut |= 1;
                            } else if (tag == 16) {
                                this.prunes = codedInputStream.readBool();
                                this.f41coconut |= 2;
                            } else if (tag == 24) {
                                this.blueberry = codedInputStream.readInt64();
                                this.f41coconut |= 4;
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

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            return blueberry.cranberry;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        public final jackFruit coconut(blueberry blueberryVar) {
            if (blueberryVar == blueberry.cranberry) {
                return this;
            }
            int i = blueberryVar.f39coconut;
            if (i != 0) {
                coconut(i);
            }
            boolean z = blueberryVar.f40jackFruit;
            if (z) {
                coconut(z);
            }
            long j = blueberryVar.prunes;
            if (j != 0) {
                coconut(j);
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder clear() {
            super.clear();
            this.f41coconut = 0;
            this.f42jackFruit = 0;
            this.prunes = false;
            this.blueberry = 0L;
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder clear() {
            super.clear();
            this.f41coconut = 0;
            this.f42jackFruit = 0;
            this.prunes = false;
            this.blueberry = 0L;
            return this;
        }

        public final jackFruit coconut(int i) {
            this.f42jackFruit = i;
            this.f41coconut |= 1;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof blueberry) {
                return coconut((blueberry) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite.Builder clear() {
            super.clear();
            this.f41coconut = 0;
            this.f42jackFruit = 0;
            this.prunes = false;
            this.blueberry = 0L;
            return this;
        }

        public final jackFruit coconut(long j) {
            this.blueberry = j;
            this.f41coconut |= 4;
            onChanged();
            return this;
        }

        public final jackFruit coconut(boolean z) {
            this.prunes = z;
            this.f41coconut |= 2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof blueberry) {
                return coconut((blueberry) message);
            }
            super.mergeFrom(message);
            return this;
        }
    }

    public blueberry() {
        this.f39coconut = 0;
        this.f40jackFruit = false;
        this.prunes = 0L;
        this.blueberry = (byte) -1;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == cranberry ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof blueberry)) {
            return super.equals(obj);
        }
        blueberry blueberryVar = (blueberry) obj;
        return this.f39coconut == blueberryVar.f39coconut && this.f40jackFruit == blueberryVar.f40jackFruit && this.prunes == blueberryVar.prunes && getUnknownFields().equals(blueberryVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return cranberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<blueberry> getParserForType() {
        return raspberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.f39coconut;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        boolean z = this.f40jackFruit;
        if (z) {
            iComputeInt32Size += CodedOutputStream.computeBoolSize(2, z);
        }
        long j = this.prunes;
        if (j != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt64Size(3, j);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashLong(this.prunes) + ((((Internal.hashBoolean(this.f40jackFruit) + ((((((((u5q.i.hashCode() + 779) * 37) + 1) * 53) + this.f39coconut) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.j.ensureFieldAccessorsInitialized(blueberry.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.blueberry;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.blueberry = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return cranberry.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new blueberry();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.f39coconut;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        boolean z = this.f40jackFruit;
        if (z) {
            codedOutputStream.writeBool(2, z);
        }
        long j = this.prunes;
        if (j != 0) {
            codedOutputStream.writeInt64(3, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        return cranberry;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return cranberry.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new jackFruit(builderParent);
    }

    public blueberry(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f39coconut = 0;
        this.f40jackFruit = false;
        this.prunes = 0L;
        this.blueberry = (byte) -1;
    }
}
