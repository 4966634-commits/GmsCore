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
public final class FitnessProto$CommonSwitch extends GeneratedMessageLite<FitnessProto$CommonSwitch, Builder> implements FitnessProto$CommonSwitchOrBuilder {
    private static final FitnessProto$CommonSwitch DEFAULT_INSTANCE;
    public static final int ENABLE_FIELD_NUMBER = 2;
    private static volatile Parser<FitnessProto$CommonSwitch> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private boolean enable_;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$CommonSwitch, Builder> implements FitnessProto$CommonSwitchOrBuilder {
        public Builder clearEnable() {
            copyOnWrite();
            ((FitnessProto$CommonSwitch) this.instance).clearEnable();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$CommonSwitch) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$CommonSwitchOrBuilder
        public boolean getEnable() {
            return ((FitnessProto$CommonSwitch) this.instance).getEnable();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$CommonSwitchOrBuilder
        public int getType() {
            return ((FitnessProto$CommonSwitch) this.instance).getType();
        }

        public Builder setEnable(boolean z) {
            copyOnWrite();
            ((FitnessProto$CommonSwitch) this.instance).setEnable(z);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$CommonSwitch) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$CommonSwitch.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$CommonSwitch fitnessProto$CommonSwitch = new FitnessProto$CommonSwitch();
        DEFAULT_INSTANCE = fitnessProto$CommonSwitch;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$CommonSwitch.class, fitnessProto$CommonSwitch);
    }

    private FitnessProto$CommonSwitch() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnable() {
        this.enable_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static FitnessProto$CommonSwitch getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$CommonSwitch parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$CommonSwitch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$CommonSwitch> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnable(boolean z) {
        this.enable_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$CommonSwitch();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u0007", new Object[]{"type_", "enable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$CommonSwitch> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$CommonSwitch.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$CommonSwitchOrBuilder
    public boolean getEnable() {
        return this.enable_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$CommonSwitchOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(FitnessProto$CommonSwitch fitnessProto$CommonSwitch) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$CommonSwitch);
    }

    public static FitnessProto$CommonSwitch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$CommonSwitch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$CommonSwitch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$CommonSwitch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$CommonSwitch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$CommonSwitch parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$CommonSwitch parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$CommonSwitch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$CommonSwitch parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$CommonSwitch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$CommonSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
