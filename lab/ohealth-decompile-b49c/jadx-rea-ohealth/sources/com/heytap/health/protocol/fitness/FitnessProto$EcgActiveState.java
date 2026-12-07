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
public final class FitnessProto$EcgActiveState extends GeneratedMessageLite<FitnessProto$EcgActiveState, Builder> implements FitnessProto$EcgActiveStateOrBuilder {
    public static final int ACTIVE_TIME_FIELD_NUMBER = 3;
    public static final int AREA_FIELD_NUMBER = 4;
    public static final int COMPAT_VERSION_FIELD_NUMBER = 7;
    private static final FitnessProto$EcgActiveState DEFAULT_INSTANCE;
    public static final int IS_AREA_IN_WHITELIST_FIELD_NUMBER = 5;
    private static volatile Parser<FitnessProto$EcgActiveState> PARSER = null;
    public static final int REGISTRATION_STATE_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private long activeTime_;
    private String area_ = "";
    private int compatVersion_;
    private boolean isAreaInWhitelist_;
    private int registrationState_;
    private int type_;
    private int value_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$EcgActiveState, Builder> implements FitnessProto$EcgActiveStateOrBuilder {
        public Builder clearActiveTime() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearActiveTime();
            return this;
        }

        public Builder clearArea() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearArea();
            return this;
        }

        public Builder clearCompatVersion() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearCompatVersion();
            return this;
        }

        public Builder clearIsAreaInWhitelist() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearIsAreaInWhitelist();
            return this;
        }

        public Builder clearRegistrationState() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearRegistrationState();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearType();
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).clearValue();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public long getActiveTime() {
            return ((FitnessProto$EcgActiveState) this.instance).getActiveTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public String getArea() {
            return ((FitnessProto$EcgActiveState) this.instance).getArea();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public ByteString getAreaBytes() {
            return ((FitnessProto$EcgActiveState) this.instance).getAreaBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public int getCompatVersion() {
            return ((FitnessProto$EcgActiveState) this.instance).getCompatVersion();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public boolean getIsAreaInWhitelist() {
            return ((FitnessProto$EcgActiveState) this.instance).getIsAreaInWhitelist();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public int getRegistrationState() {
            return ((FitnessProto$EcgActiveState) this.instance).getRegistrationState();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public int getType() {
            return ((FitnessProto$EcgActiveState) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
        public int getValue() {
            return ((FitnessProto$EcgActiveState) this.instance).getValue();
        }

        public Builder setActiveTime(long j) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setActiveTime(j);
            return this;
        }

        public Builder setArea(String str) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setArea(str);
            return this;
        }

        public Builder setAreaBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setAreaBytes(byteString);
            return this;
        }

        public Builder setCompatVersion(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setCompatVersion(i);
            return this;
        }

        public Builder setIsAreaInWhitelist(boolean z) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setIsAreaInWhitelist(z);
            return this;
        }

        public Builder setRegistrationState(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setRegistrationState(i);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setType(i);
            return this;
        }

        public Builder setValue(int i) {
            copyOnWrite();
            ((FitnessProto$EcgActiveState) this.instance).setValue(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$EcgActiveState.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$EcgActiveState fitnessProto$EcgActiveState = new FitnessProto$EcgActiveState();
        DEFAULT_INSTANCE = fitnessProto$EcgActiveState;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$EcgActiveState.class, fitnessProto$EcgActiveState);
    }

    private FitnessProto$EcgActiveState() {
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
    public void clearCompatVersion() {
        this.compatVersion_ = 0;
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

    public static FitnessProto$EcgActiveState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$EcgActiveState parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgActiveState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$EcgActiveState> parser() {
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
    public void setCompatVersion(int i) {
        this.compatVersion_ = i;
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
                return new FitnessProto$EcgActiveState();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u0003\u0004Ȉ\u0005\u0007\u0006\u000b\u0007\u000b", new Object[]{"type_", "value_", "activeTime_", "area_", "isAreaInWhitelist_", "registrationState_", "compatVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$EcgActiveState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$EcgActiveState.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public long getActiveTime() {
        return this.activeTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public String getArea() {
        return this.area_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public ByteString getAreaBytes() {
        return ByteString.copyFromUtf8(this.area_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public int getCompatVersion() {
        return this.compatVersion_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public boolean getIsAreaInWhitelist() {
        return this.isAreaInWhitelist_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public int getRegistrationState() {
        return this.registrationState_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public int getType() {
        return this.type_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateOrBuilder
    public int getValue() {
        return this.value_;
    }

    public static Builder newBuilder(FitnessProto$EcgActiveState fitnessProto$EcgActiveState) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$EcgActiveState);
    }

    public static FitnessProto$EcgActiveState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$EcgActiveState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$EcgActiveState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveState parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgActiveState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgActiveState parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$EcgActiveState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgActiveState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
