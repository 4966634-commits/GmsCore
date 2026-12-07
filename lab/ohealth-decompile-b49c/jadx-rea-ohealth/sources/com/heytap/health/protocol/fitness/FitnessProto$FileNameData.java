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
public final class FitnessProto$FileNameData extends GeneratedMessageLite<FitnessProto$FileNameData, Builder> implements FitnessProto$FileNameDataOrBuilder {
    private static final FitnessProto$FileNameData DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 2;
    public static final int FILE_NAME_FIELD_NUMBER = 3;
    public static final int FILE_TYPE_FIELD_NUMBER = 5;
    public static final int MORE_DATA_FIELD_NUMBER = 4;
    private static volatile Parser<FitnessProto$FileNameData> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 1;
    private int endTime_;
    private Internal.ProtobufList<String> fileName_ = GeneratedMessageLite.emptyProtobufList();
    private ByteString fileType_ = ByteString.EMPTY;
    private int moreData_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$FileNameData, Builder> implements FitnessProto$FileNameDataOrBuilder {
        public Builder addAllFileName(Iterable<String> iterable) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).addAllFileName(iterable);
            return this;
        }

        public Builder addFileName(String str) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).addFileName(str);
            return this;
        }

        public Builder addFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).addFileNameBytes(byteString);
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).clearEndTime();
            return this;
        }

        public Builder clearFileName() {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).clearFileName();
            return this;
        }

        public Builder clearFileType() {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).clearFileType();
            return this;
        }

        public Builder clearMoreData() {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).clearMoreData();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public int getEndTime() {
            return ((FitnessProto$FileNameData) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public String getFileName(int i) {
            return ((FitnessProto$FileNameData) this.instance).getFileName(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public ByteString getFileNameBytes(int i) {
            return ((FitnessProto$FileNameData) this.instance).getFileNameBytes(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public int getFileNameCount() {
            return ((FitnessProto$FileNameData) this.instance).getFileNameCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public List<String> getFileNameList() {
            return Collections.unmodifiableList(((FitnessProto$FileNameData) this.instance).getFileNameList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public ByteString getFileType() {
            return ((FitnessProto$FileNameData) this.instance).getFileType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public int getMoreData() {
            return ((FitnessProto$FileNameData) this.instance).getMoreData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$FileNameData) this.instance).getStartTime();
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).setEndTime(i);
            return this;
        }

        public Builder setFileName(int i, String str) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).setFileName(i, str);
            return this;
        }

        public Builder setFileType(ByteString byteString) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).setFileType(byteString);
            return this;
        }

        public Builder setMoreData(int i) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).setMoreData(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$FileNameData) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$FileNameData.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$FileNameData fitnessProto$FileNameData = new FitnessProto$FileNameData();
        DEFAULT_INSTANCE = fitnessProto$FileNameData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$FileNameData.class, fitnessProto$FileNameData);
    }

    private FitnessProto$FileNameData() {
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
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileType() {
        this.fileType_ = getDefaultInstance().getFileType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMoreData() {
        this.moreData_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureFileNameIsMutable() {
        Internal.ProtobufList<String> protobufList = this.fileName_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.fileName_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$FileNameData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$FileNameData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$FileNameData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$FileNameData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(int i, String str) {
        str.getClass();
        ensureFileNameIsMutable();
        this.fileName_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileType(ByteString byteString) {
        byteString.getClass();
        this.fileType_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMoreData(int i) {
        this.moreData_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$FileNameData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003Ț\u0004\u000b\u0005\n", new Object[]{"startTime_", "endTime_", "fileName_", "moreData_", "fileType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$FileNameData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$FileNameData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public String getFileName(int i) {
        return this.fileName_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public ByteString getFileNameBytes(int i) {
        return ByteString.copyFromUtf8(this.fileName_.get(i));
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public int getFileNameCount() {
        return this.fileName_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public List<String> getFileNameList() {
        return this.fileName_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public ByteString getFileType() {
        return this.fileType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public int getMoreData() {
        return this.moreData_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FileNameDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProto$FileNameData fitnessProto$FileNameData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$FileNameData);
    }

    public static FitnessProto$FileNameData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$FileNameData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$FileNameData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$FileNameData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$FileNameData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$FileNameData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$FileNameData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$FileNameData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$FileNameData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$FileNameData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FileNameData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
