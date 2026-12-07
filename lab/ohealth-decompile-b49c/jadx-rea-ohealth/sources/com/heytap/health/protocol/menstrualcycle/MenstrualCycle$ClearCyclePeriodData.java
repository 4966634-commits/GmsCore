package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class MenstrualCycle$ClearCyclePeriodData extends GeneratedMessageLite<MenstrualCycle$ClearCyclePeriodData, Builder> implements MenstrualCycle$ClearCyclePeriodDataOrBuilder {
    public static final int CLEARDATATIMESTAMPS_FIELD_NUMBER = 1;
    private static final MenstrualCycle$ClearCyclePeriodData DEFAULT_INSTANCE;
    private static volatile Parser<MenstrualCycle$ClearCyclePeriodData> PARSER;
    private int clearDataTimestamps_;

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$ClearCyclePeriodData, Builder> implements MenstrualCycle$ClearCyclePeriodDataOrBuilder {
        public Builder clearClearDataTimestamps() {
            copyOnWrite();
            ((MenstrualCycle$ClearCyclePeriodData) this.instance).clearClearDataTimestamps();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodDataOrBuilder
        public int getClearDataTimestamps() {
            return ((MenstrualCycle$ClearCyclePeriodData) this.instance).getClearDataTimestamps();
        }

        public Builder setClearDataTimestamps(int i) {
            copyOnWrite();
            ((MenstrualCycle$ClearCyclePeriodData) this.instance).setClearDataTimestamps(i);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$ClearCyclePeriodData.DEFAULT_INSTANCE);
        }
    }

    static {
        MenstrualCycle$ClearCyclePeriodData menstrualCycle$ClearCyclePeriodData = new MenstrualCycle$ClearCyclePeriodData();
        DEFAULT_INSTANCE = menstrualCycle$ClearCyclePeriodData;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$ClearCyclePeriodData.class, menstrualCycle$ClearCyclePeriodData);
    }

    private MenstrualCycle$ClearCyclePeriodData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClearDataTimestamps() {
        this.clearDataTimestamps_ = 0;
    }

    public static MenstrualCycle$ClearCyclePeriodData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$ClearCyclePeriodData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$ClearCyclePeriodData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClearDataTimestamps(int i) {
        this.clearDataTimestamps_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$ClearCyclePeriodData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"clearDataTimestamps_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$ClearCyclePeriodData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$ClearCyclePeriodData.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodDataOrBuilder
    public int getClearDataTimestamps() {
        return this.clearDataTimestamps_;
    }

    public static Builder newBuilder(MenstrualCycle$ClearCyclePeriodData menstrualCycle$ClearCyclePeriodData) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$ClearCyclePeriodData);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
