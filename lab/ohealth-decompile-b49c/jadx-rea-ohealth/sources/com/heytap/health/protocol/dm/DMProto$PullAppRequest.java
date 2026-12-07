package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$PullAppRequest extends GeneratedMessageLite<DMProto$PullAppRequest, Builder> implements DMProto$PullAppRequestOrBuilder {
    public static final int APP_NAME_FIELD_NUMBER = 1;
    private static final DMProto$PullAppRequest DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$PullAppRequest> PARSER = null;
    public static final int WIN_NAME_FIELD_NUMBER = 2;
    private String appName_ = "";
    private String winName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$PullAppRequest, Builder> implements DMProto$PullAppRequestOrBuilder {
        public Builder clearAppName() {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).clearAppName();
            return this;
        }

        public Builder clearWinName() {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).clearWinName();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
        public String getAppName() {
            return ((DMProto$PullAppRequest) this.instance).getAppName();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
        public ByteString getAppNameBytes() {
            return ((DMProto$PullAppRequest) this.instance).getAppNameBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
        public String getWinName() {
            return ((DMProto$PullAppRequest) this.instance).getWinName();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
        public ByteString getWinNameBytes() {
            return ((DMProto$PullAppRequest) this.instance).getWinNameBytes();
        }

        public Builder setAppName(String str) {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).setAppName(str);
            return this;
        }

        public Builder setAppNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).setAppNameBytes(byteString);
            return this;
        }

        public Builder setWinName(String str) {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).setWinName(str);
            return this;
        }

        public Builder setWinNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PullAppRequest) this.instance).setWinNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$PullAppRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$PullAppRequest dMProto$PullAppRequest = new DMProto$PullAppRequest();
        DEFAULT_INSTANCE = dMProto$PullAppRequest;
        GeneratedMessageLite.registerDefaultInstance(DMProto$PullAppRequest.class, dMProto$PullAppRequest);
    }

    private DMProto$PullAppRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppName() {
        this.appName_ = getDefaultInstance().getAppName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWinName() {
        this.winName_ = getDefaultInstance().getWinName();
    }

    public static DMProto$PullAppRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$PullAppRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PullAppRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$PullAppRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppName(String str) {
        str.getClass();
        this.appName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWinName(String str) {
        str.getClass();
        this.winName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWinNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.winName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$PullAppRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"appName_", "winName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$PullAppRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$PullAppRequest.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
    public String getAppName() {
        return this.appName_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
    public ByteString getAppNameBytes() {
        return ByteString.copyFromUtf8(this.appName_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
    public String getWinName() {
        return this.winName_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PullAppRequestOrBuilder
    public ByteString getWinNameBytes() {
        return ByteString.copyFromUtf8(this.winName_);
    }

    public static Builder newBuilder(DMProto$PullAppRequest dMProto$PullAppRequest) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$PullAppRequest);
    }

    public static DMProto$PullAppRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PullAppRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$PullAppRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$PullAppRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$PullAppRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$PullAppRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$PullAppRequest parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PullAppRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PullAppRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$PullAppRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PullAppRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
