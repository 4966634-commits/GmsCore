package com.heytap.health.watch.commonnotification.breeno;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class TrainGoToStationBean extends GeneratedMessageLite<TrainGoToStationBean, Builder> implements TrainGoToStationBeanOrBuilder {
    public static final int ARRIVETIME_FIELD_NUMBER = 8;
    private static final TrainGoToStationBean DEFAULT_INSTANCE;
    public static final int ENDPLACE_FIELD_NUMBER = 7;
    public static final int NAVDURATION_FIELD_NUMBER = 1;
    private static volatile Parser<TrainGoToStationBean> PARSER = null;
    public static final int SEAT_FIELD_NUMBER = 4;
    public static final int STARTPLACE_FIELD_NUMBER = 6;
    public static final int TAKEOFFTIME_FIELD_NUMBER = 2;
    public static final int TICKETGATE_FIELD_NUMBER = 3;
    public static final int TRAINNUMBER_FIELD_NUMBER = 5;
    private long navDuration_;
    private String takeOffTime_ = "";
    private String ticketGate_ = "";
    private String seat_ = "";
    private String trainNumber_ = "";
    private String startPlace_ = "";
    private String endPlace_ = "";
    private String arriveTime_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBean$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<TrainGoToStationBean, Builder> implements TrainGoToStationBeanOrBuilder {
        public Builder clearArriveTime() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearArriveTime();
            return this;
        }

        public Builder clearEndPlace() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearEndPlace();
            return this;
        }

        public Builder clearNavDuration() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearNavDuration();
            return this;
        }

        public Builder clearSeat() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearSeat();
            return this;
        }

        public Builder clearStartPlace() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearStartPlace();
            return this;
        }

        public Builder clearTakeOffTime() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearTakeOffTime();
            return this;
        }

        public Builder clearTicketGate() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearTicketGate();
            return this;
        }

        public Builder clearTrainNumber() {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).clearTrainNumber();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getArriveTime() {
            return ((TrainGoToStationBean) this.instance).getArriveTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getArriveTimeBytes() {
            return ((TrainGoToStationBean) this.instance).getArriveTimeBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getEndPlace() {
            return ((TrainGoToStationBean) this.instance).getEndPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getEndPlaceBytes() {
            return ((TrainGoToStationBean) this.instance).getEndPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public long getNavDuration() {
            return ((TrainGoToStationBean) this.instance).getNavDuration();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getSeat() {
            return ((TrainGoToStationBean) this.instance).getSeat();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getSeatBytes() {
            return ((TrainGoToStationBean) this.instance).getSeatBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getStartPlace() {
            return ((TrainGoToStationBean) this.instance).getStartPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getStartPlaceBytes() {
            return ((TrainGoToStationBean) this.instance).getStartPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getTakeOffTime() {
            return ((TrainGoToStationBean) this.instance).getTakeOffTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getTakeOffTimeBytes() {
            return ((TrainGoToStationBean) this.instance).getTakeOffTimeBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getTicketGate() {
            return ((TrainGoToStationBean) this.instance).getTicketGate();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getTicketGateBytes() {
            return ((TrainGoToStationBean) this.instance).getTicketGateBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public String getTrainNumber() {
            return ((TrainGoToStationBean) this.instance).getTrainNumber();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
        public ByteString getTrainNumberBytes() {
            return ((TrainGoToStationBean) this.instance).getTrainNumberBytes();
        }

        public Builder setArriveTime(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setArriveTime(str);
            return this;
        }

        public Builder setArriveTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setArriveTimeBytes(byteString);
            return this;
        }

        public Builder setEndPlace(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setEndPlace(str);
            return this;
        }

        public Builder setEndPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setEndPlaceBytes(byteString);
            return this;
        }

        public Builder setNavDuration(long j) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setNavDuration(j);
            return this;
        }

        public Builder setSeat(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setSeat(str);
            return this;
        }

        public Builder setSeatBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setSeatBytes(byteString);
            return this;
        }

        public Builder setStartPlace(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setStartPlace(str);
            return this;
        }

        public Builder setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setStartPlaceBytes(byteString);
            return this;
        }

        public Builder setTakeOffTime(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTakeOffTime(str);
            return this;
        }

        public Builder setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTakeOffTimeBytes(byteString);
            return this;
        }

        public Builder setTicketGate(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTicketGate(str);
            return this;
        }

        public Builder setTicketGateBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTicketGateBytes(byteString);
            return this;
        }

        public Builder setTrainNumber(String str) {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTrainNumber(str);
            return this;
        }

        public Builder setTrainNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainGoToStationBean) this.instance).setTrainNumberBytes(byteString);
            return this;
        }

        private Builder() {
            super(TrainGoToStationBean.DEFAULT_INSTANCE);
        }
    }

    static {
        TrainGoToStationBean trainGoToStationBean = new TrainGoToStationBean();
        DEFAULT_INSTANCE = trainGoToStationBean;
        GeneratedMessageLite.registerDefaultInstance(TrainGoToStationBean.class, trainGoToStationBean);
    }

    private TrainGoToStationBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArriveTime() {
        this.arriveTime_ = getDefaultInstance().getArriveTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndPlace() {
        this.endPlace_ = getDefaultInstance().getEndPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNavDuration() {
        this.navDuration_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeat() {
        this.seat_ = getDefaultInstance().getSeat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartPlace() {
        this.startPlace_ = getDefaultInstance().getStartPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffTime() {
        this.takeOffTime_ = getDefaultInstance().getTakeOffTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTicketGate() {
        this.ticketGate_ = getDefaultInstance().getTicketGate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainNumber() {
        this.trainNumber_ = getDefaultInstance().getTrainNumber();
    }

    public static TrainGoToStationBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static TrainGoToStationBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrainGoToStationBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TrainGoToStationBean> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArriveTime(String str) {
        str.getClass();
        this.arriveTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArriveTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.arriveTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndPlace(String str) {
        str.getClass();
        this.endPlace_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndPlaceBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.endPlace_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavDuration(long j) {
        this.navDuration_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeat(String str) {
        str.getClass();
        this.seat_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeatBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.seat_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartPlace(String str) {
        str.getClass();
        this.startPlace_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.startPlace_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffTime(String str) {
        str.getClass();
        this.takeOffTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.takeOffTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketGate(String str) {
        str.getClass();
        this.ticketGate_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketGateBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ticketGate_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainNumber(String str) {
        str.getClass();
        this.trainNumber_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.trainNumber_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new TrainGoToStationBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0010\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"navDuration_", "takeOffTime_", "ticketGate_", "seat_", "trainNumber_", "startPlace_", "endPlace_", "arriveTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TrainGoToStationBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TrainGoToStationBean.class) {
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

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getArriveTime() {
        return this.arriveTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getArriveTimeBytes() {
        return ByteString.copyFromUtf8(this.arriveTime_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getEndPlace() {
        return this.endPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getEndPlaceBytes() {
        return ByteString.copyFromUtf8(this.endPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public long getNavDuration() {
        return this.navDuration_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getSeat() {
        return this.seat_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getSeatBytes() {
        return ByteString.copyFromUtf8(this.seat_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getStartPlace() {
        return this.startPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getStartPlaceBytes() {
        return ByteString.copyFromUtf8(this.startPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getTakeOffTime() {
        return this.takeOffTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getTakeOffTimeBytes() {
        return ByteString.copyFromUtf8(this.takeOffTime_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getTicketGate() {
        return this.ticketGate_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getTicketGateBytes() {
        return ByteString.copyFromUtf8(this.ticketGate_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public String getTrainNumber() {
        return this.trainNumber_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainGoToStationBeanOrBuilder
    public ByteString getTrainNumberBytes() {
        return ByteString.copyFromUtf8(this.trainNumber_);
    }

    public static Builder newBuilder(TrainGoToStationBean trainGoToStationBean) {
        return DEFAULT_INSTANCE.createBuilder(trainGoToStationBean);
    }

    public static TrainGoToStationBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrainGoToStationBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TrainGoToStationBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TrainGoToStationBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TrainGoToStationBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TrainGoToStationBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TrainGoToStationBean parseFrom(InputStream inputStream) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrainGoToStationBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrainGoToStationBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TrainGoToStationBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainGoToStationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
