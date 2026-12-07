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
public final class VAProto$AsrResults extends GeneratedMessageLite<VAProto$AsrResults, Builder> implements VAProto$AsrResultsOrBuilder {
    private static final VAProto$AsrResults DEFAULT_INSTANCE;
    public static final int INTENT_FIELD_NUMBER = 3;
    public static final int ISFINAL_FIELD_NUMBER = 5;
    public static final int MSG_ID_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$AsrResults> PARSER = null;
    public static final int RESULTS_FIELD_NUMBER = 4;
    public static final int SKILL_FIELD_NUMBER = 2;
    private boolean isFinal_;
    private int msgId_;
    private String skill_ = "";
    private String intent_ = "";
    private String results_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$AsrResults, Builder> implements VAProto$AsrResultsOrBuilder {
        public Builder clearIntent() {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).clearIntent();
            return this;
        }

        public Builder clearIsFinal() {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).clearIsFinal();
            return this;
        }

        public Builder clearMsgId() {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).clearMsgId();
            return this;
        }

        public Builder clearResults() {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).clearResults();
            return this;
        }

        public Builder clearSkill() {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).clearSkill();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public String getIntent() {
            return ((VAProto$AsrResults) this.instance).getIntent();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public ByteString getIntentBytes() {
            return ((VAProto$AsrResults) this.instance).getIntentBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public boolean getIsFinal() {
            return ((VAProto$AsrResults) this.instance).getIsFinal();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public int getMsgId() {
            return ((VAProto$AsrResults) this.instance).getMsgId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public String getResults() {
            return ((VAProto$AsrResults) this.instance).getResults();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public ByteString getResultsBytes() {
            return ((VAProto$AsrResults) this.instance).getResultsBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public String getSkill() {
            return ((VAProto$AsrResults) this.instance).getSkill();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
        public ByteString getSkillBytes() {
            return ((VAProto$AsrResults) this.instance).getSkillBytes();
        }

        public Builder setIntent(String str) {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setIntent(str);
            return this;
        }

        public Builder setIntentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setIntentBytes(byteString);
            return this;
        }

        public Builder setIsFinal(boolean z) {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setIsFinal(z);
            return this;
        }

        public Builder setMsgId(int i) {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setMsgId(i);
            return this;
        }

        public Builder setResults(String str) {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setResults(str);
            return this;
        }

        public Builder setResultsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setResultsBytes(byteString);
            return this;
        }

        public Builder setSkill(String str) {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setSkill(str);
            return this;
        }

        public Builder setSkillBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$AsrResults) this.instance).setSkillBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$AsrResults.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$AsrResults vAProto$AsrResults = new VAProto$AsrResults();
        DEFAULT_INSTANCE = vAProto$AsrResults;
        GeneratedMessageLite.registerDefaultInstance(VAProto$AsrResults.class, vAProto$AsrResults);
    }

    private VAProto$AsrResults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntent() {
        this.intent_ = getDefaultInstance().getIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsFinal() {
        this.isFinal_ = false;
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

    public static VAProto$AsrResults getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$AsrResults parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$AsrResults parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$AsrResults> parser() {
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
    public void setIsFinal(boolean z) {
        this.isFinal_ = z;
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
                return new VAProto$AsrResults();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0007", new Object[]{"msgId_", "skill_", "intent_", "results_", "isFinal_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$AsrResults> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$AsrResults.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public String getIntent() {
        return this.intent_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public ByteString getIntentBytes() {
        return ByteString.copyFromUtf8(this.intent_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public boolean getIsFinal() {
        return this.isFinal_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public int getMsgId() {
        return this.msgId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public String getResults() {
        return this.results_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public ByteString getResultsBytes() {
        return ByteString.copyFromUtf8(this.results_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public String getSkill() {
        return this.skill_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$AsrResultsOrBuilder
    public ByteString getSkillBytes() {
        return ByteString.copyFromUtf8(this.skill_);
    }

    public static Builder newBuilder(VAProto$AsrResults vAProto$AsrResults) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$AsrResults);
    }

    public static VAProto$AsrResults parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$AsrResults parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$AsrResults parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$AsrResults parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$AsrResults parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$AsrResults parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$AsrResults parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$AsrResults parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$AsrResults parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$AsrResults parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$AsrResults) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
