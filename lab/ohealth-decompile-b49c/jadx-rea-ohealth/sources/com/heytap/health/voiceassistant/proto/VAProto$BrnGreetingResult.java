package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.voiceassistant.proto.VAProto$BrnGreeting;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class VAProto$BrnGreetingResult extends GeneratedMessageLite<VAProto$BrnGreetingResult, Builder> implements VAProto$BrnGreetingResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final VAProto$BrnGreetingResult DEFAULT_INSTANCE;
    public static final int GREETINGLIST_FIELD_NUMBER = 3;
    private static volatile Parser<VAProto$BrnGreetingResult> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    private int code_;
    private String reqId_ = "";
    private Internal.ProtobufList<VAProto$BrnGreeting> greetingList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnGreetingResult, Builder> implements VAProto$BrnGreetingResultOrBuilder {
        public Builder addAllGreetingList(Iterable<? extends VAProto$BrnGreeting> iterable) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).addAllGreetingList(iterable);
            return this;
        }

        public Builder addGreetingList(VAProto$BrnGreeting vAProto$BrnGreeting) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).addGreetingList(vAProto$BrnGreeting);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).clearCode();
            return this;
        }

        public Builder clearGreetingList() {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).clearGreetingList();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).clearReqId();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public int getCode() {
            return ((VAProto$BrnGreetingResult) this.instance).getCode();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public VAProto$BrnGreeting getGreetingList(int i) {
            return ((VAProto$BrnGreetingResult) this.instance).getGreetingList(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public int getGreetingListCount() {
            return ((VAProto$BrnGreetingResult) this.instance).getGreetingListCount();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public List<VAProto$BrnGreeting> getGreetingListList() {
            return Collections.unmodifiableList(((VAProto$BrnGreetingResult) this.instance).getGreetingListList());
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public String getReqId() {
            return ((VAProto$BrnGreetingResult) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnGreetingResult) this.instance).getReqIdBytes();
        }

        public Builder removeGreetingList(int i) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).removeGreetingList(i);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).setCode(i);
            return this;
        }

        public Builder setGreetingList(int i, VAProto$BrnGreeting vAProto$BrnGreeting) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).setGreetingList(i, vAProto$BrnGreeting);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).setReqIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$BrnGreetingResult.DEFAULT_INSTANCE);
        }

        public Builder addGreetingList(int i, VAProto$BrnGreeting vAProto$BrnGreeting) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).addGreetingList(i, vAProto$BrnGreeting);
            return this;
        }

        public Builder setGreetingList(int i, VAProto$BrnGreeting.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).setGreetingList(i, builder.build());
            return this;
        }

        public Builder addGreetingList(VAProto$BrnGreeting.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).addGreetingList(builder.build());
            return this;
        }

        public Builder addGreetingList(int i, VAProto$BrnGreeting.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnGreetingResult) this.instance).addGreetingList(i, builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnGreetingResult vAProto$BrnGreetingResult = new VAProto$BrnGreetingResult();
        DEFAULT_INSTANCE = vAProto$BrnGreetingResult;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnGreetingResult.class, vAProto$BrnGreetingResult);
    }

    private VAProto$BrnGreetingResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllGreetingList(Iterable<? extends VAProto$BrnGreeting> iterable) {
        ensureGreetingListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.greetingList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGreetingList(VAProto$BrnGreeting vAProto$BrnGreeting) {
        vAProto$BrnGreeting.getClass();
        ensureGreetingListIsMutable();
        this.greetingList_.add(vAProto$BrnGreeting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGreetingList() {
        this.greetingList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = getDefaultInstance().getReqId();
    }

    private void ensureGreetingListIsMutable() {
        Internal.ProtobufList<VAProto$BrnGreeting> protobufList = this.greetingList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.greetingList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static VAProto$BrnGreetingResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnGreetingResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreetingResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnGreetingResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeGreetingList(int i) {
        ensureGreetingListIsMutable();
        this.greetingList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGreetingList(int i, VAProto$BrnGreeting vAProto$BrnGreeting) {
        vAProto$BrnGreeting.getClass();
        ensureGreetingListIsMutable();
        this.greetingList_.set(i, vAProto$BrnGreeting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqId(String str) {
        str.getClass();
        this.reqId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reqId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnGreetingResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\u001b", new Object[]{"code_", "reqId_", "greetingList_", VAProto$BrnGreeting.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnGreetingResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnGreetingResult.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public VAProto$BrnGreeting getGreetingList(int i) {
        return this.greetingList_.get(i);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public int getGreetingListCount() {
        return this.greetingList_.size();
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public List<VAProto$BrnGreeting> getGreetingListList() {
        return this.greetingList_;
    }

    public VAProto$BrnGreetingOrBuilder getGreetingListOrBuilder(int i) {
        return this.greetingList_.get(i);
    }

    public List<? extends VAProto$BrnGreetingOrBuilder> getGreetingListOrBuilderList() {
        return this.greetingList_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingResultOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    public static Builder newBuilder(VAProto$BrnGreetingResult vAProto$BrnGreetingResult) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnGreetingResult);
    }

    public static VAProto$BrnGreetingResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGreetingList(int i, VAProto$BrnGreeting vAProto$BrnGreeting) {
        vAProto$BrnGreeting.getClass();
        ensureGreetingListIsMutable();
        this.greetingList_.add(i, vAProto$BrnGreeting);
    }

    public static VAProto$BrnGreetingResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnGreetingResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingResult parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreetingResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnGreetingResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
