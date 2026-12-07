package com.heytap.health.protocol.fitness;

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
public final class FitnessProto$GoToBadMode extends GeneratedMessageLite<FitnessProto$GoToBadMode, Builder> implements FitnessProto$GoToBadModeOrBuilder {
    private static final FitnessProto$GoToBadMode DEFAULT_INSTANCE;
    public static final int INTELLIGENT_FIELD_NUMBER = 2;
    private static volatile Parser<FitnessProto$GoToBadMode> PARSER = null;
    public static final int SWITCH_FIELD_NUMBER = 1;
    private boolean intelligent_;
    private boolean switch_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$GoToBadMode, Builder> implements FitnessProto$GoToBadModeOrBuilder {
        public Builder clearIntelligent() {
            copyOnWrite();
            ((FitnessProto$GoToBadMode) this.instance).clearIntelligent();
            return this;
        }

        public Builder clearSwitch() {
            copyOnWrite();
            ((FitnessProto$GoToBadMode) this.instance).clearSwitch();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$GoToBadModeOrBuilder
        public boolean getIntelligent() {
            return ((FitnessProto$GoToBadMode) this.instance).getIntelligent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$GoToBadModeOrBuilder
        public boolean getSwitch() {
            return ((FitnessProto$GoToBadMode) this.instance).getSwitch();
        }

        public Builder setIntelligent(boolean z) {
            copyOnWrite();
            ((FitnessProto$GoToBadMode) this.instance).setIntelligent(z);
            return this;
        }

        public Builder setSwitch(boolean z) {
            copyOnWrite();
            ((FitnessProto$GoToBadMode) this.instance).setSwitch(z);
            return this;
        }

        private Builder() {
            super(FitnessProto$GoToBadMode.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$GoToBadMode fitnessProto$GoToBadMode = new FitnessProto$GoToBadMode();
        DEFAULT_INSTANCE = fitnessProto$GoToBadMode;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$GoToBadMode.class, fitnessProto$GoToBadMode);
    }

    private FitnessProto$GoToBadMode() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntelligent() {
        this.intelligent_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSwitch() {
        this.switch_ = false;
    }

    public static FitnessProto$GoToBadMode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$GoToBadMode parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$GoToBadMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$GoToBadMode> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntelligent(boolean z) {
        this.intelligent_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwitch(boolean z) {
        this.switch_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$GoToBadMode();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"switch_", "intelligent_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$GoToBadMode> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$GoToBadMode.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$GoToBadModeOrBuilder
    public boolean getIntelligent() {
        return this.intelligent_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$GoToBadModeOrBuilder
    public boolean getSwitch() {
        return this.switch_;
    }

    public static Builder newBuilder(FitnessProto$GoToBadMode fitnessProto$GoToBadMode) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$GoToBadMode);
    }

    public static FitnessProto$GoToBadMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$GoToBadMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$GoToBadMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$GoToBadMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$GoToBadMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$GoToBadMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$GoToBadMode parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$GoToBadMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$GoToBadMode parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$GoToBadMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$GoToBadMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
