package com.heytap.health.device.protocol.findwatch;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.cr7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class FindWatchProto$FindWatchInfo extends GeneratedMessageLite<FindWatchProto$FindWatchInfo, Builder> implements FindWatchProto$FindWatchInfoOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 1;
    private static final FindWatchProto$FindWatchInfo DEFAULT_INSTANCE;
    private static volatile Parser<FindWatchProto$FindWatchInfo> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TICKET_FIELD_NUMBER = 3;
    private int action_;
    private int status_;
    private String ticket_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FindWatchProto$FindWatchInfo, Builder> implements FindWatchProto$FindWatchInfoOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).clearAction();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).clearStatus();
            return this;
        }

        public Builder clearTicket() {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).clearTicket();
            return this;
        }

        @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
        public int getAction() {
            return ((FindWatchProto$FindWatchInfo) this.instance).getAction();
        }

        @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
        public int getStatus() {
            return ((FindWatchProto$FindWatchInfo) this.instance).getStatus();
        }

        @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
        public String getTicket() {
            return ((FindWatchProto$FindWatchInfo) this.instance).getTicket();
        }

        @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
        public ByteString getTicketBytes() {
            return ((FindWatchProto$FindWatchInfo) this.instance).getTicketBytes();
        }

        public Builder setAction(int i) {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).setAction(i);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).setStatus(i);
            return this;
        }

        public Builder setTicket(String str) {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).setTicket(str);
            return this;
        }

        public Builder setTicketBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FindWatchProto$FindWatchInfo) this.instance).setTicketBytes(byteString);
            return this;
        }

        private Builder() {
            super(FindWatchProto$FindWatchInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        FindWatchProto$FindWatchInfo findWatchProto$FindWatchInfo = new FindWatchProto$FindWatchInfo();
        DEFAULT_INSTANCE = findWatchProto$FindWatchInfo;
        GeneratedMessageLite.registerDefaultInstance(FindWatchProto$FindWatchInfo.class, findWatchProto$FindWatchInfo);
    }

    private FindWatchProto$FindWatchInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTicket() {
        this.ticket_ = getDefaultInstance().getTicket();
    }

    public static FindWatchProto$FindWatchInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FindWatchProto$FindWatchInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FindWatchProto$FindWatchInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(int i) {
        this.action_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicket(String str) {
        str.getClass();
        this.ticket_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ticket_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = cr7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FindWatchProto$FindWatchInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ", new Object[]{"action_", "status_", "ticket_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FindWatchProto$FindWatchInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FindWatchProto$FindWatchInfo.class) {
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

    @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
    public int getAction() {
        return this.action_;
    }

    @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
    public int getStatus() {
        return this.status_;
    }

    @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
    public String getTicket() {
        return this.ticket_;
    }

    @Override // com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchInfoOrBuilder
    public ByteString getTicketBytes() {
        return ByteString.copyFromUtf8(this.ticket_);
    }

    public static Builder newBuilder(FindWatchProto$FindWatchInfo findWatchProto$FindWatchInfo) {
        return DEFAULT_INSTANCE.createBuilder(findWatchProto$FindWatchInfo);
    }

    public static FindWatchProto$FindWatchInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(InputStream inputStream) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FindWatchProto$FindWatchInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FindWatchProto$FindWatchInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
