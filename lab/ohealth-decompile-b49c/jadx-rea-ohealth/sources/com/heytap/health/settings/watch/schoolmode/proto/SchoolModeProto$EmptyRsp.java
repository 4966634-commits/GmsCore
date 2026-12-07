package com.heytap.health.settings.watch.schoolmode.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.jsh;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SchoolModeProto$EmptyRsp extends GeneratedMessageLite<SchoolModeProto$EmptyRsp, Builder> implements SchoolModeProto$EmptyRspOrBuilder {
    private static final SchoolModeProto$EmptyRsp DEFAULT_INSTANCE;
    private static volatile Parser<SchoolModeProto$EmptyRsp> PARSER;

    public static final class Builder extends GeneratedMessageLite.Builder<SchoolModeProto$EmptyRsp, Builder> implements SchoolModeProto$EmptyRspOrBuilder {
        private Builder() {
            super(SchoolModeProto$EmptyRsp.DEFAULT_INSTANCE);
        }
    }

    static {
        SchoolModeProto$EmptyRsp schoolModeProto$EmptyRsp = new SchoolModeProto$EmptyRsp();
        DEFAULT_INSTANCE = schoolModeProto$EmptyRsp;
        GeneratedMessageLite.registerDefaultInstance(SchoolModeProto$EmptyRsp.class, schoolModeProto$EmptyRsp);
    }

    private SchoolModeProto$EmptyRsp() {
    }

    public static SchoolModeProto$EmptyRsp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SchoolModeProto$EmptyRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SchoolModeProto$EmptyRsp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = jsh.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SchoolModeProto$EmptyRsp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SchoolModeProto$EmptyRsp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SchoolModeProto$EmptyRsp.class) {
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

    public static Builder newBuilder(SchoolModeProto$EmptyRsp schoolModeProto$EmptyRsp) {
        return DEFAULT_INSTANCE.createBuilder(schoolModeProto$EmptyRsp);
    }

    public static SchoolModeProto$EmptyRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(InputStream inputStream) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SchoolModeProto$EmptyRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$EmptyRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
