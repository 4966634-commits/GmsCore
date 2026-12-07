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
public final class VAProto$BrnGreeting extends GeneratedMessageLite<VAProto$BrnGreeting, Builder> implements VAProto$BrnGreetingOrBuilder {
    private static final VAProto$BrnGreeting DEFAULT_INSTANCE;
    public static final int ENDTIME_FIELD_NUMBER = 4;
    public static final int GREETING_FIELD_NUMBER = 2;
    private static volatile Parser<VAProto$BrnGreeting> PARSER = null;
    public static final int STARTTIME_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int type_;
    private String greeting_ = "";
    private String startTime_ = "";
    private String endTime_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnGreeting, Builder> implements VAProto$BrnGreetingOrBuilder {
        public Builder clearEndTime() {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).clearEndTime();
            return this;
        }

        public Builder clearGreeting() {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).clearGreeting();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).clearStartTime();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public String getEndTime() {
            return ((VAProto$BrnGreeting) this.instance).getEndTime();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public ByteString getEndTimeBytes() {
            return ((VAProto$BrnGreeting) this.instance).getEndTimeBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public String getGreeting() {
            return ((VAProto$BrnGreeting) this.instance).getGreeting();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public ByteString getGreetingBytes() {
            return ((VAProto$BrnGreeting) this.instance).getGreetingBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public String getStartTime() {
            return ((VAProto$BrnGreeting) this.instance).getStartTime();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public ByteString getStartTimeBytes() {
            return ((VAProto$BrnGreeting) this.instance).getStartTimeBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
        public int getType() {
            return ((VAProto$BrnGreeting) this.instance).getType();
        }

        public Builder setEndTime(String str) {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setEndTime(str);
            return this;
        }

        public Builder setEndTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setEndTimeBytes(byteString);
            return this;
        }

        public Builder setGreeting(String str) {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setGreeting(str);
            return this;
        }

        public Builder setGreetingBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setGreetingBytes(byteString);
            return this;
        }

        public Builder setStartTime(String str) {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setStartTime(str);
            return this;
        }

        public Builder setStartTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setStartTimeBytes(byteString);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((VAProto$BrnGreeting) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(VAProto$BrnGreeting.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$BrnGreeting vAProto$BrnGreeting = new VAProto$BrnGreeting();
        DEFAULT_INSTANCE = vAProto$BrnGreeting;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnGreeting.class, vAProto$BrnGreeting);
    }

    private VAProto$BrnGreeting() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = getDefaultInstance().getEndTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGreeting() {
        this.greeting_ = getDefaultInstance().getGreeting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = getDefaultInstance().getStartTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static VAProto$BrnGreeting getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnGreeting parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreeting parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnGreeting> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(String str) {
        str.getClass();
        this.endTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.endTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGreeting(String str) {
        str.getClass();
        this.greeting_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGreetingBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.greeting_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(String str) {
        str.getClass();
        this.startTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.startTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnGreeting();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"type_", "greeting_", "startTime_", "endTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnGreeting> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnGreeting.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public String getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public ByteString getEndTimeBytes() {
        return ByteString.copyFromUtf8(this.endTime_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public String getGreeting() {
        return this.greeting_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public ByteString getGreetingBytes() {
        return ByteString.copyFromUtf8(this.greeting_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public String getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public ByteString getStartTimeBytes() {
        return ByteString.copyFromUtf8(this.startTime_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(VAProto$BrnGreeting vAProto$BrnGreeting) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnGreeting);
    }

    public static VAProto$BrnGreeting parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreeting parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnGreeting parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnGreeting parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnGreeting parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnGreeting parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnGreeting parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreeting parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreeting parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnGreeting parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreeting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
