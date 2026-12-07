package com.heytap.wearable.devicemanager.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.yfh;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class S1NfcTapWf$TouchNFCStartNotify extends GeneratedMessageLite<S1NfcTapWf$TouchNFCStartNotify, Builder> implements S1NfcTapWf$TouchNFCStartNotifyOrBuilder {
    private static final S1NfcTapWf$TouchNFCStartNotify DEFAULT_INSTANCE;
    private static volatile Parser<S1NfcTapWf$TouchNFCStartNotify> PARSER;

    public static final class Builder extends GeneratedMessageLite.Builder<S1NfcTapWf$TouchNFCStartNotify, Builder> implements S1NfcTapWf$TouchNFCStartNotifyOrBuilder {
        private Builder() {
            super(S1NfcTapWf$TouchNFCStartNotify.DEFAULT_INSTANCE);
        }
    }

    static {
        S1NfcTapWf$TouchNFCStartNotify s1NfcTapWf$TouchNFCStartNotify = new S1NfcTapWf$TouchNFCStartNotify();
        DEFAULT_INSTANCE = s1NfcTapWf$TouchNFCStartNotify;
        GeneratedMessageLite.registerDefaultInstance(S1NfcTapWf$TouchNFCStartNotify.class, s1NfcTapWf$TouchNFCStartNotify);
    }

    private S1NfcTapWf$TouchNFCStartNotify() {
    }

    public static S1NfcTapWf$TouchNFCStartNotify getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<S1NfcTapWf$TouchNFCStartNotify> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = yfh.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new S1NfcTapWf$TouchNFCStartNotify();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<S1NfcTapWf$TouchNFCStartNotify> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (S1NfcTapWf$TouchNFCStartNotify.class) {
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

    public static Builder newBuilder(S1NfcTapWf$TouchNFCStartNotify s1NfcTapWf$TouchNFCStartNotify) {
        return DEFAULT_INSTANCE.createBuilder(s1NfcTapWf$TouchNFCStartNotify);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(InputStream inputStream) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static S1NfcTapWf$TouchNFCStartNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (S1NfcTapWf$TouchNFCStartNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
