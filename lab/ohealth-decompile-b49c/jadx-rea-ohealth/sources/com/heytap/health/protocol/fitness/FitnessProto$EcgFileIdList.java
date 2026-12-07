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
public final class FitnessProto$EcgFileIdList extends GeneratedMessageLite<FitnessProto$EcgFileIdList, Builder> implements FitnessProto$EcgFileIdListOrBuilder {
    private static final FitnessProto$EcgFileIdList DEFAULT_INSTANCE;
    public static final int ECG_IDS_FIELD_NUMBER = 3;
    public static final int END_TIME_FIELD_NUMBER = 2;
    public static final int HASMOREDATA_FIELD_NUMBER = 4;
    private static volatile Parser<FitnessProto$EcgFileIdList> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> ecgIds_ = GeneratedMessageLite.emptyProtobufList();
    private int endTime_;
    private int hasMoreData_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$EcgFileIdList, Builder> implements FitnessProto$EcgFileIdListOrBuilder {
        public Builder addAllEcgIds(Iterable<String> iterable) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).addAllEcgIds(iterable);
            return this;
        }

        public Builder addEcgIds(String str) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).addEcgIds(str);
            return this;
        }

        public Builder addEcgIdsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).addEcgIdsBytes(byteString);
            return this;
        }

        public Builder clearEcgIds() {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).clearEcgIds();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).clearEndTime();
            return this;
        }

        public Builder clearHasMoreData() {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).clearHasMoreData();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public String getEcgIds(int i) {
            return ((FitnessProto$EcgFileIdList) this.instance).getEcgIds(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public ByteString getEcgIdsBytes(int i) {
            return ((FitnessProto$EcgFileIdList) this.instance).getEcgIdsBytes(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public int getEcgIdsCount() {
            return ((FitnessProto$EcgFileIdList) this.instance).getEcgIdsCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public List<String> getEcgIdsList() {
            return Collections.unmodifiableList(((FitnessProto$EcgFileIdList) this.instance).getEcgIdsList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public int getEndTime() {
            return ((FitnessProto$EcgFileIdList) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public int getHasMoreData() {
            return ((FitnessProto$EcgFileIdList) this.instance).getHasMoreData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
        public int getStartTime() {
            return ((FitnessProto$EcgFileIdList) this.instance).getStartTime();
        }

        public Builder setEcgIds(int i, String str) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).setEcgIds(i, str);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).setEndTime(i);
            return this;
        }

        public Builder setHasMoreData(int i) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).setHasMoreData(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$EcgFileIdList) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$EcgFileIdList.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$EcgFileIdList fitnessProto$EcgFileIdList = new FitnessProto$EcgFileIdList();
        DEFAULT_INSTANCE = fitnessProto$EcgFileIdList;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$EcgFileIdList.class, fitnessProto$EcgFileIdList);
    }

    private FitnessProto$EcgFileIdList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEcgIds(Iterable<String> iterable) {
        ensureEcgIdsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.ecgIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEcgIds(String str) {
        str.getClass();
        ensureEcgIdsIsMutable();
        this.ecgIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEcgIdsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureEcgIdsIsMutable();
        this.ecgIds_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgIds() {
        this.ecgIds_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasMoreData() {
        this.hasMoreData_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureEcgIdsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.ecgIds_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.ecgIds_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$EcgFileIdList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$EcgFileIdList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgFileIdList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$EcgFileIdList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgIds(int i, String str) {
        str.getClass();
        ensureEcgIdsIsMutable();
        this.ecgIds_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasMoreData(int i) {
        this.hasMoreData_ = i;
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
                return new FitnessProto$EcgFileIdList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003Ț\u0004\u000b", new Object[]{"startTime_", "endTime_", "ecgIds_", "hasMoreData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$EcgFileIdList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$EcgFileIdList.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public String getEcgIds(int i) {
        return this.ecgIds_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public ByteString getEcgIdsBytes(int i) {
        return ByteString.copyFromUtf8(this.ecgIds_.get(i));
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public int getEcgIdsCount() {
        return this.ecgIds_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public List<String> getEcgIdsList() {
        return this.ecgIds_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public int getHasMoreData() {
        return this.hasMoreData_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdListOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProto$EcgFileIdList fitnessProto$EcgFileIdList) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$EcgFileIdList);
    }

    public static FitnessProto$EcgFileIdList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgFileIdList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$EcgFileIdList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$EcgFileIdList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$EcgFileIdList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$EcgFileIdList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$EcgFileIdList parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgFileIdList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgFileIdList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$EcgFileIdList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgFileIdList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
