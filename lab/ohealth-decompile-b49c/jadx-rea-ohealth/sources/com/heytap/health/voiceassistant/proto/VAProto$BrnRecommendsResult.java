package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class VAProto$BrnRecommendsResult extends GeneratedMessageLite<VAProto$BrnRecommendsResult, Builder> implements VAProto$BrnRecommendsResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final VAProto$BrnRecommendsResult DEFAULT_INSTANCE;
    private static volatile Parser<VAProto$BrnRecommendsResult> PARSER = null;
    public static final int RECOMMENDLIST_FIELD_NUMBER = 3;
    public static final int REQID_FIELD_NUMBER = 2;
    private int code_;
    private String reqId_ = "";
    private Internal.ProtobufList<String> recommendList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnRecommendsResult, Builder> implements VAProto$BrnRecommendsResultOrBuilder {
        public Builder addAllRecommendList(Iterable<String> iterable) {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).addAllRecommendList(iterable);
            return this;
        }

        public Builder addRecommendList(String str) {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).addRecommendList(str);
            return this;
        }

        public Builder addRecommendListBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).addRecommendListBytes(byteString);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).clearCode();
            return this;
        }

        public Builder clearRecommendList() {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).clearRecommendList();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).clearReqId();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public int getCode() {
            return ((VAProto$BrnRecommendsResult) this.instance).getCode();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public String getRecommendList(int i) {
            return ((VAProto$BrnRecommendsResult) this.instance).getRecommendList(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public ByteString getRecommendListBytes(int i) {
            return ((VAProto$BrnRecommendsResult) this.instance).getRecommendListBytes(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public int getRecommendListCount() {
            return ((VAProto$BrnRecommendsResult) this.instance).getRecommendListCount();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public List<String> getRecommendListList() {
            return Collections.unmodifiableList(((VAProto$BrnRecommendsResult) this.instance).getRecommendListList());
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public String getReqId() {
            return ((VAProto$BrnRecommendsResult) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnRecommendsResult) this.instance).getReqIdBytes();
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).setCode(i);
            return this;
        }

        public Builder setRecommendList(int i, String str) {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).setRecommendList(i, str);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnRecommendsResult) this.instance).setReqIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$BrnRecommendsResult.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$BrnRecommendsResult vAProto$BrnRecommendsResult = new VAProto$BrnRecommendsResult();
        DEFAULT_INSTANCE = vAProto$BrnRecommendsResult;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnRecommendsResult.class, vAProto$BrnRecommendsResult);
    }

    private VAProto$BrnRecommendsResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecommendList(Iterable<String> iterable) {
        ensureRecommendListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.recommendList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecommendList(String str) {
        str.getClass();
        ensureRecommendListIsMutable();
        this.recommendList_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecommendListBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureRecommendListIsMutable();
        this.recommendList_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecommendList() {
        this.recommendList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = getDefaultInstance().getReqId();
    }

    private void ensureRecommendListIsMutable() {
        Internal.ProtobufList<String> protobufList = this.recommendList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.recommendList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static VAProto$BrnRecommendsResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnRecommendsResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnRecommendsResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnRecommendsResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecommendList(int i, String str) {
        str.getClass();
        ensureRecommendListIsMutable();
        this.recommendList_.set(i, str);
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
                return new VAProto$BrnRecommendsResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003Ț", new Object[]{"code_", "reqId_", "recommendList_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnRecommendsResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnRecommendsResult.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public String getRecommendList(int i) {
        return this.recommendList_.get(i);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public ByteString getRecommendListBytes(int i) {
        return ByteString.copyFromUtf8(this.recommendList_.get(i));
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public int getRecommendListCount() {
        return this.recommendList_.size();
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public List<String> getRecommendListList() {
        return this.recommendList_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsResultOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    public static Builder newBuilder(VAProto$BrnRecommendsResult vAProto$BrnRecommendsResult) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnRecommendsResult);
    }

    public static VAProto$BrnRecommendsResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnRecommendsResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnRecommendsResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsResult parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnRecommendsResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnRecommendsResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
