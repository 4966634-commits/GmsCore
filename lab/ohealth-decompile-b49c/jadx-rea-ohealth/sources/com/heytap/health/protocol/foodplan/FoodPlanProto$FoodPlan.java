package com.heytap.health.protocol.foodplan;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanDetail;
import com.oplus.aiunit.vision.d48;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FoodPlanProto$FoodPlan extends GeneratedMessageLite<FoodPlanProto$FoodPlan, Builder> implements FoodPlanProto$FoodPlanOrBuilder {
    private static final FoodPlanProto$FoodPlan DEFAULT_INSTANCE;
    public static final int FOODPLANDETAIL_FIELD_NUMBER = 1;
    private static volatile Parser<FoodPlanProto$FoodPlan> PARSER;
    private Internal.ProtobufList<FoodPlanProto$FoodPlanDetail> foodPlanDetail_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FoodPlanProto$FoodPlan, Builder> implements FoodPlanProto$FoodPlanOrBuilder {
        public Builder addAllFoodPlanDetail(Iterable<? extends FoodPlanProto$FoodPlanDetail> iterable) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).addAllFoodPlanDetail(iterable);
            return this;
        }

        public Builder addFoodPlanDetail(FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).addFoodPlanDetail(foodPlanProto$FoodPlanDetail);
            return this;
        }

        public Builder clearFoodPlanDetail() {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).clearFoodPlanDetail();
            return this;
        }

        @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
        public FoodPlanProto$FoodPlanDetail getFoodPlanDetail(int i) {
            return ((FoodPlanProto$FoodPlan) this.instance).getFoodPlanDetail(i);
        }

        @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
        public int getFoodPlanDetailCount() {
            return ((FoodPlanProto$FoodPlan) this.instance).getFoodPlanDetailCount();
        }

        @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
        public List<FoodPlanProto$FoodPlanDetail> getFoodPlanDetailList() {
            return Collections.unmodifiableList(((FoodPlanProto$FoodPlan) this.instance).getFoodPlanDetailList());
        }

        public Builder removeFoodPlanDetail(int i) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).removeFoodPlanDetail(i);
            return this;
        }

        public Builder setFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).setFoodPlanDetail(i, foodPlanProto$FoodPlanDetail);
            return this;
        }

        private Builder() {
            super(FoodPlanProto$FoodPlan.DEFAULT_INSTANCE);
        }

        public Builder addFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).addFoodPlanDetail(i, foodPlanProto$FoodPlanDetail);
            return this;
        }

        public Builder setFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail.Builder builder) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).setFoodPlanDetail(i, builder.build());
            return this;
        }

        public Builder addFoodPlanDetail(FoodPlanProto$FoodPlanDetail.Builder builder) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).addFoodPlanDetail(builder.build());
            return this;
        }

        public Builder addFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail.Builder builder) {
            copyOnWrite();
            ((FoodPlanProto$FoodPlan) this.instance).addFoodPlanDetail(i, builder.build());
            return this;
        }
    }

    static {
        FoodPlanProto$FoodPlan foodPlanProto$FoodPlan = new FoodPlanProto$FoodPlan();
        DEFAULT_INSTANCE = foodPlanProto$FoodPlan;
        GeneratedMessageLite.registerDefaultInstance(FoodPlanProto$FoodPlan.class, foodPlanProto$FoodPlan);
    }

    private FoodPlanProto$FoodPlan() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFoodPlanDetail(Iterable<? extends FoodPlanProto$FoodPlanDetail> iterable) {
        ensureFoodPlanDetailIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.foodPlanDetail_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFoodPlanDetail(FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
        foodPlanProto$FoodPlanDetail.getClass();
        ensureFoodPlanDetailIsMutable();
        this.foodPlanDetail_.add(foodPlanProto$FoodPlanDetail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFoodPlanDetail() {
        this.foodPlanDetail_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureFoodPlanDetailIsMutable() {
        Internal.ProtobufList<FoodPlanProto$FoodPlanDetail> protobufList = this.foodPlanDetail_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.foodPlanDetail_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FoodPlanProto$FoodPlan getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FoodPlanProto$FoodPlan parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FoodPlanProto$FoodPlan parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FoodPlanProto$FoodPlan> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFoodPlanDetail(int i) {
        ensureFoodPlanDetailIsMutable();
        this.foodPlanDetail_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
        foodPlanProto$FoodPlanDetail.getClass();
        ensureFoodPlanDetailIsMutable();
        this.foodPlanDetail_.set(i, foodPlanProto$FoodPlanDetail);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = d48.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FoodPlanProto$FoodPlan();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"foodPlanDetail_", FoodPlanProto$FoodPlanDetail.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FoodPlanProto$FoodPlan> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FoodPlanProto$FoodPlan.class) {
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

    @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
    public FoodPlanProto$FoodPlanDetail getFoodPlanDetail(int i) {
        return this.foodPlanDetail_.get(i);
    }

    @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
    public int getFoodPlanDetailCount() {
        return this.foodPlanDetail_.size();
    }

    @Override // com.heytap.health.protocol.foodplan.FoodPlanProto$FoodPlanOrBuilder
    public List<FoodPlanProto$FoodPlanDetail> getFoodPlanDetailList() {
        return this.foodPlanDetail_;
    }

    public FoodPlanProto$FoodPlanDetailOrBuilder getFoodPlanDetailOrBuilder(int i) {
        return this.foodPlanDetail_.get(i);
    }

    public List<? extends FoodPlanProto$FoodPlanDetailOrBuilder> getFoodPlanDetailOrBuilderList() {
        return this.foodPlanDetail_;
    }

    public static Builder newBuilder(FoodPlanProto$FoodPlan foodPlanProto$FoodPlan) {
        return DEFAULT_INSTANCE.createBuilder(foodPlanProto$FoodPlan);
    }

    public static FoodPlanProto$FoodPlan parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FoodPlanProto$FoodPlan parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FoodPlanProto$FoodPlan parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFoodPlanDetail(int i, FoodPlanProto$FoodPlanDetail foodPlanProto$FoodPlanDetail) {
        foodPlanProto$FoodPlanDetail.getClass();
        ensureFoodPlanDetailIsMutable();
        this.foodPlanDetail_.add(i, foodPlanProto$FoodPlanDetail);
    }

    public static FoodPlanProto$FoodPlan parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FoodPlanProto$FoodPlan parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FoodPlanProto$FoodPlan parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FoodPlanProto$FoodPlan parseFrom(InputStream inputStream) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FoodPlanProto$FoodPlan parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FoodPlanProto$FoodPlan parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FoodPlanProto$FoodPlan parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FoodPlanProto$FoodPlan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
