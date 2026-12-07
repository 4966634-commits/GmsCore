package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$EcgHistoryInfo;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToFloatValueInfo;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToIntValueInfoWithBaseLine;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$CardioHistoryInfo extends GeneratedMessageLite<CardiovascularProto$CardioHistoryInfo, Builder> implements CardiovascularProto$CardioHistoryInfoOrBuilder {
    private static final CardiovascularProto$CardioHistoryInfo DEFAULT_INSTANCE;
    public static final int ECGABNORMALHISTORYLIST_FIELD_NUMBER = 1;
    private static volatile Parser<CardiovascularProto$CardioHistoryInfo> PARSER = null;
    public static final int PWVHISTORYAVGLIST_FIELD_NUMBER = 3;
    public static final int RESTHEARTRATEHISTORYLIST_FIELD_NUMBER = 2;
    public static final int SLEEPHEARTRATEHISTORYLIST_FIELD_NUMBER = 4;
    private Internal.ProtobufList<CardiovascularProto$EcgHistoryInfo> ecgAbnormalHistoryList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<CardiovascularProto$TimeToFloatValueInfo> pwvHistoryAvgList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$CardioHistoryInfo, Builder> implements CardiovascularProto$CardioHistoryInfoOrBuilder {
        public Builder addAllEcgAbnormalHistoryList(Iterable<? extends CardiovascularProto$EcgHistoryInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addAllEcgAbnormalHistoryList(iterable);
            return this;
        }

        public Builder addAllPwvHistoryAvgList(Iterable<? extends CardiovascularProto$TimeToFloatValueInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addAllPwvHistoryAvgList(iterable);
            return this;
        }

        public Builder addAllRestHeartRateHistoryList(Iterable<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLine> iterable) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addAllRestHeartRateHistoryList(iterable);
            return this;
        }

        public Builder addAllSleepHeartRateHistoryList(Iterable<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLine> iterable) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addAllSleepHeartRateHistoryList(iterable);
            return this;
        }

        public Builder addEcgAbnormalHistoryList(CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addEcgAbnormalHistoryList(cardiovascularProto$EcgHistoryInfo);
            return this;
        }

        public Builder addPwvHistoryAvgList(CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addPwvHistoryAvgList(cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        public Builder addRestHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addRestHeartRateHistoryList(cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        public Builder addSleepHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addSleepHeartRateHistoryList(cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        public Builder clearEcgAbnormalHistoryList() {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).clearEcgAbnormalHistoryList();
            return this;
        }

        public Builder clearPwvHistoryAvgList() {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).clearPwvHistoryAvgList();
            return this;
        }

        public Builder clearRestHeartRateHistoryList() {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).clearRestHeartRateHistoryList();
            return this;
        }

        public Builder clearSleepHeartRateHistoryList() {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).clearSleepHeartRateHistoryList();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public CardiovascularProto$EcgHistoryInfo getEcgAbnormalHistoryList(int i) {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getEcgAbnormalHistoryList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public int getEcgAbnormalHistoryListCount() {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getEcgAbnormalHistoryListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public List<CardiovascularProto$EcgHistoryInfo> getEcgAbnormalHistoryListList() {
            return Collections.unmodifiableList(((CardiovascularProto$CardioHistoryInfo) this.instance).getEcgAbnormalHistoryListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public CardiovascularProto$TimeToFloatValueInfo getPwvHistoryAvgList(int i) {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getPwvHistoryAvgList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public int getPwvHistoryAvgListCount() {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getPwvHistoryAvgListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public List<CardiovascularProto$TimeToFloatValueInfo> getPwvHistoryAvgListList() {
            return Collections.unmodifiableList(((CardiovascularProto$CardioHistoryInfo) this.instance).getPwvHistoryAvgListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public CardiovascularProto$TimeToIntValueInfoWithBaseLine getRestHeartRateHistoryList(int i) {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getRestHeartRateHistoryList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public int getRestHeartRateHistoryListCount() {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getRestHeartRateHistoryListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public List<CardiovascularProto$TimeToIntValueInfoWithBaseLine> getRestHeartRateHistoryListList() {
            return Collections.unmodifiableList(((CardiovascularProto$CardioHistoryInfo) this.instance).getRestHeartRateHistoryListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public CardiovascularProto$TimeToIntValueInfoWithBaseLine getSleepHeartRateHistoryList(int i) {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getSleepHeartRateHistoryList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public int getSleepHeartRateHistoryListCount() {
            return ((CardiovascularProto$CardioHistoryInfo) this.instance).getSleepHeartRateHistoryListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
        public List<CardiovascularProto$TimeToIntValueInfoWithBaseLine> getSleepHeartRateHistoryListList() {
            return Collections.unmodifiableList(((CardiovascularProto$CardioHistoryInfo) this.instance).getSleepHeartRateHistoryListList());
        }

        public Builder removeEcgAbnormalHistoryList(int i) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).removeEcgAbnormalHistoryList(i);
            return this;
        }

        public Builder removePwvHistoryAvgList(int i) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).removePwvHistoryAvgList(i);
            return this;
        }

        public Builder removeRestHeartRateHistoryList(int i) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).removeRestHeartRateHistoryList(i);
            return this;
        }

        public Builder removeSleepHeartRateHistoryList(int i) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).removeSleepHeartRateHistoryList(i);
            return this;
        }

        public Builder setEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setEcgAbnormalHistoryList(i, cardiovascularProto$EcgHistoryInfo);
            return this;
        }

        public Builder setPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setPwvHistoryAvgList(i, cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        public Builder setRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setRestHeartRateHistoryList(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        public Builder setSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setSleepHeartRateHistoryList(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$CardioHistoryInfo.DEFAULT_INSTANCE);
        }

        public Builder addEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addEcgAbnormalHistoryList(i, cardiovascularProto$EcgHistoryInfo);
            return this;
        }

        public Builder addPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addPwvHistoryAvgList(i, cardiovascularProto$TimeToFloatValueInfo);
            return this;
        }

        public Builder addRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addRestHeartRateHistoryList(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        public Builder addSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addSleepHeartRateHistoryList(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
            return this;
        }

        public Builder setEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setEcgAbnormalHistoryList(i, builder.build());
            return this;
        }

        public Builder setPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setPwvHistoryAvgList(i, builder.build());
            return this;
        }

        public Builder setRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setRestHeartRateHistoryList(i, builder.build());
            return this;
        }

        public Builder setSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).setSleepHeartRateHistoryList(i, builder.build());
            return this;
        }

        public Builder addEcgAbnormalHistoryList(CardiovascularProto$EcgHistoryInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addEcgAbnormalHistoryList(builder.build());
            return this;
        }

        public Builder addPwvHistoryAvgList(CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addPwvHistoryAvgList(builder.build());
            return this;
        }

        public Builder addRestHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addRestHeartRateHistoryList(builder.build());
            return this;
        }

        public Builder addSleepHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addSleepHeartRateHistoryList(builder.build());
            return this;
        }

        public Builder addEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addEcgAbnormalHistoryList(i, builder.build());
            return this;
        }

        public Builder addPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addPwvHistoryAvgList(i, builder.build());
            return this;
        }

        public Builder addRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addRestHeartRateHistoryList(i, builder.build());
            return this;
        }

        public Builder addSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$CardioHistoryInfo) this.instance).addSleepHeartRateHistoryList(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$CardioHistoryInfo cardiovascularProto$CardioHistoryInfo = new CardiovascularProto$CardioHistoryInfo();
        DEFAULT_INSTANCE = cardiovascularProto$CardioHistoryInfo;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$CardioHistoryInfo.class, cardiovascularProto$CardioHistoryInfo);
    }

    private CardiovascularProto$CardioHistoryInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEcgAbnormalHistoryList(Iterable<? extends CardiovascularProto$EcgHistoryInfo> iterable) {
        ensureEcgAbnormalHistoryListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.ecgAbnormalHistoryList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPwvHistoryAvgList(Iterable<? extends CardiovascularProto$TimeToFloatValueInfo> iterable) {
        ensurePwvHistoryAvgListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.pwvHistoryAvgList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRestHeartRateHistoryList(Iterable<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLine> iterable) {
        ensureRestHeartRateHistoryListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.restHeartRateHistoryList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSleepHeartRateHistoryList(Iterable<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLine> iterable) {
        ensureSleepHeartRateHistoryListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.sleepHeartRateHistoryList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEcgAbnormalHistoryList(CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
        cardiovascularProto$EcgHistoryInfo.getClass();
        ensureEcgAbnormalHistoryListIsMutable();
        this.ecgAbnormalHistoryList_.add(cardiovascularProto$EcgHistoryInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPwvHistoryAvgList(CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensurePwvHistoryAvgListIsMutable();
        this.pwvHistoryAvgList_.add(cardiovascularProto$TimeToFloatValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRestHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureRestHeartRateHistoryListIsMutable();
        this.restHeartRateHistoryList_.add(cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSleepHeartRateHistoryList(CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureSleepHeartRateHistoryListIsMutable();
        this.sleepHeartRateHistoryList_.add(cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgAbnormalHistoryList() {
        this.ecgAbnormalHistoryList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPwvHistoryAvgList() {
        this.pwvHistoryAvgList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRestHeartRateHistoryList() {
        this.restHeartRateHistoryList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSleepHeartRateHistoryList() {
        this.sleepHeartRateHistoryList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureEcgAbnormalHistoryListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$EcgHistoryInfo> protobufList = this.ecgAbnormalHistoryList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.ecgAbnormalHistoryList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensurePwvHistoryAvgListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToFloatValueInfo> protobufList = this.pwvHistoryAvgList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.pwvHistoryAvgList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureRestHeartRateHistoryListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfoWithBaseLine> protobufList = this.restHeartRateHistoryList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.restHeartRateHistoryList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureSleepHeartRateHistoryListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfoWithBaseLine> protobufList = this.sleepHeartRateHistoryList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.sleepHeartRateHistoryList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$CardioHistoryInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$CardioHistoryInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$CardioHistoryInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEcgAbnormalHistoryList(int i) {
        ensureEcgAbnormalHistoryListIsMutable();
        this.ecgAbnormalHistoryList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePwvHistoryAvgList(int i) {
        ensurePwvHistoryAvgListIsMutable();
        this.pwvHistoryAvgList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRestHeartRateHistoryList(int i) {
        ensureRestHeartRateHistoryListIsMutable();
        this.restHeartRateHistoryList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSleepHeartRateHistoryList(int i) {
        ensureSleepHeartRateHistoryListIsMutable();
        this.sleepHeartRateHistoryList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
        cardiovascularProto$EcgHistoryInfo.getClass();
        ensureEcgAbnormalHistoryListIsMutable();
        this.ecgAbnormalHistoryList_.set(i, cardiovascularProto$EcgHistoryInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensurePwvHistoryAvgListIsMutable();
        this.pwvHistoryAvgList_.set(i, cardiovascularProto$TimeToFloatValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureRestHeartRateHistoryListIsMutable();
        this.restHeartRateHistoryList_.set(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureSleepHeartRateHistoryListIsMutable();
        this.sleepHeartRateHistoryList_.set(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$CardioHistoryInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"ecgAbnormalHistoryList_", CardiovascularProto$EcgHistoryInfo.class, "restHeartRateHistoryList_", CardiovascularProto$TimeToIntValueInfoWithBaseLine.class, "pwvHistoryAvgList_", CardiovascularProto$TimeToFloatValueInfo.class, "sleepHeartRateHistoryList_", CardiovascularProto$TimeToIntValueInfoWithBaseLine.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$CardioHistoryInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$CardioHistoryInfo.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public CardiovascularProto$EcgHistoryInfo getEcgAbnormalHistoryList(int i) {
        return this.ecgAbnormalHistoryList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public int getEcgAbnormalHistoryListCount() {
        return this.ecgAbnormalHistoryList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public List<CardiovascularProto$EcgHistoryInfo> getEcgAbnormalHistoryListList() {
        return this.ecgAbnormalHistoryList_;
    }

    public CardiovascularProto$EcgHistoryInfoOrBuilder getEcgAbnormalHistoryListOrBuilder(int i) {
        return this.ecgAbnormalHistoryList_.get(i);
    }

    public List<? extends CardiovascularProto$EcgHistoryInfoOrBuilder> getEcgAbnormalHistoryListOrBuilderList() {
        return this.ecgAbnormalHistoryList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public CardiovascularProto$TimeToFloatValueInfo getPwvHistoryAvgList(int i) {
        return this.pwvHistoryAvgList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public int getPwvHistoryAvgListCount() {
        return this.pwvHistoryAvgList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public List<CardiovascularProto$TimeToFloatValueInfo> getPwvHistoryAvgListList() {
        return this.pwvHistoryAvgList_;
    }

    public CardiovascularProto$TimeToFloatValueInfoOrBuilder getPwvHistoryAvgListOrBuilder(int i) {
        return this.pwvHistoryAvgList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToFloatValueInfoOrBuilder> getPwvHistoryAvgListOrBuilderList() {
        return this.pwvHistoryAvgList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public CardiovascularProto$TimeToIntValueInfoWithBaseLine getRestHeartRateHistoryList(int i) {
        return this.restHeartRateHistoryList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public int getRestHeartRateHistoryListCount() {
        return this.restHeartRateHistoryList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public List<CardiovascularProto$TimeToIntValueInfoWithBaseLine> getRestHeartRateHistoryListList() {
        return this.restHeartRateHistoryList_;
    }

    public CardiovascularProto$TimeToIntValueInfoWithBaseLineOrBuilder getRestHeartRateHistoryListOrBuilder(int i) {
        return this.restHeartRateHistoryList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLineOrBuilder> getRestHeartRateHistoryListOrBuilderList() {
        return this.restHeartRateHistoryList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public CardiovascularProto$TimeToIntValueInfoWithBaseLine getSleepHeartRateHistoryList(int i) {
        return this.sleepHeartRateHistoryList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public int getSleepHeartRateHistoryListCount() {
        return this.sleepHeartRateHistoryList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$CardioHistoryInfoOrBuilder
    public List<CardiovascularProto$TimeToIntValueInfoWithBaseLine> getSleepHeartRateHistoryListList() {
        return this.sleepHeartRateHistoryList_;
    }

    public CardiovascularProto$TimeToIntValueInfoWithBaseLineOrBuilder getSleepHeartRateHistoryListOrBuilder(int i) {
        return this.sleepHeartRateHistoryList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToIntValueInfoWithBaseLineOrBuilder> getSleepHeartRateHistoryListOrBuilderList() {
        return this.sleepHeartRateHistoryList_;
    }

    public static Builder newBuilder(CardiovascularProto$CardioHistoryInfo cardiovascularProto$CardioHistoryInfo) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$CardioHistoryInfo);
    }

    public static CardiovascularProto$CardioHistoryInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEcgAbnormalHistoryList(int i, CardiovascularProto$EcgHistoryInfo cardiovascularProto$EcgHistoryInfo) {
        cardiovascularProto$EcgHistoryInfo.getClass();
        ensureEcgAbnormalHistoryListIsMutable();
        this.ecgAbnormalHistoryList_.add(i, cardiovascularProto$EcgHistoryInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPwvHistoryAvgList(int i, CardiovascularProto$TimeToFloatValueInfo cardiovascularProto$TimeToFloatValueInfo) {
        cardiovascularProto$TimeToFloatValueInfo.getClass();
        ensurePwvHistoryAvgListIsMutable();
        this.pwvHistoryAvgList_.add(i, cardiovascularProto$TimeToFloatValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRestHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureRestHeartRateHistoryListIsMutable();
        this.restHeartRateHistoryList_.add(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSleepHeartRateHistoryList(int i, CardiovascularProto$TimeToIntValueInfoWithBaseLine cardiovascularProto$TimeToIntValueInfoWithBaseLine) {
        cardiovascularProto$TimeToIntValueInfoWithBaseLine.getClass();
        ensureSleepHeartRateHistoryListIsMutable();
        this.sleepHeartRateHistoryList_.add(i, cardiovascularProto$TimeToIntValueInfoWithBaseLine);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$CardioHistoryInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$CardioHistoryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
