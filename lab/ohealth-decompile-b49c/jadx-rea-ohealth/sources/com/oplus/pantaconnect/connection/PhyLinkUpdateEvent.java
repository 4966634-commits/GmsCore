package com.oplus.pantaconnect.connection;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.wy3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class PhyLinkUpdateEvent extends GeneratedMessageV3 implements PhyLinkUpdateEventOrBuilder {
    public static final int LINKFREQ_FIELD_NUMBER = 3;
    public static final int LINKSTATE_FIELD_NUMBER = 1;
    public static final int LINKTYPE_FIELD_NUMBER = 2;
    public static final int NETDEVICE_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int linkFreq_;
    private int linkState_;
    private int linkType_;
    private byte memoizedIsInitialized;
    private volatile Object netDevice_;
    private static final PhyLinkUpdateEvent DEFAULT_INSTANCE = new PhyLinkUpdateEvent();
    private static final Parser<PhyLinkUpdateEvent> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PhyLinkUpdateEventOrBuilder {
        private int bitField0_;
        private int linkFreq_;
        private int linkState_;
        private int linkType_;
        private Object netDevice_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(PhyLinkUpdateEvent phyLinkUpdateEvent) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                phyLinkUpdateEvent.linkState_ = this.linkState_;
            }
            if ((i & 2) != 0) {
                phyLinkUpdateEvent.linkType_ = this.linkType_;
            }
            if ((i & 4) != 0) {
                phyLinkUpdateEvent.linkFreq_ = this.linkFreq_;
            }
            if ((i & 8) != 0) {
                phyLinkUpdateEvent.netDevice_ = this.netDevice_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.C;
        }

        public Builder clearLinkFreq() {
            this.bitField0_ &= -5;
            this.linkFreq_ = 0;
            onChanged();
            return this;
        }

        public Builder clearLinkState() {
            this.bitField0_ &= -2;
            this.linkState_ = 0;
            onChanged();
            return this;
        }

        public Builder clearLinkType() {
            this.bitField0_ &= -3;
            this.linkType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearNetDevice() {
            this.netDevice_ = PhyLinkUpdateEvent.getDefaultInstance().getNetDevice();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.C;
        }

        @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
        public int getLinkFreq() {
            return this.linkFreq_;
        }

        @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
        public int getLinkState() {
            return this.linkState_;
        }

        @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
        public int getLinkType() {
            return this.linkType_;
        }

        @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
        public String getNetDevice() {
            Object obj = this.netDevice_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.netDevice_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
        public ByteString getNetDeviceBytes() {
            Object obj = this.netDevice_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.netDevice_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.D.ensureFieldAccessorsInitialized(PhyLinkUpdateEvent.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setLinkFreq(int i) {
            this.linkFreq_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLinkState(int i) {
            this.linkState_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLinkType(int i) {
            this.linkType_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setNetDevice(String str) {
            str.getClass();
            this.netDevice_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setNetDeviceBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.netDevice_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.netDevice_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public PhyLinkUpdateEvent build() {
            PhyLinkUpdateEvent phyLinkUpdateEventBuildPartial = buildPartial();
            if (phyLinkUpdateEventBuildPartial.isInitialized()) {
                return phyLinkUpdateEventBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) phyLinkUpdateEventBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public PhyLinkUpdateEvent buildPartial() {
            PhyLinkUpdateEvent phyLinkUpdateEvent = new PhyLinkUpdateEvent(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(phyLinkUpdateEvent);
            }
            onBuilt();
            return phyLinkUpdateEvent;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public PhyLinkUpdateEvent getDefaultInstanceForType() {
            return PhyLinkUpdateEvent.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.netDevice_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.linkState_ = 0;
            this.linkType_ = 0;
            this.linkFreq_ = 0;
            this.netDevice_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof PhyLinkUpdateEvent) {
                return mergeFrom((PhyLinkUpdateEvent) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PhyLinkUpdateEvent phyLinkUpdateEvent) {
            if (phyLinkUpdateEvent == PhyLinkUpdateEvent.getDefaultInstance()) {
                return this;
            }
            if (phyLinkUpdateEvent.getLinkState() != 0) {
                setLinkState(phyLinkUpdateEvent.getLinkState());
            }
            if (phyLinkUpdateEvent.getLinkType() != 0) {
                setLinkType(phyLinkUpdateEvent.getLinkType());
            }
            if (phyLinkUpdateEvent.getLinkFreq() != 0) {
                setLinkFreq(phyLinkUpdateEvent.getLinkFreq());
            }
            if (!phyLinkUpdateEvent.getNetDevice().isEmpty()) {
                this.netDevice_ = phyLinkUpdateEvent.netDevice_;
                this.bitField0_ |= 8;
                onChanged();
            }
            mergeUnknownFields(phyLinkUpdateEvent.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.linkState_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.linkType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.linkFreq_ = codedInputStream.readInt32();
                                this.bitField0_ |= 4;
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.netDevice_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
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
    }

    public class a extends AbstractParser<PhyLinkUpdateEvent> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhyLinkUpdateEvent parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = PhyLinkUpdateEvent.newBuilder();
            try {
                builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                return builderNewBuilder.buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (UninitializedMessageException e2) {
                throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (IOException e3) {
                throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
            }
        }
    }

    public /* synthetic */ PhyLinkUpdateEvent(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static PhyLinkUpdateEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.C;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PhyLinkUpdateEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PhyLinkUpdateEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<PhyLinkUpdateEvent> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PhyLinkUpdateEvent)) {
            return super.equals(obj);
        }
        PhyLinkUpdateEvent phyLinkUpdateEvent = (PhyLinkUpdateEvent) obj;
        return getLinkState() == phyLinkUpdateEvent.getLinkState() && getLinkType() == phyLinkUpdateEvent.getLinkType() && getLinkFreq() == phyLinkUpdateEvent.getLinkFreq() && getNetDevice().equals(phyLinkUpdateEvent.getNetDevice()) && getUnknownFields().equals(phyLinkUpdateEvent.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
    public int getLinkFreq() {
        return this.linkFreq_;
    }

    @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
    public int getLinkState() {
        return this.linkState_;
    }

    @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
    public int getLinkType() {
        return this.linkType_;
    }

    @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
    public String getNetDevice() {
        Object obj = this.netDevice_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.netDevice_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.PhyLinkUpdateEventOrBuilder
    public ByteString getNetDeviceBytes() {
        Object obj = this.netDevice_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.netDevice_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<PhyLinkUpdateEvent> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.linkState_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        int i3 = this.linkType_;
        if (i3 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(2, i3);
        }
        int i4 = this.linkFreq_;
        if (i4 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(3, i4);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.netDevice_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.netDevice_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getNetDevice().hashCode() + ((((getLinkFreq() + ((((getLinkType() + ((((getLinkState() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.D.ensureFieldAccessorsInitialized(PhyLinkUpdateEvent.class, Builder.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PhyLinkUpdateEvent();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.linkState_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        int i2 = this.linkType_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(2, i2);
        }
        int i3 = this.linkFreq_;
        if (i3 != 0) {
            codedOutputStream.writeInt32(3, i3);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.netDevice_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.netDevice_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private PhyLinkUpdateEvent(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.linkState_ = 0;
        this.linkType_ = 0;
        this.linkFreq_ = 0;
        this.netDevice_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PhyLinkUpdateEvent phyLinkUpdateEvent) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(phyLinkUpdateEvent);
    }

    public static PhyLinkUpdateEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PhyLinkUpdateEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PhyLinkUpdateEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public PhyLinkUpdateEvent getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static PhyLinkUpdateEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PhyLinkUpdateEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static PhyLinkUpdateEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static PhyLinkUpdateEvent parseFrom(InputStream inputStream) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private PhyLinkUpdateEvent() {
        this.linkState_ = 0;
        this.linkType_ = 0;
        this.linkFreq_ = 0;
        this.netDevice_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.netDevice_ = "";
    }

    public static PhyLinkUpdateEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PhyLinkUpdateEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PhyLinkUpdateEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhyLinkUpdateEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
