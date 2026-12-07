package com.heytap.wearable.btnet.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes7.dex */
public final class FileUploadPreRequest extends GeneratedMessageLite<FileUploadPreRequest, Builder> implements FileUploadPreRequestOrBuilder {
    private static final FileUploadPreRequest DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 5;
    public static final int FILE_SIZE_FIELD_NUMBER = 6;
    private static volatile Parser<FileUploadPreRequest> PARSER = null;
    public static final int REQ_HEADERS_FIELD_NUMBER = 4;
    public static final int REQ_ID_FIELD_NUMBER = 1;
    public static final int REQ_METHOD_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 2;
    private int fileSize_;
    private long reqId_;
    private int reqMethod_;
    private MapFieldLite<String, String> reqHeaders_ = MapFieldLite.emptyMapField();
    private String url_ = "";
    private String fileName_ = "";

    /* renamed from: com.heytap.wearable.btnet.proto.FileUploadPreRequest$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<FileUploadPreRequest, Builder> implements FileUploadPreRequestOrBuilder {
        public Builder clearFileName() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).clearFileName();
            return this;
        }

        public Builder clearFileSize() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).clearFileSize();
            return this;
        }

        public Builder clearReqHeaders() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).getMutableReqHeadersMap().clear();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).clearReqId();
            return this;
        }

        public Builder clearReqMethod() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).clearReqMethod();
            return this;
        }

        public Builder clearUrl() {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).clearUrl();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public boolean containsReqHeaders(String str) {
            str.getClass();
            return ((FileUploadPreRequest) this.instance).getReqHeadersMap().containsKey(str);
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public String getFileName() {
            return ((FileUploadPreRequest) this.instance).getFileName();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public ByteString getFileNameBytes() {
            return ((FileUploadPreRequest) this.instance).getFileNameBytes();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public int getFileSize() {
            return ((FileUploadPreRequest) this.instance).getFileSize();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        @Deprecated
        public Map<String, String> getReqHeaders() {
            return getReqHeadersMap();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public int getReqHeadersCount() {
            return ((FileUploadPreRequest) this.instance).getReqHeadersMap().size();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public Map<String, String> getReqHeadersMap() {
            return Collections.unmodifiableMap(((FileUploadPreRequest) this.instance).getReqHeadersMap());
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public String getReqHeadersOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> reqHeadersMap = ((FileUploadPreRequest) this.instance).getReqHeadersMap();
            return reqHeadersMap.containsKey(str) ? reqHeadersMap.get(str) : str2;
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public String getReqHeadersOrThrow(String str) {
            str.getClass();
            Map<String, String> reqHeadersMap = ((FileUploadPreRequest) this.instance).getReqHeadersMap();
            if (reqHeadersMap.containsKey(str)) {
                return reqHeadersMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public long getReqId() {
            return ((FileUploadPreRequest) this.instance).getReqId();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public int getReqMethod() {
            return ((FileUploadPreRequest) this.instance).getReqMethod();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public String getUrl() {
            return ((FileUploadPreRequest) this.instance).getUrl();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
        public ByteString getUrlBytes() {
            return ((FileUploadPreRequest) this.instance).getUrlBytes();
        }

        public Builder putAllReqHeaders(Map<String, String> map) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).getMutableReqHeadersMap().putAll(map);
            return this;
        }

        public Builder putReqHeaders(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).getMutableReqHeadersMap().put(str, str2);
            return this;
        }

        public Builder removeReqHeaders(String str) {
            str.getClass();
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).getMutableReqHeadersMap().remove(str);
            return this;
        }

        public Builder setFileName(String str) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setFileName(str);
            return this;
        }

        public Builder setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setFileNameBytes(byteString);
            return this;
        }

        public Builder setFileSize(int i) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setFileSize(i);
            return this;
        }

        public Builder setReqId(long j) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setReqId(j);
            return this;
        }

        public Builder setReqMethod(int i) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setReqMethod(i);
            return this;
        }

        public Builder setUrl(String str) {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setUrl(str);
            return this;
        }

        public Builder setUrlBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FileUploadPreRequest) this.instance).setUrlBytes(byteString);
            return this;
        }

        private Builder() {
            super(FileUploadPreRequest.DEFAULT_INSTANCE);
        }
    }

    public static final class ReqHeadersDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }

        private ReqHeadersDefaultEntryHolder() {
        }
    }

    static {
        FileUploadPreRequest fileUploadPreRequest = new FileUploadPreRequest();
        DEFAULT_INSTANCE = fileUploadPreRequest;
        GeneratedMessageLite.registerDefaultInstance(FileUploadPreRequest.class, fileUploadPreRequest);
    }

    private FileUploadPreRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileSize() {
        this.fileSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqMethod() {
        this.reqMethod_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUrl() {
        this.url_ = getDefaultInstance().getUrl();
    }

    public static FileUploadPreRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableReqHeadersMap() {
        return internalGetMutableReqHeaders();
    }

    private MapFieldLite<String, String> internalGetMutableReqHeaders() {
        if (!this.reqHeaders_.isMutable()) {
            this.reqHeaders_ = this.reqHeaders_.mutableCopy();
        }
        return this.reqHeaders_;
    }

    private MapFieldLite<String, String> internalGetReqHeaders() {
        return this.reqHeaders_;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileUploadPreRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadPreRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileUploadPreRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(String str) {
        str.getClass();
        this.fileName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.fileName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileSize(int i) {
        this.fileSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqId(long j) {
        this.reqId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqMethod(int i) {
        this.reqMethod_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrl(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.url_ = byteString.toStringUtf8();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public boolean containsReqHeaders(String str) {
        str.getClass();
        return internalGetReqHeaders().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FileUploadPreRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001\u0003\u0002Ȉ\u0003\u000b\u00042\u0005Ȉ\u0006\u000b", new Object[]{"reqId_", "url_", "reqMethod_", "reqHeaders_", ReqHeadersDefaultEntryHolder.defaultEntry, "fileName_", "fileSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileUploadPreRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileUploadPreRequest.class) {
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

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public String getFileName() {
        return this.fileName_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public ByteString getFileNameBytes() {
        return ByteString.copyFromUtf8(this.fileName_);
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public int getFileSize() {
        return this.fileSize_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    @Deprecated
    public Map<String, String> getReqHeaders() {
        return getReqHeadersMap();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public int getReqHeadersCount() {
        return internalGetReqHeaders().size();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public Map<String, String> getReqHeadersMap() {
        return Collections.unmodifiableMap(internalGetReqHeaders());
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public String getReqHeadersOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetReqHeaders = internalGetReqHeaders();
        return mapFieldLiteInternalGetReqHeaders.containsKey(str) ? mapFieldLiteInternalGetReqHeaders.get(str) : str2;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public String getReqHeadersOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetReqHeaders = internalGetReqHeaders();
        if (mapFieldLiteInternalGetReqHeaders.containsKey(str)) {
            return mapFieldLiteInternalGetReqHeaders.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public long getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public int getReqMethod() {
        return this.reqMethod_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public String getUrl() {
        return this.url_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadPreRequestOrBuilder
    public ByteString getUrlBytes() {
        return ByteString.copyFromUtf8(this.url_);
    }

    public static Builder newBuilder(FileUploadPreRequest fileUploadPreRequest) {
        return DEFAULT_INSTANCE.createBuilder(fileUploadPreRequest);
    }

    public static FileUploadPreRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadPreRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileUploadPreRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileUploadPreRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileUploadPreRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileUploadPreRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileUploadPreRequest parseFrom(InputStream inputStream) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadPreRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadPreRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileUploadPreRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadPreRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
