package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToFloatValueInfo;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToIntValueInfo;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$BloodPressureInfo extends GeneratedMessageLite<CardiovascularProto$BloodPressureInfo, Builder> implements CardiovascularProto$BloodPressureInfoOrBuilder {
    public static final int BLOODPRESSURETYPE_FIELD_NUMBER = 9;
    public static final int COUNTDOWN_FIELD_NUMBER = 2;
    private static final CardiovascularProto$BloodPressureInfo DEFAULT_INSTANCE;
    public static final int ENDDAYTIME_FIELD_NUMBER = 5;
    public static final int FOCUSENDOFFSETTIME_FIELD_NUMBER = 7;
    public static final int FOCUSSTARTOFFSETTIME_FIELD_NUMBER = 6;
    public static final int LEFTDAYINFO_FIELD_NUMBER = 3;
    private static volatile Parser<CardiovascularProto$BloodPressureInfo> PARSER = null;
    public static final int STARTDAYTIME_FIELD_NUMBER = 4;
    public static final int STATE_FIELD_NUMBER = 1;
    public static final int VALUELIST_FIELD_NUMBER = 8;
    private int bloodPressureType_;
    private int countdown_;
    private int endDayTime_;
    private int startDayTime_;
    private int state_;
    private int focusStartOffsetTimeMemoizedSerializedSize = -1;
    private int focusEndOffsetTimeMemoizedSerializedSize = -1;
    private Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> leftDayInfo_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.IntList focusStartOffsetTime_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList focusEndOffsetTime_ = GeneratedMessageLite.emptyIntList();
    private Internal.ProtobufList<CardiovascularProto$TimeToFloatValueInfo> valueList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$BloodPressureInfo, Builder> implements CardiovascularProto$BloodPressureInfoOrBuilder {
        public Builder addAllFocusEndOffsetTime(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addAllFocusEndOffsetTime(iterable);
            return this;
        }

        public Builder addAllFocusStartOffsetTime(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addAllFocusStartOffsetTime(iterable);
            return this;
        }

        public Builder addAllLeftDayInfo(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addAllLeftDayInfo(iterable);
            return this;
        }

        public Builder addAllValueList(Iterable<? extends CardiovascularProto$TimeToFloatValueInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addAllValueList(iterable);
            return this;
        }

        public Builder addFocusEndOffsetTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addFocusEndOffsetTime(i);
            return this;
        }

        public Builder addFocusStartOffsetTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addFocusStartOffsetTime(i);
            return this;
        }

        public Builder addLeftDayInfo(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addLeftDayInfo(cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder addValueList(CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addValueList(cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        public Builder clearBloodPressureType() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearBloodPressureType();
            return this;
        }

        public Builder clearCountdown() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearCountdown();
            return this;
        }

        public Builder clearEndDayTime() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearEndDayTime();
            return this;
        }

        public Builder clearFocusEndOffsetTime() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearFocusEndOffsetTime();
            return this;
        }

        public Builder clearFocusStartOffsetTime() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearFocusStartOffsetTime();
            return this;
        }

        public Builder clearLeftDayInfo() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearLeftDayInfo();
            return this;
        }

        public Builder clearStartDayTime() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearStartDayTime();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearState();
            return this;
        }

        public Builder clearValueList() {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).clearValueList();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getBloodPressureType() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getBloodPressureType();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getCountdown() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getCountdown();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getEndDayTime() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getEndDayTime();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getFocusEndOffsetTime(int i) {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getFocusEndOffsetTime(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getFocusEndOffsetTimeCount() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getFocusEndOffsetTimeCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public List<Integer> getFocusEndOffsetTimeList() {
            return Collections.unmodifiableList(((CardiovascularProto$BloodPressureInfo) this.instance).getFocusEndOffsetTimeList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getFocusStartOffsetTime(int i) {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getFocusStartOffsetTime(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getFocusStartOffsetTimeCount() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getFocusStartOffsetTimeCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public List<Integer> getFocusStartOffsetTimeList() {
            return Collections.unmodifiableList(((CardiovascularProto$BloodPressureInfo) this.instance).getFocusStartOffsetTimeList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public CardiovascularProto$TimeToIntValueInfo getLeftDayInfo(int i) {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getLeftDayInfo(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getLeftDayInfoCount() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getLeftDayInfoCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public List<CardiovascularProto$TimeToIntValueInfo> getLeftDayInfoList() {
            return Collections.unmodifiableList(((CardiovascularProto$BloodPressureInfo) this.instance).getLeftDayInfoList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getStartDayTime() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getStartDayTime();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getState() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getState();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public CardiovascularProto$TimeToFloatValueInfo getValueList(int i) {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getValueList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public int getValueListCount() {
            return ((CardiovascularProto$BloodPressureInfo) this.instance).getValueListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
        public List<CardiovascularProto$TimeToFloatValueInfo> getValueListList() {
            return Collections.unmodifiableList(((CardiovascularProto$BloodPressureInfo) this.instance).getValueListList());
        }

        public Builder removeLeftDayInfo(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).removeLeftDayInfo(i);
            return this;
        }

        public Builder removeValueList(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).removeValueList(i);
            return this;
        }

        public Builder setBloodPressureType(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setBloodPressureType(i);
            return this;
        }

        public Builder setCountdown(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setCountdown(i);
            return this;
        }

        public Builder setEndDayTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setEndDayTime(i);
            return this;
        }

        public Builder setFocusEndOffsetTime(int i, int i2) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setFocusEndOffsetTime(i, i2);
            return this;
        }

        public Builder setFocusStartOffsetTime(int i, int i2) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setFocusStartOffsetTime(i, i2);
            return this;
        }

        public Builder setLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setLeftDayInfo(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder setStartDayTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setStartDayTime(i);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setState(i);
            return this;
        }

        public Builder setValueList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setValueList(i, cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$BloodPressureInfo.DEFAULT_INSTANCE);
        }

        public Builder addLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addLeftDayInfo(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder addValueList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addValueList(i, cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        public Builder setLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setLeftDayInfo(i, builder.build());
            return this;
        }

        public Builder setValueList(int i, CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).setValueList(i, builder.build());
            return this;
        }

        public Builder addLeftDayInfo(CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addLeftDayInfo(builder.build());
            return this;
        }

        public Builder addValueList(CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addValueList(builder.build());
            return this;
        }

        public Builder addLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addLeftDayInfo(i, builder.build());
            return this;
        }

        public Builder addValueList(int i, CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BloodPressureInfo) this.instance).addValueList(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$BloodPressureInfo cardiovascularProto$BloodPressureInfo = new CardiovascularProto$BloodPressureInfo();
        DEFAULT_INSTANCE = cardiovascularProto$BloodPressureInfo;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$BloodPressureInfo.class, cardiovascularProto$BloodPressureInfo);
    }

    private CardiovascularProto$BloodPressureInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFocusEndOffsetTime(Iterable<? extends Integer> iterable) {
        ensureFocusEndOffsetTimeIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.focusEndOffsetTime_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFocusStartOffsetTime(Iterable<? extends Integer> iterable) {
        ensureFocusStartOffsetTimeIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.focusStartOffsetTime_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLeftDayInfo(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
        ensureLeftDayInfoIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.leftDayInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValueList(Iterable<? extends CardiovascularProto$TimeToFloatValueInfo> iterable) {
        ensureValueListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.valueList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFocusEndOffsetTime(int i) {
        ensureFocusEndOffsetTimeIsMutable();
        this.focusEndOffsetTime_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFocusStartOffsetTime(int i) {
        ensureFocusStartOffsetTimeIsMutable();
        this.focusStartOffsetTime_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLeftDayInfo(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureLeftDayInfoIsMutable();
        this.leftDayInfo_.add(cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValueList(CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensureValueListIsMutable();
        this.valueList_.add(cardiovascularProto$TimeToFloatValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBloodPressureType() {
        this.bloodPressureType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCountdown() {
        this.countdown_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndDayTime() {
        this.endDayTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFocusEndOffsetTime() {
        this.focusEndOffsetTime_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFocusStartOffsetTime() {
        this.focusStartOffsetTime_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLeftDayInfo() {
        this.leftDayInfo_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartDayTime() {
        this.startDayTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValueList() {
        this.valueList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureFocusEndOffsetTimeIsMutable() {
        Internal.IntList intList = this.focusEndOffsetTime_;
        if (intList.isModifiable()) {
            return;
        }
        this.focusEndOffsetTime_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureFocusStartOffsetTimeIsMutable() {
        Internal.IntList intList = this.focusStartOffsetTime_;
        if (intList.isModifiable()) {
            return;
        }
        this.focusStartOffsetTime_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureLeftDayInfoIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> protobufList = this.leftDayInfo_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.leftDayInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureValueListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToFloatValueInfo> protobufList = this.valueList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.valueList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$BloodPressureInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$BloodPressureInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$BloodPressureInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLeftDayInfo(int i) {
        ensureLeftDayInfoIsMutable();
        this.leftDayInfo_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValueList(int i) {
        ensureValueListIsMutable();
        this.valueList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBloodPressureType(int i) {
        this.bloodPressureType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountdown(int i) {
        this.countdown_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndDayTime(int i) {
        this.endDayTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFocusEndOffsetTime(int i, int i2) {
        ensureFocusEndOffsetTimeIsMutable();
        this.focusEndOffsetTime_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFocusStartOffsetTime(int i, int i2) {
        ensureFocusStartOffsetTimeIsMutable();
        this.focusStartOffsetTime_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureLeftDayInfoIsMutable();
        this.leftDayInfo_.set(i, cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartDayTime(int i) {
        this.startDayTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.state_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensureValueListIsMutable();
        this.valueList_.set(i, cardiovascularProto$TimeToFloatValueInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$BloodPressureInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0004\u0000\u0001\u000b\u0002\u000b\u0003\u001b\u0004\u000b\u0005\u000b\u0006+\u0007+\b\u001b\t\u000b", new Object[]{"state_", "countdown_", "leftDayInfo_", CardiovascularProto$TimeToIntValueInfo.class, "startDayTime_", "endDayTime_", "focusStartOffsetTime_", "focusEndOffsetTime_", "valueList_", CardiovascularProto$TimeToFloatValueInfo.class, "bloodPressureType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$BloodPressureInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$BloodPressureInfo.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getBloodPressureType() {
        return this.bloodPressureType_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getCountdown() {
        return this.countdown_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getEndDayTime() {
        return this.endDayTime_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getFocusEndOffsetTime(int i) {
        return this.focusEndOffsetTime_.getInt(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getFocusEndOffsetTimeCount() {
        return this.focusEndOffsetTime_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public List<Integer> getFocusEndOffsetTimeList() {
        return this.focusEndOffsetTime_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getFocusStartOffsetTime(int i) {
        return this.focusStartOffsetTime_.getInt(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getFocusStartOffsetTimeCount() {
        return this.focusStartOffsetTime_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public List<Integer> getFocusStartOffsetTimeList() {
        return this.focusStartOffsetTime_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public CardiovascularProto$TimeToIntValueInfo getLeftDayInfo(int i) {
        return this.leftDayInfo_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getLeftDayInfoCount() {
        return this.leftDayInfo_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public List<CardiovascularProto$TimeToIntValueInfo> getLeftDayInfoList() {
        return this.leftDayInfo_;
    }

    public CardiovascularProto$TimeToIntValueInfoOrBuilder getLeftDayInfoOrBuilder(int i) {
        return this.leftDayInfo_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToIntValueInfoOrBuilder> getLeftDayInfoOrBuilderList() {
        return this.leftDayInfo_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getStartDayTime() {
        return this.startDayTime_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getState() {
        return this.state_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public CardiovascularProto$TimeToFloatValueInfo getValueList(int i) {
        return this.valueList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public int getValueListCount() {
        return this.valueList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BloodPressureInfoOrBuilder
    public List<CardiovascularProto$TimeToFloatValueInfo> getValueListList() {
        return this.valueList_;
    }

    public CardiovascularProto$TimeToFloatValueInfoOrBuilder getValueListOrBuilder(int i) {
        return this.valueList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToFloatValueInfoOrBuilder> getValueListOrBuilderList() {
        return this.valueList_;
    }

    public static Builder newBuilder(CardiovascularProto$BloodPressureInfo cardiovascularProto$BloodPressureInfo) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$BloodPressureInfo);
    }

    public static CardiovascularProto$BloodPressureInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLeftDayInfo(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureLeftDayInfoIsMutable();
        this.leftDayInfo_.add(i, cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValueList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensureValueListIsMutable();
        this.valueList_.add(i, cardiovascularProto$TimeToFloatValueInfo);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$BloodPressureInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BloodPressureInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
