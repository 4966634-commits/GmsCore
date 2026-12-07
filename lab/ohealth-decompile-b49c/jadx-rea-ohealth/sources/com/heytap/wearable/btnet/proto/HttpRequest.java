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
public final class HttpRequest extends GeneratedMessageLite<HttpRequest, Builder> implements HttpRequestOrBuilder {
    private static final HttpRequest DEFAULT_INSTANCE;
    private static volatile Parser<HttpRequest> PARSER = null;
    public static final int REQ_BODY_FIELD_NUMBER = 5;
    public static final int REQ_HEADERS_FIELD_NUMBER = 3;
    public static final int REQ_METHOD_FIELD_NUMBER = 2;
    public static final int REQ_URL_FIELD_NUMBER = 1;
    public static final int TIMEOUT_FIELD_NUMBER = 4;
    private int reqMethod_;
    private int timeout_;
    private MapFieldLite<String, String> reqHeaders_ = MapFieldLite.emptyMapField();
    private String reqUrl_ = "";
    private ByteString reqBody_ = ByteString.EMPTY;

    /* renamed from: com.heytap.wearable.btnet.proto.HttpRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<HttpRequest, Builder> implements HttpRequestOrBuilder {
        public Builder clearReqBody() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearReqBody();
            return this;
        }

        public Builder clearReqHeaders() {
            copyOnWrite();
            ((HttpRequest) this.instance).getMutableReqHeadersMap().clear();
            return this;
        }

        public Builder clearReqMethod() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearReqMethod();
            return this;
        }

        public Builder clearReqUrl() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearReqUrl();
            return this;
        }

        public Builder clearTimeout() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearTimeout();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public boolean containsReqHeaders(String str) {
            str.getClass();
            return ((HttpRequest) this.instance).getReqHeadersMap().containsKey(str);
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public ByteString getReqBody() {
            return ((HttpRequest) this.instance).getReqBody();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        @Deprecated
        public Map<String, String> getReqHeaders() {
            return getReqHeadersMap();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public int getReqHeadersCount() {
            return ((HttpRequest) this.instance).getReqHeadersMap().size();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public Map<String, String> getReqHeadersMap() {
            return Collections.unmodifiableMap(((HttpRequest) this.instance).getReqHeadersMap());
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public String getReqHeadersOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> reqHeadersMap = ((HttpRequest) this.instance).getReqHeadersMap();
            return reqHeadersMap.containsKey(str) ? reqHeadersMap.get(str) : str2;
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public String getReqHeadersOrThrow(String str) {
            str.getClass();
            Map<String, String> reqHeadersMap = ((HttpRequest) this.instance).getReqHeadersMap();
            if (reqHeadersMap.containsKey(str)) {
                return reqHeadersMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public int getReqMethod() {
            return ((HttpRequest) this.instance).getReqMethod();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public String getReqUrl() {
            return ((HttpRequest) this.instance).getReqUrl();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public ByteString getReqUrlBytes() {
            return ((HttpRequest) this.instance).getReqUrlBytes();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
        public int getTimeout() {
            return ((HttpRequest) this.instance).getTimeout();
        }

        public Builder putAllReqHeaders(Map<String, String> map) {
            copyOnWrite();
            ((HttpRequest) this.instance).getMutableReqHeadersMap().putAll(map);
            return this;
        }

        public Builder putReqHeaders(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((HttpRequest) this.instance).getMutableReqHeadersMap().put(str, str2);
            return this;
        }

        public Builder removeReqHeaders(String str) {
            str.getClass();
            copyOnWrite();
            ((HttpRequest) this.instance).getMutableReqHeadersMap().remove(str);
            return this;
        }

        public Builder setReqBody(ByteString byteString) {
            copyOnWrite();
            ((HttpRequest) this.instance).setReqBody(byteString);
            return this;
        }

        public Builder setReqMethod(int i) {
            copyOnWrite();
            ((HttpRequest) this.instance).setReqMethod(i);
            return this;
        }

        public Builder setReqUrl(String str) {
            copyOnWrite();
            ((HttpRequest) this.instance).setReqUrl(str);
            return this;
        }

        public Builder setReqUrlBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((HttpRequest) this.instance).setReqUrlBytes(byteString);
            return this;
        }

        public Builder setTimeout(int i) {
            copyOnWrite();
            ((HttpRequest) this.instance).setTimeout(i);
            return this;
        }

        private Builder() {
            super(HttpRequest.DEFAULT_INSTANCE);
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
        HttpRequest httpRequest = new HttpRequest();
        DEFAULT_INSTANCE = httpRequest;
        GeneratedMessageLite.registerDefaultInstance(HttpRequest.class, httpRequest);
    }

    private HttpRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqBody() {
        this.reqBody_ = getDefaultInstance().getReqBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqMethod() {
        this.reqMethod_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqUrl() {
        this.reqUrl_ = getDefaultInstance().getReqUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeout() {
        this.timeout_ = 0;
    }

    public static HttpRequest getDefaultInstance() {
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

    public static HttpRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<HttpRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqBody(ByteString byteString) {
        byteString.getClass();
        this.reqBody_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqMethod(int i) {
        this.reqMethod_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqUrl(String str) {
        str.getClass();
        this.reqUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqUrlBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reqUrl_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeout(int i) {
        this.timeout_ = i;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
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
                return new HttpRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001Ȉ\u0002\u000b\u00032\u0004\u000b\u0005\n", new Object[]{"reqUrl_", "reqMethod_", "reqHeaders_", ReqHeadersDefaultEntryHolder.defaultEntry, "timeout_", "reqBody_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HttpRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HttpRequest.class) {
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

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public ByteString getReqBody() {
        return this.reqBody_;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    @Deprecated
    public Map<String, String> getReqHeaders() {
        return getReqHeadersMap();
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public int getReqHeadersCount() {
        return internalGetReqHeaders().size();
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public Map<String, String> getReqHeadersMap() {
        return Collections.unmodifiableMap(internalGetReqHeaders());
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public String getReqHeadersOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetReqHeaders = internalGetReqHeaders();
        return mapFieldLiteInternalGetReqHeaders.containsKey(str) ? mapFieldLiteInternalGetReqHeaders.get(str) : str2;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public String getReqHeadersOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetReqHeaders = internalGetReqHeaders();
        if (mapFieldLiteInternalGetReqHeaders.containsKey(str)) {
            return mapFieldLiteInternalGetReqHeaders.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public int getReqMethod() {
        return this.reqMethod_;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public String getReqUrl() {
        return this.reqUrl_;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public ByteString getReqUrlBytes() {
        return ByteString.copyFromUtf8(this.reqUrl_);
    }

    @Override // com.heytap.wearable.btnet.proto.HttpRequestOrBuilder
    public int getTimeout() {
        return this.timeout_;
    }

    public static Builder newBuilder(HttpRequest httpRequest) {
        return DEFAULT_INSTANCE.createBuilder(httpRequest);
    }

    public static HttpRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HttpRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HttpRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(InputStream inputStream) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HttpRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
