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
public final class HttpResponse extends GeneratedMessageLite<HttpResponse, Builder> implements HttpResponseOrBuilder {
    private static final HttpResponse DEFAULT_INSTANCE;
    private static volatile Parser<HttpResponse> PARSER = null;
    public static final int RSP_BODY_FIELD_NUMBER = 3;
    public static final int RSP_CODE_FIELD_NUMBER = 1;
    public static final int RSP_HEADERS_FIELD_NUMBER = 2;
    private int rspCode_;
    private MapFieldLite<String, String> rspHeaders_ = MapFieldLite.emptyMapField();
    private ByteString rspBody_ = ByteString.EMPTY;

    /* renamed from: com.heytap.wearable.btnet.proto.HttpResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<HttpResponse, Builder> implements HttpResponseOrBuilder {
        public Builder clearRspBody() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearRspBody();
            return this;
        }

        public Builder clearRspCode() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearRspCode();
            return this;
        }

        public Builder clearRspHeaders() {
            copyOnWrite();
            ((HttpResponse) this.instance).getMutableRspHeadersMap().clear();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public boolean containsRspHeaders(String str) {
            str.getClass();
            return ((HttpResponse) this.instance).getRspHeadersMap().containsKey(str);
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public ByteString getRspBody() {
            return ((HttpResponse) this.instance).getRspBody();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public int getRspCode() {
            return ((HttpResponse) this.instance).getRspCode();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        @Deprecated
        public Map<String, String> getRspHeaders() {
            return getRspHeadersMap();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public int getRspHeadersCount() {
            return ((HttpResponse) this.instance).getRspHeadersMap().size();
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public Map<String, String> getRspHeadersMap() {
            return Collections.unmodifiableMap(((HttpResponse) this.instance).getRspHeadersMap());
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public String getRspHeadersOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> rspHeadersMap = ((HttpResponse) this.instance).getRspHeadersMap();
            return rspHeadersMap.containsKey(str) ? rspHeadersMap.get(str) : str2;
        }

        @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
        public String getRspHeadersOrThrow(String str) {
            str.getClass();
            Map<String, String> rspHeadersMap = ((HttpResponse) this.instance).getRspHeadersMap();
            if (rspHeadersMap.containsKey(str)) {
                return rspHeadersMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Builder putAllRspHeaders(Map<String, String> map) {
            copyOnWrite();
            ((HttpResponse) this.instance).getMutableRspHeadersMap().putAll(map);
            return this;
        }

        public Builder putRspHeaders(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((HttpResponse) this.instance).getMutableRspHeadersMap().put(str, str2);
            return this;
        }

        public Builder removeRspHeaders(String str) {
            str.getClass();
            copyOnWrite();
            ((HttpResponse) this.instance).getMutableRspHeadersMap().remove(str);
            return this;
        }

        public Builder setRspBody(ByteString byteString) {
            copyOnWrite();
            ((HttpResponse) this.instance).setRspBody(byteString);
            return this;
        }

        public Builder setRspCode(int i) {
            copyOnWrite();
            ((HttpResponse) this.instance).setRspCode(i);
            return this;
        }

        private Builder() {
            super(HttpResponse.DEFAULT_INSTANCE);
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
        HttpResponse httpResponse = new HttpResponse();
        DEFAULT_INSTANCE = httpResponse;
        GeneratedMessageLite.registerDefaultInstance(HttpResponse.class, httpResponse);
    }

    private HttpResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRspBody() {
        this.rspBody_ = getDefaultInstance().getRspBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRspCode() {
        this.rspCode_ = 0;
    }

    public static HttpResponse getDefaultInstance() {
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

    public static HttpResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<HttpResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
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
                return new HttpResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u000b\u00022\u0003\n", new Object[]{"rspCode_", "rspHeaders_", RspHeadersDefaultEntryHolder.defaultEntry, "rspBody_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HttpResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HttpResponse.class) {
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

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public ByteString getRspBody() {
        return this.rspBody_;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public int getRspCode() {
        return this.rspCode_;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    @Deprecated
    public Map<String, String> getRspHeaders() {
        return getRspHeadersMap();
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public int getRspHeadersCount() {
        return internalGetRspHeaders().size();
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public Map<String, String> getRspHeadersMap() {
        return Collections.unmodifiableMap(internalGetRspHeaders());
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public String getRspHeadersOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetRspHeaders = internalGetRspHeaders();
        return mapFieldLiteInternalGetRspHeaders.containsKey(str) ? mapFieldLiteInternalGetRspHeaders.get(str) : str2;
    }

    @Override // com.heytap.wearable.btnet.proto.HttpResponseOrBuilder
    public String getRspHeadersOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetRspHeaders = internalGetRspHeaders();
        if (mapFieldLiteInternalGetRspHeaders.containsKey(str)) {
            return mapFieldLiteInternalGetRspHeaders.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static Builder newBuilder(HttpResponse httpResponse) {
        return DEFAULT_INSTANCE.createBuilder(httpResponse);
    }

    public static HttpResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HttpResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HttpResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(InputStream inputStream) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HttpResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
