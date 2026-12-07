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
public final class DMProto$AccountTicketInfo extends GeneratedMessageLite<DMProto$AccountTicketInfo, Builder> implements DMProto$AccountTicketInfoOrBuilder {
    public static final int APPID_FIELD_NUMBER = 4;
    public static final int APPKEY_FIELD_NUMBER = 5;
    public static final int APPPKG_FIELD_NUMBER = 6;
    private static final DMProto$AccountTicketInfo DEFAULT_INSTANCE;
    public static final int ERROR_CODE_FIELD_NUMBER = 1;
    public static final int ISOPOVERSEA_FIELD_NUMBER = 2;
    private static volatile Parser<DMProto$AccountTicketInfo> PARSER = null;
    public static final int TICKETNO_FIELD_NUMBER = 3;
    public static final int TRACEID_FIELD_NUMBER = 8;
    public static final int USERCOUNTRY_FIELD_NUMBER = 7;
    private int errorCode_;
    private boolean isOpOversea_;
    private String ticketNo_ = "";
    private String appId_ = "";
    private String appKey_ = "";
    private String appPkg_ = "";
    private String userCountry_ = "";
    private String traceId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$AccountTicketInfo, Builder> implements DMProto$AccountTicketInfoOrBuilder {
        public Builder clearAppId() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearAppId();
            return this;
        }

        public Builder clearAppKey() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearAppKey();
            return this;
        }

        public Builder clearAppPkg() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearAppPkg();
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearIsOpOversea() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearIsOpOversea();
            return this;
        }

        public Builder clearTicketNo() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearTicketNo();
            return this;
        }

        public Builder clearTraceId() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearTraceId();
            return this;
        }

        public Builder clearUserCountry() {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).clearUserCountry();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getAppId() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getAppIdBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppIdBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getAppKey() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppKey();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getAppKeyBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppKeyBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getAppPkg() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppPkg();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getAppPkgBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getAppPkgBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public int getErrorCode() {
            return ((DMProto$AccountTicketInfo) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public boolean getIsOpOversea() {
            return ((DMProto$AccountTicketInfo) this.instance).getIsOpOversea();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getTicketNo() {
            return ((DMProto$AccountTicketInfo) this.instance).getTicketNo();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getTicketNoBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getTicketNoBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getTraceId() {
            return ((DMProto$AccountTicketInfo) this.instance).getTraceId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getTraceIdBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getTraceIdBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public String getUserCountry() {
            return ((DMProto$AccountTicketInfo) this.instance).getUserCountry();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
        public ByteString getUserCountryBytes() {
            return ((DMProto$AccountTicketInfo) this.instance).getUserCountryBytes();
        }

        public Builder setAppId(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppId(str);
            return this;
        }

        public Builder setAppIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppIdBytes(byteString);
            return this;
        }

        public Builder setAppKey(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppKey(str);
            return this;
        }

        public Builder setAppKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppKeyBytes(byteString);
            return this;
        }

        public Builder setAppPkg(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppPkg(str);
            return this;
        }

        public Builder setAppPkgBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setAppPkgBytes(byteString);
            return this;
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setIsOpOversea(boolean z) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setIsOpOversea(z);
            return this;
        }

        public Builder setTicketNo(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setTicketNo(str);
            return this;
        }

        public Builder setTicketNoBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setTicketNoBytes(byteString);
            return this;
        }

        public Builder setTraceId(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setTraceId(str);
            return this;
        }

        public Builder setTraceIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setTraceIdBytes(byteString);
            return this;
        }

        public Builder setUserCountry(String str) {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setUserCountry(str);
            return this;
        }

        public Builder setUserCountryBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$AccountTicketInfo) this.instance).setUserCountryBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$AccountTicketInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$AccountTicketInfo dMProto$AccountTicketInfo = new DMProto$AccountTicketInfo();
        DEFAULT_INSTANCE = dMProto$AccountTicketInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$AccountTicketInfo.class, dMProto$AccountTicketInfo);
    }

    private DMProto$AccountTicketInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppId() {
        this.appId_ = getDefaultInstance().getAppId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppKey() {
        this.appKey_ = getDefaultInstance().getAppKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppPkg() {
        this.appPkg_ = getDefaultInstance().getAppPkg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsOpOversea() {
        this.isOpOversea_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTicketNo() {
        this.ticketNo_ = getDefaultInstance().getTicketNo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTraceId() {
        this.traceId_ = getDefaultInstance().getTraceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserCountry() {
        this.userCountry_ = getDefaultInstance().getUserCountry();
    }

    public static DMProto$AccountTicketInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$AccountTicketInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$AccountTicketInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$AccountTicketInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppId(String str) {
        str.getClass();
        this.appId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppKey(String str) {
        str.getClass();
        this.appKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appKey_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppPkg(String str) {
        str.getClass();
        this.appPkg_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppPkgBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appPkg_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsOpOversea(boolean z) {
        this.isOpOversea_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketNo(String str) {
        str.getClass();
        this.ticketNo_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketNoBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ticketNo_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTraceId(String str) {
        str.getClass();
        this.traceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTraceIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.traceId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserCountry(String str) {
        str.getClass();
        this.userCountry_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserCountryBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.userCountry_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$AccountTicketInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0002\u0007\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"errorCode_", "isOpOversea_", "ticketNo_", "appId_", "appKey_", "appPkg_", "userCountry_", "traceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$AccountTicketInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$AccountTicketInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getAppId() {
        return this.appId_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getAppIdBytes() {
        return ByteString.copyFromUtf8(this.appId_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getAppKey() {
        return this.appKey_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getAppKeyBytes() {
        return ByteString.copyFromUtf8(this.appKey_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getAppPkg() {
        return this.appPkg_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getAppPkgBytes() {
        return ByteString.copyFromUtf8(this.appPkg_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public boolean getIsOpOversea() {
        return this.isOpOversea_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getTicketNo() {
        return this.ticketNo_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getTicketNoBytes() {
        return ByteString.copyFromUtf8(this.ticketNo_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getTraceId() {
        return this.traceId_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getTraceIdBytes() {
        return ByteString.copyFromUtf8(this.traceId_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public String getUserCountry() {
        return this.userCountry_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AccountTicketInfoOrBuilder
    public ByteString getUserCountryBytes() {
        return ByteString.copyFromUtf8(this.userCountry_);
    }

    public static Builder newBuilder(DMProto$AccountTicketInfo dMProto$AccountTicketInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$AccountTicketInfo);
    }

    public static DMProto$AccountTicketInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$AccountTicketInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$AccountTicketInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$AccountTicketInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$AccountTicketInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$AccountTicketInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$AccountTicketInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$AccountTicketInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$AccountTicketInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$AccountTicketInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AccountTicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
