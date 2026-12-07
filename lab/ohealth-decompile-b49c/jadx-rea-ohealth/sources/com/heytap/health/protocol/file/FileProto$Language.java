package com.heytap.health.protocol.file;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.fn7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FileProto$Language extends GeneratedMessageLite<FileProto$Language, Builder> implements FileProto$LanguageOrBuilder {
    private static final FileProto$Language DEFAULT_INSTANCE;
    public static final int DELAY_SEC_FIELD_NUMBER = 2;
    public static final int LANGUAGE_FIELD_NUMBER = 1;
    private static volatile Parser<FileProto$Language> PARSER;
    private int delaySec_;
    private String language_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FileProto$Language, Builder> implements FileProto$LanguageOrBuilder {
        public Builder clearDelaySec() {
            copyOnWrite();
            ((FileProto$Language) this.instance).clearDelaySec();
            return this;
        }

        public Builder clearLanguage() {
            copyOnWrite();
            ((FileProto$Language) this.instance).clearLanguage();
            return this;
        }

        @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
        public int getDelaySec() {
            return ((FileProto$Language) this.instance).getDelaySec();
        }

        @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
        public String getLanguage() {
            return ((FileProto$Language) this.instance).getLanguage();
        }

        @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
        public ByteString getLanguageBytes() {
            return ((FileProto$Language) this.instance).getLanguageBytes();
        }

        public Builder setDelaySec(int i) {
            copyOnWrite();
            ((FileProto$Language) this.instance).setDelaySec(i);
            return this;
        }

        public Builder setLanguage(String str) {
            copyOnWrite();
            ((FileProto$Language) this.instance).setLanguage(str);
            return this;
        }

        public Builder setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileProto$Language) this.instance).setLanguageBytes(byteString);
            return this;
        }

        private Builder() {
            super(FileProto$Language.DEFAULT_INSTANCE);
        }
    }

    static {
        FileProto$Language fileProto$Language = new FileProto$Language();
        DEFAULT_INSTANCE = fileProto$Language;
        GeneratedMessageLite.registerDefaultInstance(FileProto$Language.class, fileProto$Language);
    }

    private FileProto$Language() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelaySec() {
        this.delaySec_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLanguage() {
        this.language_ = getDefaultInstance().getLanguage();
    }

    public static FileProto$Language getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileProto$Language parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$Language parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileProto$Language> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelaySec(int i) {
        this.delaySec_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLanguage(String str) {
        str.getClass();
        this.language_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.language_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = fn7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FileProto$Language();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"language_", "delaySec_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileProto$Language> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileProto$Language.class) {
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

    @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
    public int getDelaySec() {
        return this.delaySec_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
    public String getLanguage() {
        return this.language_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$LanguageOrBuilder
    public ByteString getLanguageBytes() {
        return ByteString.copyFromUtf8(this.language_);
    }

    public static Builder newBuilder(FileProto$Language fileProto$Language) {
        return DEFAULT_INSTANCE.createBuilder(fileProto$Language);
    }

    public static FileProto$Language parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$Language parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileProto$Language parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileProto$Language parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileProto$Language parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileProto$Language parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileProto$Language parseFrom(InputStream inputStream) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$Language parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$Language parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileProto$Language parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$Language) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
