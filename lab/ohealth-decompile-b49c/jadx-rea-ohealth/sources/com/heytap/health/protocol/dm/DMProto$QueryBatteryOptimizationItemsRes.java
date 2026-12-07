package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$BatteryOptimizationItem;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$QueryBatteryOptimizationItemsRes extends GeneratedMessageLite<DMProto$QueryBatteryOptimizationItemsRes, Builder> implements DMProto$QueryBatteryOptimizationItemsResOrBuilder {
    public static final int BATTERYOPTIMIZATIONS_FIELD_NUMBER = 1;
    private static final DMProto$QueryBatteryOptimizationItemsRes DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$QueryBatteryOptimizationItemsRes> PARSER;
    private Internal.ProtobufList<DMProto$BatteryOptimizationItem> batteryOptimizations_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$QueryBatteryOptimizationItemsRes, Builder> implements DMProto$QueryBatteryOptimizationItemsResOrBuilder {
        public Builder addAllBatteryOptimizations(Iterable<? extends DMProto$BatteryOptimizationItem> iterable) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).addAllBatteryOptimizations(iterable);
            return this;
        }

        public Builder addBatteryOptimizations(DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).addBatteryOptimizations(dMProto$BatteryOptimizationItem);
            return this;
        }

        public Builder clearBatteryOptimizations() {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).clearBatteryOptimizations();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
        public DMProto$BatteryOptimizationItem getBatteryOptimizations(int i) {
            return ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).getBatteryOptimizations(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
        public int getBatteryOptimizationsCount() {
            return ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).getBatteryOptimizationsCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
        public List<DMProto$BatteryOptimizationItem> getBatteryOptimizationsList() {
            return Collections.unmodifiableList(((DMProto$QueryBatteryOptimizationItemsRes) this.instance).getBatteryOptimizationsList());
        }

        public Builder removeBatteryOptimizations(int i) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).removeBatteryOptimizations(i);
            return this;
        }

        public Builder setBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).setBatteryOptimizations(i, dMProto$BatteryOptimizationItem);
            return this;
        }

        private Builder() {
            super(DMProto$QueryBatteryOptimizationItemsRes.DEFAULT_INSTANCE);
        }

        public Builder addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).addBatteryOptimizations(i, dMProto$BatteryOptimizationItem);
            return this;
        }

        public Builder setBatteryOptimizations(int i, DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).setBatteryOptimizations(i, builder.build());
            return this;
        }

        public Builder addBatteryOptimizations(DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).addBatteryOptimizations(builder.build());
            return this;
        }

        public Builder addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$QueryBatteryOptimizationItemsRes) this.instance).addBatteryOptimizations(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$QueryBatteryOptimizationItemsRes dMProto$QueryBatteryOptimizationItemsRes = new DMProto$QueryBatteryOptimizationItemsRes();
        DEFAULT_INSTANCE = dMProto$QueryBatteryOptimizationItemsRes;
        GeneratedMessageLite.registerDefaultInstance(DMProto$QueryBatteryOptimizationItemsRes.class, dMProto$QueryBatteryOptimizationItemsRes);
    }

    private DMProto$QueryBatteryOptimizationItemsRes() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllBatteryOptimizations(Iterable<? extends DMProto$BatteryOptimizationItem> iterable) {
        ensureBatteryOptimizationsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.batteryOptimizations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBatteryOptimizations(DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
        dMProto$BatteryOptimizationItem.getClass();
        ensureBatteryOptimizationsIsMutable();
        this.batteryOptimizations_.add(dMProto$BatteryOptimizationItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatteryOptimizations() {
        this.batteryOptimizations_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureBatteryOptimizationsIsMutable() {
        Internal.ProtobufList<DMProto$BatteryOptimizationItem> protobufList = this.batteryOptimizations_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.batteryOptimizations_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$QueryBatteryOptimizationItemsRes> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeBatteryOptimizations(int i) {
        ensureBatteryOptimizationsIsMutable();
        this.batteryOptimizations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
        dMProto$BatteryOptimizationItem.getClass();
        ensureBatteryOptimizationsIsMutable();
        this.batteryOptimizations_.set(i, dMProto$BatteryOptimizationItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$QueryBatteryOptimizationItemsRes();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"batteryOptimizations_", DMProto$BatteryOptimizationItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$QueryBatteryOptimizationItemsRes> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$QueryBatteryOptimizationItemsRes.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
    public DMProto$BatteryOptimizationItem getBatteryOptimizations(int i) {
        return this.batteryOptimizations_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
    public int getBatteryOptimizationsCount() {
        return this.batteryOptimizations_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$QueryBatteryOptimizationItemsResOrBuilder
    public List<DMProto$BatteryOptimizationItem> getBatteryOptimizationsList() {
        return this.batteryOptimizations_;
    }

    public DMProto$BatteryOptimizationItemOrBuilder getBatteryOptimizationsOrBuilder(int i) {
        return this.batteryOptimizations_.get(i);
    }

    public List<? extends DMProto$BatteryOptimizationItemOrBuilder> getBatteryOptimizationsOrBuilderList() {
        return this.batteryOptimizations_;
    }

    public static Builder newBuilder(DMProto$QueryBatteryOptimizationItemsRes dMProto$QueryBatteryOptimizationItemsRes) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$QueryBatteryOptimizationItemsRes);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
        dMProto$BatteryOptimizationItem.getClass();
        ensureBatteryOptimizationsIsMutable();
        this.batteryOptimizations_.add(i, dMProto$BatteryOptimizationItem);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$QueryBatteryOptimizationItemsRes parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$QueryBatteryOptimizationItemsRes) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
