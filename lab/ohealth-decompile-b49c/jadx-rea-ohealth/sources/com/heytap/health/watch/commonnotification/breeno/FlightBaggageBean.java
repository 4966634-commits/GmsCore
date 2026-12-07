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
public final class FlightBaggageBean extends GeneratedMessageLite<FlightBaggageBean, Builder> implements FlightBaggageBeanOrBuilder {
    public static final int BAGGAGECAROUSEL_FIELD_NUMBER = 1;
    private static final FlightBaggageBean DEFAULT_INSTANCE;
    public static final int FLIGHTCOMPANYNAME_FIELD_NUMBER = 2;
    public static final int FLIGHTNUMBER_FIELD_NUMBER = 3;
    private static volatile Parser<FlightBaggageBean> PARSER;
    private String baggageCarousel_ = "";
    private String flightCompanyName_ = "";
    private String flightNumber_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.FlightBaggageBean$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<FlightBaggageBean, Builder> implements FlightBaggageBeanOrBuilder {
        public Builder clearBaggageCarousel() {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).clearBaggageCarousel();
            return this;
        }

        public Builder clearFlightCompanyName() {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).clearFlightCompanyName();
            return this;
        }

        public Builder clearFlightNumber() {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).clearFlightNumber();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public String getBaggageCarousel() {
            return ((FlightBaggageBean) this.instance).getBaggageCarousel();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public ByteString getBaggageCarouselBytes() {
            return ((FlightBaggageBean) this.instance).getBaggageCarouselBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public String getFlightCompanyName() {
            return ((FlightBaggageBean) this.instance).getFlightCompanyName();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public ByteString getFlightCompanyNameBytes() {
            return ((FlightBaggageBean) this.instance).getFlightCompanyNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public String getFlightNumber() {
            return ((FlightBaggageBean) this.instance).getFlightNumber();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
        public ByteString getFlightNumberBytes() {
            return ((FlightBaggageBean) this.instance).getFlightNumberBytes();
        }

        public Builder setBaggageCarousel(String str) {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setBaggageCarousel(str);
            return this;
        }

        public Builder setBaggageCarouselBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setBaggageCarouselBytes(byteString);
            return this;
        }

        public Builder setFlightCompanyName(String str) {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setFlightCompanyName(str);
            return this;
        }

        public Builder setFlightCompanyNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setFlightCompanyNameBytes(byteString);
            return this;
        }

        public Builder setFlightNumber(String str) {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setFlightNumber(str);
            return this;
        }

        public Builder setFlightNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlightBaggageBean) this.instance).setFlightNumberBytes(byteString);
            return this;
        }

        private Builder() {
            super(FlightBaggageBean.DEFAULT_INSTANCE);
        }
    }

    static {
        FlightBaggageBean flightBaggageBean = new FlightBaggageBean();
        DEFAULT_INSTANCE = flightBaggageBean;
        GeneratedMessageLite.registerDefaultInstance(FlightBaggageBean.class, flightBaggageBean);
    }

    private FlightBaggageBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBaggageCarousel() {
        this.baggageCarousel_ = getDefaultInstance().getBaggageCarousel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlightCompanyName() {
        this.flightCompanyName_ = getDefaultInstance().getFlightCompanyName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlightNumber() {
        this.flightNumber_ = getDefaultInstance().getFlightNumber();
    }

    public static FlightBaggageBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FlightBaggageBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightBaggageBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FlightBaggageBean> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaggageCarousel(String str) {
        str.getClass();
        this.baggageCarousel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaggageCarouselBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.baggageCarousel_ = byteString.toStringUtf8();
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FlightBaggageBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"baggageCarousel_", "flightCompanyName_", "flightNumber_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FlightBaggageBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FlightBaggageBean.class) {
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

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public String getBaggageCarousel() {
        return this.baggageCarousel_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public ByteString getBaggageCarouselBytes() {
        return ByteString.copyFromUtf8(this.baggageCarousel_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public String getFlightCompanyName() {
        return this.flightCompanyName_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public ByteString getFlightCompanyNameBytes() {
        return ByteString.copyFromUtf8(this.flightCompanyName_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public String getFlightNumber() {
        return this.flightNumber_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.FlightBaggageBeanOrBuilder
    public ByteString getFlightNumberBytes() {
        return ByteString.copyFromUtf8(this.flightNumber_);
    }

    public static Builder newBuilder(FlightBaggageBean flightBaggageBean) {
        return DEFAULT_INSTANCE.createBuilder(flightBaggageBean);
    }

    public static FlightBaggageBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightBaggageBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FlightBaggageBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FlightBaggageBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FlightBaggageBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlightBaggageBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FlightBaggageBean parseFrom(InputStream inputStream) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlightBaggageBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlightBaggageBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FlightBaggageBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlightBaggageBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
