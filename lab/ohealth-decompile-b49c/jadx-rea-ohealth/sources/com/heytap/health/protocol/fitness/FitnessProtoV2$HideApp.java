package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$HideApp extends GeneratedMessageLite<FitnessProtoV2$HideApp, Builder> implements FitnessProtoV2$HideAppOrBuilder {
    public static final int APPTYPE_FIELD_NUMBER = 1;
    private static final FitnessProtoV2$HideApp DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProtoV2$HideApp> PARSER = null;
    public static final int SHOW_FIELD_NUMBER = 2;
    private int appType_;
    private boolean show_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$HideApp, Builder> implements FitnessProtoV2$HideAppOrBuilder {
        public Builder clearAppType() {
            copyOnWrite();
            ((FitnessProtoV2$HideApp) this.instance).clearAppType();
            return this;
        }

        public Builder clearShow() {
            copyOnWrite();
            ((FitnessProtoV2$HideApp) this.instance).clearShow();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$HideAppOrBuilder
        public int getAppType() {
            return ((FitnessProtoV2$HideApp) this.instance).getAppType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$HideAppOrBuilder
        public boolean getShow() {
            return ((FitnessProtoV2$HideApp) this.instance).getShow();
        }

        public Builder setAppType(int i) {
            copyOnWrite();
            ((FitnessProtoV2$HideApp) this.instance).setAppType(i);
            return this;
        }

        public Builder setShow(boolean z) {
            copyOnWrite();
            ((FitnessProtoV2$HideApp) this.instance).setShow(z);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$HideApp.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProtoV2$HideApp fitnessProtoV2$HideApp = new FitnessProtoV2$HideApp();
        DEFAULT_INSTANCE = fitnessProtoV2$HideApp;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$HideApp.class, fitnessProtoV2$HideApp);
    }

    private FitnessProtoV2$HideApp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppType() {
        this.appType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearShow() {
        this.show_ = false;
    }

    public static FitnessProtoV2$HideApp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$HideApp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$HideApp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$HideApp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppType(int i) {
        this.appType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShow(boolean z) {
        this.show_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$HideApp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u0007", new Object[]{"appType_", "show_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$HideApp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$HideApp.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$HideAppOrBuilder
    public int getAppType() {
        return this.appType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$HideAppOrBuilder
    public boolean getShow() {
        return this.show_;
    }

    public static Builder newBuilder(FitnessProtoV2$HideApp fitnessProtoV2$HideApp) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$HideApp);
    }

    public static FitnessProtoV2$HideApp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$HideApp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$HideApp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$HideApp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$HideApp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$HideApp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$HideApp parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$HideApp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$HideApp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$HideApp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$HideApp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
