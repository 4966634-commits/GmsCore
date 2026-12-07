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
public final class FitnessProto$DisturbMode extends GeneratedMessageLite<FitnessProto$DisturbMode, Builder> implements FitnessProto$DisturbModeOrBuilder {
    public static final int ALARM_FIELD_NUMBER = 5;
    public static final int CONTACT_FIELD_NUMBER = 3;
    private static final FitnessProto$DisturbMode DEFAULT_INSTANCE;
    public static final int INCOMING_FIELD_NUMBER = 4;
    public static final int MEDIA_FIELD_NUMBER = 6;
    private static volatile Parser<FitnessProto$DisturbMode> PARSER = null;
    public static final int SWITCH_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private boolean alarm_;
    private boolean contact_;
    private boolean incoming_;
    private boolean media_;
    private boolean switch_;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$DisturbMode, Builder> implements FitnessProto$DisturbModeOrBuilder {
        public Builder clearAlarm() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearAlarm();
            return this;
        }

        public Builder clearContact() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearContact();
            return this;
        }

        public Builder clearIncoming() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearIncoming();
            return this;
        }

        public Builder clearMedia() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearMedia();
            return this;
        }

        public Builder clearSwitch() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearSwitch();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public boolean getAlarm() {
            return ((FitnessProto$DisturbMode) this.instance).getAlarm();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public boolean getContact() {
            return ((FitnessProto$DisturbMode) this.instance).getContact();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public boolean getIncoming() {
            return ((FitnessProto$DisturbMode) this.instance).getIncoming();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public boolean getMedia() {
            return ((FitnessProto$DisturbMode) this.instance).getMedia();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public boolean getSwitch() {
            return ((FitnessProto$DisturbMode) this.instance).getSwitch();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
        public int getType() {
            return ((FitnessProto$DisturbMode) this.instance).getType();
        }

        public Builder setAlarm(boolean z) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setAlarm(z);
            return this;
        }

        public Builder setContact(boolean z) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setContact(z);
            return this;
        }

        public Builder setIncoming(boolean z) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setIncoming(z);
            return this;
        }

        public Builder setMedia(boolean z) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setMedia(z);
            return this;
        }

        public Builder setSwitch(boolean z) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setSwitch(z);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$DisturbMode) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$DisturbMode.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$DisturbMode fitnessProto$DisturbMode = new FitnessProto$DisturbMode();
        DEFAULT_INSTANCE = fitnessProto$DisturbMode;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$DisturbMode.class, fitnessProto$DisturbMode);
    }

    private FitnessProto$DisturbMode() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarm() {
        this.alarm_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContact() {
        this.contact_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIncoming() {
        this.incoming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMedia() {
        this.media_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSwitch() {
        this.switch_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static FitnessProto$DisturbMode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$DisturbMode parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DisturbMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$DisturbMode> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarm(boolean z) {
        this.alarm_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContact(boolean z) {
        this.contact_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIncoming(boolean z) {
        this.incoming_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedia(boolean z) {
        this.media_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwitch(boolean z) {
        this.switch_ = z;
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
                return new FitnessProto$DisturbMode();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0007", new Object[]{"type_", "switch_", "contact_", "incoming_", "alarm_", "media_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$DisturbMode> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$DisturbMode.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public boolean getAlarm() {
        return this.alarm_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public boolean getContact() {
        return this.contact_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public boolean getIncoming() {
        return this.incoming_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public boolean getMedia() {
        return this.media_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public boolean getSwitch() {
        return this.switch_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DisturbModeOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(FitnessProto$DisturbMode fitnessProto$DisturbMode) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$DisturbMode);
    }

    public static FitnessProto$DisturbMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DisturbMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$DisturbMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$DisturbMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$DisturbMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$DisturbMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$DisturbMode parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DisturbMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DisturbMode parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$DisturbMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DisturbMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
