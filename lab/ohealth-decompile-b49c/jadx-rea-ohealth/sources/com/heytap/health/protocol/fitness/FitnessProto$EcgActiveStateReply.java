package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$EcgActiveStateReply extends GeneratedMessageLite<FitnessProto$EcgActiveStateReply, Builder> implements FitnessProto$EcgActiveStateReplyOrBuilder {
    public static final int ACTIVE_TIME_FIELD_NUMBER = 3;
    public static final int AREA_FIELD_NUMBER = 4;
    private static final FitnessProto$EcgActiveStateReply DEFAULT_INSTANCE;
    public static final int IS_AREA_IN_WHITELIST_FIELD_NUMBER = 5;
    private static volatile Parser<FitnessProto$EcgActiveStateReply> PARSER = null;
    public static final int REGISTRATION_STATE_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private long activeTime_;
    private String area_ = "";
    private boolean isAreaInWhitelist_;
    private int registrationState_;
    private int type_;
    private int value_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$EcgActiveStateReply, Builder> implements FitnessProto$EcgActiveStateReplyOrBuilder {
        public Builder clearActiveTime() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearActiveTime();
            return this;
        }

        public Builder clearArea() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearArea();
            return this;
        }

        public Builder clearIsAreaInWhitelist() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearIsAreaInWhitelist();
            return this;
        }

        public Builder clearRegistrationState() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearRegistrationState();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearType();
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).clearValue();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public long getActiveTime() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getActiveTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public String getArea() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getArea();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public ByteString getAreaBytes() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getAreaBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public boolean getIsAreaInWhitelist() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getIsAreaInWhitelist();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public int getRegistrationState() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getRegistrationState();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public int getType() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
        public int getValue() {
            return ((FitnessProto$EcgActiveStateReply) this.instance).getValue();
        }

        public Builder setActiveTime(long j) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setActiveTime(j);
            return this;
        }

        public Builder setArea(String str) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setArea(str);
            return this;
        }

        public Builder setAreaBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setAreaBytes(byteString);
            return this;
        }

        public Builder setIsAreaInWhitelist(boolean z) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setIsAreaInWhitelist(z);
            return this;
        }

        public Builder setRegistrationState(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setRegistrationState(i);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setType(i);
            return this;
        }

        public Builder setValue(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveStateReply) this.instance).setValue(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$EcgActiveStateReply.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$EcgActiveStateReply fitnessProto$EcgActiveStateReply = new FitnessProto$EcgActiveStateReply();
        DEFAULT_INSTANCE = fitnessProto$EcgActiveStateReply;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$EcgActiveStateReply.class, fitnessProto$EcgActiveStateReply);
    }

    private FitnessProto$EcgActiveStateReply() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActiveTime() {
        this.activeTime_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArea() {
        this.area_ = getDefaultInstance().getArea();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsAreaInWhitelist() {
        this.isAreaInWhitelist_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRegistrationState() {
        this.registrationState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static FitnessProto$EcgActiveStateReply getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$EcgActiveStateReply parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$EcgActiveStateReply> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveTime(long j) {
        this.activeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArea(String str) {
        str.getClass();
        this.area_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAreaBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.area_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsAreaInWhitelist(boolean z) {
        this.isAreaInWhitelist_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRegistrationState(int i) {
        this.registrationState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i) {
        this.value_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$EcgActiveStateReply();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u0003\u0004Ȉ\u0005\u0007\u0006\u000b", new Object[]{"type_", "value_", "activeTime_", "area_", "isAreaInWhitelist_", "registrationState_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$EcgActiveStateReply> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$EcgActiveStateReply.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public long getActiveTime() {
        return this.activeTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public String getArea() {
        return this.area_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public ByteString getAreaBytes() {
        return ByteString.copyFromUtf8(this.area_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public boolean getIsAreaInWhitelist() {
        return this.isAreaInWhitelist_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public int getRegistrationState() {
        return this.registrationState_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public int getType() {
        return this.type_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReplyOrBuilder
    public int getValue() {
        return this.value_;
    }

    public static Builder newBuilder(FitnessProto$EcgActiveStateReply fitnessProto$EcgActiveStateReply) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$EcgActiveStateReply);
    }

    public static FitnessProto$EcgActiveStateReply parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$EcgActiveStateReply parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveStateReply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
