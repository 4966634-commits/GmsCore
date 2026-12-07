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
public final class DMProto$NotifyDisconnectRequest extends GeneratedMessageLite<DMProto$NotifyDisconnectRequest, Builder> implements DMProto$NotifyDisconnectRequestOrBuilder {
    private static final DMProto$NotifyDisconnectRequest DEFAULT_INSTANCE;
    public static final int MSG_FIELD_NUMBER = 2;
    private static volatile Parser<DMProto$NotifyDisconnectRequest> PARSER = null;
    public static final int TIMEOUTTOCONNECTABLE_FIELD_NUMBER = 1;
    private String msg_ = "";
    private int timeoutToConnectable_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$NotifyDisconnectRequest, Builder> implements DMProto$NotifyDisconnectRequestOrBuilder {
        public Builder clearMsg() {
            copyOnWrite();
            ((DMProto$NotifyDisconnectRequest) this.instance).clearMsg();
            return this;
        }

        public Builder clearTimeoutToConnectable() {
            copyOnWrite();
            ((DMProto$NotifyDisconnectRequest) this.instance).clearTimeoutToConnectable();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
        public String getMsg() {
            return ((DMProto$NotifyDisconnectRequest) this.instance).getMsg();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
        public ByteString getMsgBytes() {
            return ((DMProto$NotifyDisconnectRequest) this.instance).getMsgBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
        public int getTimeoutToConnectable() {
            return ((DMProto$NotifyDisconnectRequest) this.instance).getTimeoutToConnectable();
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            ((DMProto$NotifyDisconnectRequest) this.instance).setMsg(str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$NotifyDisconnectRequest) this.instance).setMsgBytes(byteString);
            return this;
        }

        public Builder setTimeoutToConnectable(int i) {
            copyOnWrite();
            ((DMProto$NotifyDisconnectRequest) this.instance).setTimeoutToConnectable(i);
            return this;
        }

        private Builder() {
            super(DMProto$NotifyDisconnectRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$NotifyDisconnectRequest dMProto$NotifyDisconnectRequest = new DMProto$NotifyDisconnectRequest();
        DEFAULT_INSTANCE = dMProto$NotifyDisconnectRequest;
        GeneratedMessageLite.registerDefaultInstance(DMProto$NotifyDisconnectRequest.class, dMProto$NotifyDisconnectRequest);
    }

    private DMProto$NotifyDisconnectRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsg() {
        this.msg_ = getDefaultInstance().getMsg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeoutToConnectable() {
        this.timeoutToConnectable_ = 0;
    }

    public static DMProto$NotifyDisconnectRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$NotifyDisconnectRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$NotifyDisconnectRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsg(String str) {
        str.getClass();
        this.msg_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsgBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.msg_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeoutToConnectable(int i) {
        this.timeoutToConnectable_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$NotifyDisconnectRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"timeoutToConnectable_", "msg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$NotifyDisconnectRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$NotifyDisconnectRequest.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequestOrBuilder
    public int getTimeoutToConnectable() {
        return this.timeoutToConnectable_;
    }

    public static Builder newBuilder(DMProto$NotifyDisconnectRequest dMProto$NotifyDisconnectRequest) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$NotifyDisconnectRequest);
    }

    public static DMProto$NotifyDisconnectRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$NotifyDisconnectRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
