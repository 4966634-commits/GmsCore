package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$ActionData extends GeneratedMessageLite<DMProto$ActionData, Builder> implements DMProto$ActionDataOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 1;
    private static final DMProto$ActionData DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$ActionData> PARSER;
    private int action_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$ActionData, Builder> implements DMProto$ActionDataOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((DMProto$ActionData) this.instance).clearAction();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ActionDataOrBuilder
        public int getAction() {
            return ((DMProto$ActionData) this.instance).getAction();
        }

        public Builder setAction(int i) {
            copyOnWrite();
            ((DMProto$ActionData) this.instance).setAction(i);
            return this;
        }

        private Builder() {
            super(DMProto$ActionData.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$ActionData dMProto$ActionData = new DMProto$ActionData();
        DEFAULT_INSTANCE = dMProto$ActionData;
        GeneratedMessageLite.registerDefaultInstance(DMProto$ActionData.class, dMProto$ActionData);
    }

    private DMProto$ActionData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    public static DMProto$ActionData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$ActionData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ActionData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$ActionData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(int i) {
        this.action_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$ActionData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"action_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$ActionData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$ActionData.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$ActionDataOrBuilder
    public int getAction() {
        return this.action_;
    }

    public static Builder newBuilder(DMProto$ActionData dMProto$ActionData) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$ActionData);
    }

    public static DMProto$ActionData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ActionData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$ActionData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$ActionData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$ActionData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$ActionData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$ActionData parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ActionData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ActionData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$ActionData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ActionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
