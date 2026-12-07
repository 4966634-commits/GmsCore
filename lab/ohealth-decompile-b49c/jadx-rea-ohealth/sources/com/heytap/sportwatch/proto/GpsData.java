package com.heytap.sportwatch.proto;

import androidx.camera.video.AudioStats;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class GpsData {

    /* renamed from: com.heytap.sportwatch.proto.GpsData$1, reason: invalid class name */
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

    public static final class GpsConfig extends GeneratedMessageLite<GpsConfig, Builder> implements GpsConfigOrBuilder {
        public static final int CRITERIA_FIELD_NUMBER = 1;
        private static final GpsConfig DEFAULT_INSTANCE;
        public static final int DISTANCE_THRESHOLD_FIELD_NUMBER = 7;
        public static final int GROUP_SEND_COUNT_FIELD_NUMBER = 5;
        public static final int GROUP_SEND_INTERVAL_FIELD_NUMBER = 6;
        public static final int INFO_BITMAP_FIELD_NUMBER = 3;
        private static volatile Parser<GpsConfig> PARSER = null;
        public static final int PROVIDER_FIELD_NUMBER = 2;
        public static final int SAMPLE_INTERVAL_FIELD_NUMBER = 8;
        public static final int SEND_TYPE_FIELD_NUMBER = 4;
        public static final int SESSION_ID_FIELD_NUMBER = 9;
        public static final int SUPPORT_OPTIMIZE_FIELD_NUMBER = 10;
        private int criteria_;
        private int distanceThreshold_;
        private int groupSendCount_;
        private int groupSendInterval_;
        private int infoBitmap_;
        private int provider_;
        private int sampleInterval_;
        private int sendType_;
        private String sessionId_ = "";
        private int supportOptimize_;

        public static final class Builder extends GeneratedMessageLite.Builder<GpsConfig, Builder> implements GpsConfigOrBuilder {
            public Builder clearCriteria() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearCriteria();
                return this;
            }

            public Builder clearDistanceThreshold() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearDistanceThreshold();
                return this;
            }

            public Builder clearGroupSendCount() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearGroupSendCount();
                return this;
            }

            public Builder clearGroupSendInterval() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearGroupSendInterval();
                return this;
            }

            public Builder clearInfoBitmap() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearInfoBitmap();
                return this;
            }

            public Builder clearProvider() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearProvider();
                return this;
            }

            public Builder clearSampleInterval() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearSampleInterval();
                return this;
            }

            public Builder clearSendType() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearSendType();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearSessionId();
                return this;
            }

            public Builder clearSupportOptimize() {
                copyOnWrite();
                ((GpsConfig) this.instance).clearSupportOptimize();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getCriteria() {
                return ((GpsConfig) this.instance).getCriteria();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getDistanceThreshold() {
                return ((GpsConfig) this.instance).getDistanceThreshold();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getGroupSendCount() {
                return ((GpsConfig) this.instance).getGroupSendCount();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getGroupSendInterval() {
                return ((GpsConfig) this.instance).getGroupSendInterval();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getInfoBitmap() {
                return ((GpsConfig) this.instance).getInfoBitmap();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getProvider() {
                return ((GpsConfig) this.instance).getProvider();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getSampleInterval() {
                return ((GpsConfig) this.instance).getSampleInterval();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getSendType() {
                return ((GpsConfig) this.instance).getSendType();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public String getSessionId() {
                return ((GpsConfig) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public ByteString getSessionIdBytes() {
                return ((GpsConfig) this.instance).getSessionIdBytes();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
            public int getSupportOptimize() {
                return ((GpsConfig) this.instance).getSupportOptimize();
            }

            public Builder setCriteria(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setCriteria(i);
                return this;
            }

            public Builder setDistanceThreshold(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setDistanceThreshold(i);
                return this;
            }

            public Builder setGroupSendCount(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setGroupSendCount(i);
                return this;
            }

            public Builder setGroupSendInterval(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setGroupSendInterval(i);
                return this;
            }

            public Builder setInfoBitmap(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setInfoBitmap(i);
                return this;
            }

            public Builder setProvider(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setProvider(i);
                return this;
            }

            public Builder setSampleInterval(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setSampleInterval(i);
                return this;
            }

            public Builder setSendType(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setSendType(i);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((GpsConfig) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((GpsConfig) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            public Builder setSupportOptimize(int i) {
                copyOnWrite();
                ((GpsConfig) this.instance).setSupportOptimize(i);
                return this;
            }

            private Builder() {
                super(GpsConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            GpsConfig gpsConfig = new GpsConfig();
            DEFAULT_INSTANCE = gpsConfig;
            GeneratedMessageLite.registerDefaultInstance(GpsConfig.class, gpsConfig);
        }

        private GpsConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCriteria() {
            this.criteria_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDistanceThreshold() {
            this.distanceThreshold_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGroupSendCount() {
            this.groupSendCount_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGroupSendInterval() {
            this.groupSendInterval_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfoBitmap() {
            this.infoBitmap_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProvider() {
            this.provider_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSampleInterval() {
            this.sampleInterval_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSendType() {
            this.sendType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSupportOptimize() {
            this.supportOptimize_ = 0;
        }

        public static GpsConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GpsConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GpsConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCriteria(int i) {
            this.criteria_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistanceThreshold(int i) {
            this.distanceThreshold_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGroupSendCount(int i) {
            this.groupSendCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGroupSendInterval(int i) {
            this.groupSendInterval_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfoBitmap(int i) {
            this.infoBitmap_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProvider(int i) {
            this.provider_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSampleInterval(int i) {
            this.sampleInterval_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSendType(int i) {
            this.sendType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSupportOptimize(int i) {
            this.supportOptimize_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GpsConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\n\n\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b\tȈ\n\u000b", new Object[]{"criteria_", "provider_", "infoBitmap_", "sendType_", "groupSendCount_", "groupSendInterval_", "distanceThreshold_", "sampleInterval_", "sessionId_", "supportOptimize_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GpsConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GpsConfig.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getCriteria() {
            return this.criteria_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getDistanceThreshold() {
            return this.distanceThreshold_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getGroupSendCount() {
            return this.groupSendCount_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getGroupSendInterval() {
            return this.groupSendInterval_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getInfoBitmap() {
            return this.infoBitmap_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getProvider() {
            return this.provider_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getSampleInterval() {
            return this.sampleInterval_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getSendType() {
            return this.sendType_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsConfigOrBuilder
        public int getSupportOptimize() {
            return this.supportOptimize_;
        }

        public static Builder newBuilder(GpsConfig gpsConfig) {
            return DEFAULT_INSTANCE.createBuilder(gpsConfig);
        }

        public static GpsConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GpsConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GpsConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GpsConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GpsConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GpsConfig parseFrom(InputStream inputStream) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GpsConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GpsConfigOrBuilder extends MessageLiteOrBuilder {
        int getCriteria();

        int getDistanceThreshold();

        int getGroupSendCount();

        int getGroupSendInterval();

        int getInfoBitmap();

        int getProvider();

        int getSampleInterval();

        int getSendType();

        String getSessionId();

        ByteString getSessionIdBytes();

        int getSupportOptimize();
    }

    public static final class GpsReq extends GeneratedMessageLite<GpsReq, Builder> implements GpsReqOrBuilder {
        private static final GpsReq DEFAULT_INSTANCE;
        private static volatile Parser<GpsReq> PARSER = null;
        public static final int PROVIDER_FIELD_NUMBER = 2;
        public static final int REQTYPE_FIELD_NUMBER = 1;
        private int provider_;
        private int reqType_;

        public static final class Builder extends GeneratedMessageLite.Builder<GpsReq, Builder> implements GpsReqOrBuilder {
            public Builder clearProvider() {
                copyOnWrite();
                ((GpsReq) this.instance).clearProvider();
                return this;
            }

            public Builder clearReqType() {
                copyOnWrite();
                ((GpsReq) this.instance).clearReqType();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsReqOrBuilder
            public int getProvider() {
                return ((GpsReq) this.instance).getProvider();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsReqOrBuilder
            public int getReqType() {
                return ((GpsReq) this.instance).getReqType();
            }

            public Builder setProvider(int i) {
                copyOnWrite();
                ((GpsReq) this.instance).setProvider(i);
                return this;
            }

            public Builder setReqType(int i) {
                copyOnWrite();
                ((GpsReq) this.instance).setReqType(i);
                return this;
            }

            private Builder() {
                super(GpsReq.DEFAULT_INSTANCE);
            }
        }

        static {
            GpsReq gpsReq = new GpsReq();
            DEFAULT_INSTANCE = gpsReq;
            GeneratedMessageLite.registerDefaultInstance(GpsReq.class, gpsReq);
        }

        private GpsReq() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProvider() {
            this.provider_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReqType() {
            this.reqType_ = 0;
        }

        public static GpsReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GpsReq parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsReq parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GpsReq> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProvider(int i) {
            this.provider_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReqType(int i) {
            this.reqType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GpsReq();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"reqType_", "provider_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GpsReq> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GpsReq.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.GpsReqOrBuilder
        public int getProvider() {
            return this.provider_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsReqOrBuilder
        public int getReqType() {
            return this.reqType_;
        }

        public static Builder newBuilder(GpsReq gpsReq) {
            return DEFAULT_INSTANCE.createBuilder(gpsReq);
        }

        public static GpsReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GpsReq parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GpsReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GpsReq parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GpsReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GpsReq parseFrom(InputStream inputStream) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsReq parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GpsReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsReq) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GpsReqOrBuilder extends MessageLiteOrBuilder {
        int getProvider();

        int getReqType();
    }

    public static final class GpsResultCode extends GeneratedMessageLite<GpsResultCode, Builder> implements GpsResultCodeOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final GpsResultCode DEFAULT_INSTANCE;
        private static volatile Parser<GpsResultCode> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 2;
        public static final int SUPPORT_BACKGROUND_LOCATION_FIELD_NUMBER = 3;
        private int code_;
        private String sessionId_ = "";
        private int supportBackgroundLocation_;

        public static final class Builder extends GeneratedMessageLite.Builder<GpsResultCode, Builder> implements GpsResultCodeOrBuilder {
            public Builder clearCode() {
                copyOnWrite();
                ((GpsResultCode) this.instance).clearCode();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((GpsResultCode) this.instance).clearSessionId();
                return this;
            }

            public Builder clearSupportBackgroundLocation() {
                copyOnWrite();
                ((GpsResultCode) this.instance).clearSupportBackgroundLocation();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
            public int getCode() {
                return ((GpsResultCode) this.instance).getCode();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
            public String getSessionId() {
                return ((GpsResultCode) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
            public ByteString getSessionIdBytes() {
                return ((GpsResultCode) this.instance).getSessionIdBytes();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
            public int getSupportBackgroundLocation() {
                return ((GpsResultCode) this.instance).getSupportBackgroundLocation();
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((GpsResultCode) this.instance).setCode(i);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((GpsResultCode) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((GpsResultCode) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            public Builder setSupportBackgroundLocation(int i) {
                copyOnWrite();
                ((GpsResultCode) this.instance).setSupportBackgroundLocation(i);
                return this;
            }

            private Builder() {
                super(GpsResultCode.DEFAULT_INSTANCE);
            }
        }

        static {
            GpsResultCode gpsResultCode = new GpsResultCode();
            DEFAULT_INSTANCE = gpsResultCode;
            GeneratedMessageLite.registerDefaultInstance(GpsResultCode.class, gpsResultCode);
        }

        private GpsResultCode() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSupportBackgroundLocation() {
            this.supportBackgroundLocation_ = 0;
        }

        public static GpsResultCode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GpsResultCode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsResultCode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GpsResultCode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSupportBackgroundLocation(int i) {
            this.supportBackgroundLocation_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GpsResultCode();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u0004", new Object[]{"code_", "sessionId_", "supportBackgroundLocation_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GpsResultCode> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GpsResultCode.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsResultCodeOrBuilder
        public int getSupportBackgroundLocation() {
            return this.supportBackgroundLocation_;
        }

        public static Builder newBuilder(GpsResultCode gpsResultCode) {
            return DEFAULT_INSTANCE.createBuilder(gpsResultCode);
        }

        public static GpsResultCode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsResultCode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GpsResultCode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GpsResultCode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GpsResultCode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GpsResultCode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GpsResultCode parseFrom(InputStream inputStream) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsResultCode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsResultCode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GpsResultCode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsResultCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GpsResultCodeOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        String getSessionId();

        ByteString getSessionIdBytes();

        int getSupportBackgroundLocation();
    }

    public static final class GpsRsp extends GeneratedMessageLite<GpsRsp, Builder> implements GpsRspOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final GpsRsp DEFAULT_INSTANCE;
        public static final int LOCATIONS_FIELD_NUMBER = 2;
        private static volatile Parser<GpsRsp> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 3;
        private int code_;
        private Internal.ProtobufList<Location> locations_ = GeneratedMessageLite.emptyProtobufList();
        private String sessionId_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<GpsRsp, Builder> implements GpsRspOrBuilder {
            public Builder addAllLocations(Iterable<? extends Location> iterable) {
                copyOnWrite();
                ((GpsRsp) this.instance).addAllLocations(iterable);
                return this;
            }

            public Builder addLocations(Location location) {
                copyOnWrite();
                ((GpsRsp) this.instance).addLocations(location);
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((GpsRsp) this.instance).clearCode();
                return this;
            }

            public Builder clearLocations() {
                copyOnWrite();
                ((GpsRsp) this.instance).clearLocations();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((GpsRsp) this.instance).clearSessionId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public int getCode() {
                return ((GpsRsp) this.instance).getCode();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public Location getLocations(int i) {
                return ((GpsRsp) this.instance).getLocations(i);
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public int getLocationsCount() {
                return ((GpsRsp) this.instance).getLocationsCount();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public List<Location> getLocationsList() {
                return Collections.unmodifiableList(((GpsRsp) this.instance).getLocationsList());
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public String getSessionId() {
                return ((GpsRsp) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
            public ByteString getSessionIdBytes() {
                return ((GpsRsp) this.instance).getSessionIdBytes();
            }

            public Builder removeLocations(int i) {
                copyOnWrite();
                ((GpsRsp) this.instance).removeLocations(i);
                return this;
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((GpsRsp) this.instance).setCode(i);
                return this;
            }

            public Builder setLocations(int i, Location location) {
                copyOnWrite();
                ((GpsRsp) this.instance).setLocations(i, location);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((GpsRsp) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((GpsRsp) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            private Builder() {
                super(GpsRsp.DEFAULT_INSTANCE);
            }

            public Builder addLocations(int i, Location location) {
                copyOnWrite();
                ((GpsRsp) this.instance).addLocations(i, location);
                return this;
            }

            public Builder setLocations(int i, Location.Builder builder) {
                copyOnWrite();
                ((GpsRsp) this.instance).setLocations(i, builder.build());
                return this;
            }

            public Builder addLocations(Location.Builder builder) {
                copyOnWrite();
                ((GpsRsp) this.instance).addLocations(builder.build());
                return this;
            }

            public Builder addLocations(int i, Location.Builder builder) {
                copyOnWrite();
                ((GpsRsp) this.instance).addLocations(i, builder.build());
                return this;
            }
        }

        static {
            GpsRsp gpsRsp = new GpsRsp();
            DEFAULT_INSTANCE = gpsRsp;
            GeneratedMessageLite.registerDefaultInstance(GpsRsp.class, gpsRsp);
        }

        private GpsRsp() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLocations(Iterable<? extends Location> iterable) {
            ensureLocationsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.locations_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocations(Location location) {
            location.getClass();
            ensureLocationsIsMutable();
            this.locations_.add(location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocations() {
            this.locations_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void ensureLocationsIsMutable() {
            Internal.ProtobufList<Location> protobufList = this.locations_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.locations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static GpsRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GpsRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GpsRsp> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeLocations(int i) {
            ensureLocationsIsMutable();
            this.locations_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocations(int i, Location location) {
            location.getClass();
            ensureLocationsIsMutable();
            this.locations_.set(i, location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GpsRsp();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u001b\u0003Ȉ", new Object[]{"code_", "locations_", Location.class, "sessionId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GpsRsp> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GpsRsp.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public Location getLocations(int i) {
            return this.locations_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public int getLocationsCount() {
            return this.locations_.size();
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public List<Location> getLocationsList() {
            return this.locations_;
        }

        public LocationOrBuilder getLocationsOrBuilder(int i) {
            return this.locations_.get(i);
        }

        public List<? extends LocationOrBuilder> getLocationsOrBuilderList() {
            return this.locations_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsRspOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        public static Builder newBuilder(GpsRsp gpsRsp) {
            return DEFAULT_INSTANCE.createBuilder(gpsRsp);
        }

        public static GpsRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GpsRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocations(int i, Location location) {
            location.getClass();
            ensureLocationsIsMutable();
            this.locations_.add(i, location);
        }

        public static GpsRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GpsRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GpsRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GpsRsp parseFrom(InputStream inputStream) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GpsRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GpsRspOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        Location getLocations(int i);

        int getLocationsCount();

        List<Location> getLocationsList();

        String getSessionId();

        ByteString getSessionIdBytes();
    }

    public static final class GpsSwitch extends GeneratedMessageLite<GpsSwitch, Builder> implements GpsSwitchOrBuilder {
        private static final GpsSwitch DEFAULT_INSTANCE;
        public static final int GPS_ENABLE_FIELD_NUMBER = 1;
        private static volatile Parser<GpsSwitch> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 3;
        public static final int TIMEOUT_FIELD_NUMBER = 2;
        private int gpsEnable_;
        private String sessionId_ = "";
        private int timeout_;

        public static final class Builder extends GeneratedMessageLite.Builder<GpsSwitch, Builder> implements GpsSwitchOrBuilder {
            public Builder clearGpsEnable() {
                copyOnWrite();
                ((GpsSwitch) this.instance).clearGpsEnable();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((GpsSwitch) this.instance).clearSessionId();
                return this;
            }

            public Builder clearTimeout() {
                copyOnWrite();
                ((GpsSwitch) this.instance).clearTimeout();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
            public int getGpsEnable() {
                return ((GpsSwitch) this.instance).getGpsEnable();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
            public String getSessionId() {
                return ((GpsSwitch) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
            public ByteString getSessionIdBytes() {
                return ((GpsSwitch) this.instance).getSessionIdBytes();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
            public int getTimeout() {
                return ((GpsSwitch) this.instance).getTimeout();
            }

            public Builder setGpsEnable(int i) {
                copyOnWrite();
                ((GpsSwitch) this.instance).setGpsEnable(i);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((GpsSwitch) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((GpsSwitch) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            public Builder setTimeout(int i) {
                copyOnWrite();
                ((GpsSwitch) this.instance).setTimeout(i);
                return this;
            }

            private Builder() {
                super(GpsSwitch.DEFAULT_INSTANCE);
            }
        }

        static {
            GpsSwitch gpsSwitch = new GpsSwitch();
            DEFAULT_INSTANCE = gpsSwitch;
            GeneratedMessageLite.registerDefaultInstance(GpsSwitch.class, gpsSwitch);
        }

        private GpsSwitch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGpsEnable() {
            this.gpsEnable_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimeout() {
            this.timeout_ = 0;
        }

        public static GpsSwitch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GpsSwitch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsSwitch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GpsSwitch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGpsEnable(int i) {
            this.gpsEnable_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeout(int i) {
            this.timeout_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GpsSwitch();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ", new Object[]{"gpsEnable_", "timeout_", "sessionId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GpsSwitch> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GpsSwitch.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
        public int getGpsEnable() {
            return this.gpsEnable_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.GpsSwitchOrBuilder
        public int getTimeout() {
            return this.timeout_;
        }

        public static Builder newBuilder(GpsSwitch gpsSwitch) {
            return DEFAULT_INSTANCE.createBuilder(gpsSwitch);
        }

        public static GpsSwitch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsSwitch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GpsSwitch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GpsSwitch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GpsSwitch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GpsSwitch parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GpsSwitch parseFrom(InputStream inputStream) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GpsSwitch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GpsSwitch parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GpsSwitch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GpsSwitch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GpsSwitchOrBuilder extends MessageLiteOrBuilder {
        int getGpsEnable();

        String getSessionId();

        ByteString getSessionIdBytes();

        int getTimeout();
    }

    public static final class LcaDetail extends GeneratedMessageLite<LcaDetail, Builder> implements LcaDetailOrBuilder {
        public static final int ACCURACY_FIELD_NUMBER = 4;
        public static final int ALTITUDE_FIELD_NUMBER = 6;
        public static final int BEARING_FIELD_NUMBER = 8;
        private static final LcaDetail DEFAULT_INSTANCE;
        public static final int DISTANCE_FIELD_NUMBER = 7;
        public static final int LATITUDE_FIELD_NUMBER = 2;
        public static final int LONGITUDE_FIELD_NUMBER = 3;
        private static volatile Parser<LcaDetail> PARSER = null;
        public static final int SPEED_FIELD_NUMBER = 5;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private int accuracy_;
        private int altitude_;
        private float bearing_;
        private double distance_;
        private double latitude_;
        private double longitude_;
        private double speed_;
        private int timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<LcaDetail, Builder> implements LcaDetailOrBuilder {
            public Builder clearAccuracy() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearAccuracy();
                return this;
            }

            public Builder clearAltitude() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearAltitude();
                return this;
            }

            public Builder clearBearing() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearBearing();
                return this;
            }

            public Builder clearDistance() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearDistance();
                return this;
            }

            public Builder clearLatitude() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearLatitude();
                return this;
            }

            public Builder clearLongitude() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearLongitude();
                return this;
            }

            public Builder clearSpeed() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearSpeed();
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                ((LcaDetail) this.instance).clearTimestamp();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public int getAccuracy() {
                return ((LcaDetail) this.instance).getAccuracy();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public int getAltitude() {
                return ((LcaDetail) this.instance).getAltitude();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public float getBearing() {
                return ((LcaDetail) this.instance).getBearing();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public double getDistance() {
                return ((LcaDetail) this.instance).getDistance();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public double getLatitude() {
                return ((LcaDetail) this.instance).getLatitude();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public double getLongitude() {
                return ((LcaDetail) this.instance).getLongitude();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public double getSpeed() {
                return ((LcaDetail) this.instance).getSpeed();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
            public int getTimestamp() {
                return ((LcaDetail) this.instance).getTimestamp();
            }

            public Builder setAccuracy(int i) {
                copyOnWrite();
                ((LcaDetail) this.instance).setAccuracy(i);
                return this;
            }

            public Builder setAltitude(int i) {
                copyOnWrite();
                ((LcaDetail) this.instance).setAltitude(i);
                return this;
            }

            public Builder setBearing(float f) {
                copyOnWrite();
                ((LcaDetail) this.instance).setBearing(f);
                return this;
            }

            public Builder setDistance(double d) {
                copyOnWrite();
                ((LcaDetail) this.instance).setDistance(d);
                return this;
            }

            public Builder setLatitude(double d) {
                copyOnWrite();
                ((LcaDetail) this.instance).setLatitude(d);
                return this;
            }

            public Builder setLongitude(double d) {
                copyOnWrite();
                ((LcaDetail) this.instance).setLongitude(d);
                return this;
            }

            public Builder setSpeed(double d) {
                copyOnWrite();
                ((LcaDetail) this.instance).setSpeed(d);
                return this;
            }

            public Builder setTimestamp(int i) {
                copyOnWrite();
                ((LcaDetail) this.instance).setTimestamp(i);
                return this;
            }

            private Builder() {
                super(LcaDetail.DEFAULT_INSTANCE);
            }
        }

        static {
            LcaDetail lcaDetail = new LcaDetail();
            DEFAULT_INSTANCE = lcaDetail;
            GeneratedMessageLite.registerDefaultInstance(LcaDetail.class, lcaDetail);
        }

        private LcaDetail() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccuracy() {
            this.accuracy_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAltitude() {
            this.altitude_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBearing() {
            this.bearing_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDistance() {
            this.distance_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLatitude() {
            this.latitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLongitude() {
            this.longitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSpeed() {
            this.speed_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = 0;
        }

        public static LcaDetail getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LcaDetail parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LcaDetail parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LcaDetail> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccuracy(int i) {
            this.accuracy_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAltitude(int i) {
            this.altitude_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBearing(float f) {
            this.bearing_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistance(double d) {
            this.distance_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLatitude(double d) {
            this.latitude_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLongitude(double d) {
            this.longitude_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpeed(double d) {
            this.speed_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimestamp(int i) {
            this.timestamp_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LcaDetail();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002\u0000\u0003\u0000\u0004\u000b\u0005\u0000\u0006\u000b\u0007\u0000\b\u0001", new Object[]{"timestamp_", "latitude_", "longitude_", "accuracy_", "speed_", "altitude_", "distance_", "bearing_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LcaDetail> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LcaDetail.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public int getAccuracy() {
            return this.accuracy_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public int getAltitude() {
            return this.altitude_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public float getBearing() {
            return this.bearing_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public double getDistance() {
            return this.distance_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public double getSpeed() {
            return this.speed_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LcaDetailOrBuilder
        public int getTimestamp() {
            return this.timestamp_;
        }

        public static Builder newBuilder(LcaDetail lcaDetail) {
            return DEFAULT_INSTANCE.createBuilder(lcaDetail);
        }

        public static LcaDetail parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LcaDetail parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LcaDetail parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LcaDetail parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LcaDetail parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LcaDetail parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LcaDetail parseFrom(InputStream inputStream) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LcaDetail parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LcaDetail parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LcaDetail parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LcaDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LcaDetailOrBuilder extends MessageLiteOrBuilder {
        int getAccuracy();

        int getAltitude();

        float getBearing();

        double getDistance();

        double getLatitude();

        double getLongitude();

        double getSpeed();

        int getTimestamp();
    }

    public static final class Location extends GeneratedMessageLite<Location, Builder> implements LocationOrBuilder {
        public static final int ACCURACY_FIELD_NUMBER = 5;
        private static final Location DEFAULT_INSTANCE;
        public static final int DISTANCE_FIELD_NUMBER = 7;
        public static final int LATITUDE_FIELD_NUMBER = 2;
        public static final int LONGITUDE_FIELD_NUMBER = 3;
        private static volatile Parser<Location> PARSER = null;
        public static final int SPEED_FIELD_NUMBER = 6;
        public static final int STATE_FIELD_NUMBER = 4;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private int accuracy_;
        private int distance_;
        private double latitude_;
        private double longitude_;
        private int speed_;
        private int state_;
        private int timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<Location, Builder> implements LocationOrBuilder {
            public Builder clearAccuracy() {
                copyOnWrite();
                ((Location) this.instance).clearAccuracy();
                return this;
            }

            public Builder clearDistance() {
                copyOnWrite();
                ((Location) this.instance).clearDistance();
                return this;
            }

            public Builder clearLatitude() {
                copyOnWrite();
                ((Location) this.instance).clearLatitude();
                return this;
            }

            public Builder clearLongitude() {
                copyOnWrite();
                ((Location) this.instance).clearLongitude();
                return this;
            }

            public Builder clearSpeed() {
                copyOnWrite();
                ((Location) this.instance).clearSpeed();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((Location) this.instance).clearState();
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                ((Location) this.instance).clearTimestamp();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public int getAccuracy() {
                return ((Location) this.instance).getAccuracy();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public int getDistance() {
                return ((Location) this.instance).getDistance();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public double getLatitude() {
                return ((Location) this.instance).getLatitude();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public double getLongitude() {
                return ((Location) this.instance).getLongitude();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public int getSpeed() {
                return ((Location) this.instance).getSpeed();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public int getState() {
                return ((Location) this.instance).getState();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
            public int getTimestamp() {
                return ((Location) this.instance).getTimestamp();
            }

            public Builder setAccuracy(int i) {
                copyOnWrite();
                ((Location) this.instance).setAccuracy(i);
                return this;
            }

            public Builder setDistance(int i) {
                copyOnWrite();
                ((Location) this.instance).setDistance(i);
                return this;
            }

            public Builder setLatitude(double d) {
                copyOnWrite();
                ((Location) this.instance).setLatitude(d);
                return this;
            }

            public Builder setLongitude(double d) {
                copyOnWrite();
                ((Location) this.instance).setLongitude(d);
                return this;
            }

            public Builder setSpeed(int i) {
                copyOnWrite();
                ((Location) this.instance).setSpeed(i);
                return this;
            }

            public Builder setState(int i) {
                copyOnWrite();
                ((Location) this.instance).setState(i);
                return this;
            }

            public Builder setTimestamp(int i) {
                copyOnWrite();
                ((Location) this.instance).setTimestamp(i);
                return this;
            }

            private Builder() {
                super(Location.DEFAULT_INSTANCE);
            }
        }

        static {
            Location location = new Location();
            DEFAULT_INSTANCE = location;
            GeneratedMessageLite.registerDefaultInstance(Location.class, location);
        }

        private Location() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccuracy() {
            this.accuracy_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDistance() {
            this.distance_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLatitude() {
            this.latitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLongitude() {
            this.longitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSpeed() {
            this.speed_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = 0;
        }

        public static Location getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Location parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Location parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Location> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccuracy(int i) {
            this.accuracy_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistance(int i) {
            this.distance_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLatitude(double d) {
            this.latitude_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLongitude(double d) {
            this.longitude_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpeed(int i) {
            this.speed_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(int i) {
            this.state_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimestamp(int i) {
            this.timestamp_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new Location();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002\u0000\u0003\u0000\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b", new Object[]{"timestamp_", "latitude_", "longitude_", "state_", "accuracy_", "speed_", "distance_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Location> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Location.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public int getAccuracy() {
            return this.accuracy_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public int getDistance() {
            return this.distance_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public int getSpeed() {
            return this.speed_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public int getState() {
            return this.state_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationOrBuilder
        public int getTimestamp() {
            return this.timestamp_;
        }

        public static Builder newBuilder(Location location) {
            return DEFAULT_INSTANCE.createBuilder(location);
        }

        public static Location parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Location) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Location parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Location parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Location parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Location parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Location parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Location parseFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Location parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Location parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Location parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LocationOrBuilder extends MessageLiteOrBuilder {
        int getAccuracy();

        int getDistance();

        double getLatitude();

        double getLongitude();

        int getSpeed();

        int getState();

        int getTimestamp();
    }

    public static final class LocationRsp extends GeneratedMessageLite<LocationRsp, Builder> implements LocationRspOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final LocationRsp DEFAULT_INSTANCE;
        public static final int LOCATIONS_FIELD_NUMBER = 2;
        private static volatile Parser<LocationRsp> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 3;
        private int code_;
        private Internal.ProtobufList<LcaDetail> locations_ = GeneratedMessageLite.emptyProtobufList();
        private String sessionId_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<LocationRsp, Builder> implements LocationRspOrBuilder {
            public Builder addAllLocations(Iterable<? extends LcaDetail> iterable) {
                copyOnWrite();
                ((LocationRsp) this.instance).addAllLocations(iterable);
                return this;
            }

            public Builder addLocations(LcaDetail lcaDetail) {
                copyOnWrite();
                ((LocationRsp) this.instance).addLocations(lcaDetail);
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((LocationRsp) this.instance).clearCode();
                return this;
            }

            public Builder clearLocations() {
                copyOnWrite();
                ((LocationRsp) this.instance).clearLocations();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((LocationRsp) this.instance).clearSessionId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public int getCode() {
                return ((LocationRsp) this.instance).getCode();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public LcaDetail getLocations(int i) {
                return ((LocationRsp) this.instance).getLocations(i);
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public int getLocationsCount() {
                return ((LocationRsp) this.instance).getLocationsCount();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public List<LcaDetail> getLocationsList() {
                return Collections.unmodifiableList(((LocationRsp) this.instance).getLocationsList());
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public String getSessionId() {
                return ((LocationRsp) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
            public ByteString getSessionIdBytes() {
                return ((LocationRsp) this.instance).getSessionIdBytes();
            }

            public Builder removeLocations(int i) {
                copyOnWrite();
                ((LocationRsp) this.instance).removeLocations(i);
                return this;
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((LocationRsp) this.instance).setCode(i);
                return this;
            }

            public Builder setLocations(int i, LcaDetail lcaDetail) {
                copyOnWrite();
                ((LocationRsp) this.instance).setLocations(i, lcaDetail);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((LocationRsp) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocationRsp) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            private Builder() {
                super(LocationRsp.DEFAULT_INSTANCE);
            }

            public Builder addLocations(int i, LcaDetail lcaDetail) {
                copyOnWrite();
                ((LocationRsp) this.instance).addLocations(i, lcaDetail);
                return this;
            }

            public Builder setLocations(int i, LcaDetail.Builder builder) {
                copyOnWrite();
                ((LocationRsp) this.instance).setLocations(i, builder.build());
                return this;
            }

            public Builder addLocations(LcaDetail.Builder builder) {
                copyOnWrite();
                ((LocationRsp) this.instance).addLocations(builder.build());
                return this;
            }

            public Builder addLocations(int i, LcaDetail.Builder builder) {
                copyOnWrite();
                ((LocationRsp) this.instance).addLocations(i, builder.build());
                return this;
            }
        }

        static {
            LocationRsp locationRsp = new LocationRsp();
            DEFAULT_INSTANCE = locationRsp;
            GeneratedMessageLite.registerDefaultInstance(LocationRsp.class, locationRsp);
        }

        private LocationRsp() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLocations(Iterable<? extends LcaDetail> iterable) {
            ensureLocationsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.locations_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocations(LcaDetail lcaDetail) {
            lcaDetail.getClass();
            ensureLocationsIsMutable();
            this.locations_.add(lcaDetail);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocations() {
            this.locations_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void ensureLocationsIsMutable() {
            Internal.ProtobufList<LcaDetail> protobufList = this.locations_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.locations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static LocationRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LocationRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocationRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LocationRsp> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeLocations(int i) {
            ensureLocationsIsMutable();
            this.locations_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocations(int i, LcaDetail lcaDetail) {
            lcaDetail.getClass();
            ensureLocationsIsMutable();
            this.locations_.set(i, lcaDetail);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LocationRsp();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u001b\u0003Ȉ", new Object[]{"code_", "locations_", LcaDetail.class, "sessionId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LocationRsp> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LocationRsp.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public LcaDetail getLocations(int i) {
            return this.locations_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public int getLocationsCount() {
            return this.locations_.size();
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public List<LcaDetail> getLocationsList() {
            return this.locations_;
        }

        public LcaDetailOrBuilder getLocationsOrBuilder(int i) {
            return this.locations_.get(i);
        }

        public List<? extends LcaDetailOrBuilder> getLocationsOrBuilderList() {
            return this.locations_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.LocationRspOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        public static Builder newBuilder(LocationRsp locationRsp) {
            return DEFAULT_INSTANCE.createBuilder(locationRsp);
        }

        public static LocationRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocationRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LocationRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocations(int i, LcaDetail lcaDetail) {
            lcaDetail.getClass();
            ensureLocationsIsMutable();
            this.locations_.add(i, lcaDetail);
        }

        public static LocationRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LocationRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LocationRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LocationRsp parseFrom(InputStream inputStream) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocationRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocationRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LocationRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LocationRspOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        LcaDetail getLocations(int i);

        int getLocationsCount();

        List<LcaDetail> getLocationsList();

        String getSessionId();

        ByteString getSessionIdBytes();
    }

    public static final class NmeaData extends GeneratedMessageLite<NmeaData, Builder> implements NmeaDataOrBuilder {
        private static final NmeaData DEFAULT_INSTANCE;
        public static final int MESSAGE_FIELD_NUMBER = 2;
        private static volatile Parser<NmeaData> PARSER = null;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private String message_ = "";
        private int timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<NmeaData, Builder> implements NmeaDataOrBuilder {
            public Builder clearMessage() {
                copyOnWrite();
                ((NmeaData) this.instance).clearMessage();
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                ((NmeaData) this.instance).clearTimestamp();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
            public String getMessage() {
                return ((NmeaData) this.instance).getMessage();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
            public ByteString getMessageBytes() {
                return ((NmeaData) this.instance).getMessageBytes();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
            public int getTimestamp() {
                return ((NmeaData) this.instance).getTimestamp();
            }

            public Builder setMessage(String str) {
                copyOnWrite();
                ((NmeaData) this.instance).setMessage(str);
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((NmeaData) this.instance).setMessageBytes(byteString);
                return this;
            }

            public Builder setTimestamp(int i) {
                copyOnWrite();
                ((NmeaData) this.instance).setTimestamp(i);
                return this;
            }

            private Builder() {
                super(NmeaData.DEFAULT_INSTANCE);
            }
        }

        static {
            NmeaData nmeaData = new NmeaData();
            DEFAULT_INSTANCE = nmeaData;
            GeneratedMessageLite.registerDefaultInstance(NmeaData.class, nmeaData);
        }

        private NmeaData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = 0;
        }

        public static NmeaData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static NmeaData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NmeaData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<NmeaData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.message_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimestamp(int i) {
            this.timestamp_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new NmeaData();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"timestamp_", "message_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NmeaData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NmeaData.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8(this.message_);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaDataOrBuilder
        public int getTimestamp() {
            return this.timestamp_;
        }

        public static Builder newBuilder(NmeaData nmeaData) {
            return DEFAULT_INSTANCE.createBuilder(nmeaData);
        }

        public static NmeaData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NmeaData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NmeaData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static NmeaData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NmeaData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NmeaData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NmeaData parseFrom(InputStream inputStream) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NmeaData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NmeaData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NmeaData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface NmeaDataOrBuilder extends MessageLiteOrBuilder {
        String getMessage();

        ByteString getMessageBytes();

        int getTimestamp();
    }

    public static final class NmeaRsp extends GeneratedMessageLite<NmeaRsp, Builder> implements NmeaRspOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        public static final int DATA_FIELD_NUMBER = 3;
        private static final NmeaRsp DEFAULT_INSTANCE;
        private static volatile Parser<NmeaRsp> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 2;
        private int code_;
        private String sessionId_ = "";
        private Internal.ProtobufList<NmeaData> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<NmeaRsp, Builder> implements NmeaRspOrBuilder {
            public Builder addAllData(Iterable<? extends NmeaData> iterable) {
                copyOnWrite();
                ((NmeaRsp) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(NmeaData nmeaData) {
                copyOnWrite();
                ((NmeaRsp) this.instance).addData(nmeaData);
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((NmeaRsp) this.instance).clearCode();
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((NmeaRsp) this.instance).clearData();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((NmeaRsp) this.instance).clearSessionId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public int getCode() {
                return ((NmeaRsp) this.instance).getCode();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public NmeaData getData(int i) {
                return ((NmeaRsp) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public int getDataCount() {
                return ((NmeaRsp) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public List<NmeaData> getDataList() {
                return Collections.unmodifiableList(((NmeaRsp) this.instance).getDataList());
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public String getSessionId() {
                return ((NmeaRsp) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
            public ByteString getSessionIdBytes() {
                return ((NmeaRsp) this.instance).getSessionIdBytes();
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((NmeaRsp) this.instance).removeData(i);
                return this;
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((NmeaRsp) this.instance).setCode(i);
                return this;
            }

            public Builder setData(int i, NmeaData nmeaData) {
                copyOnWrite();
                ((NmeaRsp) this.instance).setData(i, nmeaData);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((NmeaRsp) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((NmeaRsp) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            private Builder() {
                super(NmeaRsp.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, NmeaData nmeaData) {
                copyOnWrite();
                ((NmeaRsp) this.instance).addData(i, nmeaData);
                return this;
            }

            public Builder setData(int i, NmeaData.Builder builder) {
                copyOnWrite();
                ((NmeaRsp) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(NmeaData.Builder builder) {
                copyOnWrite();
                ((NmeaRsp) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, NmeaData.Builder builder) {
                copyOnWrite();
                ((NmeaRsp) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            NmeaRsp nmeaRsp = new NmeaRsp();
            DEFAULT_INSTANCE = nmeaRsp;
            GeneratedMessageLite.registerDefaultInstance(NmeaRsp.class, nmeaRsp);
        }

        private NmeaRsp() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends NmeaData> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(NmeaData nmeaData) {
            nmeaData.getClass();
            ensureDataIsMutable();
            this.data_.add(nmeaData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<NmeaData> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static NmeaRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static NmeaRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NmeaRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<NmeaRsp> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, NmeaData nmeaData) {
            nmeaData.getClass();
            ensureDataIsMutable();
            this.data_.set(i, nmeaData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new NmeaRsp();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\u001b", new Object[]{"code_", "sessionId_", "data_", NmeaData.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NmeaRsp> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NmeaRsp.class) {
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

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public NmeaData getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public List<NmeaData> getDataList() {
            return this.data_;
        }

        public NmeaDataOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends NmeaDataOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.GpsData.NmeaRspOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        public static Builder newBuilder(NmeaRsp nmeaRsp) {
            return DEFAULT_INSTANCE.createBuilder(nmeaRsp);
        }

        public static NmeaRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NmeaRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NmeaRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, NmeaData nmeaData) {
            nmeaData.getClass();
            ensureDataIsMutable();
            this.data_.add(i, nmeaData);
        }

        public static NmeaRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NmeaRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NmeaRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NmeaRsp parseFrom(InputStream inputStream) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NmeaRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NmeaRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NmeaRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NmeaRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface NmeaRspOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        NmeaData getData(int i);

        int getDataCount();

        List<NmeaData> getDataList();

        String getSessionId();

        ByteString getSessionIdBytes();
    }

    private GpsData() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
