package jackFruit;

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
import com.oplus.aiunit.vision.r9q;
import java.io.IOException;

/* loaded from: classes12.dex */
public final class prunes extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final prunes cranberry = new prunes();
    public static final coconut raspberry = new coconut();
    public byte blueberry;

    /* renamed from: coconut, reason: collision with root package name */
    public boolean f148coconut;

    /* renamed from: jackFruit, reason: collision with root package name */
    public boolean f149jackFruit;
    public boolean prunes;

    public class coconut extends AbstractParser<prunes> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = prunes.cranberry.toBuilder();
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
        public boolean blueberry;

        /* renamed from: coconut, reason: collision with root package name */
        public int f150coconut;

        /* renamed from: jackFruit, reason: collision with root package name */
        public boolean f151jackFruit;
        public boolean prunes;

        public jackFruit() {
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder clear() {
            super.clear();
            this.f150coconut = 0;
            this.f151jackFruit = false;
            this.prunes = false;
            this.blueberry = false;
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final prunes build() {
            prunes prunesVarBuildPartial = buildPartial();
            if (prunesVarBuildPartial.isInitialized()) {
                return prunesVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) prunesVarBuildPartial);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return prunes.cranberry;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return r9q.c;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return r9q.d.ensureFieldAccessorsInitialized(prunes.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final prunes buildPartial() {
            prunes prunesVar = new prunes(this);
            int i = this.f150coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    prunesVar.f148coconut = this.f151jackFruit;
                }
                if ((i & 2) != 0) {
                    prunesVar.f149jackFruit = this.prunes;
                }
                if ((i & 4) != 0) {
                    prunesVar.prunes = this.blueberry;
                }
            }
            onBuilt();
            return prunesVar;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        public final jackFruit prunes(boolean z) {
            this.f151jackFruit = z;
            this.f150coconut |= 1;
            onChanged();
            return this;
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
            return prunes.cranberry;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof prunes) {
                return coconut((prunes) message);
            }
            super.mergeFrom(message);
            return this;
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

        public final jackFruit coconut(prunes prunesVar) {
            if (prunesVar == prunes.cranberry) {
                return this;
            }
            boolean z = prunesVar.f148coconut;
            if (z) {
                prunes(z);
            }
            boolean z2 = prunesVar.f149jackFruit;
            if (z2) {
                jackFruit(z2);
            }
            boolean z3 = prunesVar.prunes;
            if (z3) {
                coconut(z3);
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder clear() {
            super.clear();
            this.f150coconut = 0;
            this.f151jackFruit = false;
            this.prunes = false;
            this.blueberry = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof prunes) {
                return coconut((prunes) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder clear() {
            super.clear();
            this.f150coconut = 0;
            this.f151jackFruit = false;
            this.prunes = false;
            this.blueberry = false;
            return this;
        }

        public final jackFruit jackFruit(boolean z) {
            this.prunes = z;
            this.f150coconut |= 2;
            onChanged();
            return this;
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
                                this.f151jackFruit = codedInputStream.readBool();
                                this.f150coconut |= 1;
                            } else if (tag == 16) {
                                this.prunes = codedInputStream.readBool();
                                this.f150coconut |= 2;
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.blueberry = codedInputStream.readBool();
                                this.f150coconut |= 4;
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

        public final jackFruit coconut(boolean z) {
            this.blueberry = z;
            this.f150coconut |= 4;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite.Builder clear() {
            super.clear();
            this.f150coconut = 0;
            this.f151jackFruit = false;
            this.prunes = false;
            this.blueberry = false;
            return this;
        }
    }

    public prunes() {
        this.f148coconut = false;
        this.f149jackFruit = false;
        this.prunes = false;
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
        if (!(obj instanceof prunes)) {
            return super.equals(obj);
        }
        prunes prunesVar = (prunes) obj;
        return this.f148coconut == prunesVar.f148coconut && this.f149jackFruit == prunesVar.f149jackFruit && this.prunes == prunesVar.prunes && getUnknownFields().equals(prunesVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return cranberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<prunes> getParserForType() {
        return raspberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        boolean z = this.f148coconut;
        int iComputeBoolSize = z ? CodedOutputStream.computeBoolSize(1, z) : 0;
        boolean z2 = this.f149jackFruit;
        if (z2) {
            iComputeBoolSize += CodedOutputStream.computeBoolSize(2, z2);
        }
        boolean z3 = this.prunes;
        if (z3) {
            iComputeBoolSize += CodedOutputStream.computeBoolSize(3, z3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeBoolSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashBoolean(this.prunes) + ((((Internal.hashBoolean(this.f149jackFruit) + ((((Internal.hashBoolean(this.f148coconut) + ((((r9q.c.hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return r9q.d.ensureFieldAccessorsInitialized(prunes.class, jackFruit.class);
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
        return new prunes();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        boolean z = this.f148coconut;
        if (z) {
            codedOutputStream.writeBool(1, z);
        }
        boolean z2 = this.f149jackFruit;
        if (z2) {
            codedOutputStream.writeBool(2, z2);
        }
        boolean z3 = this.prunes;
        if (z3) {
            codedOutputStream.writeBool(3, z3);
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

    public prunes(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f148coconut = false;
        this.f149jackFruit = false;
        this.prunes = false;
        this.blueberry = (byte) -1;
    }
}
