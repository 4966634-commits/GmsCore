package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SettingsSelectedData extends GeneratedMessageLite<FitnessProtoV2$SettingsSelectedData, Builder> implements FitnessProtoV2$SettingsSelectedDataOrBuilder {
    private static final FitnessProtoV2$SettingsSelectedData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProtoV2$SettingsSelectedData> PARSER = null;
    public static final int TIME_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final Internal.ListAdapter.Converter<Integer, FitnessProtoV2$AchievementType> type_converter_ = new a();
    private int time_;
    private int typeMemoizedSerializedSize;
    private Internal.IntList type_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SettingsSelectedData, Builder> implements FitnessProtoV2$SettingsSelectedDataOrBuilder {
        public Builder addAllType(Iterable<? extends FitnessProtoV2$AchievementType> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).addAllType(iterable);
            return this;
        }

        public Builder addAllTypeValue(Iterable<Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).addAllTypeValue(iterable);
            return this;
        }

        public Builder addType(FitnessProtoV2$AchievementType fitnessProtoV2$AchievementType) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).addType(fitnessProtoV2$AchievementType);
            return this;
        }

        public Builder addTypeValue(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).addTypeValue(i);
            return this;
        }

        public Builder clearTime() {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).clearTime();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public int getTime() {
            return ((FitnessProtoV2$SettingsSelectedData) this.instance).getTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public FitnessProtoV2$AchievementType getType(int i) {
            return ((FitnessProtoV2$SettingsSelectedData) this.instance).getType(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public int getTypeCount() {
            return ((FitnessProtoV2$SettingsSelectedData) this.instance).getTypeCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public List<FitnessProtoV2$AchievementType> getTypeList() {
            return ((FitnessProtoV2$SettingsSelectedData) this.instance).getTypeList();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public int getTypeValue(int i) {
            return ((FitnessProtoV2$SettingsSelectedData) this.instance).getTypeValue(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
        public List<Integer> getTypeValueList() {
            return Collections.unmodifiableList(((FitnessProtoV2$SettingsSelectedData) this.instance).getTypeValueList());
        }

        public Builder setTime(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).setTime(i);
            return this;
        }

        public Builder setType(int i, FitnessProtoV2$AchievementType fitnessProtoV2$AchievementType) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).setType(i, fitnessProtoV2$AchievementType);
            return this;
        }

        public Builder setTypeValue(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$SettingsSelectedData) this.instance).setTypeValue(i, i2);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SettingsSelectedData.DEFAULT_INSTANCE);
        }
    }

    public class a implements Internal.ListAdapter.Converter<Integer, FitnessProtoV2$AchievementType> {
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FitnessProtoV2$AchievementType convert(Integer num) {
            FitnessProtoV2$AchievementType fitnessProtoV2$AchievementTypeForNumber = FitnessProtoV2$AchievementType.forNumber(num.intValue());
            return fitnessProtoV2$AchievementTypeForNumber == null ? FitnessProtoV2$AchievementType.UNRECOGNIZED : fitnessProtoV2$AchievementTypeForNumber;
        }
    }

    static {
        FitnessProtoV2$SettingsSelectedData fitnessProtoV2$SettingsSelectedData = new FitnessProtoV2$SettingsSelectedData();
        DEFAULT_INSTANCE = fitnessProtoV2$SettingsSelectedData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SettingsSelectedData.class, fitnessProtoV2$SettingsSelectedData);
    }

    private FitnessProtoV2$SettingsSelectedData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllType(Iterable<? extends FitnessProtoV2$AchievementType> iterable) {
        ensureTypeIsMutable();
        Iterator<? extends FitnessProtoV2$AchievementType> it = iterable.iterator();
        while (it.hasNext()) {
            this.type_.addInt(it.next().getNumber());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTypeValue(Iterable<Integer> iterable) {
        ensureTypeIsMutable();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            this.type_.addInt(it.next().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addType(FitnessProtoV2$AchievementType fitnessProtoV2$AchievementType) {
        fitnessProtoV2$AchievementType.getClass();
        ensureTypeIsMutable();
        this.type_.addInt(fitnessProtoV2$AchievementType.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTypeValue(int i) {
        ensureTypeIsMutable();
        this.type_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTime() {
        this.time_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensureTypeIsMutable() {
        Internal.IntList intList = this.type_;
        if (intList.isModifiable()) {
            return;
        }
        this.type_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static FitnessProtoV2$SettingsSelectedData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SettingsSelectedData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SettingsSelectedData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTime(int i) {
        this.time_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i, FitnessProtoV2$AchievementType fitnessProtoV2$AchievementType) {
        fitnessProtoV2$AchievementType.getClass();
        ensureTypeIsMutable();
        this.type_.setInt(i, fitnessProtoV2$AchievementType.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i, int i2) {
        ensureTypeIsMutable();
        this.type_.setInt(i, i2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SettingsSelectedData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001,\u0002\u000b", new Object[]{"type_", "time_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SettingsSelectedData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SettingsSelectedData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public int getTime() {
        return this.time_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public FitnessProtoV2$AchievementType getType(int i) {
        FitnessProtoV2$AchievementType fitnessProtoV2$AchievementTypeForNumber = FitnessProtoV2$AchievementType.forNumber(this.type_.getInt(i));
        return fitnessProtoV2$AchievementTypeForNumber == null ? FitnessProtoV2$AchievementType.UNRECOGNIZED : fitnessProtoV2$AchievementTypeForNumber;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public int getTypeCount() {
        return this.type_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public List<FitnessProtoV2$AchievementType> getTypeList() {
        return new Internal.ListAdapter(this.type_, type_converter_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public int getTypeValue(int i) {
        return this.type_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedDataOrBuilder
    public List<Integer> getTypeValueList() {
        return this.type_;
    }

    public static Builder newBuilder(FitnessProtoV2$SettingsSelectedData fitnessProtoV2$SettingsSelectedData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SettingsSelectedData);
    }

    public static FitnessProtoV2$SettingsSelectedData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SettingsSelectedData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SettingsSelectedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
