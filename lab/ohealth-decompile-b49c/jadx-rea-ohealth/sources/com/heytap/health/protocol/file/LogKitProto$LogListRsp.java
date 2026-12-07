package com.heytap.health.protocol.file;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.h1b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class LogKitProto$LogListRsp extends GeneratedMessageLite<LogKitProto$LogListRsp, Builder> implements LogKitProto$LogListRspOrBuilder {
    private static final LogKitProto$LogListRsp DEFAULT_INSTANCE;
    public static final int LOGLIST_FIELD_NUMBER = 1;
    private static volatile Parser<LogKitProto$LogListRsp> PARSER;
    private Internal.ProtobufList<String> logList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<LogKitProto$LogListRsp, Builder> implements LogKitProto$LogListRspOrBuilder {
        public Builder addAllLogList(Iterable<String> iterable) {
            copyOnWrite();
            ((LogKitProto$LogListRsp) this.instance).addAllLogList(iterable);
            return this;
        }

        public Builder addLogList(String str) {
            copyOnWrite();
            ((LogKitProto$LogListRsp) this.instance).addLogList(str);
            return this;
        }

        public Builder addLogListBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LogKitProto$LogListRsp) this.instance).addLogListBytes(byteString);
            return this;
        }

        public Builder clearLogList() {
            copyOnWrite();
            ((LogKitProto$LogListRsp) this.instance).clearLogList();
            return this;
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
        public String getLogList(int i) {
            return ((LogKitProto$LogListRsp) this.instance).getLogList(i);
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
        public ByteString getLogListBytes(int i) {
            return ((LogKitProto$LogListRsp) this.instance).getLogListBytes(i);
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
        public int getLogListCount() {
            return ((LogKitProto$LogListRsp) this.instance).getLogListCount();
        }

        @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
        public List<String> getLogListList() {
            return Collections.unmodifiableList(((LogKitProto$LogListRsp) this.instance).getLogListList());
        }

        public Builder setLogList(int i, String str) {
            copyOnWrite();
            ((LogKitProto$LogListRsp) this.instance).setLogList(i, str);
            return this;
        }

        private Builder() {
            super(LogKitProto$LogListRsp.DEFAULT_INSTANCE);
        }
    }

    static {
        LogKitProto$LogListRsp logKitProto$LogListRsp = new LogKitProto$LogListRsp();
        DEFAULT_INSTANCE = logKitProto$LogListRsp;
        GeneratedMessageLite.registerDefaultInstance(LogKitProto$LogListRsp.class, logKitProto$LogListRsp);
    }

    private LogKitProto$LogListRsp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLogList(Iterable<String> iterable) {
        ensureLogListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.logList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLogList(String str) {
        str.getClass();
        ensureLogListIsMutable();
        this.logList_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLogListBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureLogListIsMutable();
        this.logList_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLogList() {
        this.logList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureLogListIsMutable() {
        Internal.ProtobufList<String> protobufList = this.logList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.logList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static LogKitProto$LogListRsp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LogKitProto$LogListRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogKitProto$LogListRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LogKitProto$LogListRsp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLogList(int i, String str) {
        str.getClass();
        ensureLogListIsMutable();
        this.logList_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = h1b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LogKitProto$LogListRsp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"logList_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LogKitProto$LogListRsp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LogKitProto$LogListRsp.class) {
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

    @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
    public String getLogList(int i) {
        return this.logList_.get(i);
    }

    @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
    public ByteString getLogListBytes(int i) {
        return ByteString.copyFromUtf8(this.logList_.get(i));
    }

    @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
    public int getLogListCount() {
        return this.logList_.size();
    }

    @Override // com.heytap.health.protocol.file.LogKitProto$LogListRspOrBuilder
    public List<String> getLogListList() {
        return this.logList_;
    }

    public static Builder newBuilder(LogKitProto$LogListRsp logKitProto$LogListRsp) {
        return DEFAULT_INSTANCE.createBuilder(logKitProto$LogListRsp);
    }

    public static LogKitProto$LogListRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogKitProto$LogListRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LogKitProto$LogListRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LogKitProto$LogListRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LogKitProto$LogListRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LogKitProto$LogListRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LogKitProto$LogListRsp parseFrom(InputStream inputStream) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogKitProto$LogListRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogKitProto$LogListRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LogKitProto$LogListRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogKitProto$LogListRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
