package com.google.android.apps.wear.referencecompanion.common.datastore;

import com.google.android.apps.wear.referencecompanion.common.datastore.Device;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class DevicePendingSetup extends GeneratedMessageLite<DevicePendingSetup, Builder> implements DevicePendingSetupOrBuilder {
    private static final DevicePendingSetup DEFAULT_INSTANCE;
    public static final int DETECTION_TIME_EPOCH_MILLIS_FIELD_NUMBER = 1;
    public static final int DEVICE_FIELD_NUMBER = 2;
    public static final int NUM_SETUP_ATTEMPTS_FIELD_NUMBER = 3;
    private static volatile Parser<DevicePendingSetup> PARSER;
    private int bitField0_;
    private long detectionTimeEpochMillis_;
    private Device device_;
    private int numSetupAttempts_;

    public static final class Builder extends GeneratedMessageLite.Builder<DevicePendingSetup, Builder> implements DevicePendingSetupOrBuilder {
        public Builder clearDetectionTimeEpochMillis() {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).clearDetectionTimeEpochMillis();
            return this;
        }

        public Builder clearDevice() {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).clearDevice();
            return this;
        }

        public Builder clearNumSetupAttempts() {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).clearNumSetupAttempts();
            return this;
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
        public long getDetectionTimeEpochMillis() {
            return ((DevicePendingSetup) this.instance).getDetectionTimeEpochMillis();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
        public Device getDevice() {
            return ((DevicePendingSetup) this.instance).getDevice();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
        public int getNumSetupAttempts() {
            return ((DevicePendingSetup) this.instance).getNumSetupAttempts();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
        public boolean hasDevice() {
            return ((DevicePendingSetup) this.instance).hasDevice();
        }

        public Builder mergeDevice(Device device) {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).mergeDevice(device);
            return this;
        }

        public Builder setDetectionTimeEpochMillis(long j) {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).setDetectionTimeEpochMillis(j);
            return this;
        }

        public Builder setDevice(Device device) {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).setDevice(device);
            return this;
        }

        public Builder setNumSetupAttempts(int i) {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).setNumSetupAttempts(i);
            return this;
        }

        private Builder() {
            super(DevicePendingSetup.DEFAULT_INSTANCE);
        }

        public Builder setDevice(Device.Builder builder) {
            copyOnWrite();
            ((DevicePendingSetup) this.instance).setDevice(builder.build());
            return this;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        DevicePendingSetup devicePendingSetup = new DevicePendingSetup();
        DEFAULT_INSTANCE = devicePendingSetup;
        GeneratedMessageLite.registerDefaultInstance(DevicePendingSetup.class, devicePendingSetup);
    }

    private DevicePendingSetup() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetectionTimeEpochMillis() {
        this.detectionTimeEpochMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevice() {
        this.device_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumSetupAttempts() {
        this.numSetupAttempts_ = 0;
    }

    public static DevicePendingSetup getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDevice(Device device) {
        device.getClass();
        Device device2 = this.device_;
        if (device2 == null || device2 == Device.getDefaultInstance()) {
            this.device_ = device;
        } else {
            this.device_ = Device.newBuilder(this.device_).mergeFrom((Device.Builder) device).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DevicePendingSetup parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DevicePendingSetup parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DevicePendingSetup> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetectionTimeEpochMillis(long j) {
        this.detectionTimeEpochMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevice(Device device) {
        device.getClass();
        this.device_ = device;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumSetupAttempts(int i) {
        this.numSetupAttempts_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DevicePendingSetup();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0002ဉ\u0000\u0003\u0004", new Object[]{"bitField0_", "detectionTimeEpochMillis_", "device_", "numSetupAttempts_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DevicePendingSetup> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DevicePendingSetup.class) {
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

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
    public long getDetectionTimeEpochMillis() {
        return this.detectionTimeEpochMillis_;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
    public Device getDevice() {
        Device device = this.device_;
        return device == null ? Device.getDefaultInstance() : device;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
    public int getNumSetupAttempts() {
        return this.numSetupAttempts_;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetupOrBuilder
    public boolean hasDevice() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(DevicePendingSetup devicePendingSetup) {
        return DEFAULT_INSTANCE.createBuilder(devicePendingSetup);
    }

    public static DevicePendingSetup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DevicePendingSetup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DevicePendingSetup parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DevicePendingSetup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DevicePendingSetup parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DevicePendingSetup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DevicePendingSetup parseFrom(InputStream inputStream) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DevicePendingSetup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DevicePendingSetup parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DevicePendingSetup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DevicePendingSetup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
