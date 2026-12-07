package com.heytap.health.protocol.location;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.location.LocationProto$AGPSFile;
import com.oplus.aiunit.vision.a0b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class LocationProto$AGPSFileInfo extends GeneratedMessageLite<LocationProto$AGPSFileInfo, Builder> implements LocationProto$AGPSFileInfoOrBuilder {
    public static final int COMBO_FIELD_NUMBER = 6;
    private static final LocationProto$AGPSFileInfo DEFAULT_INSTANCE;
    public static final int ENDTIME_FIELD_NUMBER = 4;
    public static final int ERROR_FIELD_NUMBER = 1;
    public static final int FILE_FIELD_NUMBER = 5;
    private static volatile Parser<LocationProto$AGPSFileInfo> PARSER = null;
    public static final int STARTTIME_FIELD_NUMBER = 3;
    public static final int TOTALSIZE_FIELD_NUMBER = 2;
    private int combo_;
    private int endTime_;
    private int error_;
    private Internal.ProtobufList<LocationProto$AGPSFile> file_ = GeneratedMessageLite.emptyProtobufList();
    private int startTime_;
    private int totalSize_;

    public static final class Builder extends GeneratedMessageLite.Builder<LocationProto$AGPSFileInfo, Builder> implements LocationProto$AGPSFileInfoOrBuilder {
        public Builder addAllFile(Iterable<? extends LocationProto$AGPSFile> iterable) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).addAllFile(iterable);
            return this;
        }

        public Builder addFile(LocationProto$AGPSFile locationProto$AGPSFile) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).addFile(locationProto$AGPSFile);
            return this;
        }

        public Builder clearCombo() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearCombo();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearEndTime();
            return this;
        }

        public Builder clearError() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearError();
            return this;
        }

        public Builder clearFile() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearFile();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearStartTime();
            return this;
        }

        public Builder clearTotalSize() {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).clearTotalSize();
            return this;
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getCombo() {
            return ((LocationProto$AGPSFileInfo) this.instance).getCombo();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getEndTime() {
            return ((LocationProto$AGPSFileInfo) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getError() {
            return ((LocationProto$AGPSFileInfo) this.instance).getError();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public LocationProto$AGPSFile getFile(int i) {
            return ((LocationProto$AGPSFileInfo) this.instance).getFile(i);
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getFileCount() {
            return ((LocationProto$AGPSFileInfo) this.instance).getFileCount();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public List<LocationProto$AGPSFile> getFileList() {
            return Collections.unmodifiableList(((LocationProto$AGPSFileInfo) this.instance).getFileList());
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getStartTime() {
            return ((LocationProto$AGPSFileInfo) this.instance).getStartTime();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
        public int getTotalSize() {
            return ((LocationProto$AGPSFileInfo) this.instance).getTotalSize();
        }

        public Builder removeFile(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).removeFile(i);
            return this;
        }

        public Builder setCombo(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setCombo(i);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setEndTime(i);
            return this;
        }

        public Builder setError(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setError(i);
            return this;
        }

        public Builder setFile(int i, LocationProto$AGPSFile locationProto$AGPSFile) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setFile(i, locationProto$AGPSFile);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setStartTime(i);
            return this;
        }

        public Builder setTotalSize(int i) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setTotalSize(i);
            return this;
        }

        private Builder() {
            super(LocationProto$AGPSFileInfo.DEFAULT_INSTANCE);
        }

        public Builder addFile(int i, LocationProto$AGPSFile locationProto$AGPSFile) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).addFile(i, locationProto$AGPSFile);
            return this;
        }

        public Builder setFile(int i, LocationProto$AGPSFile.Builder builder) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).setFile(i, builder.build());
            return this;
        }

        public Builder addFile(LocationProto$AGPSFile.Builder builder) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).addFile(builder.build());
            return this;
        }

        public Builder addFile(int i, LocationProto$AGPSFile.Builder builder) {
            copyOnWrite();
            ((LocationProto$AGPSFileInfo) this.instance).addFile(i, builder.build());
            return this;
        }
    }

    static {
        LocationProto$AGPSFileInfo locationProto$AGPSFileInfo = new LocationProto$AGPSFileInfo();
        DEFAULT_INSTANCE = locationProto$AGPSFileInfo;
        GeneratedMessageLite.registerDefaultInstance(LocationProto$AGPSFileInfo.class, locationProto$AGPSFileInfo);
    }

    private LocationProto$AGPSFileInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFile(Iterable<? extends LocationProto$AGPSFile> iterable) {
        ensureFileIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.file_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFile(LocationProto$AGPSFile locationProto$AGPSFile) {
        locationProto$AGPSFile.getClass();
        ensureFileIsMutable();
        this.file_.add(locationProto$AGPSFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCombo() {
        this.combo_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearError() {
        this.error_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFile() {
        this.file_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalSize() {
        this.totalSize_ = 0;
    }

    private void ensureFileIsMutable() {
        Internal.ProtobufList<LocationProto$AGPSFile> protobufList = this.file_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.file_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static LocationProto$AGPSFileInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LocationProto$AGPSFileInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$AGPSFileInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LocationProto$AGPSFileInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFile(int i) {
        ensureFileIsMutable();
        this.file_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCombo(int i) {
        this.combo_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setError(int i) {
        this.error_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFile(int i, LocationProto$AGPSFile locationProto$AGPSFile) {
        locationProto$AGPSFile.getClass();
        ensureFileIsMutable();
        this.file_.set(i, locationProto$AGPSFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalSize(int i) {
        this.totalSize_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a0b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LocationProto$AGPSFileInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u001b\u0006\u000b", new Object[]{"error_", "totalSize_", "startTime_", "endTime_", "file_", LocationProto$AGPSFile.class, "combo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LocationProto$AGPSFileInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LocationProto$AGPSFileInfo.class) {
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

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getCombo() {
        return this.combo_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getError() {
        return this.error_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public LocationProto$AGPSFile getFile(int i) {
        return this.file_.get(i);
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getFileCount() {
        return this.file_.size();
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public List<LocationProto$AGPSFile> getFileList() {
        return this.file_;
    }

    public LocationProto$AGPSFileOrBuilder getFileOrBuilder(int i) {
        return this.file_.get(i);
    }

    public List<? extends LocationProto$AGPSFileOrBuilder> getFileOrBuilderList() {
        return this.file_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSFileInfoOrBuilder
    public int getTotalSize() {
        return this.totalSize_;
    }

    public static Builder newBuilder(LocationProto$AGPSFileInfo locationProto$AGPSFileInfo) {
        return DEFAULT_INSTANCE.createBuilder(locationProto$AGPSFileInfo);
    }

    public static LocationProto$AGPSFileInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$AGPSFileInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LocationProto$AGPSFileInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFile(int i, LocationProto$AGPSFile locationProto$AGPSFile) {
        locationProto$AGPSFile.getClass();
        ensureFileIsMutable();
        this.file_.add(i, locationProto$AGPSFile);
    }

    public static LocationProto$AGPSFileInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LocationProto$AGPSFileInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocationProto$AGPSFileInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LocationProto$AGPSFileInfo parseFrom(InputStream inputStream) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$AGPSFileInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$AGPSFileInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LocationProto$AGPSFileInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
