package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$ECGActivationPic extends GeneratedMessageLite<FitnessProto$ECGActivationPic, Builder> implements FitnessProto$ECGActivationPicOrBuilder {
    public static final int AREA_FIELD_NUMBER = 1;
    private static final FitnessProto$ECGActivationPic DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$ECGActivationPic> PARSER = null;
    public static final int PICNAME_FIELD_NUMBER = 2;
    private String area_ = "";
    private String picName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$ECGActivationPic, Builder> implements FitnessProto$ECGActivationPicOrBuilder {
        private Builder() {
            super(FitnessProto$ECGActivationPic.DEFAULT_INSTANCE);
        }

        public Builder clearArea() {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).clearArea();
            return this;
        }

        public Builder clearPicName() {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).clearPicName();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
        public String getArea() {
            return ((FitnessProto$ECGActivationPic) this.instance).getArea();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
        public ByteString getAreaBytes() {
            return ((FitnessProto$ECGActivationPic) this.instance).getAreaBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
        public String getPicName() {
            return ((FitnessProto$ECGActivationPic) this.instance).getPicName();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
        public ByteString getPicNameBytes() {
            return ((FitnessProto$ECGActivationPic) this.instance).getPicNameBytes();
        }

        public Builder setArea(String str) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).setArea(str);
            return this;
        }

        public Builder setAreaBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).setAreaBytes(byteString);
            return this;
        }

        public Builder setPicName(String str) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).setPicName(str);
            return this;
        }

        public Builder setPicNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ECGActivationPic) this.instance).setPicNameBytes(byteString);
            return this;
        }
    }

    static {
        FitnessProto$ECGActivationPic fitnessProto$ECGActivationPic = new FitnessProto$ECGActivationPic();
        DEFAULT_INSTANCE = fitnessProto$ECGActivationPic;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$ECGActivationPic.class, fitnessProto$ECGActivationPic);
    }

    private FitnessProto$ECGActivationPic() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArea() {
        this.area_ = getDefaultInstance().getArea();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPicName() {
        this.picName_ = getDefaultInstance().getPicName();
    }

    public static FitnessProto$ECGActivationPic getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$ECGActivationPic parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGActivationPic parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<FitnessProto$ECGActivationPic> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArea(String str) {
        str.getClass();
        this.area_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAreaBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.area_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPicName(String str) {
        str.getClass();
        this.picName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPicNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.picName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$ECGActivationPic();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"area_", "picName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$ECGActivationPic> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$ECGActivationPic.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
    public String getArea() {
        return this.area_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
    public ByteString getAreaBytes() {
        return ByteString.copyFromUtf8(this.area_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
    public String getPicName() {
        return this.picName_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicOrBuilder
    public ByteString getPicNameBytes() {
        return ByteString.copyFromUtf8(this.picName_);
    }

    public static Builder newBuilder(FitnessProto$ECGActivationPic fitnessProto$ECGActivationPic) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$ECGActivationPic);
    }

    public static FitnessProto$ECGActivationPic parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPic parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPic parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$ECGActivationPic parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPic parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGActivationPic parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPic parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FitnessProto$ECGActivationPic parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPic parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$ECGActivationPic parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPic) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }
}
