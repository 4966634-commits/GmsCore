package com.heytap.health.watch.watchapp.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import com.oplus.aiunit.vision.vso;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class WatchAppProto$DownloadNewApp extends GeneratedMessageLite<WatchAppProto$DownloadNewApp, Builder> implements WatchAppProto$DownloadNewAppOrBuilder {
    public static final int APP_DETAIL_INFO_FIELD_NUMBER = 4;
    public static final int APP_INFO_FIELD_NUMBER = 2;
    public static final int CODE_FIELD_NUMBER = 1;
    private static final WatchAppProto$DownloadNewApp DEFAULT_INSTANCE;
    public static final int OP_FIELD_NUMBER = 3;
    private static volatile Parser<WatchAppProto$DownloadNewApp> PARSER;
    private String appDetailInfo_ = "";
    private WatchAppProto$AppInfo appInfo_;
    private int bitField0_;
    private int code_;
    private int op_;

    public static final class Builder extends GeneratedMessageLite.Builder<WatchAppProto$DownloadNewApp, Builder> implements WatchAppProto$DownloadNewAppOrBuilder {
        public Builder clearAppDetailInfo() {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).clearAppDetailInfo();
            return this;
        }

        public Builder clearAppInfo() {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).clearAppInfo();
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).clearCode();
            return this;
        }

        public Builder clearOp() {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).clearOp();
            return this;
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public String getAppDetailInfo() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getAppDetailInfo();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public ByteString getAppDetailInfoBytes() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getAppDetailInfoBytes();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public WatchAppProto$AppInfo getAppInfo() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getAppInfo();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public int getCode() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getCode();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public WatchAppProto$DownloadNewAppOp getOp() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getOp();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public int getOpValue() {
            return ((WatchAppProto$DownloadNewApp) this.instance).getOpValue();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
        public boolean hasAppInfo() {
            return ((WatchAppProto$DownloadNewApp) this.instance).hasAppInfo();
        }

        public Builder mergeAppInfo(WatchAppProto$AppInfo watchAppProto$AppInfo) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).mergeAppInfo(watchAppProto$AppInfo);
            return this;
        }

        public Builder setAppDetailInfo(String str) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setAppDetailInfo(str);
            return this;
        }

        public Builder setAppDetailInfoBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setAppDetailInfoBytes(byteString);
            return this;
        }

        public Builder setAppInfo(WatchAppProto$AppInfo watchAppProto$AppInfo) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setAppInfo(watchAppProto$AppInfo);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setCode(i);
            return this;
        }

        public Builder setOp(WatchAppProto$DownloadNewAppOp watchAppProto$DownloadNewAppOp) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setOp(watchAppProto$DownloadNewAppOp);
            return this;
        }

        public Builder setOpValue(int i) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setOpValue(i);
            return this;
        }

        private Builder() {
            super(WatchAppProto$DownloadNewApp.DEFAULT_INSTANCE);
        }

        public Builder setAppInfo(WatchAppProto$AppInfo.Builder builder) {
            copyOnWrite();
            ((WatchAppProto$DownloadNewApp) this.instance).setAppInfo(builder.build());
            return this;
        }
    }

    static {
        WatchAppProto$DownloadNewApp watchAppProto$DownloadNewApp = new WatchAppProto$DownloadNewApp();
        DEFAULT_INSTANCE = watchAppProto$DownloadNewApp;
        GeneratedMessageLite.registerDefaultInstance(WatchAppProto$DownloadNewApp.class, watchAppProto$DownloadNewApp);
    }

    private WatchAppProto$DownloadNewApp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppDetailInfo() {
        this.appDetailInfo_ = getDefaultInstance().getAppDetailInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppInfo() {
        this.appInfo_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOp() {
        this.op_ = 0;
    }

    public static WatchAppProto$DownloadNewApp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAppInfo(WatchAppProto$AppInfo watchAppProto$AppInfo) {
        watchAppProto$AppInfo.getClass();
        WatchAppProto$AppInfo watchAppProto$AppInfo2 = this.appInfo_;
        if (watchAppProto$AppInfo2 == null || watchAppProto$AppInfo2 == WatchAppProto$AppInfo.getDefaultInstance()) {
            this.appInfo_ = watchAppProto$AppInfo;
        } else {
            this.appInfo_ = WatchAppProto$AppInfo.newBuilder(this.appInfo_).mergeFrom((WatchAppProto$AppInfo.Builder) watchAppProto$AppInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WatchAppProto$DownloadNewApp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WatchAppProto$DownloadNewApp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppDetailInfo(String str) {
        str.getClass();
        this.appDetailInfo_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppDetailInfoBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appDetailInfo_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppInfo(WatchAppProto$AppInfo watchAppProto$AppInfo) {
        watchAppProto$AppInfo.getClass();
        this.appInfo_ = watchAppProto$AppInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOp(WatchAppProto$DownloadNewAppOp watchAppProto$DownloadNewAppOp) {
        this.op_ = watchAppProto$DownloadNewAppOp.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpValue(int i) {
        this.op_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = vso.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WatchAppProto$DownloadNewApp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\f\u0004Ȉ", new Object[]{"bitField0_", "code_", "appInfo_", "op_", "appDetailInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WatchAppProto$DownloadNewApp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WatchAppProto$DownloadNewApp.class) {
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

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public String getAppDetailInfo() {
        return this.appDetailInfo_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public ByteString getAppDetailInfoBytes() {
        return ByteString.copyFromUtf8(this.appDetailInfo_);
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public WatchAppProto$AppInfo getAppInfo() {
        WatchAppProto$AppInfo watchAppProto$AppInfo = this.appInfo_;
        return watchAppProto$AppInfo == null ? WatchAppProto$AppInfo.getDefaultInstance() : watchAppProto$AppInfo;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public WatchAppProto$DownloadNewAppOp getOp() {
        WatchAppProto$DownloadNewAppOp watchAppProto$DownloadNewAppOpForNumber = WatchAppProto$DownloadNewAppOp.forNumber(this.op_);
        return watchAppProto$DownloadNewAppOpForNumber == null ? WatchAppProto$DownloadNewAppOp.UNRECOGNIZED : watchAppProto$DownloadNewAppOpForNumber;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public int getOpValue() {
        return this.op_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOrBuilder
    public boolean hasAppInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WatchAppProto$DownloadNewApp watchAppProto$DownloadNewApp) {
        return DEFAULT_INSTANCE.createBuilder(watchAppProto$DownloadNewApp);
    }

    public static WatchAppProto$DownloadNewApp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WatchAppProto$DownloadNewApp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$DownloadNewApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
