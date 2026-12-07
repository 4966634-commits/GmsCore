package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$FamilyMember;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$FamilyMemberData extends GeneratedMessageLite<FitnessProto$FamilyMemberData, Builder> implements FitnessProto$FamilyMemberDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$FamilyMemberData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$FamilyMemberData> PARSER;
    private Internal.ProtobufList<FitnessProto$FamilyMember> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$FamilyMemberData, Builder> implements FitnessProto$FamilyMemberDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$FamilyMember> iterable) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$FamilyMember fitnessProto$FamilyMember) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).addData(fitnessProto$FamilyMember);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
        public FitnessProto$FamilyMember getData(int i) {
            return ((FitnessProto$FamilyMemberData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$FamilyMemberData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
        public List<FitnessProto$FamilyMember> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$FamilyMemberData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$FamilyMember fitnessProto$FamilyMember) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).setData(i, fitnessProto$FamilyMember);
            return this;
        }

        private Builder() {
            super(FitnessProto$FamilyMemberData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$FamilyMember fitnessProto$FamilyMember) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).addData(i, fitnessProto$FamilyMember);
            return this;
        }

        public Builder setData(int i, FitnessProto$FamilyMember.Builder builder) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$FamilyMember.Builder builder) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$FamilyMember.Builder builder) {
            copyOnWrite();
            ((FitnessProto$FamilyMemberData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$FamilyMemberData fitnessProto$FamilyMemberData = new FitnessProto$FamilyMemberData();
        DEFAULT_INSTANCE = fitnessProto$FamilyMemberData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$FamilyMemberData.class, fitnessProto$FamilyMemberData);
    }

    private FitnessProto$FamilyMemberData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$FamilyMember> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$FamilyMember fitnessProto$FamilyMember) {
        fitnessProto$FamilyMember.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$FamilyMember);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$FamilyMember> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$FamilyMemberData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$FamilyMemberData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$FamilyMemberData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$FamilyMemberData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$FamilyMember fitnessProto$FamilyMember) {
        fitnessProto$FamilyMember.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$FamilyMember);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$FamilyMemberData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$FamilyMember.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$FamilyMemberData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$FamilyMemberData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
    public FitnessProto$FamilyMember getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$FamilyMemberDataOrBuilder
    public List<FitnessProto$FamilyMember> getDataList() {
        return this.data_;
    }

    public FitnessProto$FamilyMemberOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$FamilyMemberOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$FamilyMemberData fitnessProto$FamilyMemberData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$FamilyMemberData);
    }

    public static FitnessProto$FamilyMemberData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$FamilyMemberData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$FamilyMemberData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$FamilyMember fitnessProto$FamilyMember) {
        fitnessProto$FamilyMember.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$FamilyMember);
    }

    public static FitnessProto$FamilyMemberData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$FamilyMemberData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$FamilyMemberData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$FamilyMemberData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$FamilyMemberData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$FamilyMemberData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$FamilyMemberData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$FamilyMemberData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
