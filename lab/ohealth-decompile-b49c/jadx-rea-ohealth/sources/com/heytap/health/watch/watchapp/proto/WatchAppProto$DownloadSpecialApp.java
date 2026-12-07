package com.heytap.health.watch.watchapp.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.vso;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class WatchAppProto$DownloadSpecialApp extends GeneratedMessageLite<WatchAppProto$DownloadSpecialApp, Builder> implements WatchAppProto$DownloadSpecialAppOrBuilder {
    public static final int APPNAME_FIELD_NUMBER = 4;
    public static final int APPPACKAGE_FIELD_NUMBER = 2;
    public static final int APPURL_FIELD_NUMBER = 5;
    public static final int APPVERSION_FIELD_NUMBER = 3;
    public static final int DATATYPE_FIELD_NUMBER = 1;
    private static final WatchAppProto$DownloadSpecialApp DEFAULT_INSTANCE;
    private static volatile Parser<WatchAppProto$DownloadSpecialApp> PARSER = null;
    public static final int PROGRESS_FIELD_NUMBER = 7;
    public static final int RESULTCODE_FIELD_NUMBER = 6;
    private long appVersion_;
    private int dataType_;
    private int progress_;
    private int resultCode_;
    private String appPackage_ = "";
    private String appName_ = "";
    private String appUrl_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WatchAppProto$DownloadSpecialApp, Builder> implements WatchAppProto$DownloadSpecialAppOrBuilder {
        public Builder clearAppName() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearAppName();
            return this;
        }

        public Builder clearAppPackage() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearAppPackage();
            return this;
        }

        public Builder clearAppUrl() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearAppUrl();
            return this;
        }

        public Builder clearAppVersion() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearAppVersion();
            return this;
        }

        public Builder clearDataType() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearDataType();
            return this;
        }

        public Builder clearProgress() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearProgress();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public String getAppName() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppName();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public ByteString getAppNameBytes() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppNameBytes();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public String getAppPackage() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppPackage();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public ByteString getAppPackageBytes() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppPackageBytes();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public String getAppUrl() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppUrl();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public ByteString getAppUrlBytes() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppUrlBytes();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public long getAppVersion() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getAppVersion();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public int getDataType() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getDataType();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public int getProgress() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getProgress();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public WatchAppProto$SpecialResultCode getResultCode() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getResultCode();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
        public int getResultCodeValue() {
            return ((WatchAppProto$DownloadSpecialApp) this.instance).getResultCodeValue();
        }

        public Builder setAppName(String str) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppName(str);
            return this;
        }

        public Builder setAppNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppNameBytes(byteString);
            return this;
        }

        public Builder setAppPackage(String str) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppPackage(str);
            return this;
        }

        public Builder setAppPackageBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppPackageBytes(byteString);
            return this;
        }

        public Builder setAppUrl(String str) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppUrl(str);
            return this;
        }

        public Builder setAppUrlBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppUrlBytes(byteString);
            return this;
        }

        public Builder setAppVersion(long j) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setAppVersion(j);
            return this;
        }

        public Builder setDataType(int i) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setDataType(i);
            return this;
        }

        public Builder setProgress(int i) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setProgress(i);
            return this;
        }

        public Builder setResultCode(WatchAppProto$SpecialResultCode watchAppProto$SpecialResultCode) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setResultCode(watchAppProto$SpecialResultCode);
            return this;
        }

        public Builder setResultCodeValue(int i) {
            copyOnWrite();
            ((WatchAppProto$DownloadSpecialApp) this.instance).setResultCodeValue(i);
            return this;
        }

        private Builder() {
            super(WatchAppProto$DownloadSpecialApp.DEFAULT_INSTANCE);
        }
    }

    static {
        WatchAppProto$DownloadSpecialApp watchAppProto$DownloadSpecialApp = new WatchAppProto$DownloadSpecialApp();
        DEFAULT_INSTANCE = watchAppProto$DownloadSpecialApp;
        GeneratedMessageLite.registerDefaultInstance(WatchAppProto$DownloadSpecialApp.class, watchAppProto$DownloadSpecialApp);
    }

    private WatchAppProto$DownloadSpecialApp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppName() {
        this.appName_ = getDefaultInstance().getAppName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppPackage() {
        this.appPackage_ = getDefaultInstance().getAppPackage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppUrl() {
        this.appUrl_ = getDefaultInstance().getAppUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppVersion() {
        this.appVersion_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDataType() {
        this.dataType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProgress() {
        this.progress_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    public static WatchAppProto$DownloadSpecialApp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WatchAppProto$DownloadSpecialApp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WatchAppProto$DownloadSpecialApp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppName(String str) {
        str.getClass();
        this.appName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppPackage(String str) {
        str.getClass();
        this.appPackage_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppPackageBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appPackage_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppUrl(String str) {
        str.getClass();
        this.appUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppUrlBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appUrl_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppVersion(long j) {
        this.appVersion_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataType(int i) {
        this.dataType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(int i) {
        this.progress_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(WatchAppProto$SpecialResultCode watchAppProto$SpecialResultCode) {
        this.resultCode_ = watchAppProto$SpecialResultCode.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCodeValue(int i) {
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = vso.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WatchAppProto$DownloadSpecialApp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u0002\u0004Ȉ\u0005Ȉ\u0006\f\u0007\u0004", new Object[]{"dataType_", "appPackage_", "appVersion_", "appName_", "appUrl_", "resultCode_", "progress_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WatchAppProto$DownloadSpecialApp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WatchAppProto$DownloadSpecialApp.class) {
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

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public String getAppName() {
        return this.appName_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public ByteString getAppNameBytes() {
        return ByteString.copyFromUtf8(this.appName_);
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public String getAppPackage() {
        return this.appPackage_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public ByteString getAppPackageBytes() {
        return ByteString.copyFromUtf8(this.appPackage_);
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public String getAppUrl() {
        return this.appUrl_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public ByteString getAppUrlBytes() {
        return ByteString.copyFromUtf8(this.appUrl_);
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public long getAppVersion() {
        return this.appVersion_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public int getDataType() {
        return this.dataType_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public int getProgress() {
        return this.progress_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public WatchAppProto$SpecialResultCode getResultCode() {
        WatchAppProto$SpecialResultCode watchAppProto$SpecialResultCodeForNumber = WatchAppProto$SpecialResultCode.forNumber(this.resultCode_);
        return watchAppProto$SpecialResultCodeForNumber == null ? WatchAppProto$SpecialResultCode.UNRECOGNIZED : watchAppProto$SpecialResultCodeForNumber;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadSpecialAppOrBuilder
    public int getResultCodeValue() {
        return this.resultCode_;
    }

    public static Builder newBuilder(WatchAppProto$DownloadSpecialApp watchAppProto$DownloadSpecialApp) {
        return DEFAULT_INSTANCE.createBuilder(watchAppProto$DownloadSpecialApp);
    }

    public static WatchAppProto$DownloadSpecialApp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WatchAppProto$DownloadSpecialApp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadSpecialApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
