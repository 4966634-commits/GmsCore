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
public final class FlightPreparationBean extends GeneratedMessageLite<FlightPreparationBean, Builder> implements FlightPreparationBeanOrBuilder {
    private static final FlightPreparationBean DEFAULT_INSTANCE;
    public static final int ENDPLACE_FIELD_NUMBER = 6;
    public static final int FLIGHTCOMPANYNAME_FIELD_NUMBER = 3;
    public static final int FLIGHTNUMBER_FIELD_NUMBER = 4;
    private static volatile Parser<FlightPreparationBean> PARSER = null;
    public static final int STARTPLACE_FIELD_NUMBER = 5;
    public static final int TAKEOFFDATE_FIELD_NUMBER = 2;
    public static final int TAKEOFFTIME_FIELD_NUMBER = 1;
    private String takeOffTime_ = "";
    private String takeOffDate_ = "";
    private String flightCompanyName_ = "";
    private String flightNumber_ = "";
    private String startPlace_ = "";
    private String endPlace_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.FlightPreparationBean$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<FlightPreparationBean, Builder> implements FlightPreparationBeanOrBuilder {
        public Builder clearEndPlace() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearEndPlace();
            return this;
        }

        public Builder clearFlightCompanyName() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearFlightCompanyName();
            return this;
        }

        public Builder clearFlightNumber() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearFlightNumber();
            return this;
        }

        public Builder clearStartPlace() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearStartPlace();
            return this;
        }

        public Builder clearTakeOffDate() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearTakeOffDate();
            return this;
        }

        public Builder clearTakeOffTime() {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).clearTakeOffTime();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getEndPlace() {
            return ((FlightPreparationBean) this.instance).getEndPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getEndPlaceBytes() {
            return ((FlightPreparationBean) this.instance).getEndPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getFlightCompanyName() {
            return ((FlightPreparationBean) this.instance).getFlightCompanyName();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getFlightCompanyNameBytes() {
            return ((FlightPreparationBean) this.instance).getFlightCompanyNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getFlightNumber() {
            return ((FlightPreparationBean) this.instance).getFlightNumber();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getFlightNumberBytes() {
            return ((FlightPreparationBean) this.instance).getFlightNumberBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getStartPlace() {
            return ((FlightPreparationBean) this.instance).getStartPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getStartPlaceBytes() {
            return ((FlightPreparationBean) this.instance).getStartPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getTakeOffDate() {
            return ((FlightPreparationBean) this.instance).getTakeOffDate();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getTakeOffDateBytes() {
            return ((FlightPreparationBean) this.instance).getTakeOffDateBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public String getTakeOffTime() {
            return ((FlightPreparationBean) this.instance).getTakeOffTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
        public ByteString getTakeOffTimeBytes() {
            return ((FlightPreparationBean) this.instance).getTakeOffTimeBytes();
        }

        public Builder setEndPlace(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setEndPlace(str);
            return this;
        }

        public Builder setEndPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setEndPlaceBytes(byteString);
            return this;
        }

        public Builder setFlightCompanyName(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setFlightCompanyName(str);
            return this;
        }

        public Builder setFlightCompanyNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setFlightCompanyNameBytes(byteString);
            return this;
        }

        public Builder setFlightNumber(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setFlightNumber(str);
            return this;
        }

        public Builder setFlightNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setFlightNumberBytes(byteString);
            return this;
        }

        public Builder setStartPlace(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setStartPlace(str);
            return this;
        }

        public Builder setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setStartPlaceBytes(byteString);
            return this;
        }

        public Builder setTakeOffDate(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setTakeOffDate(str);
            return this;
        }

        public Builder setTakeOffDateBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setTakeOffDateBytes(byteString);
            return this;
        }

        public Builder setTakeOffTime(String str) {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setTakeOffTime(str);
            return this;
        }

        public Builder setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightPreparationBean) this.instance).setTakeOffTimeBytes(byteString);
            return this;
        }

        private Builder() {
            super(FlightPreparationBean.DEFAULT_INSTANCE);
        }
    }

    static {
        FlightPreparationBean flightPreparationBean = new FlightPreparationBean();
        DEFAULT_INSTANCE = flightPreparationBean;
        GeneratedMessageLite.registerDefaultInstance(FlightPreparationBean.class, flightPreparationBean);
    }

    private FlightPreparationBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndPlace() {
        this.endPlace_ = getDefaultInstance().getEndPlace();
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
    public void clearStartPlace() {
        this.startPlace_ = getDefaultInstance().getStartPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffDate() {
        this.takeOffDate_ = getDefaultInstance().getTakeOffDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffTime() {
        this.takeOffTime_ = getDefaultInstance().getTakeOffTime();
    }

    public static FlightPreparationBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FlightPreparationBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightPreparationBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FlightPreparationBean> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setTakeOffDate(String str) {
        str.getClass();
        this.takeOffDate_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffDateBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.takeOffDate_ = byteString.toStringUtf8();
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
                return new FlightPreparationBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ", new Object[]{"takeOffTime_", "takeOffDate_", "flightCompanyName_", "flightNumber_", "startPlace_", "endPlace_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FlightPreparationBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FlightPreparationBean.class) {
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

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getEndPlace() {
        return this.endPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getEndPlaceBytes() {
        return ByteString.copyFromUtf8(this.endPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getFlightCompanyName() {
        return this.flightCompanyName_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getFlightCompanyNameBytes() {
        return ByteString.copyFromUtf8(this.flightCompanyName_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getFlightNumber() {
        return this.flightNumber_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getFlightNumberBytes() {
        return ByteString.copyFromUtf8(this.flightNumber_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getStartPlace() {
        return this.startPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getStartPlaceBytes() {
        return ByteString.copyFromUtf8(this.startPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getTakeOffDate() {
        return this.takeOffDate_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getTakeOffDateBytes() {
        return ByteString.copyFromUtf8(this.takeOffDate_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public String getTakeOffTime() {
        return this.takeOffTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightPreparationBeanOrBuilder
    public ByteString getTakeOffTimeBytes() {
        return ByteString.copyFromUtf8(this.takeOffTime_);
    }

    public static Builder newBuilder(FlightPreparationBean flightPreparationBean) {
        return DEFAULT_INSTANCE.createBuilder(flightPreparationBean);
    }

    public static FlightPreparationBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightPreparationBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FlightPreparationBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FlightPreparationBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FlightPreparationBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlightPreparationBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FlightPreparationBean parseFrom(InputStream inputStream) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightPreparationBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightPreparationBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FlightPreparationBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
