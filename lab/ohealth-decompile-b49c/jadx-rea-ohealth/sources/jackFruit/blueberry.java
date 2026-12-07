package jackFruit;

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
import com.oplus.aiunit.vision.r9q;
import java.io.IOException;

/* loaded from: classes12.dex */
public final class blueberry extends GeneratedMessageV3 implements MessageOrBuilder {
    public volatile Object blueberry;

    /* renamed from: coconut, reason: collision with root package name */
    public volatile Object f140coconut;
    public byte cranberry;

    /* renamed from: jackFruit, reason: collision with root package name */
    public volatile Object f141jackFruit;
    public ByteString prunes;
    public static final blueberry raspberry = new blueberry();
    public static final coconut mango = new coconut();

    public class coconut extends AbstractParser<blueberry> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = blueberry.raspberry.toBuilder();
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
        public ByteString blueberry;

        /* renamed from: coconut, reason: collision with root package name */
        public int f142coconut;
        public Object cranberry;

        /* renamed from: jackFruit, reason: collision with root package name */
        public Object f143jackFruit;
        public Object prunes;

        public jackFruit() {
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message build() {
            blueberry blueberryVarBuildPartial = buildPartial();
            if (blueberryVarBuildPartial.isInitialized()) {
                return blueberryVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) blueberryVarBuildPartial);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder clear() {
            super.clear();
            this.f142coconut = 0;
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final blueberry buildPartial() {
            blueberry blueberryVar = new blueberry(this);
            int i = this.f142coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    blueberryVar.f140coconut = this.f143jackFruit;
                }
                if ((i & 2) != 0) {
                    blueberryVar.f141jackFruit = this.prunes;
                }
                if ((i & 4) != 0) {
                    blueberryVar.prunes = this.blueberry;
                }
                if ((i & 8) != 0) {
                    blueberryVar.blueberry = this.cranberry;
                }
            }
            onBuilt();
            return blueberryVar;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return blueberry.raspberry;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return r9q.a;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return r9q.b.ensureFieldAccessorsInitialized(blueberry.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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
            return blueberry.raspberry;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof blueberry) {
                return coconut((blueberry) message);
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

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite build() {
            blueberry blueberryVarBuildPartial = buildPartial();
            if (blueberryVarBuildPartial.isInitialized()) {
                return blueberryVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) blueberryVarBuildPartial);
        }

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder clear() {
            super.clear();
            this.f142coconut = 0;
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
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
                                this.f143jackFruit = codedInputStream.readStringRequireUtf8();
                                this.f142coconut |= 1;
                            } else if (tag == 18) {
                                this.prunes = codedInputStream.readStringRequireUtf8();
                                this.f142coconut |= 2;
                            } else if (tag == 26) {
                                this.blueberry = codedInputStream.readBytes();
                                this.f142coconut |= 4;
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.cranberry = codedInputStream.readStringRequireUtf8();
                                this.f142coconut |= 8;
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

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder clear() {
            super.clear();
            this.f142coconut = 0;
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
            return this;
        }

        public final jackFruit coconut(blueberry blueberryVar) {
            if (blueberryVar == blueberry.raspberry) {
                return this;
            }
            if (!blueberryVar.getSsid().isEmpty()) {
                this.f143jackFruit = blueberryVar.f140coconut;
                this.f142coconut |= 1;
                onChanged();
            }
            if (!blueberryVar.jackFruit().isEmpty()) {
                this.prunes = blueberryVar.f141jackFruit;
                this.f142coconut |= 2;
                onChanged();
            }
            ByteString byteString = blueberryVar.prunes;
            if (byteString != ByteString.EMPTY) {
                byteString.getClass();
                this.blueberry = byteString;
                this.f142coconut |= 4;
                onChanged();
            }
            if (!blueberryVar.coconut().isEmpty()) {
                this.cranberry = blueberryVar.blueberry;
                this.f142coconut |= 8;
                onChanged();
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite.Builder clear() {
            super.clear();
            this.f142coconut = 0;
            this.f143jackFruit = "";
            this.prunes = "";
            this.blueberry = ByteString.EMPTY;
            this.cranberry = "";
            return this;
        }
    }

    public blueberry() {
        this.f140coconut = "";
        this.f141jackFruit = "";
        ByteString byteString = ByteString.EMPTY;
        this.prunes = byteString;
        this.blueberry = "";
        this.cranberry = (byte) -1;
        this.f140coconut = "";
        this.f141jackFruit = "";
        this.prunes = byteString;
        this.blueberry = "";
    }

    public final String coconut() {
        Object obj = this.blueberry;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.blueberry = stringUtf8;
        return stringUtf8;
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
        return getSsid().equals(blueberryVar.getSsid()) && jackFruit().equals(blueberryVar.jackFruit()) && this.prunes.equals(blueberryVar.prunes) && coconut().equals(blueberryVar.coconut()) && getUnknownFields().equals(blueberryVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return raspberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<blueberry> getParserForType() {
        return mango;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.f140coconut) ? GeneratedMessageV3.computeStringSize(1, this.f140coconut) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.f141jackFruit)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.f141jackFruit);
        }
        if (!this.prunes.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(3, this.prunes);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.blueberry)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.blueberry);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public final String getSsid() {
        Object obj = this.f140coconut;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.f140coconut = stringUtf8;
        return stringUtf8;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((coconut().hashCode() + ((((this.prunes.hashCode() + ((((jackFruit().hashCode() + ((((getSsid().hashCode() + ((((r9q.a.hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return r9q.b.ensureFieldAccessorsInitialized(blueberry.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.cranberry;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.cranberry = (byte) 1;
        return true;
    }

    public final String jackFruit() {
        Object obj = this.f141jackFruit;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.f141jackFruit = stringUtf8;
        return stringUtf8;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return raspberry.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new blueberry();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: prunes, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == raspberry ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.f140coconut)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.f140coconut);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.f141jackFruit)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.f141jackFruit);
        }
        if (!this.prunes.isEmpty()) {
            codedOutputStream.writeBytes(3, this.prunes);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.blueberry)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.blueberry);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        return raspberry;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return raspberry.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new jackFruit(builderParent);
    }

    public blueberry(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f140coconut = "";
        this.f141jackFruit = "";
        this.prunes = ByteString.EMPTY;
        this.blueberry = "";
        this.cranberry = (byte) -1;
    }
}
