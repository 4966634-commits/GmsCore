package com.oplus.pantaconnect.discovery;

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
import com.oplus.aiunit.vision.ka6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class DiscoveredServiceItem extends GeneratedMessageV3 implements DiscoveredServiceItemOrBuilder {
    public static final int ACCOUNTHASH_FIELD_NUMBER = 3;
    public static final int DEVICETYPE_FIELD_NUMBER = 2;
    public static final int DISPLAYNAME_FIELD_NUMBER = 5;
    public static final int DISTANCE_FIELD_NUMBER = 8;
    public static final int HOSTADDRESS_FIELD_NUMBER = 4;
    public static final int HOSTNAME_FIELD_NUMBER = 6;
    public static final int PROTOCOLDEVICEID_FIELD_NUMBER = 1;
    public static final int ROLEINTENT_FIELD_NUMBER = 9;
    public static final int SERVICEDATA_FIELD_NUMBER = 7;
    private static final long serialVersionUID = 0;
    private ByteString accountHash_;
    private int deviceType_;
    private volatile Object displayName_;
    private float distance_;
    private volatile Object hostAddress_;
    private volatile Object hostName_;
    private byte memoizedIsInitialized;
    private volatile Object protocolDeviceId_;
    private int roleIntent_;
    private ByteString serviceData_;
    private static final DiscoveredServiceItem DEFAULT_INSTANCE = new DiscoveredServiceItem();
    private static final Parser<DiscoveredServiceItem> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DiscoveredServiceItemOrBuilder {
        private ByteString accountHash_;
        private int bitField0_;
        private int deviceType_;
        private Object displayName_;
        private float distance_;
        private Object hostAddress_;
        private Object hostName_;
        private Object protocolDeviceId_;
        private int roleIntent_;
        private ByteString serviceData_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DiscoveredServiceItem discoveredServiceItem) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                discoveredServiceItem.protocolDeviceId_ = this.protocolDeviceId_;
            }
            if ((i & 2) != 0) {
                discoveredServiceItem.deviceType_ = this.deviceType_;
            }
            if ((i & 4) != 0) {
                discoveredServiceItem.accountHash_ = this.accountHash_;
            }
            if ((i & 8) != 0) {
                discoveredServiceItem.hostAddress_ = this.hostAddress_;
            }
            if ((i & 16) != 0) {
                discoveredServiceItem.displayName_ = this.displayName_;
            }
            if ((i & 32) != 0) {
                discoveredServiceItem.hostName_ = this.hostName_;
            }
            if ((i & 64) != 0) {
                discoveredServiceItem.serviceData_ = this.serviceData_;
            }
            if ((i & 128) != 0) {
                discoveredServiceItem.distance_ = this.distance_;
            }
            if ((i & 256) != 0) {
                discoveredServiceItem.roleIntent_ = this.roleIntent_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.m;
        }

        public Builder clearAccountHash() {
            this.bitField0_ &= -5;
            this.accountHash_ = DiscoveredServiceItem.getDefaultInstance().getAccountHash();
            onChanged();
            return this;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -3;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = DiscoveredServiceItem.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearDistance() {
            this.bitField0_ &= -129;
            this.distance_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearHostAddress() {
            this.hostAddress_ = DiscoveredServiceItem.getDefaultInstance().getHostAddress();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearHostName() {
            this.hostName_ = DiscoveredServiceItem.getDefaultInstance().getHostName();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearProtocolDeviceId() {
            this.protocolDeviceId_ = DiscoveredServiceItem.getDefaultInstance().getProtocolDeviceId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearRoleIntent() {
            this.bitField0_ &= -257;
            this.roleIntent_ = 0;
            onChanged();
            return this;
        }

        public Builder clearServiceData() {
            this.bitField0_ &= -65;
            this.serviceData_ = DiscoveredServiceItem.getDefaultInstance().getServiceData();
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getAccountHash() {
            return this.accountHash_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.m;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.displayName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.displayName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public float getDistance() {
            return this.distance_;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public String getHostAddress() {
            Object obj = this.hostAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.hostAddress_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getHostAddressBytes() {
            Object obj = this.hostAddress_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.hostAddress_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public String getHostName() {
            Object obj = this.hostName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.hostName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getHostNameBytes() {
            Object obj = this.hostName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.hostName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public String getProtocolDeviceId() {
            Object obj = this.protocolDeviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.protocolDeviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getProtocolDeviceIdBytes() {
            Object obj = this.protocolDeviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.protocolDeviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public int getRoleIntent() {
            return this.roleIntent_;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
        public ByteString getServiceData() {
            return this.serviceData_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ka6.n.ensureFieldAccessorsInitialized(DiscoveredServiceItem.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAccountHash(ByteString byteString) {
            byteString.getClass();
            this.accountHash_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.displayName_ = byteString;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setDistance(float f) {
            this.distance_ = f;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setHostAddress(String str) {
            str.getClass();
            this.hostAddress_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setHostAddressBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.hostAddress_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setHostName(String str) {
            str.getClass();
            this.hostName_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setHostNameBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.hostName_ = byteString;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setProtocolDeviceId(String str) {
            str.getClass();
            this.protocolDeviceId_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setProtocolDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.protocolDeviceId_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setRoleIntent(int i) {
            this.roleIntent_ = i;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setServiceData(ByteString byteString) {
            byteString.getClass();
            this.serviceData_ = byteString;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.protocolDeviceId_ = "";
            ByteString byteString = ByteString.EMPTY;
            this.accountHash_ = byteString;
            this.hostAddress_ = "";
            this.displayName_ = "";
            this.hostName_ = "";
            this.serviceData_ = byteString;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveredServiceItem build() {
            DiscoveredServiceItem discoveredServiceItemBuildPartial = buildPartial();
            if (discoveredServiceItemBuildPartial.isInitialized()) {
                return discoveredServiceItemBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) discoveredServiceItemBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveredServiceItem buildPartial() {
            DiscoveredServiceItem discoveredServiceItem = new DiscoveredServiceItem(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(discoveredServiceItem);
            }
            onBuilt();
            return discoveredServiceItem;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DiscoveredServiceItem getDefaultInstanceForType() {
            return DiscoveredServiceItem.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.protocolDeviceId_ = "";
            this.deviceType_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.accountHash_ = byteString;
            this.hostAddress_ = "";
            this.displayName_ = "";
            this.hostName_ = "";
            this.serviceData_ = byteString;
            this.distance_ = 0.0f;
            this.roleIntent_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DiscoveredServiceItem) {
                return mergeFrom((DiscoveredServiceItem) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.protocolDeviceId_ = "";
            ByteString byteString = ByteString.EMPTY;
            this.accountHash_ = byteString;
            this.hostAddress_ = "";
            this.displayName_ = "";
            this.hostName_ = "";
            this.serviceData_ = byteString;
        }

        public Builder mergeFrom(DiscoveredServiceItem discoveredServiceItem) {
            if (discoveredServiceItem == DiscoveredServiceItem.getDefaultInstance()) {
                return this;
            }
            if (!discoveredServiceItem.getProtocolDeviceId().isEmpty()) {
                this.protocolDeviceId_ = discoveredServiceItem.protocolDeviceId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (discoveredServiceItem.getDeviceType() != 0) {
                setDeviceType(discoveredServiceItem.getDeviceType());
            }
            ByteString accountHash = discoveredServiceItem.getAccountHash();
            ByteString byteString = ByteString.EMPTY;
            if (accountHash != byteString) {
                setAccountHash(discoveredServiceItem.getAccountHash());
            }
            if (!discoveredServiceItem.getHostAddress().isEmpty()) {
                this.hostAddress_ = discoveredServiceItem.hostAddress_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (!discoveredServiceItem.getDisplayName().isEmpty()) {
                this.displayName_ = discoveredServiceItem.displayName_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (!discoveredServiceItem.getHostName().isEmpty()) {
                this.hostName_ = discoveredServiceItem.hostName_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (discoveredServiceItem.getServiceData() != byteString) {
                setServiceData(discoveredServiceItem.getServiceData());
            }
            if (discoveredServiceItem.getDistance() != 0.0f) {
                setDistance(discoveredServiceItem.getDistance());
            }
            if (discoveredServiceItem.getRoleIntent() != 0) {
                setRoleIntent(discoveredServiceItem.getRoleIntent());
            }
            mergeUnknownFields(discoveredServiceItem.getUnknownFields());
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
                            if (tag == 10) {
                                this.protocolDeviceId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                this.accountHash_ = codedInputStream.readBytes();
                                this.bitField0_ |= 4;
                            } else if (tag == 34) {
                                this.hostAddress_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
                            } else if (tag == 42) {
                                this.displayName_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 16;
                            } else if (tag == 50) {
                                this.hostName_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 32;
                            } else if (tag == 58) {
                                this.serviceData_ = codedInputStream.readBytes();
                                this.bitField0_ |= 64;
                            } else if (tag == 69) {
                                this.distance_ = codedInputStream.readFloat();
                                this.bitField0_ |= 128;
                            } else if (tag != 72) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.roleIntent_ = codedInputStream.readInt32();
                                this.bitField0_ |= 256;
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

    public class a extends AbstractParser<DiscoveredServiceItem> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscoveredServiceItem parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DiscoveredServiceItem.newBuilder();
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

    public /* synthetic */ DiscoveredServiceItem(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DiscoveredServiceItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.m;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DiscoveredServiceItem parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DiscoveredServiceItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DiscoveredServiceItem> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoveredServiceItem)) {
            return super.equals(obj);
        }
        DiscoveredServiceItem discoveredServiceItem = (DiscoveredServiceItem) obj;
        return getProtocolDeviceId().equals(discoveredServiceItem.getProtocolDeviceId()) && getDeviceType() == discoveredServiceItem.getDeviceType() && getAccountHash().equals(discoveredServiceItem.getAccountHash()) && getHostAddress().equals(discoveredServiceItem.getHostAddress()) && getDisplayName().equals(discoveredServiceItem.getDisplayName()) && getHostName().equals(discoveredServiceItem.getHostName()) && getServiceData().equals(discoveredServiceItem.getServiceData()) && Float.floatToIntBits(getDistance()) == Float.floatToIntBits(discoveredServiceItem.getDistance()) && getRoleIntent() == discoveredServiceItem.getRoleIntent() && getUnknownFields().equals(discoveredServiceItem.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getAccountHash() {
        return this.accountHash_;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.displayName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.displayName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public float getDistance() {
        return this.distance_;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public String getHostAddress() {
        Object obj = this.hostAddress_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.hostAddress_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getHostAddressBytes() {
        Object obj = this.hostAddress_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.hostAddress_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public String getHostName() {
        Object obj = this.hostName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.hostName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getHostNameBytes() {
        Object obj = this.hostName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.hostName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DiscoveredServiceItem> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public String getProtocolDeviceId() {
        Object obj = this.protocolDeviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.protocolDeviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getProtocolDeviceIdBytes() {
        Object obj = this.protocolDeviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.protocolDeviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public int getRoleIntent() {
        return this.roleIntent_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.protocolDeviceId_) ? GeneratedMessageV3.computeStringSize(1, this.protocolDeviceId_) : 0;
        int i2 = this.deviceType_;
        if (i2 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(2, i2);
        }
        if (!this.accountHash_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(3, this.accountHash_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.hostAddress_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.hostAddress_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayName_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.displayName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.hostName_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.hostName_);
        }
        if (!this.serviceData_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(7, this.serviceData_);
        }
        if (Float.floatToRawIntBits(this.distance_) != 0) {
            iComputeStringSize += CodedOutputStream.computeFloatSize(8, this.distance_);
        }
        int i3 = this.roleIntent_;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(9, i3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredServiceItemOrBuilder
    public ByteString getServiceData() {
        return this.serviceData_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getRoleIntent() + ((((Float.floatToIntBits(getDistance()) + ((((getServiceData().hashCode() + ((((getHostName().hashCode() + ((((getDisplayName().hashCode() + ((((getHostAddress().hashCode() + ((((getAccountHash().hashCode() + ((((getDeviceType() + ((((getProtocolDeviceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.n.ensureFieldAccessorsInitialized(DiscoveredServiceItem.class, Builder.class);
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
        return new DiscoveredServiceItem();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.protocolDeviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.protocolDeviceId_);
        }
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(2, i);
        }
        if (!this.accountHash_.isEmpty()) {
            codedOutputStream.writeBytes(3, this.accountHash_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.hostAddress_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.hostAddress_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.displayName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.hostName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.hostName_);
        }
        if (!this.serviceData_.isEmpty()) {
            codedOutputStream.writeBytes(7, this.serviceData_);
        }
        if (Float.floatToRawIntBits(this.distance_) != 0) {
            codedOutputStream.writeFloat(8, this.distance_);
        }
        int i2 = this.roleIntent_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(9, i2);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DiscoveredServiceItem(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.protocolDeviceId_ = "";
        this.deviceType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.accountHash_ = byteString;
        this.hostAddress_ = "";
        this.displayName_ = "";
        this.hostName_ = "";
        this.serviceData_ = byteString;
        this.distance_ = 0.0f;
        this.roleIntent_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DiscoveredServiceItem discoveredServiceItem) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(discoveredServiceItem);
    }

    public static DiscoveredServiceItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DiscoveredServiceItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveredServiceItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DiscoveredServiceItem getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DiscoveredServiceItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DiscoveredServiceItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DiscoveredServiceItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static DiscoveredServiceItem parseFrom(InputStream inputStream) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DiscoveredServiceItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveredServiceItem parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    private DiscoveredServiceItem() {
        this.protocolDeviceId_ = "";
        this.deviceType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.accountHash_ = byteString;
        this.hostAddress_ = "";
        this.displayName_ = "";
        this.hostName_ = "";
        this.serviceData_ = byteString;
        this.distance_ = 0.0f;
        this.roleIntent_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.protocolDeviceId_ = "";
        this.accountHash_ = byteString;
        this.hostAddress_ = "";
        this.displayName_ = "";
        this.hostName_ = "";
        this.serviceData_ = byteString;
    }

    public static DiscoveredServiceItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredServiceItem) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
