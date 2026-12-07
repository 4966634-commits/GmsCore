package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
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
public final class DMProto$OpenSourceAppFile extends GeneratedMessageLite<DMProto$OpenSourceAppFile, Builder> implements DMProto$OpenSourceAppFileOrBuilder {
    private static final DMProto$OpenSourceAppFile DEFAULT_INSTANCE;
    public static final int PACKAGE_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$OpenSourceAppFile> PARSER;
    private String package_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$OpenSourceAppFile, Builder> implements DMProto$OpenSourceAppFileOrBuilder {
        public Builder clearPackage() {
            copyOnWrite();
            ((DMProto$OpenSourceAppFile) this.instance).clearPackage();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppFileOrBuilder
        public String getPackage() {
            return ((DMProto$OpenSourceAppFile) this.instance).getPackage();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppFileOrBuilder
        public ByteString getPackageBytes() {
            return ((DMProto$OpenSourceAppFile) this.instance).getPackageBytes();
        }

        public Builder setPackage(String str) {
            copyOnWrite();
            ((DMProto$OpenSourceAppFile) this.instance).setPackage(str);
            return this;
        }

        public Builder setPackageBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$OpenSourceAppFile) this.instance).setPackageBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$OpenSourceAppFile.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$OpenSourceAppFile dMProto$OpenSourceAppFile = new DMProto$OpenSourceAppFile();
        DEFAULT_INSTANCE = dMProto$OpenSourceAppFile;
        GeneratedMessageLite.registerDefaultInstance(DMProto$OpenSourceAppFile.class, dMProto$OpenSourceAppFile);
    }

    private DMProto$OpenSourceAppFile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackage() {
        this.package_ = getDefaultInstance().getPackage();
    }

    public static DMProto$OpenSourceAppFile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$OpenSourceAppFile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$OpenSourceAppFile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$OpenSourceAppFile> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackage(String str) {
        str.getClass();
        this.package_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.package_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$OpenSourceAppFile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"package_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$OpenSourceAppFile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$OpenSourceAppFile.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppFileOrBuilder
    public String getPackage() {
        return this.package_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppFileOrBuilder
    public ByteString getPackageBytes() {
        return ByteString.copyFromUtf8(this.package_);
    }

    public static Builder newBuilder(DMProto$OpenSourceAppFile dMProto$OpenSourceAppFile) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$OpenSourceAppFile);
    }

    public static DMProto$OpenSourceAppFile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppFile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppFile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$OpenSourceAppFile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppFile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$OpenSourceAppFile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppFile parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$OpenSourceAppFile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppFile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$OpenSourceAppFile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppFile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
