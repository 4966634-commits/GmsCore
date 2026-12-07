package com.heytap.health.protocol.iwatch;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.dy9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class IWatch$IWatchBindKey extends GeneratedMessageLite<IWatch$IWatchBindKey, Builder> implements IWatch$IWatchBindKeyOrBuilder {
    public static final int BIND_KEY_FIELD_NUMBER = 1;
    private static final IWatch$IWatchBindKey DEFAULT_INSTANCE;
    private static volatile Parser<IWatch$IWatchBindKey> PARSER;
    private String bindKey_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<IWatch$IWatchBindKey, Builder> implements IWatch$IWatchBindKeyOrBuilder {
        public Builder clearBindKey() {
            copyOnWrite();
            ((IWatch$IWatchBindKey) this.instance).clearBindKey();
            return this;
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$IWatchBindKeyOrBuilder
        public String getBindKey() {
            return ((IWatch$IWatchBindKey) this.instance).getBindKey();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$IWatchBindKeyOrBuilder
        public ByteString getBindKeyBytes() {
            return ((IWatch$IWatchBindKey) this.instance).getBindKeyBytes();
        }

        public Builder setBindKey(String str) {
            copyOnWrite();
            ((IWatch$IWatchBindKey) this.instance).setBindKey(str);
            return this;
        }

        public Builder setBindKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatch$IWatchBindKey) this.instance).setBindKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(IWatch$IWatchBindKey.DEFAULT_INSTANCE);
        }
    }

    static {
        IWatch$IWatchBindKey iWatch$IWatchBindKey = new IWatch$IWatchBindKey();
        DEFAULT_INSTANCE = iWatch$IWatchBindKey;
        GeneratedMessageLite.registerDefaultInstance(IWatch$IWatchBindKey.class, iWatch$IWatchBindKey);
    }

    private IWatch$IWatchBindKey() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBindKey() {
        this.bindKey_ = getDefaultInstance().getBindKey();
    }

    public static IWatch$IWatchBindKey getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IWatch$IWatchBindKey parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatch$IWatchBindKey parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<IWatch$IWatchBindKey> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBindKey(String str) {
        str.getClass();
        this.bindKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBindKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.bindKey_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = dy9.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new IWatch$IWatchBindKey();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"bindKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IWatch$IWatchBindKey> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IWatch$IWatchBindKey.class) {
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

    @Override // com.heytap.health.protocol.iwatch.IWatch$IWatchBindKeyOrBuilder
    public String getBindKey() {
        return this.bindKey_;
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$IWatchBindKeyOrBuilder
    public ByteString getBindKeyBytes() {
        return ByteString.copyFromUtf8(this.bindKey_);
    }

    public static Builder newBuilder(IWatch$IWatchBindKey iWatch$IWatchBindKey) {
        return DEFAULT_INSTANCE.createBuilder(iWatch$IWatchBindKey);
    }

    public static IWatch$IWatchBindKey parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatch$IWatchBindKey parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static IWatch$IWatchBindKey parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static IWatch$IWatchBindKey parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static IWatch$IWatchBindKey parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IWatch$IWatchBindKey parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static IWatch$IWatchBindKey parseFrom(InputStream inputStream) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatch$IWatchBindKey parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatch$IWatchBindKey parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static IWatch$IWatchBindKey parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$IWatchBindKey) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
