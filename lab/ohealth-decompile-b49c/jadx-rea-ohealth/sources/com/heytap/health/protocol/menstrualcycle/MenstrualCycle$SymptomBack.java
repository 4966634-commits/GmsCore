package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class MenstrualCycle$SymptomBack extends GeneratedMessageLite<MenstrualCycle$SymptomBack, Builder> implements MenstrualCycle$SymptomBackOrBuilder {
    private static final MenstrualCycle$SymptomBack DEFAULT_INSTANCE;
    public static final int HASMORE_FIELD_NUMBER = 1;
    public static final int LASTDATAENDTIME_FIELD_NUMBER = 2;
    public static final int PACKAGEID_FIELD_NUMBER = 3;
    private static volatile Parser<MenstrualCycle$SymptomBack> PARSER = null;
    public static final int SYMPTOMPERDAY_FIELD_NUMBER = 4;
    private boolean hasMore_;
    private int lastDataEndTime_;
    private int packageId_;
    private Internal.ProtobufList<MenstrualCycle$SymptomPerDay> symptomPerDay_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$SymptomBack, Builder> implements MenstrualCycle$SymptomBackOrBuilder {
        public Builder addAllSymptomPerDay(Iterable<? extends MenstrualCycle$SymptomPerDay> iterable) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).addAllSymptomPerDay(iterable);
            return this;
        }

        public Builder addSymptomPerDay(MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).addSymptomPerDay(menstrualCycle$SymptomPerDay);
            return this;
        }

        public Builder clearHasMore() {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).clearHasMore();
            return this;
        }

        public Builder clearLastDataEndTime() {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).clearLastDataEndTime();
            return this;
        }

        public Builder clearPackageId() {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).clearPackageId();
            return this;
        }

        public Builder clearSymptomPerDay() {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).clearSymptomPerDay();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public boolean getHasMore() {
            return ((MenstrualCycle$SymptomBack) this.instance).getHasMore();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public int getLastDataEndTime() {
            return ((MenstrualCycle$SymptomBack) this.instance).getLastDataEndTime();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public int getPackageId() {
            return ((MenstrualCycle$SymptomBack) this.instance).getPackageId();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public MenstrualCycle$SymptomPerDay getSymptomPerDay(int i) {
            return ((MenstrualCycle$SymptomBack) this.instance).getSymptomPerDay(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public int getSymptomPerDayCount() {
            return ((MenstrualCycle$SymptomBack) this.instance).getSymptomPerDayCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
        public List<MenstrualCycle$SymptomPerDay> getSymptomPerDayList() {
            return Collections.unmodifiableList(((MenstrualCycle$SymptomBack) this.instance).getSymptomPerDayList());
        }

        public Builder removeSymptomPerDay(int i) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).removeSymptomPerDay(i);
            return this;
        }

        public Builder setHasMore(boolean z) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).setHasMore(z);
            return this;
        }

        public Builder setLastDataEndTime(int i) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).setLastDataEndTime(i);
            return this;
        }

        public Builder setPackageId(int i) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).setPackageId(i);
            return this;
        }

        public Builder setSymptomPerDay(int i, MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).setSymptomPerDay(i, menstrualCycle$SymptomPerDay);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$SymptomBack.DEFAULT_INSTANCE);
        }

        public Builder addSymptomPerDay(int i, MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).addSymptomPerDay(i, menstrualCycle$SymptomPerDay);
            return this;
        }

        public Builder setSymptomPerDay(int i, MenstrualCycle$SymptomPerDay.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).setSymptomPerDay(i, builder.build());
            return this;
        }

        public Builder addSymptomPerDay(MenstrualCycle$SymptomPerDay.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).addSymptomPerDay(builder.build());
            return this;
        }

        public Builder addSymptomPerDay(int i, MenstrualCycle$SymptomPerDay.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$SymptomBack) this.instance).addSymptomPerDay(i, builder.build());
            return this;
        }
    }

    static {
        MenstrualCycle$SymptomBack menstrualCycle$SymptomBack = new MenstrualCycle$SymptomBack();
        DEFAULT_INSTANCE = menstrualCycle$SymptomBack;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$SymptomBack.class, menstrualCycle$SymptomBack);
    }

    private MenstrualCycle$SymptomBack() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSymptomPerDay(Iterable<? extends MenstrualCycle$SymptomPerDay> iterable) {
        ensureSymptomPerDayIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.symptomPerDay_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSymptomPerDay(MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
        menstrualCycle$SymptomPerDay.getClass();
        ensureSymptomPerDayIsMutable();
        this.symptomPerDay_.add(menstrualCycle$SymptomPerDay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasMore() {
        this.hasMore_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastDataEndTime() {
        this.lastDataEndTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageId() {
        this.packageId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSymptomPerDay() {
        this.symptomPerDay_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureSymptomPerDayIsMutable() {
        Internal.ProtobufList<MenstrualCycle$SymptomPerDay> protobufList = this.symptomPerDay_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.symptomPerDay_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static MenstrualCycle$SymptomBack getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$SymptomBack parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$SymptomBack parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$SymptomBack> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSymptomPerDay(int i) {
        ensureSymptomPerDayIsMutable();
        this.symptomPerDay_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasMore(boolean z) {
        this.hasMore_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastDataEndTime(int i) {
        this.lastDataEndTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageId(int i) {
        this.packageId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSymptomPerDay(int i, MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
        menstrualCycle$SymptomPerDay.getClass();
        ensureSymptomPerDayIsMutable();
        this.symptomPerDay_.set(i, menstrualCycle$SymptomPerDay);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$SymptomBack();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u000b\u0004\u001b", new Object[]{"hasMore_", "lastDataEndTime_", "packageId_", "symptomPerDay_", MenstrualCycle$SymptomPerDay.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$SymptomBack> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$SymptomBack.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public boolean getHasMore() {
        return this.hasMore_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public int getLastDataEndTime() {
        return this.lastDataEndTime_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public int getPackageId() {
        return this.packageId_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public MenstrualCycle$SymptomPerDay getSymptomPerDay(int i) {
        return this.symptomPerDay_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public int getSymptomPerDayCount() {
        return this.symptomPerDay_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBackOrBuilder
    public List<MenstrualCycle$SymptomPerDay> getSymptomPerDayList() {
        return this.symptomPerDay_;
    }

    public MenstrualCycle$SymptomPerDayOrBuilder getSymptomPerDayOrBuilder(int i) {
        return this.symptomPerDay_.get(i);
    }

    public List<? extends MenstrualCycle$SymptomPerDayOrBuilder> getSymptomPerDayOrBuilderList() {
        return this.symptomPerDay_;
    }

    public static Builder newBuilder(MenstrualCycle$SymptomBack menstrualCycle$SymptomBack) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$SymptomBack);
    }

    public static MenstrualCycle$SymptomBack parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$SymptomBack parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$SymptomBack parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSymptomPerDay(int i, MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay) {
        menstrualCycle$SymptomPerDay.getClass();
        ensureSymptomPerDayIsMutable();
        this.symptomPerDay_.add(i, menstrualCycle$SymptomPerDay);
    }

    public static MenstrualCycle$SymptomBack parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$SymptomBack parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$SymptomBack parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$SymptomBack parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$SymptomBack parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$SymptomBack parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$SymptomBack parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$SymptomBack) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
