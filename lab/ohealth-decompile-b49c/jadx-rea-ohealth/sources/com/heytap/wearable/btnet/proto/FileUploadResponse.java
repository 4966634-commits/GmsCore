package com.heytap.wearable.btnet.proto;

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
public final class FileUploadResponse extends GeneratedMessageLite<FileUploadResponse, Builder> implements FileUploadResponseOrBuilder {
    private static final FileUploadResponse DEFAULT_INSTANCE;
    private static volatile Parser<FileUploadResponse> PARSER = null;
    public static final int REQ_ID_FIELD_NUMBER = 1;
    public static final int RSP_BODY_FIELD_NUMBER = 5;
    public static final int RSP_CODE_FIELD_NUMBER = 3;
    public static final int RSP_HEADERS_FIELD_NUMBER = 4;
    public static final int RSP_TYPE_FIELD_NUMBER = 2;
    private long reqId_;
    private int rspCode_;
    private int rspType_;
    private MapFieldLite<String, String> rspHeaders_ = MapFieldLite.emptyMapField();
    private ByteString rspBody_ = ByteString.EMPTY;

    /* renamed from: com.heytap.wearable.btnet.proto.FileUploadResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<FileUploadResponse, Builder> implements FileUploadResponseOrBuilder {
        public Builder clearReqId() {
            copyOnWrite();
            ((FileUploadResponse) this.instance).clearReqId();
            return this;
        }

        public Builder clearRspBody() {
            copyOnWrite();
            ((FileUploadResponse) this.instance).clearRspBody();
            return this;
        }

        public Builder clearRspCode() {
            copyOnWrite();
            ((FileUploadResponse) this.instance).clearRspCode();
            return this;
        }

        public Builder clearRspHeaders() {
            copyOnWrite();
            ((FileUploadResponse) this.instance).getMutableRspHeadersMap().clear();
            return this;
        }

        public Builder clearRspType() {
            copyOnWrite();
            ((FileUploadResponse) this.instance).clearRspType();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public boolean containsRspHeaders(String str) {
            str.getClass();
            return ((FileUploadResponse) this.instance).getRspHeadersMap().containsKey(str);
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public long getReqId() {
            return ((FileUploadResponse) this.instance).getReqId();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public ByteString getRspBody() {
            return ((FileUploadResponse) this.instance).getRspBody();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public int getRspCode() {
            return ((FileUploadResponse) this.instance).getRspCode();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        @Deprecated
        public Map<String, String> getRspHeaders() {
            return getRspHeadersMap();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public int getRspHeadersCount() {
            return ((FileUploadResponse) this.instance).getRspHeadersMap().size();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public Map<String, String> getRspHeadersMap() {
            return Collections.unmodifiableMap(((FileUploadResponse) this.instance).getRspHeadersMap());
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public String getRspHeadersOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> rspHeadersMap = ((FileUploadResponse) this.instance).getRspHeadersMap();
            return rspHeadersMap.containsKey(str) ? rspHeadersMap.get(str) : str2;
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public String getRspHeadersOrThrow(String str) {
            str.getClass();
            Map<String, String> rspHeadersMap = ((FileUploadResponse) this.instance).getRspHeadersMap();
            if (rspHeadersMap.containsKey(str)) {
                return rspHeadersMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
        public int getRspType() {
            return ((FileUploadResponse) this.instance).getRspType();
        }

        public Builder putAllRspHeaders(Map<String, String> map) {
            copyOnWrite();
            ((FileUploadResponse) this.instance).getMutableRspHeadersMap().putAll(map);
            return this;
        }

        public Builder putRspHeaders(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((FileUploadResponse) this.instance).getMutableRspHeadersMap().put(str, str2);
            return this;
        }

        public Builder removeRspHeaders(String str) {
            str.getClass();
            copyOnWrite();
            ((FileUploadResponse) this.instance).getMutableRspHeadersMap().remove(str);
            return this;
        }

        public Builder setReqId(long j) {
            copyOnWrite();
            ((FileUploadResponse) this.instance).setReqId(j);
            return this;
        }

        public Builder setRspBody(ByteString byteString) {
            copyOnWrite();
            ((FileUploadResponse) this.instance).setRspBody(byteString);
            return this;
        }

        public Builder setRspCode(int i) {
            copyOnWrite();
            ((FileUploadResponse) this.instance).setRspCode(i);
            return this;
        }

        public Builder setRspType(int i) {
            copyOnWrite();
            ((FileUploadResponse) this.instance).setRspType(i);
            return this;
        }

        private Builder() {
            super(FileUploadResponse.DEFAULT_INSTANCE);
        }
    }

    public static final class RspHeadersDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }

        private RspHeadersDefaultEntryHolder() {
        }
    }

    static {
        FileUploadResponse fileUploadResponse = new FileUploadResponse();
        DEFAULT_INSTANCE = fileUploadResponse;
        GeneratedMessageLite.registerDefaultInstance(FileUploadResponse.class, fileUploadResponse);
    }

    private FileUploadResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRspBody() {
        this.rspBody_ = getDefaultInstance().getRspBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRspCode() {
        this.rspCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRspType() {
        this.rspType_ = 0;
    }

    public static FileUploadResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableRspHeadersMap() {
        return internalGetMutableRspHeaders();
    }

    private MapFieldLite<String, String> internalGetMutableRspHeaders() {
        if (!this.rspHeaders_.isMutable()) {
            this.rspHeaders_ = this.rspHeaders_.mutableCopy();
        }
        return this.rspHeaders_;
    }

    private MapFieldLite<String, String> internalGetRspHeaders() {
        return this.rspHeaders_;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileUploadResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileUploadResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqId(long j) {
        this.reqId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRspBody(ByteString byteString) {
        byteString.getClass();
        this.rspBody_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRspCode(int i) {
        this.rspCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRspType(int i) {
        this.rspType_ = i;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public boolean containsRspHeaders(String str) {
        str.getClass();
        return internalGetRspHeaders().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FileUploadResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0003\u0002\u000b\u0003\u000b\u00042\u0005\n", new Object[]{"reqId_", "rspType_", "rspCode_", "rspHeaders_", RspHeadersDefaultEntryHolder.defaultEntry, "rspBody_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileUploadResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileUploadResponse.class) {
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

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public long getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public ByteString getRspBody() {
        return this.rspBody_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public int getRspCode() {
        return this.rspCode_;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    @Deprecated
    public Map<String, String> getRspHeaders() {
        return getRspHeadersMap();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public int getRspHeadersCount() {
        return internalGetRspHeaders().size();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public Map<String, String> getRspHeadersMap() {
        return Collections.unmodifiableMap(internalGetRspHeaders());
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public String getRspHeadersOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetRspHeaders = internalGetRspHeaders();
        return mapFieldLiteInternalGetRspHeaders.containsKey(str) ? mapFieldLiteInternalGetRspHeaders.get(str) : str2;
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public String getRspHeadersOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetRspHeaders = internalGetRspHeaders();
        if (mapFieldLiteInternalGetRspHeaders.containsKey(str)) {
            return mapFieldLiteInternalGetRspHeaders.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.heytap.wearable.btnet.proto.FileUploadResponseOrBuilder
    public int getRspType() {
        return this.rspType_;
    }

    public static Builder newBuilder(FileUploadResponse fileUploadResponse) {
        return DEFAULT_INSTANCE.createBuilder(fileUploadResponse);
    }

    public static FileUploadResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileUploadResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileUploadResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(InputStream inputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileUploadResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
