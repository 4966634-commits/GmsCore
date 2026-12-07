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
public final class DMProto$SetBatteryOptimizationItemsReq extends GeneratedMessageLite<DMProto$SetBatteryOptimizationItemsReq, Builder> implements DMProto$SetBatteryOptimizationItemsReqOrBuilder {
    public static final int BATTERYOPTIMIZATIONS_FIELD_NUMBER = 1;
    private static final DMProto$SetBatteryOptimizationItemsReq DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$SetBatteryOptimizationItemsReq> PARSER;
    private Internal.ProtobufList<DMProto$BatteryOptimizationItem> batteryOptimizations_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$SetBatteryOptimizationItemsReq, Builder> implements DMProto$SetBatteryOptimizationItemsReqOrBuilder {
        public Builder addAllBatteryOptimizations(Iterable<? extends DMProto$BatteryOptimizationItem> iterable) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).addAllBatteryOptimizations(iterable);
            return this;
        }

        public Builder addBatteryOptimizations(DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).addBatteryOptimizations(dMProto$BatteryOptimizationItem);
            return this;
        }

        public Builder clearBatteryOptimizations() {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).clearBatteryOptimizations();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
        public DMProto$BatteryOptimizationItem getBatteryOptimizations(int i) {
            return ((DMProto$SetBatteryOptimizationItemsReq) this.instance).getBatteryOptimizations(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
        public int getBatteryOptimizationsCount() {
            return ((DMProto$SetBatteryOptimizationItemsReq) this.instance).getBatteryOptimizationsCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
        public List<DMProto$BatteryOptimizationItem> getBatteryOptimizationsList() {
            return Collections.unmodifiableList(((DMProto$SetBatteryOptimizationItemsReq) this.instance).getBatteryOptimizationsList());
        }

        public Builder removeBatteryOptimizations(int i) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).removeBatteryOptimizations(i);
            return this;
        }

        public Builder setBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).setBatteryOptimizations(i, dMProto$BatteryOptimizationItem);
            return this;
        }

        private Builder() {
            super(DMProto$SetBatteryOptimizationItemsReq.DEFAULT_INSTANCE);
        }

        public Builder addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).addBatteryOptimizations(i, dMProto$BatteryOptimizationItem);
            return this;
        }

        public Builder setBatteryOptimizations(int i, DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).setBatteryOptimizations(i, builder.build());
            return this;
        }

        public Builder addBatteryOptimizations(DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).addBatteryOptimizations(builder.build());
            return this;
        }

        public Builder addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem.Builder builder) {
            copyOnWrite();
            ((DMProto$SetBatteryOptimizationItemsReq) this.instance).addBatteryOptimizations(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$SetBatteryOptimizationItemsReq dMProto$SetBatteryOptimizationItemsReq = new DMProto$SetBatteryOptimizationItemsReq();
        DEFAULT_INSTANCE = dMProto$SetBatteryOptimizationItemsReq;
        GeneratedMessageLite.registerDefaultInstance(DMProto$SetBatteryOptimizationItemsReq.class, dMProto$SetBatteryOptimizationItemsReq);
    }

    private DMProto$SetBatteryOptimizationItemsReq() {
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

    public static DMProto$SetBatteryOptimizationItemsReq getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$SetBatteryOptimizationItemsReq> parser() {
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
                return new DMProto$SetBatteryOptimizationItemsReq();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"batteryOptimizations_", DMProto$BatteryOptimizationItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$SetBatteryOptimizationItemsReq> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$SetBatteryOptimizationItemsReq.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
    public DMProto$BatteryOptimizationItem getBatteryOptimizations(int i) {
        return this.batteryOptimizations_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
    public int getBatteryOptimizationsCount() {
        return this.batteryOptimizations_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$SetBatteryOptimizationItemsReqOrBuilder
    public List<DMProto$BatteryOptimizationItem> getBatteryOptimizationsList() {
        return this.batteryOptimizations_;
    }

    public DMProto$BatteryOptimizationItemOrBuilder getBatteryOptimizationsOrBuilder(int i) {
        return this.batteryOptimizations_.get(i);
    }

    public List<? extends DMProto$BatteryOptimizationItemOrBuilder> getBatteryOptimizationsOrBuilderList() {
        return this.batteryOptimizations_;
    }

    public static Builder newBuilder(DMProto$SetBatteryOptimizationItemsReq dMProto$SetBatteryOptimizationItemsReq) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$SetBatteryOptimizationItemsReq);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBatteryOptimizations(int i, DMProto$BatteryOptimizationItem dMProto$BatteryOptimizationItem) {
        dMProto$BatteryOptimizationItem.getClass();
        ensureBatteryOptimizationsIsMutable();
        this.batteryOptimizations_.add(i, dMProto$BatteryOptimizationItem);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$SetBatteryOptimizationItemsReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$SetBatteryOptimizationItemsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
