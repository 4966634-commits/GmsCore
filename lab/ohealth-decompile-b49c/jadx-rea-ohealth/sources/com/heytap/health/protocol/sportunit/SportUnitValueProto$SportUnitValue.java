package com.heytap.health.protocol.sportunit;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.dwk;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class SportUnitValueProto$SportUnitValue extends GeneratedMessageLite<SportUnitValueProto$SportUnitValue, Builder> implements SportUnitValueProto$SportUnitValueOrBuilder {
    private static final SportUnitValueProto$SportUnitValue DEFAULT_INSTANCE;
    private static volatile Parser<SportUnitValueProto$SportUnitValue> PARSER = null;
    public static final int TYPES_FIELD_NUMBER = 1;
    public static final int VALUES_FIELD_NUMBER = 2;
    private int typesMemoizedSerializedSize = -1;
    private int valuesMemoizedSerializedSize = -1;
    private Internal.IntList types_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList values_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<SportUnitValueProto$SportUnitValue, Builder> implements SportUnitValueProto$SportUnitValueOrBuilder {
        public Builder addAllTypes(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).addAllTypes(iterable);
            return this;
        }

        public Builder addAllValues(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).addAllValues(iterable);
            return this;
        }

        public Builder addTypes(int i) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).addTypes(i);
            return this;
        }

        public Builder addValues(int i) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).addValues(i);
            return this;
        }

        public Builder clearTypes() {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).clearTypes();
            return this;
        }

        public Builder clearValues() {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).clearValues();
            return this;
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public int getTypes(int i) {
            return ((SportUnitValueProto$SportUnitValue) this.instance).getTypes(i);
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public int getTypesCount() {
            return ((SportUnitValueProto$SportUnitValue) this.instance).getTypesCount();
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public List<Integer> getTypesList() {
            return Collections.unmodifiableList(((SportUnitValueProto$SportUnitValue) this.instance).getTypesList());
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public int getValues(int i) {
            return ((SportUnitValueProto$SportUnitValue) this.instance).getValues(i);
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public int getValuesCount() {
            return ((SportUnitValueProto$SportUnitValue) this.instance).getValuesCount();
        }

        @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
        public List<Integer> getValuesList() {
            return Collections.unmodifiableList(((SportUnitValueProto$SportUnitValue) this.instance).getValuesList());
        }

        public Builder setTypes(int i, int i2) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).setTypes(i, i2);
            return this;
        }

        public Builder setValues(int i, int i2) {
            copyOnWrite();
            ((SportUnitValueProto$SportUnitValue) this.instance).setValues(i, i2);
            return this;
        }

        private Builder() {
            super(SportUnitValueProto$SportUnitValue.DEFAULT_INSTANCE);
        }
    }

    static {
        SportUnitValueProto$SportUnitValue sportUnitValueProto$SportUnitValue = new SportUnitValueProto$SportUnitValue();
        DEFAULT_INSTANCE = sportUnitValueProto$SportUnitValue;
        GeneratedMessageLite.registerDefaultInstance(SportUnitValueProto$SportUnitValue.class, sportUnitValueProto$SportUnitValue);
    }

    private SportUnitValueProto$SportUnitValue() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTypes(Iterable<? extends Integer> iterable) {
        ensureTypesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.types_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValues(Iterable<? extends Integer> iterable) {
        ensureValuesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTypes(int i) {
        ensureTypesIsMutable();
        this.types_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int i) {
        ensureValuesIsMutable();
        this.values_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypes() {
        this.types_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValues() {
        this.values_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensureTypesIsMutable() {
        Internal.IntList intList = this.types_;
        if (intList.isModifiable()) {
            return;
        }
        this.types_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureValuesIsMutable() {
        Internal.IntList intList = this.values_;
        if (intList.isModifiable()) {
            return;
        }
        this.values_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static SportUnitValueProto$SportUnitValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SportUnitValueProto$SportUnitValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SportUnitValueProto$SportUnitValue> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypes(int i, int i2) {
        ensureTypesIsMutable();
        this.types_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int i, int i2) {
        ensureValuesIsMutable();
        this.values_.setInt(i, i2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = dwk.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SportUnitValueProto$SportUnitValue();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001+\u0002+", new Object[]{"types_", "values_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SportUnitValueProto$SportUnitValue> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SportUnitValueProto$SportUnitValue.class) {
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

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public int getTypes(int i) {
        return this.types_.getInt(i);
    }

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public int getTypesCount() {
        return this.types_.size();
    }

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public List<Integer> getTypesList() {
        return this.types_;
    }

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public int getValues(int i) {
        return this.values_.getInt(i);
    }

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValueOrBuilder
    public List<Integer> getValuesList() {
        return this.values_;
    }

    public static Builder newBuilder(SportUnitValueProto$SportUnitValue sportUnitValueProto$SportUnitValue) {
        return DEFAULT_INSTANCE.createBuilder(sportUnitValueProto$SportUnitValue);
    }

    public static SportUnitValueProto$SportUnitValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(InputStream inputStream) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SportUnitValueProto$SportUnitValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SportUnitValueProto$SportUnitValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
