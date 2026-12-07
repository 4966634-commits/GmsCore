package com.heytap.health.protocol.file;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.h1b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class LogKitProto$LogKitActionReq extends GeneratedMessageLite<LogKitProto$LogKitActionReq, Builder> implements LogKitProto$LogKitActionReqOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 1;
    private static final LogKitProto$LogKitActionReq DEFAULT_INSTANCE;
    public static final int PARAM_FIELD_NUMBER = 2;
    private static volatile Parser<LogKitProto$LogKitActionReq> PARSER;
    private int action_;
    private String param_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LogKitProto$LogKitActionReq, Builder> implements LogKitProto$LogKitActionReqOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((LogKitProto$LogKitActionReq) this.instance).clearAction();
            return this;
        }

        public Builder clearParam() {
            copyOnWrite();
            ((LogKitProto$LogKitActionReq) this.instance).clearParam();
            return this;
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
        public int getAction() {
            return ((LogKitProto$LogKitActionReq) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
        public String getParam() {
            return ((LogKitProto$LogKitActionReq) this.instance).getParam();
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
        public ByteString getParamBytes() {
            return ((LogKitProto$LogKitActionReq) this.instance).getParamBytes();
        }

        public Builder setAction(int i) {
            copyOnWrite();
            ((LogKitProto$LogKitActionReq) this.instance).setAction(i);
            return this;
        }

        public Builder setParam(String str) {
            copyOnWrite();
            ((LogKitProto$LogKitActionReq) this.instance).setParam(str);
            return this;
        }

        public Builder setParamBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LogKitProto$LogKitActionReq) this.instance).setParamBytes(byteString);
            return this;
        }

        private Builder() {
            super(LogKitProto$LogKitActionReq.DEFAULT_INSTANCE);
        }
    }

    static {
        LogKitProto$LogKitActionReq logKitProto$LogKitActionReq = new LogKitProto$LogKitActionReq();
        DEFAULT_INSTANCE = logKitProto$LogKitActionReq;
        GeneratedMessageLite.registerDefaultInstance(LogKitProto$LogKitActionReq.class, logKitProto$LogKitActionReq);
    }

    private LogKitProto$LogKitActionReq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParam() {
        this.param_ = getDefaultInstance().getParam();
    }

    public static LogKitProto$LogKitActionReq getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LogKitProto$LogKitActionReq parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogKitProto$LogKitActionReq parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LogKitProto$LogKitActionReq> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(int i) {
        this.action_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParam(String str) {
        str.getClass();
        this.param_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParamBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.param_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = h1b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LogKitProto$LogKitActionReq();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002Ȉ", new Object[]{"action_", "param_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LogKitProto$LogKitActionReq> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LogKitProto$LogKitActionReq.class) {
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

    @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
    public int getAction() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
    public String getParam() {
        return this.param_;
    }

    @Override // com.heytap.health.protocol.file.LogKitProto$LogKitActionReqOrBuilder
    public ByteString getParamBytes() {
        return ByteString.copyFromUtf8(this.param_);
    }

    public static Builder newBuilder(LogKitProto$LogKitActionReq logKitProto$LogKitActionReq) {
        return DEFAULT_INSTANCE.createBuilder(logKitProto$LogKitActionReq);
    }

    public static LogKitProto$LogKitActionReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogKitProto$LogKitActionReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LogKitProto$LogKitActionReq parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LogKitProto$LogKitActionReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LogKitProto$LogKitActionReq parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LogKitProto$LogKitActionReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LogKitProto$LogKitActionReq parseFrom(InputStream inputStream) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogKitProto$LogKitActionReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogKitProto$LogKitActionReq parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LogKitProto$LogKitActionReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogKitActionReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
