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
public final class DMProto$Package extends GeneratedMessageLite<DMProto$Package, Builder> implements DMProto$PackageOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 2;
    private static final DMProto$Package DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$Package> PARSER;
    private String packageName_ = "";
    private String action_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$Package, Builder> implements DMProto$PackageOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((DMProto$Package) this.instance).clearAction();
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            ((DMProto$Package) this.instance).clearPackageName();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
        public String getAction() {
            return ((DMProto$Package) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
        public ByteString getActionBytes() {
            return ((DMProto$Package) this.instance).getActionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
        public String getPackageName() {
            return ((DMProto$Package) this.instance).getPackageName();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
        public ByteString getPackageNameBytes() {
            return ((DMProto$Package) this.instance).getPackageNameBytes();
        }

        public Builder setAction(String str) {
            copyOnWrite();
            ((DMProto$Package) this.instance).setAction(str);
            return this;
        }

        public Builder setActionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$Package) this.instance).setActionBytes(byteString);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            ((DMProto$Package) this.instance).setPackageName(str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$Package) this.instance).setPackageNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$Package.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$Package dMProto$Package = new DMProto$Package();
        DEFAULT_INSTANCE = dMProto$Package;
        GeneratedMessageLite.registerDefaultInstance(DMProto$Package.class, dMProto$Package);
    }

    private DMProto$Package() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = getDefaultInstance().getAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageName() {
        this.packageName_ = getDefaultInstance().getPackageName();
    }

    public static DMProto$Package getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$Package parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$Package parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$Package> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(String str) {
        str.getClass();
        this.action_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.action_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageName(String str) {
        str.getClass();
        this.packageName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.packageName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$Package();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"packageName_", "action_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$Package> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$Package.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
    public String getAction() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
    public ByteString getActionBytes() {
        return ByteString.copyFromUtf8(this.action_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PackageOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    public static Builder newBuilder(DMProto$Package dMProto$Package) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$Package);
    }

    public static DMProto$Package parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$Package parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$Package parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$Package parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$Package parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$Package parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$Package parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$Package parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$Package parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$Package parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$Package) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
