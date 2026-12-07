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
public final class FlightGoToAirportBean extends GeneratedMessageLite<FlightGoToAirportBean, Builder> implements FlightGoToAirportBeanOrBuilder {
    public static final int ARRIVETIME_FIELD_NUMBER = 8;
    public static final int CHECKINOFFICE_FIELD_NUMBER = 1;
    private static final FlightGoToAirportBean DEFAULT_INSTANCE;
    public static final int FLIGHTCOMPANYNAME_FIELD_NUMBER = 4;
    public static final int FLIGHTNUMBER_FIELD_NUMBER = 7;
    public static final int FLIGHTSTATUS_FIELD_NUMBER = 3;
    public static final int NAVDURATION_FIELD_NUMBER = 5;
    private static volatile Parser<FlightGoToAirportBean> PARSER = null;
    public static final int STARTPLACE_FIELD_NUMBER = 6;
    public static final int TAKEOFFTIME_FIELD_NUMBER = 2;
    private long navDuration_;
    private String checkInOffice_ = "";
    private String takeOffTime_ = "";
    private String flightStatus_ = "";
    private String flightCompanyName_ = "";
    private String startPlace_ = "";
    private String flightNumber_ = "";
    private String arriveTime_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBean$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<FlightGoToAirportBean, Builder> implements FlightGoToAirportBeanOrBuilder {
        public Builder clearArriveTime() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearArriveTime();
            return this;
        }

