package jackFruit;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.r9q;
import jackFruit.blueberry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class coconut extends GeneratedMessageV3 implements MessageOrBuilder {

    /* renamed from: coconut, reason: collision with root package name */
    public List<blueberry> f144coconut;

    /* renamed from: jackFruit, reason: collision with root package name */
    public byte f145jackFruit;
    public static final coconut prunes = new coconut();
    public static final C0640coconut blueberry = new C0640coconut();

    /* renamed from: jackFruit.coconut$coconut, reason: collision with other inner class name */
    public class C0640coconut extends AbstractParser<coconut> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = coconut.prunes.toBuilder();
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
        public int f146coconut;

        /* renamed from: jackFruit, reason: collision with root package name */
        public List<blueberry> f147jackFruit;
        public RepeatedFieldBuilderV3<blueberry, blueberry.jackFruit, Object> prunes;

        public jackFruit() {
            this.f147jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message build() {
            coconut coconutVarBuildPartial = buildPartial();
            if (coconutVarBuildPartial.isInitialized()) {
                return coconutVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) coconutVarBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final coconut buildPartial() {
            coconut coconutVar = new coconut(this);
            RepeatedFieldBuilderV3<blueberry, blueberry.jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
            if (repeatedFieldBuilderV3 == null) {
                if ((this.f146coconut & 1) != 0) {
                    this.f147jackFruit = Collections.unmodifiableList(this.f147jackFruit);
                    this.f146coconut &= -2;
                }
                coconutVar.f144coconut = this.f147jackFruit;
            } else {
                coconutVar.f144coconut = repeatedFieldBuilderV3.build();
            }
            onBuilt();
            return coconutVar;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return coconut.prunes;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return r9q.e;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return r9q.f.ensureFieldAccessorsInitialized(coconut.class, jackFruit.class);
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
            return coconut.prunes;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof coconut) {
                return coconut((coconut) message);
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

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.f147jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite build() {
            coconut coconutVarBuildPartial = buildPartial();
            if (coconutVarBuildPartial.isInitialized()) {
                return coconutVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) coconutVarBuildPartial);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit clear() {
            super.clear();
            this.f146coconut = 0;
            RepeatedFieldBuilderV3<blueberry, blueberry.jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
            if (repeatedFieldBuilderV3 == null) {
                this.f147jackFruit = Collections.EMPTY_LIST;
            } else {
                this.f147jackFruit = null;
                repeatedFieldBuilderV3.clear();
            }
            this.f146coconut &= -2;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof coconut) {
                return coconut((coconut) message);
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
                            if (tag != 10) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                blueberry blueberryVar = (blueberry) codedInputStream.readMessage(blueberry.mango, extensionRegistryLite);
                                RepeatedFieldBuilderV3<blueberry, blueberry.jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
                                if (repeatedFieldBuilderV3 == null) {
                                    if ((this.f146coconut & 1) == 0) {
                                        this.f147jackFruit = new ArrayList(this.f147jackFruit);
                                        this.f146coconut = 1 | this.f146coconut;
                                    }
                                    this.f147jackFruit.add(blueberryVar);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(blueberryVar);
                                }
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

        public final jackFruit coconut(coconut coconutVar) {
            if (coconutVar == coconut.prunes) {
                return this;
            }
            if (this.prunes == null) {
                if (!coconutVar.f144coconut.isEmpty()) {
                    if (this.f147jackFruit.isEmpty()) {
                        this.f147jackFruit = coconutVar.f144coconut;
                        this.f146coconut &= -2;
                    } else {
                        if ((this.f146coconut & 1) == 0) {
                            this.f147jackFruit = new ArrayList(this.f147jackFruit);
                            this.f146coconut |= 1;
                        }
                        this.f147jackFruit.addAll(coconutVar.f144coconut);
                    }
                    onChanged();
                }
            } else if (!coconutVar.f144coconut.isEmpty()) {
                if (this.prunes.isEmpty()) {
                    this.prunes.dispose();
                    RepeatedFieldBuilderV3<blueberry, blueberry.jackFruit, Object> repeatedFieldBuilderV3 = null;
                    this.prunes = null;
                    this.f147jackFruit = coconutVar.f144coconut;
                    this.f146coconut &= -2;
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        if (this.prunes == null) {
                            this.prunes = new RepeatedFieldBuilderV3<>(this.f147jackFruit, (this.f146coconut & 1) != 0, getParentForChildren(), isClean());
                            this.f147jackFruit = null;
                        }
                        repeatedFieldBuilderV3 = this.prunes;
                    }
                    this.prunes = repeatedFieldBuilderV3;
                } else {
                    this.prunes.addAllMessages(coconutVar.f144coconut);
                }
            }
            onChanged();
            return this;
        }
    }

    public coconut() {
        this.f145jackFruit = (byte) -1;
        this.f144coconut = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof coconut)) {
            return super.equals(obj);
        }
        coconut coconutVar = (coconut) obj;
        return this.f144coconut.equals(coconutVar.f144coconut) && getUnknownFields().equals(coconutVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return prunes;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<coconut> getParserForType() {
        return blueberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (int i2 = 0; i2 < this.f144coconut.size(); i2++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.f144coconut.get(i2));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = r9q.e.hashCode() + 779;
        if (this.f144coconut.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f144coconut.hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return r9q.f.ensureFieldAccessorsInitialized(coconut.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.f145jackFruit;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.f145jackFruit = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == prunes ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return prunes.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new coconut();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.f144coconut.size(); i++) {
            codedOutputStream.writeMessage(1, this.f144coconut.get(i));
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

    public coconut(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f145jackFruit = (byte) -1;
    }
}
