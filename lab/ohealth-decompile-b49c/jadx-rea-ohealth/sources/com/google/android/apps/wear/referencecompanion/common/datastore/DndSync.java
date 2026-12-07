package com.google.android.apps.wear.referencecompanion.common.datastore;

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
public final class DndSync extends GeneratedMessageLite<DndSync, Builder> implements DndSyncOrBuilder {
    private static final DndSync DEFAULT_INSTANCE;
    public static final int EDUCATION_SHOWN_COUNT_FIELD_NUMBER = 1;
    private static volatile Parser<DndSync> PARSER;
    private int educationShownCount_;

    public static final class Builder extends GeneratedMessageLite.Builder<DndSync, Builder> implements DndSyncOrBuilder {
        public Builder clearEducationShownCount() {
            copyOnWrite();
            ((DndSync) this.instance).clearEducationShownCount();
            return this;
        }

        @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DndSyncOrBuilder
        public int getEducationShownCount() {
            return ((DndSync) this.instance).getEducationShownCount();
        }

        public Builder setEducationShownCount(int i) {
            copyOnWrite();
            ((DndSync) this.instance).setEducationShownCount(i);
            return this;
        }

        private Builder() {
            super(DndSync.DEFAULT_INSTANCE);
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
        DndSync dndSync = new DndSync();
        DEFAULT_INSTANCE = dndSync;
        GeneratedMessageLite.registerDefaultInstance(DndSync.class, dndSync);
    }

    private DndSync() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEducationShownCount() {
        this.educationShownCount_ = 0;
    }

    public static DndSync getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DndSync parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DndSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DndSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DndSync> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEducationShownCount(int i) {
        this.educationShownCount_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DndSync();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"educationShownCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DndSync> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DndSync.class) {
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

    @Override // com.google.android.apps.wear.referencecompanion.common.datastore.DndSyncOrBuilder
    public int getEducationShownCount() {
        return this.educationShownCount_;
    }

    public static Builder newBuilder(DndSync dndSync) {
        return DEFAULT_INSTANCE.createBuilder(dndSync);
    }

    public static DndSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DndSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DndSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DndSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DndSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DndSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DndSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DndSync parseFrom(InputStream inputStream) throws IOException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DndSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DndSync parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DndSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DndSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
