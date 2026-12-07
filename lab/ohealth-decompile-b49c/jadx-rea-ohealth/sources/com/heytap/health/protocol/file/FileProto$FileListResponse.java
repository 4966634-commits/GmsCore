package com.heytap.health.protocol.file;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.fn7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FileProto$FileListResponse extends GeneratedMessageLite<FileProto$FileListResponse, Builder> implements FileProto$FileListResponseOrBuilder {
    private static final FileProto$FileListResponse DEFAULT_INSTANCE;
    public static final int ERROR_MSG_FIELD_NUMBER = 3;
    public static final int FILE_NAME_FIELD_NUMBER = 2;
    public static final int FILE_TYPE_FIELD_NUMBER = 1;
    private static volatile Parser<FileProto$FileListResponse> PARSER;
    private int fileType_;
    private Internal.ProtobufList<String> fileName_ = GeneratedMessageLite.emptyProtobufList();
    private String errorMsg_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FileProto$FileListResponse, Builder> implements FileProto$FileListResponseOrBuilder {
        public Builder addAllFileName(Iterable<String> iterable) {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).addAllFileName(iterable);
            return this;
        }

        public Builder addFileName(String str) {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).addFileName(str);
            return this;
        }

        public Builder addFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).addFileNameBytes(byteString);
            return this;
        }

        public Builder clearErrorMsg() {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).clearErrorMsg();
            return this;
        }

        public Builder clearFileName() {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).clearFileName();
            return this;
        }

        public Builder clearFileType() {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).clearFileType();
            return this;
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public String getErrorMsg() {
            return ((FileProto$FileListResponse) this.instance).getErrorMsg();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public ByteString getErrorMsgBytes() {
            return ((FileProto$FileListResponse) this.instance).getErrorMsgBytes();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public String getFileName(int i) {
            return ((FileProto$FileListResponse) this.instance).getFileName(i);
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public ByteString getFileNameBytes(int i) {
            return ((FileProto$FileListResponse) this.instance).getFileNameBytes(i);
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public int getFileNameCount() {
            return ((FileProto$FileListResponse) this.instance).getFileNameCount();
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public List<String> getFileNameList() {
            return Collections.unmodifiableList(((FileProto$FileListResponse) this.instance).getFileNameList());
        }

        @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
        public int getFileType() {
            return ((FileProto$FileListResponse) this.instance).getFileType();
        }

        public Builder setErrorMsg(String str) {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).setErrorMsg(str);
            return this;
        }

        public Builder setErrorMsgBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).setErrorMsgBytes(byteString);
            return this;
        }

        public Builder setFileName(int i, String str) {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).setFileName(i, str);
            return this;
        }

        public Builder setFileType(int i) {
            copyOnWrite();
            ((FileProto$FileListResponse) this.instance).setFileType(i);
            return this;
        }

        private Builder() {
            super(FileProto$FileListResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        FileProto$FileListResponse fileProto$FileListResponse = new FileProto$FileListResponse();
        DEFAULT_INSTANCE = fileProto$FileListResponse;
        GeneratedMessageLite.registerDefaultInstance(FileProto$FileListResponse.class, fileProto$FileListResponse);
    }

    private FileProto$FileListResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFileName(Iterable<String> iterable) {
        ensureFileNameIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.fileName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileName(String str) {
        str.getClass();
        ensureFileNameIsMutable();
        this.fileName_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureFileNameIsMutable();
        this.fileName_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorMsg() {
        this.errorMsg_ = getDefaultInstance().getErrorMsg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileType() {
        this.fileType_ = 0;
    }

    private void ensureFileNameIsMutable() {
        Internal.ProtobufList<String> protobufList = this.fileName_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.fileName_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FileProto$FileListResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileProto$FileListResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$FileListResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileProto$FileListResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMsg(String str) {
        str.getClass();
        this.errorMsg_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMsgBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.errorMsg_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(int i, String str) {
        str.getClass();
        ensureFileNameIsMutable();
        this.fileName_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileType(int i) {
        this.fileType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = fn7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FileProto$FileListResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ț\u0003Ȉ", new Object[]{"fileType_", "fileName_", "errorMsg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileProto$FileListResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileProto$FileListResponse.class) {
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

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public String getErrorMsg() {
        return this.errorMsg_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public ByteString getErrorMsgBytes() {
        return ByteString.copyFromUtf8(this.errorMsg_);
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public String getFileName(int i) {
        return this.fileName_.get(i);
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public ByteString getFileNameBytes(int i) {
        return ByteString.copyFromUtf8(this.fileName_.get(i));
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public int getFileNameCount() {
        return this.fileName_.size();
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public List<String> getFileNameList() {
        return this.fileName_;
    }

    @Override // com.heytap.health.protocol.file.FileProto$FileListResponseOrBuilder
    public int getFileType() {
        return this.fileType_;
    }

    public static Builder newBuilder(FileProto$FileListResponse fileProto$FileListResponse) {
        return DEFAULT_INSTANCE.createBuilder(fileProto$FileListResponse);
    }

    public static FileProto$FileListResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$FileListResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileProto$FileListResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileProto$FileListResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileProto$FileListResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileProto$FileListResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileProto$FileListResponse parseFrom(InputStream inputStream) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileProto$FileListResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileProto$FileListResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileProto$FileListResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileProto$FileListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
