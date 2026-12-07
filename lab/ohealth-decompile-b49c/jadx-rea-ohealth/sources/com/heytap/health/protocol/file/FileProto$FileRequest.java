package com.heytap.health.protocol.file;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.fn7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FileProto$FileRequest extends GeneratedMessageLite<FileProto$FileRequest, Builder> implements FileProto$FileRequestOrBuilder {
    private static final FileProto$FileRequest DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<FileProto$FileRequest> PARSER = null;
    public static final int SERVICE_ID_FIELD_NUMBER = 3;
    public static final int STATE_FIELD_NUMBER = 4;
    public static final int URI_FIELD_NUMBER = 2;
    private int serviceId_;
    private int state_;
    private String name_ = "";
    private String uri_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FileProto$FileRequest, Builder> implements FileProto$FileRequestOrBuilder {
        public Builder clearName() {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).clearName();
            return this;
        }

        public Builder clearServiceId() {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).clearServiceId();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).clearState();
            return this;
        }

        public Builder clearUri() {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).clearUri();
            return this;
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public String getName() {
            return ((FileProto$FileRequest) this.instance).getName();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public ByteString getNameBytes() {
            return ((FileProto$FileRequest) this.instance).getNameBytes();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public int getServiceId() {
            return ((FileProto$FileRequest) this.instance).getServiceId();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public int getState() {
            return ((FileProto$FileRequest) this.instance).getState();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public String getUri() {
            return ((FileProto$FileRequest) this.instance).getUri();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
        public ByteString getUriBytes() {
            return ((FileProto$FileRequest) this.instance).getUriBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setServiceId(int i) {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setServiceId(i);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setState(i);
            return this;
        }

        public Builder setUri(String str) {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setUri(str);
            return this;
        }

        public Builder setUriBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileProto$FileRequest) this.instance).setUriBytes(byteString);
            return this;
        }

        private Builder() {
            super(FileProto$FileRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        FileProto$FileRequest fileProto$FileRequest = new FileProto$FileRequest();
        DEFAULT_INSTANCE = fileProto$FileRequest;
        GeneratedMessageLite.registerDefaultInstance(FileProto$FileRequest.class, fileProto$FileRequest);
    }

    private FileProto$FileRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceId() {
        this.serviceId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUri() {
        this.uri_ = getDefaultInstance().getUri();
    }

    public static FileProto$FileRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileProto$FileRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$FileRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileProto$FileRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceId(int i) {
        this.serviceId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.state_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUri(String str) {
        str.getClass();
        this.uri_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUriBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.uri_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = fn7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FileProto$FileRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u000b", new Object[]{"name_", "uri_", "serviceId_", "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileProto$FileRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileProto$FileRequest.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public int getServiceId() {
        return this.serviceId_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public int getState() {
        return this.state_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public String getUri() {
        return this.uri_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileRequestOrBuilder
    public ByteString getUriBytes() {
        return ByteString.copyFromUtf8(this.uri_);
    }

    public static Builder newBuilder(FileProto$FileRequest fileProto$FileRequest) {
        return DEFAULT_INSTANCE.createBuilder(fileProto$FileRequest);
    }

    public static FileProto$FileRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$FileRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileProto$FileRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileProto$FileRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileProto$FileRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileProto$FileRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileProto$FileRequest parseFrom(InputStream inputStream) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$FileRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$FileRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileProto$FileRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