        public Builder clearCheckInOffice() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearCheckInOffice();
            return this;
        }

        public Builder clearFlightCompanyName() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearFlightCompanyName();
            return this;
        }

        public Builder clearFlightNumber() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearFlightNumber();
            return this;
        }

        public Builder clearFlightStatus() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearFlightStatus();
            return this;
        }

        public Builder clearNavDuration() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearNavDuration();
            return this;
        }

        public Builder clearStartPlace() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearStartPlace();
            return this;
        }

        public Builder clearTakeOffTime() {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).clearTakeOffTime();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getArriveTime() {
            return ((FlightGoToAirportBean) this.instance).getArriveTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getArriveTimeBytes() {
            return ((FlightGoToAirportBean) this.instance).getArriveTimeBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getCheckInOffice() {
            return ((FlightGoToAirportBean) this.instance).getCheckInOffice();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getCheckInOfficeBytes() {
            return ((FlightGoToAirportBean) this.instance).getCheckInOfficeBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getFlightCompanyName() {
            return ((FlightGoToAirportBean) this.instance).getFlightCompanyName();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getFlightCompanyNameBytes() {
            return ((FlightGoToAirportBean) this.instance).getFlightCompanyNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getFlightNumber() {
            return ((FlightGoToAirportBean) this.instance).getFlightNumber();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getFlightNumberBytes() {
            return ((FlightGoToAirportBean) this.instance).getFlightNumberBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getFlightStatus() {
            return ((FlightGoToAirportBean) this.instance).getFlightStatus();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getFlightStatusBytes() {
            return ((FlightGoToAirportBean) this.instance).getFlightStatusBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public long getNavDuration() {
            return ((FlightGoToAirportBean) this.instance).getNavDuration();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getStartPlace() {
            return ((FlightGoToAirportBean) this.instance).getStartPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getStartPlaceBytes() {
            return ((FlightGoToAirportBean) this.instance).getStartPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public String getTakeOffTime() {
            return ((FlightGoToAirportBean) this.instance).getTakeOffTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
        public ByteString getTakeOffTimeBytes() {
            return ((FlightGoToAirportBean) this.instance).getTakeOffTimeBytes();
        }

        public Builder setArriveTime(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setArriveTime(str);
            return this;
        }

        public Builder setArriveTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setArriveTimeBytes(byteString);
            return this;
        }

        public Builder setCheckInOffice(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setCheckInOffice(str);
            return this;
        }

        public Builder setCheckInOfficeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setCheckInOfficeBytes(byteString);
            return this;
        }

        public Builder setFlightCompanyName(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightCompanyName(str);
            return this;
        }

        public Builder setFlightCompanyNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightCompanyNameBytes(byteString);
            return this;
        }

        public Builder setFlightNumber(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightNumber(str);
            return this;
        }

        public Builder setFlightNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightNumberBytes(byteString);
            return this;
        }

        public Builder setFlightStatus(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightStatus(str);
            return this;
        }

        public Builder setFlightStatusBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setFlightStatusBytes(byteString);
            return this;
        }

        public Builder setNavDuration(long j) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setNavDuration(j);
            return this;
        }

        public Builder setStartPlace(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setStartPlace(str);
            return this;
        }

        public Builder setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setStartPlaceBytes(byteString);
            return this;
        }

        public Builder setTakeOffTime(String str) {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setTakeOffTime(str);
            return this;
        }

        public Builder setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightGoToAirportBean) this.instance).setTakeOffTimeBytes(byteString);
            return this;
        }

        private Builder() {
            super(FlightGoToAirportBean.DEFAULT_INSTANCE);
        }
    }

    static {
        FlightGoToAirportBean flightGoToAirportBean = new FlightGoToAirportBean();
        DEFAULT_INSTANCE = flightGoToAirportBean;
        GeneratedMessageLite.registerDefaultInstance(FlightGoToAirportBean.class, flightGoToAirportBean);
    }

    private FlightGoToAirportBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArriveTime() {
        this.arriveTime_ = getDefaultInstance().getArriveTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCheckInOffice() {
        this.checkInOffice_ = getDefaultInstance().getCheckInOffice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlightCompanyName() {
        this.flightCompanyName_ = getDefaultInstance().getFlightCompanyName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlightNumber() {
        this.flightNumber_ = getDefaultInstance().getFlightNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlightStatus() {
        this.flightStatus_ = getDefaultInstance().getFlightStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNavDuration() {
        this.navDuration_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartPlace() {
        this.startPlace_ = getDefaultInstance().getStartPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffTime() {
        this.takeOffTime_ = getDefaultInstance().getTakeOffTime();
    }

    public static FlightGoToAirportBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FlightGoToAirportBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightGoToAirportBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FlightGoToAirportBean> parser() {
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
    public void setCheckInOffice(String str) {
        str.getClass();
        this.checkInOffice_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckInOfficeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.checkInOffice_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightCompanyName(String str) {
        str.getClass();
        this.flightCompanyName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightCompanyNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.flightCompanyName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightNumber(String str) {
        str.getClass();
        this.flightNumber_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.flightNumber_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightStatus(String str) {
        str.getClass();
        this.flightStatus_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlightStatusBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.flightStatus_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavDuration(long j) {
        this.navDuration_ = j;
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FlightGoToAirportBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0010\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"checkInOffice_", "takeOffTime_", "flightStatus_", "flightCompanyName_", "navDuration_", "startPlace_", "flightNumber_", "arriveTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FlightGoToAirportBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FlightGoToAirportBean.class) {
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

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getArriveTime() {
        return this.arriveTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getArriveTimeBytes() {
        return ByteString.copyFromUtf8(this.arriveTime_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getCheckInOffice() {
        return this.checkInOffice_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getCheckInOfficeBytes() {
        return ByteString.copyFromUtf8(this.checkInOffice_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getFlightCompanyName() {
        return this.flightCompanyName_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getFlightCompanyNameBytes() {
        return ByteString.copyFromUtf8(this.flightCompanyName_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getFlightNumber() {
        return this.flightNumber_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getFlightNumberBytes() {
        return ByteString.copyFromUtf8(this.flightNumber_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getFlightStatus() {
        return this.flightStatus_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getFlightStatusBytes() {
        return ByteString.copyFromUtf8(this.flightStatus_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public long getNavDuration() {
        return this.navDuration_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getStartPlace() {
        return this.startPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getStartPlaceBytes() {
        return ByteString.copyFromUtf8(this.startPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public String getTakeOffTime() {
        return this.takeOffTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightGoToAirportBeanOrBuilder
    public ByteString getTakeOffTimeBytes() {
        return ByteString.copyFromUtf8(this.takeOffTime_);
    }

    public static Builder newBuilder(FlightGoToAirportBean flightGoToAirportBean) {
        return DEFAULT_INSTANCE.createBuilder(flightGoToAirportBean);
    }

    public static FlightGoToAirportBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightGoToAirportBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FlightGoToAirportBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FlightGoToAirportBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FlightGoToAirportBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlightGoToAirportBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FlightGoToAirportBean parseFrom(InputStream inputStream) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightGoToAirportBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightGoToAirportBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FlightGoToAirportBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightGoToAirportBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
