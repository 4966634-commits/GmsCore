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
public final class DMProto$NotifyDisconnectResponse extends GeneratedMessageLite<DMProto$NotifyDisconnectResponse, Builder> implements DMProto$NotifyDisconnectResponseOrBuilder {
    private static final DMProto$NotifyDisconnectResponse DEFAULT_INSTANCE;
    public static final int MSG_FIELD_NUMBER = 2;
    private static volatile Parser<DMProto$NotifyDisconnectResponse> PARSER = null;
    public static final int STATE_FIELD_NUMBER = 1;
    private String msg_ = "";
    private int state_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$NotifyDisconnectResponse, Builder> implements DMProto$NotifyDisconnectResponseOrBuilder {
        public Builder clearMsg() {
            copyOnWrite();
            ((DMProto$NotifyDisconnectResponse) this.instance).clearMsg();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((DMProto$NotifyDisconnectResponse) this.instance).clearState();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
        public String getMsg() {
            return ((DMProto$NotifyDisconnectResponse) this.instance).getMsg();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((DMProto$NotifyDisconnectResponse) this.instance).getMsgBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
        public int getState() {
            return ((DMProto$NotifyDisconnectResponse) this.instance).getState();
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            ((DMProto$NotifyDisconnectResponse) this.instance).setMsg(str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$NotifyDisconnectResponse) this.instance).setMsgBytes(byteString);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((DMProto$NotifyDisconnectResponse) this.instance).setState(i);
            return this;
        }

        private Builder() {
            super(DMProto$NotifyDisconnectResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$NotifyDisconnectResponse dMProto$NotifyDisconnectResponse = new DMProto$NotifyDisconnectResponse();
        DEFAULT_INSTANCE = dMProto$NotifyDisconnectResponse;
        GeneratedMessageLite.registerDefaultInstance(DMProto$NotifyDisconnectResponse.class, dMProto$NotifyDisconnectResponse);
    }

    private DMProto$NotifyDisconnectResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsg() {
        this.msg_ = getDefaultInstance().getMsg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    public static DMProto$NotifyDisconnectResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$NotifyDisconnectResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$NotifyDisconnectResponse> parser() {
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
    public void setState(int i) {
        this.state_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$NotifyDisconnectResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"state_", "msg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$NotifyDisconnectResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$NotifyDisconnectResponse.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponseOrBuilder
    public int getState() {
        return this.state_;
    }

    public static Builder newBuilder(DMProto$NotifyDisconnectResponse dMProto$NotifyDisconnectResponse) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$NotifyDisconnectResponse);
    }

    public static DMProto$NotifyDisconnectResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$NotifyDisconnectResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$NotifyDisconnectResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
