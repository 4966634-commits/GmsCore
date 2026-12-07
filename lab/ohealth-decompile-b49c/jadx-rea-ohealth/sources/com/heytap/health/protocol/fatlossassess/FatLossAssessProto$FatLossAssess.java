package com.heytap.health.protocol.fatlossassess;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fatlossassess.FatLossAssessProto$CalorieStatistics;
import com.oplus.aiunit.vision.qf7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FatLossAssessProto$FatLossAssess extends GeneratedMessageLite<FatLossAssessProto$FatLossAssess, Builder> implements FatLossAssessProto$FatLossAssessOrBuilder {
    public static final int ASSESSDETAIL_FIELD_NUMBER = 1;
    public static final int AVGCALORIE_FIELD_NUMBER = 5;
    public static final int CALORIESTATISTICS_FIELD_NUMBER = 4;
    public static final int CONSUMEASSESS_FIELD_NUMBER = 6;
    public static final int CURINTAKE_FIELD_NUMBER = 9;
    private static final FatLossAssessProto$FatLossAssess DEFAULT_INSTANCE;
    public static final int INTAKEASSESSDETAIL_FIELD_NUMBER = 3;
    public static final int INTAKEASSESS_FIELD_NUMBER = 10;
    private static volatile Parser<FatLossAssessProto$FatLossAssess> PARSER = null;
    public static final int WEIGHTARRAY_FIELD_NUMBER = 11;
    public static final int WEIGHTASSESSDETAIL_FIELD_NUMBER = 2;
    public static final int WEIGHTASSESS_FIELD_NUMBER = 8;
    public static final int WEIGHTCHANGE_FIELD_NUMBER = 7;
    private int avgCalorie_;
    private int curIntake_;
    private int weightChange_;
    private int weightArrayMemoizedSerializedSize = -1;
    private String assessDetail_ = "";
    private String weightAssessDetail_ = "";
    private String intakeAssessDetail_ = "";
    private Internal.ProtobufList<FatLossAssessProto$CalorieStatistics> calorieStatistics_ = GeneratedMessageLite.emptyProtobufList();
    private String consumeAssess_ = "";
    private String weightAssess_ = "";
    private String intakeAssess_ = "";
    private Internal.IntList weightArray_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<FatLossAssessProto$FatLossAssess, Builder> implements FatLossAssessProto$FatLossAssessOrBuilder {
        public Builder addAllCalorieStatistics(Iterable<? extends FatLossAssessProto$CalorieStatistics> iterable) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addAllCalorieStatistics(iterable);
            return this;
        }

        public Builder addAllWeightArray(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addAllWeightArray(iterable);
            return this;
        }

        public Builder addCalorieStatistics(FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addCalorieStatistics(fatLossAssessProto$CalorieStatistics);
            return this;
        }

        public Builder addWeightArray(int i) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addWeightArray(i);
            return this;
        }

        public Builder clearAssessDetail() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearAssessDetail();
            return this;
        }

        public Builder clearAvgCalorie() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearAvgCalorie();
            return this;
        }

        public Builder clearCalorieStatistics() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearCalorieStatistics();
            return this;
        }

        public Builder clearConsumeAssess() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearConsumeAssess();
            return this;
        }

        public Builder clearCurIntake() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearCurIntake();
            return this;
        }

        public Builder clearIntakeAssess() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearIntakeAssess();
            return this;
        }

        public Builder clearIntakeAssessDetail() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearIntakeAssessDetail();
            return this;
        }

        public Builder clearWeightArray() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearWeightArray();
            return this;
        }

        public Builder clearWeightAssess() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearWeightAssess();
            return this;
        }

        public Builder clearWeightAssessDetail() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearWeightAssessDetail();
            return this;
        }

        public Builder clearWeightChange() {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).clearWeightChange();
            return this;
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getAssessDetail() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getAssessDetail();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getAssessDetailBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getAssessDetailBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getAvgCalorie() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getAvgCalorie();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public FatLossAssessProto$CalorieStatistics getCalorieStatistics(int i) {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getCalorieStatistics(i);
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getCalorieStatisticsCount() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getCalorieStatisticsCount();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public List<FatLossAssessProto$CalorieStatistics> getCalorieStatisticsList() {
            return Collections.unmodifiableList(((FatLossAssessProto$FatLossAssess) this.instance).getCalorieStatisticsList());
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getConsumeAssess() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getConsumeAssess();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getConsumeAssessBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getConsumeAssessBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getCurIntake() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getCurIntake();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getIntakeAssess() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getIntakeAssess();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getIntakeAssessBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getIntakeAssessBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getIntakeAssessDetail() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getIntakeAssessDetail();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getIntakeAssessDetailBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getIntakeAssessDetailBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getWeightArray(int i) {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightArray(i);
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getWeightArrayCount() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightArrayCount();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public List<Integer> getWeightArrayList() {
            return Collections.unmodifiableList(((FatLossAssessProto$FatLossAssess) this.instance).getWeightArrayList());
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getWeightAssess() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightAssess();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getWeightAssessBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightAssessBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public String getWeightAssessDetail() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightAssessDetail();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public ByteString getWeightAssessDetailBytes() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightAssessDetailBytes();
        }

        @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
        public int getWeightChange() {
            return ((FatLossAssessProto$FatLossAssess) this.instance).getWeightChange();
        }

        public Builder removeCalorieStatistics(int i) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).removeCalorieStatistics(i);
            return this;
        }

        public Builder setAssessDetail(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setAssessDetail(str);
            return this;
        }

        public Builder setAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setAssessDetailBytes(byteString);
            return this;
        }

        public Builder setAvgCalorie(int i) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setAvgCalorie(i);
            return this;
        }

        public Builder setCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setCalorieStatistics(i, fatLossAssessProto$CalorieStatistics);
            return this;
        }

        public Builder setConsumeAssess(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setConsumeAssess(str);
            return this;
        }

        public Builder setConsumeAssessBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setConsumeAssessBytes(byteString);
            return this;
        }

        public Builder setCurIntake(int i) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setCurIntake(i);
            return this;
        }

        public Builder setIntakeAssess(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setIntakeAssess(str);
            return this;
        }

        public Builder setIntakeAssessBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setIntakeAssessBytes(byteString);
            return this;
        }

        public Builder setIntakeAssessDetail(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setIntakeAssessDetail(str);
            return this;
        }

        public Builder setIntakeAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setIntakeAssessDetailBytes(byteString);
            return this;
        }

        public Builder setWeightArray(int i, int i2) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightArray(i, i2);
            return this;
        }

        public Builder setWeightAssess(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightAssess(str);
            return this;
        }

        public Builder setWeightAssessBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightAssessBytes(byteString);
            return this;
        }

        public Builder setWeightAssessDetail(String str) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightAssessDetail(str);
            return this;
        }

        public Builder setWeightAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightAssessDetailBytes(byteString);
            return this;
        }

        public Builder setWeightChange(int i) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setWeightChange(i);
            return this;
        }

        private Builder() {
            super(FatLossAssessProto$FatLossAssess.DEFAULT_INSTANCE);
        }

        public Builder addCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addCalorieStatistics(i, fatLossAssessProto$CalorieStatistics);
            return this;
        }

        public Builder setCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics.Builder builder) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).setCalorieStatistics(i, builder.build());
            return this;
        }

        public Builder addCalorieStatistics(FatLossAssessProto$CalorieStatistics.Builder builder) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addCalorieStatistics(builder.build());
            return this;
        }

        public Builder addCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics.Builder builder) {
            copyOnWrite();
            ((FatLossAssessProto$FatLossAssess) this.instance).addCalorieStatistics(i, builder.build());
            return this;
        }
    }

    static {
        FatLossAssessProto$FatLossAssess fatLossAssessProto$FatLossAssess = new FatLossAssessProto$FatLossAssess();
        DEFAULT_INSTANCE = fatLossAssessProto$FatLossAssess;
        GeneratedMessageLite.registerDefaultInstance(FatLossAssessProto$FatLossAssess.class, fatLossAssessProto$FatLossAssess);
    }

    private FatLossAssessProto$FatLossAssess() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCalorieStatistics(Iterable<? extends FatLossAssessProto$CalorieStatistics> iterable) {
        ensureCalorieStatisticsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.calorieStatistics_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWeightArray(Iterable<? extends Integer> iterable) {
        ensureWeightArrayIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.weightArray_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCalorieStatistics(FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
        fatLossAssessProto$CalorieStatistics.getClass();
        ensureCalorieStatisticsIsMutable();
        this.calorieStatistics_.add(fatLossAssessProto$CalorieStatistics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWeightArray(int i) {
        ensureWeightArrayIsMutable();
        this.weightArray_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAssessDetail() {
        this.assessDetail_ = getDefaultInstance().getAssessDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAvgCalorie() {
        this.avgCalorie_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCalorieStatistics() {
        this.calorieStatistics_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsumeAssess() {
        this.consumeAssess_ = getDefaultInstance().getConsumeAssess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurIntake() {
        this.curIntake_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntakeAssess() {
        this.intakeAssess_ = getDefaultInstance().getIntakeAssess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntakeAssessDetail() {
        this.intakeAssessDetail_ = getDefaultInstance().getIntakeAssessDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightArray() {
        this.weightArray_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightAssess() {
        this.weightAssess_ = getDefaultInstance().getWeightAssess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightAssessDetail() {
        this.weightAssessDetail_ = getDefaultInstance().getWeightAssessDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightChange() {
        this.weightChange_ = 0;
    }

    private void ensureCalorieStatisticsIsMutable() {
        Internal.ProtobufList<FatLossAssessProto$CalorieStatistics> protobufList = this.calorieStatistics_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.calorieStatistics_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureWeightArrayIsMutable() {
        Internal.IntList intList = this.weightArray_;
        if (intList.isModifiable()) {
            return;
        }
        this.weightArray_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static FatLossAssessProto$FatLossAssess getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FatLossAssessProto$FatLossAssess parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FatLossAssessProto$FatLossAssess> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCalorieStatistics(int i) {
        ensureCalorieStatisticsIsMutable();
        this.calorieStatistics_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAssessDetail(String str) {
        str.getClass();
        this.assessDetail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.assessDetail_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAvgCalorie(int i) {
        this.avgCalorie_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
        fatLossAssessProto$CalorieStatistics.getClass();
        ensureCalorieStatisticsIsMutable();
        this.calorieStatistics_.set(i, fatLossAssessProto$CalorieStatistics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConsumeAssess(String str) {
        str.getClass();
        this.consumeAssess_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConsumeAssessBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.consumeAssess_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurIntake(int i) {
        this.curIntake_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntakeAssess(String str) {
        str.getClass();
        this.intakeAssess_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntakeAssessBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intakeAssess_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntakeAssessDetail(String str) {
        str.getClass();
        this.intakeAssessDetail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntakeAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intakeAssessDetail_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightArray(int i, int i2) {
        ensureWeightArrayIsMutable();
        this.weightArray_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightAssess(String str) {
        str.getClass();
        this.weightAssess_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightAssessBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.weightAssess_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightAssessDetail(String str) {
        str.getClass();
        this.weightAssessDetail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightAssessDetailBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.weightAssessDetail_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightChange(int i) {
        this.weightChange_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = qf7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FatLossAssessProto$FatLossAssess();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b\u0005\u000b\u0006Ȉ\u0007\u000f\bȈ\t\u000b\nȈ\u000b+", new Object[]{"assessDetail_", "weightAssessDetail_", "intakeAssessDetail_", "calorieStatistics_", FatLossAssessProto$CalorieStatistics.class, "avgCalorie_", "consumeAssess_", "weightChange_", "weightAssess_", "curIntake_", "intakeAssess_", "weightArray_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FatLossAssessProto$FatLossAssess> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FatLossAssessProto$FatLossAssess.class) {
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

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getAssessDetail() {
        return this.assessDetail_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getAssessDetailBytes() {
        return ByteString.copyFromUtf8(this.assessDetail_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getAvgCalorie() {
        return this.avgCalorie_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public FatLossAssessProto$CalorieStatistics getCalorieStatistics(int i) {
        return this.calorieStatistics_.get(i);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getCalorieStatisticsCount() {
        return this.calorieStatistics_.size();
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public List<FatLossAssessProto$CalorieStatistics> getCalorieStatisticsList() {
        return this.calorieStatistics_;
    }

    public FatLossAssessProto$CalorieStatisticsOrBuilder getCalorieStatisticsOrBuilder(int i) {
        return this.calorieStatistics_.get(i);
    }

    public List<? extends FatLossAssessProto$CalorieStatisticsOrBuilder> getCalorieStatisticsOrBuilderList() {
        return this.calorieStatistics_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getConsumeAssess() {
        return this.consumeAssess_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getConsumeAssessBytes() {
        return ByteString.copyFromUtf8(this.consumeAssess_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getCurIntake() {
        return this.curIntake_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getIntakeAssess() {
        return this.intakeAssess_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getIntakeAssessBytes() {
        return ByteString.copyFromUtf8(this.intakeAssess_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getIntakeAssessDetail() {
        return this.intakeAssessDetail_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getIntakeAssessDetailBytes() {
        return ByteString.copyFromUtf8(this.intakeAssessDetail_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getWeightArray(int i) {
        return this.weightArray_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getWeightArrayCount() {
        return this.weightArray_.size();
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public List<Integer> getWeightArrayList() {
        return this.weightArray_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getWeightAssess() {
        return this.weightAssess_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getWeightAssessBytes() {
        return ByteString.copyFromUtf8(this.weightAssess_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public String getWeightAssessDetail() {
        return this.weightAssessDetail_;
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public ByteString getWeightAssessDetailBytes() {
        return ByteString.copyFromUtf8(this.weightAssessDetail_);
    }

    @Override // com.heytap.health.protocol.fatlossassess.FatLossAssessProto$FatLossAssessOrBuilder
    public int getWeightChange() {
        return this.weightChange_;
    }

    public static Builder newBuilder(FatLossAssessProto$FatLossAssess fatLossAssessProto$FatLossAssess) {
        return DEFAULT_INSTANCE.createBuilder(fatLossAssessProto$FatLossAssess);
    }

    public static FatLossAssessProto$FatLossAssess parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCalorieStatistics(int i, FatLossAssessProto$CalorieStatistics fatLossAssessProto$CalorieStatistics) {
        fatLossAssessProto$CalorieStatistics.getClass();
        ensureCalorieStatisticsIsMutable();
        this.calorieStatistics_.add(i, fatLossAssessProto$CalorieStatistics);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(InputStream inputStream) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FatLossAssessProto$FatLossAssess parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FatLossAssessProto$FatLossAssess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
