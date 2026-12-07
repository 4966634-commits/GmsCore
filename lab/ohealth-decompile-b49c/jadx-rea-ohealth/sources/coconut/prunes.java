package coconut;

import coconut.jackFruit;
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
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class prunes extends GeneratedMessageV3 implements MessageOrBuilder {

    /* renamed from: coconut, reason: collision with root package name */
    public List<coconut.jackFruit> f65coconut;

    /* renamed from: jackFruit, reason: collision with root package name */
    public byte f66jackFruit;
    public static final prunes prunes = new prunes();
    public static final coconut blueberry = new coconut();

    public class coconut extends AbstractParser<prunes> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = prunes.prunes.toBuilder();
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
        public int f67coconut;

        /* renamed from: jackFruit, reason: collision with root package name */
        public List<coconut.jackFruit> f68jackFruit;
        public RepeatedFieldBuilderV3<coconut.jackFruit, jackFruit.C0145jackFruit, Object> prunes;

        public jackFruit() {
            this.f68jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message build() {
            prunes prunesVarBuildPartial = buildPartial();
            if (prunesVarBuildPartial.isInitialized()) {
                return prunesVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) prunesVarBuildPartial);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit clear() {
            super.clear();
            this.f67coconut = 0;
            RepeatedFieldBuilderV3<coconut.jackFruit, jackFruit.C0145jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
            if (repeatedFieldBuilderV3 == null) {
                this.f68jackFruit = Collections.EMPTY_LIST;
            } else {
                this.f68jackFruit = null;
                repeatedFieldBuilderV3.clear();
            }
            this.f67coconut &= -2;
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final prunes buildPartial() {
            prunes prunesVar = new prunes(this);
            RepeatedFieldBuilderV3<coconut.jackFruit, jackFruit.C0145jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
            if (repeatedFieldBuilderV3 == null) {
                if ((this.f67coconut & 1) != 0) {
                    this.f68jackFruit = Collections.unmodifiableList(this.f68jackFruit);
                    this.f67coconut &= -2;
                }
                prunesVar.f65coconut = this.f68jackFruit;
            } else {
                prunesVar.f65coconut = repeatedFieldBuilderV3.build();
            }
            onBuilt();
            return prunesVar;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return prunes.prunes;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.g;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.h.ensureFieldAccessorsInitialized(prunes.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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
                                coconut.jackFruit jackfruit = (coconut.jackFruit) codedInputStream.readMessage(coconut.jackFruit.g, extensionRegistryLite);
                                RepeatedFieldBuilderV3<coconut.jackFruit, jackFruit.C0145jackFruit, Object> repeatedFieldBuilderV3 = this.prunes;
                                if (repeatedFieldBuilderV3 == null) {
                                    if ((this.f67coconut & 1) == 0) {
                                        this.f68jackFruit = new ArrayList(this.f68jackFruit);
                                        this.f67coconut = 1 | this.f67coconut;
                                    }
                                    this.f68jackFruit.add(jackfruit);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(jackfruit);
                                }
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
            return prunes.prunes;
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
            this.f68jackFruit = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite build() {
            prunes prunesVarBuildPartial = buildPartial();
            if (prunesVarBuildPartial.isInitialized()) {
                return prunesVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) prunesVarBuildPartial);
        }

        public final jackFruit coconut(prunes prunesVar) {
            if (prunesVar == prunes.prunes) {
                return this;
            }
            if (this.prunes == null) {
                if (!prunesVar.f65coconut.isEmpty()) {
                    if (this.f68jackFruit.isEmpty()) {
                        this.f68jackFruit = prunesVar.f65coconut;
                        this.f67coconut &= -2;
                    } else {
                        if ((this.f67coconut & 1) == 0) {
                            this.f68jackFruit = new ArrayList(this.f68jackFruit);
                            this.f67coconut |= 1;
                        }
                        this.f68jackFruit.addAll(prunesVar.f65coconut);
                    }
                    onChanged();
                }
            } else if (!prunesVar.f65coconut.isEmpty()) {
                if (this.prunes.isEmpty()) {
                    this.prunes.dispose();
                    RepeatedFieldBuilderV3<coconut.jackFruit, jackFruit.C0145jackFruit, Object> repeatedFieldBuilderV3 = null;
                    this.prunes = null;
                    this.f68jackFruit = prunesVar.f65coconut;
                    this.f67coconut &= -2;
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        if (this.prunes == null) {
                            this.prunes = new RepeatedFieldBuilderV3<>(this.f68jackFruit, (this.f67coconut & 1) != 0, getParentForChildren(), isClean());
                            this.f68jackFruit = null;
                        }
                        repeatedFieldBuilderV3 = this.prunes;
                    }
                    this.prunes = repeatedFieldBuilderV3;
                } else {
                    this.prunes.addAllMessages(prunesVar.f65coconut);
                }
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof prunes) {
                return coconut((prunes) message);
            }
            super.mergeFrom(message);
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
    }

    public prunes() {
        this.f66jackFruit = (byte) -1;
        this.f65coconut = Collections.EMPTY_LIST;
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
        return this.f65coconut.equals(prunesVar.f65coconut) && getUnknownFields().equals(prunesVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return prunes;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<prunes> getParserForType() {
        return blueberry;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (int i2 = 0; i2 < this.f65coconut.size(); i2++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.f65coconut.get(i2));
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
        int iHashCode = u5q.g.hashCode() + 779;
        if (this.f65coconut.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f65coconut.hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.h.ensureFieldAccessorsInitialized(prunes.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.f66jackFruit;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.f66jackFruit = (byte) 1;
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
        return new prunes();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.f65coconut.size(); i++) {
            codedOutputStream.writeMessage(1, this.f65coconut.get(i));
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

    public prunes(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f66jackFruit = (byte) -1;
    }
}
