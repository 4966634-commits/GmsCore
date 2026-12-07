package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$NlpResults extends GeneratedMessageLite<VAProto$NlpResults, Builder> implements VAProto$NlpResultsOrBuilder {
    private static final VAProto$NlpResults DEFAULT_INSTANCE;
    public static final int INTENT_FIELD_NUMBER = 3;
    public static final int MSG_ID_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$NlpResults> PARSER = null;
    public static final int RESULTS_FIELD_NUMBER = 4;
    public static final int SKILL_FIELD_NUMBER = 2;
    private int msgId_;
    private String skill_ = "";
    private String intent_ = "";
    private String results_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$NlpResults, Builder> implements VAProto$NlpResultsOrBuilder {
        public Builder clearIntent() {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).clearIntent();
            return this;
        }

        public Builder clearMsgId() {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).clearMsgId();
            return this;
        }

        public Builder clearResults() {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).clearResults();
            return this;
        }

        public Builder clearSkill() {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).clearSkill();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public String getIntent() {
            return ((VAProto$NlpResults) this.instance).getIntent();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public ByteString getIntentBytes() {
            return ((VAProto$NlpResults) this.instance).getIntentBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public int getMsgId() {
            return ((VAProto$NlpResults) this.instance).getMsgId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public String getResults() {
            return ((VAProto$NlpResults) this.instance).getResults();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public ByteString getResultsBytes() {
            return ((VAProto$NlpResults) this.instance).getResultsBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public String getSkill() {
            return ((VAProto$NlpResults) this.instance).getSkill();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
        public ByteString getSkillBytes() {
            return ((VAProto$NlpResults) this.instance).getSkillBytes();
        }

        public Builder setIntent(String str) {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setIntent(str);
            return this;
        }

        public Builder setIntentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setIntentBytes(byteString);
            return this;
        }

        public Builder setMsgId(int i) {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setMsgId(i);
            return this;
        }

        public Builder setResults(String str) {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setResults(str);
            return this;
        }

        public Builder setResultsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setResultsBytes(byteString);
            return this;
        }

        public Builder setSkill(String str) {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setSkill(str);
            return this;
        }

        public Builder setSkillBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$NlpResults) this.instance).setSkillBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$NlpResults.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$NlpResults vAProto$NlpResults = new VAProto$NlpResults();
        DEFAULT_INSTANCE = vAProto$NlpResults;
        GeneratedMessageLite.registerDefaultInstance(VAProto$NlpResults.class, vAProto$NlpResults);
    }

    private VAProto$NlpResults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntent() {
        this.intent_ = getDefaultInstance().getIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsgId() {
        this.msgId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResults() {
        this.results_ = getDefaultInstance().getResults();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkill() {
        this.skill_ = getDefaultInstance().getSkill();
    }

    public static VAProto$NlpResults getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$NlpResults parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$NlpResults parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$NlpResults> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntent(String str) {
        str.getClass();
        this.intent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intent_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsgId(int i) {
        this.msgId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(String str) {
        str.getClass();
        this.results_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.results_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkill(String str) {
        str.getClass();
        this.skill_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkillBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.skill_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$NlpResults();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"msgId_", "skill_", "intent_", "results_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$NlpResults> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$NlpResults.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public String getIntent() {
        return this.intent_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public ByteString getIntentBytes() {
        return ByteString.copyFromUtf8(this.intent_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public int getMsgId() {
        return this.msgId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public String getResults() {
        return this.results_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public ByteString getResultsBytes() {
        return ByteString.copyFromUtf8(this.results_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public String getSkill() {
        return this.skill_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$NlpResultsOrBuilder
    public ByteString getSkillBytes() {
        return ByteString.copyFromUtf8(this.skill_);
    }

    public static Builder newBuilder(VAProto$NlpResults vAProto$NlpResults) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$NlpResults);
    }

    public static VAProto$NlpResults parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$NlpResults parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$NlpResults parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$NlpResults parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$NlpResults parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$NlpResults parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$NlpResults parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$NlpResults parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$NlpResults parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$NlpResults parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$NlpResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
