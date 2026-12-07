package com.google.android.apps.wear.referencecompanion.common.datastore;

import com.google.android.apps.wear.referencecompanion.common.datastore.DevicePendingSetup;
import com.google.android.apps.wear.referencecompanion.common.datastore.DndSync;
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
public final class Preferences extends GeneratedMessageLite<Preferences, Builder> implements PreferencesOrBuilder {
    private static final Preferences DEFAULT_INSTANCE;
    public static final int DEVICE_PENDING_SETUP_FIELD_NUMBER = 2;
    public static final int DND_SYNC_FIELD_NUMBER = 1;
    private static volatile Parser<Preferences> PARSER;
    private int bitField0_;
    private DevicePendingSetup devicePendingSetup_;
    private DndSync dndSync_;

    public static final class Builder extends GeneratedMessageLite.Builder<Preferences, Builder> implements PreferencesOrBuilder {
        public Builder clearDevicePendingSetup() {
            copyOnWrite();
            ((Preferences) this.instance).clearDevicePendingSetup();
            return this;
        }

        public Builder clearDndSync() {
            copyOnWrite();
            ((Preferences) this.instance).clearDndSync();
            return this;
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
        public DevicePendingSetup getDevicePendingSetup() {
            return ((Preferences) this.instance).getDevicePendingSetup();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
        public DndSync getDndSync() {
            return ((Preferences) this.instance).getDndSync();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
        public boolean hasDevicePendingSetup() {
            return ((Preferences) this.instance).hasDevicePendingSetup();
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
        public boolean hasDndSync() {
            return ((Preferences) this.instance).hasDndSync();
        }

        public Builder mergeDevicePendingSetup(DevicePendingSetup devicePendingSetup) {
            copyOnWrite();
            ((Preferences) this.instance).mergeDevicePendingSetup(devicePendingSetup);
            return this;
        }

        public Builder mergeDndSync(DndSync dndSync) {
            copyOnWrite();
            ((Preferences) this.instance).mergeDndSync(dndSync);
            return this;
        }

        public Builder setDevicePendingSetup(DevicePendingSetup devicePendingSetup) {
            copyOnWrite();
            ((Preferences) this.instance).setDevicePendingSetup(devicePendingSetup);
            return this;
        }

        public Builder setDndSync(DndSync dndSync) {
            copyOnWrite();
            ((Preferences) this.instance).setDndSync(dndSync);
            return this;
        }

        private Builder() {
            super(Preferences.DEFAULT_INSTANCE);
        }

        public Builder setDevicePendingSetup(DevicePendingSetup.Builder builder) {
            copyOnWrite();
            ((Preferences) this.instance).setDevicePendingSetup(builder.build());
            return this;
        }

        public Builder setDndSync(DndSync.Builder builder) {
            copyOnWrite();
            ((Preferences) this.instance).setDndSync(builder.build());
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
        Preferences preferences = new Preferences();
        DEFAULT_INSTANCE = preferences;
        GeneratedMessageLite.registerDefaultInstance(Preferences.class, preferences);
    }

    private Preferences() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevicePendingSetup() {
        this.devicePendingSetup_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDndSync() {
        this.dndSync_ = null;
        this.bitField0_ &= -2;
    }

    public static Preferences getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDevicePendingSetup(DevicePendingSetup devicePendingSetup) {
        devicePendingSetup.getClass();
        DevicePendingSetup devicePendingSetup2 = this.devicePendingSetup_;
        if (devicePendingSetup2 == null || devicePendingSetup2 == DevicePendingSetup.getDefaultInstance()) {
            this.devicePendingSetup_ = devicePendingSetup;
        } else {
            this.devicePendingSetup_ = DevicePendingSetup.newBuilder(this.devicePendingSetup_).mergeFrom((DevicePendingSetup.Builder) devicePendingSetup).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDndSync(DndSync dndSync) {
        dndSync.getClass();
        DndSync dndSync2 = this.dndSync_;
        if (dndSync2 == null || dndSync2 == DndSync.getDefaultInstance()) {
            this.dndSync_ = dndSync;
        } else {
            this.dndSync_ = DndSync.newBuilder(this.dndSync_).mergeFrom((DndSync.Builder) dndSync).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Preferences parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Preferences) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Preferences parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Preferences> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevicePendingSetup(DevicePendingSetup devicePendingSetup) {
        devicePendingSetup.getClass();
        this.devicePendingSetup_ = devicePendingSetup;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDndSync(DndSync dndSync) {
        dndSync.getClass();
        this.dndSync_ = dndSync;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new Preferences();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "dndSync_", "devicePendingSetup_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Preferences> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Preferences.class) {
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

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
    public DevicePendingSetup getDevicePendingSetup() {
        DevicePendingSetup devicePendingSetup = this.devicePendingSetup_;
        return devicePendingSetup == null ? DevicePendingSetup.getDefaultInstance() : devicePendingSetup;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
    public DndSync getDndSync() {
        DndSync dndSync = this.dndSync_;
        return dndSync == null ? DndSync.getDefaultInstance() : dndSync;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
    public boolean hasDevicePendingSetup() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.PreferencesOrBuilder
    public boolean hasDndSync() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(Preferences preferences) {
        return DEFAULT_INSTANCE.createBuilder(preferences);
    }

    public static Preferences parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Preferences) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Preferences parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Preferences parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Preferences parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Preferences parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Preferences parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Preferences parseFrom(InputStream inputStream) throws IOException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Preferences parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Preferences parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Preferences parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Preferences) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
