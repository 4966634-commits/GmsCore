package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$ECGActivationPicResponse extends GeneratedMessageLite<FitnessProto$ECGActivationPicResponse, Builder> implements FitnessProto$ECGActivationPicResponseOrBuilder {
    private static final FitnessProto$ECGActivationPicResponse DEFAULT_INSTANCE;
    public static final int ERROR_CODE_FIELD_NUMBER = 1;
    public static final int FILENAME_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProto$ECGActivationPicResponse> PARSER = null;
    public static final int PICNAME_FIELD_NUMBER = 2;
    private int errorCode_;
    private String picName_ = "";
    private Internal.ProtobufList<String> fileName_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$ECGActivationPicResponse, Builder> implements FitnessProto$ECGActivationPicResponseOrBuilder {
        private Builder() {
            super(FitnessProto$ECGActivationPicResponse.DEFAULT_INSTANCE);
        }

        public Builder addAllFileName(Iterable<String> iterable) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).addAllFileName(iterable);
            return this;
        }

        public Builder addFileName(String str) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).addFileName(str);
            return this;
        }

        public Builder addFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).addFileNameBytes(byteString);
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearFileName() {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).clearFileName();
            return this;
        }

        public Builder clearPicName() {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).clearPicName();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public int getErrorCode() {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public String getFileName(int i) {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getFileName(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public ByteString getFileNameBytes(int i) {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getFileNameBytes(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public int getFileNameCount() {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getFileNameCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public List<String> getFileNameList() {
            return Collections.unmodifiableList(((FitnessProto$ECGActivationPicResponse) this.instance).getFileNameList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public String getPicName() {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getPicName();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
        public ByteString getPicNameBytes() {
            return ((FitnessProto$ECGActivationPicResponse) this.instance).getPicNameBytes();
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setFileName(int i, String str) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).setFileName(i, str);
            return this;
        }

        public Builder setPicName(String str) {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).setPicName(str);
            return this;
        }

        public Builder setPicNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ECGActivationPicResponse) this.instance).setPicNameBytes(byteString);
            return this;
        }
    }

    static {
        FitnessProto$ECGActivationPicResponse fitnessProto$ECGActivationPicResponse = new FitnessProto$ECGActivationPicResponse();
        DEFAULT_INSTANCE = fitnessProto$ECGActivationPicResponse;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$ECGActivationPicResponse.class, fitnessProto$ECGActivationPicResponse);
    }

    private FitnessProto$ECGActivationPicResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFileName(Iterable<String> iterable) {
        ensureFileNameIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.fileName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileName(String str) {
        str.getClass();
        ensureFileNameIsMutable();
        this.fileName_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureFileNameIsMutable();
        this.fileName_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPicName() {
        this.picName_ = getDefaultInstance().getPicName();
    }

    private void ensureFileNameIsMutable() {
        Internal.ProtobufList<String> protobufList = this.fileName_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.fileName_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$ECGActivationPicResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$ECGActivationPicResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<FitnessProto$ECGActivationPicResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(int i, String str) {
        str.getClass();
        ensureFileNameIsMutable();
        this.fileName_.set(i, str);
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
                return new FitnessProto$ECGActivationPicResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003Ț", new Object[]{"errorCode_", "picName_", "fileName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$ECGActivationPicResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$ECGActivationPicResponse.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public String getFileName(int i) {
        return this.fileName_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public ByteString getFileNameBytes(int i) {
        return ByteString.copyFromUtf8(this.fileName_.get(i));
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public int getFileNameCount() {
        return this.fileName_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public List<String> getFileNameList() {
        return this.fileName_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public String getPicName() {
        return this.picName_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponseOrBuilder
    public ByteString getPicNameBytes() {
        return ByteString.copyFromUtf8(this.picName_);
    }

    public static Builder newBuilder(FitnessProto$ECGActivationPicResponse fitnessProto$ECGActivationPicResponse) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$ECGActivationPicResponse);
    }

    public static FitnessProto$ECGActivationPicResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$ECGActivationPicResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGActivationPicResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }
}
