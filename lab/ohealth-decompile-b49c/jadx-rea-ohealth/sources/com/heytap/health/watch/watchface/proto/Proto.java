package com.heytap.health.watch.watchface.proto;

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

/* loaded from: classes2.dex */
public final class Proto {

    /* renamed from: com.heytap.health.watch.watchface.proto.Proto$1, reason: invalid class name */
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

    public static final class AlbumEvent extends GeneratedMessageLite<AlbumEvent, Builder> implements AlbumEventOrBuilder {
        public static final int CURRENT_ALBUM_FIELD_NUMBER = 4;
        private static final AlbumEvent DEFAULT_INSTANCE;
        public static final int EVENT_TYPE_FIELD_NUMBER = 3;
        public static final int IMAGE_NAMES_FIELD_NUMBER = 1;
        public static final int IS_SELECT_ALL_FIELD_NUMBER = 2;
        public static final int MEMORY_COUNT_FIELD_NUMBER = 6;
        private static volatile Parser<AlbumEvent> PARSER = null;
        public static final int WATCHFACE_KEY_FIELD_NUMBER = 5;
        private int eventType_;
        private boolean isSelectAll_;
        private int memoryCount_;
        private Internal.ProtobufList<String> imageNames_ = GeneratedMessageLite.emptyProtobufList();
        private String currentAlbum_ = "";
        private String watchfaceKey_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<AlbumEvent, Builder> implements AlbumEventOrBuilder {
            public Builder addAllImageNames(Iterable<String> iterable) {
                copyOnWrite();
                ((AlbumEvent) this.instance).addAllImageNames(iterable);
                return this;
            }

            public Builder addImageNames(String str) {
                copyOnWrite();
                ((AlbumEvent) this.instance).addImageNames(str);
                return this;
            }

            public Builder addImageNamesBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AlbumEvent) this.instance).addImageNamesBytes(byteString);
                return this;
            }

            public Builder clearCurrentAlbum() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearCurrentAlbum();
                return this;
            }

            public Builder clearEventType() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearEventType();
                return this;
            }

            public Builder clearImageNames() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearImageNames();
                return this;
            }

            public Builder clearIsSelectAll() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearIsSelectAll();
                return this;
            }

            public Builder clearMemoryCount() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearMemoryCount();
                return this;
            }

            public Builder clearWatchfaceKey() {
                copyOnWrite();
                ((AlbumEvent) this.instance).clearWatchfaceKey();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public String getCurrentAlbum() {
                return ((AlbumEvent) this.instance).getCurrentAlbum();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public ByteString getCurrentAlbumBytes() {
                return ((AlbumEvent) this.instance).getCurrentAlbumBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public int getEventType() {
                return ((AlbumEvent) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public String getImageNames(int i) {
                return ((AlbumEvent) this.instance).getImageNames(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public ByteString getImageNamesBytes(int i) {
                return ((AlbumEvent) this.instance).getImageNamesBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public int getImageNamesCount() {
                return ((AlbumEvent) this.instance).getImageNamesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public List<String> getImageNamesList() {
                return Collections.unmodifiableList(((AlbumEvent) this.instance).getImageNamesList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public boolean getIsSelectAll() {
                return ((AlbumEvent) this.instance).getIsSelectAll();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public int getMemoryCount() {
                return ((AlbumEvent) this.instance).getMemoryCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public String getWatchfaceKey() {
                return ((AlbumEvent) this.instance).getWatchfaceKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
            public ByteString getWatchfaceKeyBytes() {
                return ((AlbumEvent) this.instance).getWatchfaceKeyBytes();
            }

            public Builder setCurrentAlbum(String str) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setCurrentAlbum(str);
                return this;
            }

            public Builder setCurrentAlbumBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AlbumEvent) this.instance).setCurrentAlbumBytes(byteString);
                return this;
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setEventType(i);
                return this;
            }

            public Builder setImageNames(int i, String str) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setImageNames(i, str);
                return this;
            }

            public Builder setIsSelectAll(boolean z) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setIsSelectAll(z);
                return this;
            }

            public Builder setMemoryCount(int i) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setMemoryCount(i);
                return this;
            }

            public Builder setWatchfaceKey(String str) {
                copyOnWrite();
                ((AlbumEvent) this.instance).setWatchfaceKey(str);
                return this;
            }

            public Builder setWatchfaceKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AlbumEvent) this.instance).setWatchfaceKeyBytes(byteString);
                return this;
            }

            private Builder() {
                super(AlbumEvent.DEFAULT_INSTANCE);
            }
        }

        static {
            AlbumEvent albumEvent = new AlbumEvent();
            DEFAULT_INSTANCE = albumEvent;
            GeneratedMessageLite.registerDefaultInstance(AlbumEvent.class, albumEvent);
        }

        private AlbumEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllImageNames(Iterable<String> iterable) {
            ensureImageNamesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.imageNames_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImageNames(String str) {
            str.getClass();
            ensureImageNamesIsMutable();
            this.imageNames_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImageNamesBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureImageNamesIsMutable();
            this.imageNames_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentAlbum() {
            this.currentAlbum_ = getDefaultInstance().getCurrentAlbum();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImageNames() {
            this.imageNames_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsSelectAll() {
            this.isSelectAll_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMemoryCount() {
            this.memoryCount_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchfaceKey() {
            this.watchfaceKey_ = getDefaultInstance().getWatchfaceKey();
        }

        private void ensureImageNamesIsMutable() {
            Internal.ProtobufList<String> protobufList = this.imageNames_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.imageNames_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static AlbumEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AlbumEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AlbumEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AlbumEvent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentAlbum(String str) {
            str.getClass();
            this.currentAlbum_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentAlbumBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.currentAlbum_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageNames(int i, String str) {
            str.getClass();
            ensureImageNamesIsMutable();
            this.imageNames_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsSelectAll(boolean z) {
            this.isSelectAll_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryCount(int i) {
            this.memoryCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchfaceKey(String str) {
            str.getClass();
            this.watchfaceKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchfaceKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.watchfaceKey_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AlbumEvent();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ț\u0002\u0007\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006\u0004", new Object[]{"imageNames_", "isSelectAll_", "eventType_", "currentAlbum_", "watchfaceKey_", "memoryCount_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AlbumEvent> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AlbumEvent.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public String getCurrentAlbum() {
            return this.currentAlbum_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public ByteString getCurrentAlbumBytes() {
            return ByteString.copyFromUtf8(this.currentAlbum_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public String getImageNames(int i) {
            return this.imageNames_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public ByteString getImageNamesBytes(int i) {
            return ByteString.copyFromUtf8(this.imageNames_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public int getImageNamesCount() {
            return this.imageNames_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public List<String> getImageNamesList() {
            return this.imageNames_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public boolean getIsSelectAll() {
            return this.isSelectAll_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public int getMemoryCount() {
            return this.memoryCount_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public String getWatchfaceKey() {
            return this.watchfaceKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventOrBuilder
        public ByteString getWatchfaceKeyBytes() {
            return ByteString.copyFromUtf8(this.watchfaceKey_);
        }

        public static Builder newBuilder(AlbumEvent albumEvent) {
            return DEFAULT_INSTANCE.createBuilder(albumEvent);
        }

        public static AlbumEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AlbumEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AlbumEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AlbumEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AlbumEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AlbumEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AlbumEvent parseFrom(InputStream inputStream) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AlbumEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AlbumEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AlbumEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class AlbumEventMessage extends GeneratedMessageLite<AlbumEventMessage, Builder> implements AlbumEventMessageOrBuilder {
        public static final int CURRENT_ALBUM_FIELD_NUMBER = 3;
        private static final AlbumEventMessage DEFAULT_INSTANCE;
        public static final int EVENT_TYPE_FIELD_NUMBER = 1;
        public static final int IMAGE_NAMES_FIELD_NUMBER = 4;
        public static final int IS_ALL_SELECT_FIELD_NUMBER = 2;
        public static final int IS_AUTO_PLAY_ON_FIELD_NUMBER = 6;
        public static final int MEMORY_COUNT_FIELD_NUMBER = 5;
        private static volatile Parser<AlbumEventMessage> PARSER = null;
        public static final int TEXT_COLOR_FIELD_NUMBER = 7;
        private int eventType_;
        private boolean isAllSelect_;
        private boolean isAutoPlayOn_;
        private int memoryCount_;
        private int textColor_;
        private String currentAlbum_ = "";
        private Internal.ProtobufList<String> imageNames_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<AlbumEventMessage, Builder> implements AlbumEventMessageOrBuilder {
            public Builder addAllImageNames(Iterable<String> iterable) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).addAllImageNames(iterable);
                return this;
            }

            public Builder addImageNames(String str) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).addImageNames(str);
                return this;
            }

            public Builder addImageNamesBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).addImageNamesBytes(byteString);
                return this;
            }

            public Builder clearCurrentAlbum() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearCurrentAlbum();
                return this;
            }

            public Builder clearEventType() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearEventType();
                return this;
            }

            public Builder clearImageNames() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearImageNames();
                return this;
            }

            public Builder clearIsAllSelect() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearIsAllSelect();
                return this;
            }

            public Builder clearIsAutoPlayOn() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearIsAutoPlayOn();
                return this;
            }

            public Builder clearMemoryCount() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearMemoryCount();
                return this;
            }

            public Builder clearTextColor() {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).clearTextColor();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public String getCurrentAlbum() {
                return ((AlbumEventMessage) this.instance).getCurrentAlbum();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public ByteString getCurrentAlbumBytes() {
                return ((AlbumEventMessage) this.instance).getCurrentAlbumBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public int getEventType() {
                return ((AlbumEventMessage) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public String getImageNames(int i) {
                return ((AlbumEventMessage) this.instance).getImageNames(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public ByteString getImageNamesBytes(int i) {
                return ((AlbumEventMessage) this.instance).getImageNamesBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public int getImageNamesCount() {
                return ((AlbumEventMessage) this.instance).getImageNamesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public List<String> getImageNamesList() {
                return Collections.unmodifiableList(((AlbumEventMessage) this.instance).getImageNamesList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public boolean getIsAllSelect() {
                return ((AlbumEventMessage) this.instance).getIsAllSelect();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public boolean getIsAutoPlayOn() {
                return ((AlbumEventMessage) this.instance).getIsAutoPlayOn();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public int getMemoryCount() {
                return ((AlbumEventMessage) this.instance).getMemoryCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
            public int getTextColor() {
                return ((AlbumEventMessage) this.instance).getTextColor();
            }

            public Builder setCurrentAlbum(String str) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setCurrentAlbum(str);
                return this;
            }

            public Builder setCurrentAlbumBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setCurrentAlbumBytes(byteString);
                return this;
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setEventType(i);
                return this;
            }

            public Builder setImageNames(int i, String str) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setImageNames(i, str);
                return this;
            }

            public Builder setIsAllSelect(boolean z) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setIsAllSelect(z);
                return this;
            }

            public Builder setIsAutoPlayOn(boolean z) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setIsAutoPlayOn(z);
                return this;
            }

            public Builder setMemoryCount(int i) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setMemoryCount(i);
                return this;
            }

            public Builder setTextColor(int i) {
                copyOnWrite();
                ((AlbumEventMessage) this.instance).setTextColor(i);
                return this;
            }

            private Builder() {
                super(AlbumEventMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            AlbumEventMessage albumEventMessage = new AlbumEventMessage();
            DEFAULT_INSTANCE = albumEventMessage;
            GeneratedMessageLite.registerDefaultInstance(AlbumEventMessage.class, albumEventMessage);
        }

        private AlbumEventMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllImageNames(Iterable<String> iterable) {
            ensureImageNamesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.imageNames_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImageNames(String str) {
            str.getClass();
            ensureImageNamesIsMutable();
            this.imageNames_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImageNamesBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureImageNamesIsMutable();
            this.imageNames_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentAlbum() {
            this.currentAlbum_ = getDefaultInstance().getCurrentAlbum();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImageNames() {
            this.imageNames_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAllSelect() {
            this.isAllSelect_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAutoPlayOn() {
            this.isAutoPlayOn_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMemoryCount() {
            this.memoryCount_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTextColor() {
            this.textColor_ = 0;
        }

        private void ensureImageNamesIsMutable() {
            Internal.ProtobufList<String> protobufList = this.imageNames_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.imageNames_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static AlbumEventMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AlbumEventMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AlbumEventMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AlbumEventMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentAlbum(String str) {
            str.getClass();
            this.currentAlbum_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentAlbumBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.currentAlbum_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageNames(int i, String str) {
            str.getClass();
            ensureImageNamesIsMutable();
            this.imageNames_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAllSelect(boolean z) {
            this.isAllSelect_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAutoPlayOn(boolean z) {
            this.isAutoPlayOn_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMemoryCount(int i) {
            this.memoryCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTextColor(int i) {
            this.textColor_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AlbumEventMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002\u0007\u0003Ȉ\u0004Ț\u0005\u0004\u0006\u0007\u0007\u000b", new Object[]{"eventType_", "isAllSelect_", "currentAlbum_", "imageNames_", "memoryCount_", "isAutoPlayOn_", "textColor_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AlbumEventMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AlbumEventMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public String getCurrentAlbum() {
            return this.currentAlbum_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public ByteString getCurrentAlbumBytes() {
            return ByteString.copyFromUtf8(this.currentAlbum_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public String getImageNames(int i) {
            return this.imageNames_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public ByteString getImageNamesBytes(int i) {
            return ByteString.copyFromUtf8(this.imageNames_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public int getImageNamesCount() {
            return this.imageNames_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public List<String> getImageNamesList() {
            return this.imageNames_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public boolean getIsAllSelect() {
            return this.isAllSelect_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public boolean getIsAutoPlayOn() {
            return this.isAutoPlayOn_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public int getMemoryCount() {
            return this.memoryCount_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AlbumEventMessageOrBuilder
        public int getTextColor() {
            return this.textColor_;
        }

        public static Builder newBuilder(AlbumEventMessage albumEventMessage) {
            return DEFAULT_INSTANCE.createBuilder(albumEventMessage);
        }

        public static AlbumEventMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AlbumEventMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AlbumEventMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AlbumEventMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AlbumEventMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AlbumEventMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AlbumEventMessage parseFrom(InputStream inputStream) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AlbumEventMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AlbumEventMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AlbumEventMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AlbumEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AlbumEventMessageOrBuilder extends MessageLiteOrBuilder {
        String getCurrentAlbum();

        ByteString getCurrentAlbumBytes();

        int getEventType();

        String getImageNames(int i);

        ByteString getImageNamesBytes(int i);

        int getImageNamesCount();

        List<String> getImageNamesList();

        boolean getIsAllSelect();

        boolean getIsAutoPlayOn();

        int getMemoryCount();

        int getTextColor();
    }

    public interface AlbumEventOrBuilder extends MessageLiteOrBuilder {
        String getCurrentAlbum();

        ByteString getCurrentAlbumBytes();

        int getEventType();

        String getImageNames(int i);

        ByteString getImageNamesBytes(int i);

        int getImageNamesCount();

        List<String> getImageNamesList();

        boolean getIsSelectAll();

        int getMemoryCount();

        String getWatchfaceKey();

        ByteString getWatchfaceKeyBytes();
    }

    public static final class AppChangeEventMessage extends GeneratedMessageLite<AppChangeEventMessage, Builder> implements AppChangeEventMessageOrBuilder {
        private static final AppChangeEventMessage DEFAULT_INSTANCE;
        public static final int EVENT_STATUS_FIELD_NUMBER = 2;
        public static final int EVENT_TYPE_FIELD_NUMBER = 1;
        public static final int OPERATE_WF_FIELD_NUMBER = 3;
        private static volatile Parser<AppChangeEventMessage> PARSER;
        private int eventStatus_;
        private int eventType_;
        private Internal.ProtobufList<WfEntity> operateWf_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<AppChangeEventMessage, Builder> implements AppChangeEventMessageOrBuilder {
            public Builder addAllOperateWf(Iterable<? extends WfEntity> iterable) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).addAllOperateWf(iterable);
                return this;
            }

            public Builder addOperateWf(WfEntity wfEntity) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).addOperateWf(wfEntity);
                return this;
            }

            public Builder clearEventStatus() {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).clearEventStatus();
                return this;
            }

            public Builder clearEventType() {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).clearEventType();
                return this;
            }

            public Builder clearOperateWf() {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).clearOperateWf();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
            public int getEventStatus() {
                return ((AppChangeEventMessage) this.instance).getEventStatus();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
            public int getEventType() {
                return ((AppChangeEventMessage) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
            public WfEntity getOperateWf(int i) {
                return ((AppChangeEventMessage) this.instance).getOperateWf(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
            public int getOperateWfCount() {
                return ((AppChangeEventMessage) this.instance).getOperateWfCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
            public List<WfEntity> getOperateWfList() {
                return Collections.unmodifiableList(((AppChangeEventMessage) this.instance).getOperateWfList());
            }

            public Builder removeOperateWf(int i) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).removeOperateWf(i);
                return this;
            }

            public Builder setEventStatus(int i) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).setEventStatus(i);
                return this;
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).setEventType(i);
                return this;
            }

            public Builder setOperateWf(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).setOperateWf(i, wfEntity);
                return this;
            }

            private Builder() {
                super(AppChangeEventMessage.DEFAULT_INSTANCE);
            }

            public Builder addOperateWf(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).addOperateWf(i, wfEntity);
                return this;
            }

            public Builder setOperateWf(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).setOperateWf(i, builder.build());
                return this;
            }

            public Builder addOperateWf(WfEntity.Builder builder) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).addOperateWf(builder.build());
                return this;
            }

            public Builder addOperateWf(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((AppChangeEventMessage) this.instance).addOperateWf(i, builder.build());
                return this;
            }
        }

        static {
            AppChangeEventMessage appChangeEventMessage = new AppChangeEventMessage();
            DEFAULT_INSTANCE = appChangeEventMessage;
            GeneratedMessageLite.registerDefaultInstance(AppChangeEventMessage.class, appChangeEventMessage);
        }

        private AppChangeEventMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOperateWf(Iterable<? extends WfEntity> iterable) {
            ensureOperateWfIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.operateWf_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOperateWf(WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.add(wfEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventStatus() {
            this.eventStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperateWf() {
            this.operateWf_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureOperateWfIsMutable() {
            Internal.ProtobufList<WfEntity> protobufList = this.operateWf_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.operateWf_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static AppChangeEventMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AppChangeEventMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppChangeEventMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AppChangeEventMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOperateWf(int i) {
            ensureOperateWfIsMutable();
            this.operateWf_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventStatus(int i) {
            this.eventStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperateWf(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.set(i, wfEntity);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AppChangeEventMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002\u0004\u0003\u001b", new Object[]{"eventType_", "eventStatus_", "operateWf_", WfEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AppChangeEventMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppChangeEventMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
        public int getEventStatus() {
            return this.eventStatus_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
        public WfEntity getOperateWf(int i) {
            return this.operateWf_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
        public int getOperateWfCount() {
            return this.operateWf_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AppChangeEventMessageOrBuilder
        public List<WfEntity> getOperateWfList() {
            return this.operateWf_;
        }

        public WfEntityOrBuilder getOperateWfOrBuilder(int i) {
            return this.operateWf_.get(i);
        }

        public List<? extends WfEntityOrBuilder> getOperateWfOrBuilderList() {
            return this.operateWf_;
        }

        public static Builder newBuilder(AppChangeEventMessage appChangeEventMessage) {
            return DEFAULT_INSTANCE.createBuilder(appChangeEventMessage);
        }

        public static AppChangeEventMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppChangeEventMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AppChangeEventMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOperateWf(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.add(i, wfEntity);
        }

        public static AppChangeEventMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AppChangeEventMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AppChangeEventMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AppChangeEventMessage parseFrom(InputStream inputStream) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppChangeEventMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppChangeEventMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AppChangeEventMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppChangeEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AppChangeEventMessageOrBuilder extends MessageLiteOrBuilder {
        int getEventStatus();

        int getEventType();

        WfEntity getOperateWf(int i);

        int getOperateWfCount();

        List<WfEntity> getOperateWfList();
    }

    public enum AppChangeEventType implements Internal.EnumLite {
        DEFAULT_EVENT(0),
        APP_UNINSTALL(1),
        APP_INSTALL(2),
        APP_UPDATE(3),
        UNRECOGNIZED(-1);

        public static final int APP_INSTALL_VALUE = 2;
        public static final int APP_UNINSTALL_VALUE = 1;
        public static final int APP_UPDATE_VALUE = 3;
        public static final int DEFAULT_EVENT_VALUE = 0;
        private static final Internal.EnumLiteMap<AppChangeEventType> internalValueMap = new Internal.EnumLiteMap<AppChangeEventType>() { // from class: com.heytap.health.watch.watchface.proto.Proto.AppChangeEventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AppChangeEventType findValueByNumber(int i) {
                return AppChangeEventType.forNumber(i);
            }
        };
        private final int value;

        public static final class AppChangeEventTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new AppChangeEventTypeVerifier();

            private AppChangeEventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return AppChangeEventType.forNumber(i) != null;
            }
        }

        AppChangeEventType(int i) {
            this.value = i;
        }

        public static AppChangeEventType forNumber(int i) {
            if (i == 0) {
                return DEFAULT_EVENT;
            }
            if (i == 1) {
                return APP_UNINSTALL;
            }
            if (i == 2) {
                return APP_INSTALL;
            }
            if (i != 3) {
                return null;
            }
            return APP_UPDATE;
        }

        public static Internal.EnumLiteMap<AppChangeEventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AppChangeEventTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static AppChangeEventType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class AskStatus extends GeneratedMessageLite<AskStatus, Builder> implements AskStatusOrBuilder {
        private static final AskStatus DEFAULT_INSTANCE;
        public static final int FILE_SIZE_FIELD_NUMBER = 1;
        public static final int FILE_TYPE_FIELD_NUMBER = 2;
        public static final int FILE_UNIQUE_FIELD_NUMBER = 3;
        private static volatile Parser<AskStatus> PARSER;
        private int fileSize_;
        private int fileType_;
        private String fileUnique_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<AskStatus, Builder> implements AskStatusOrBuilder {
            public Builder clearFileSize() {
                copyOnWrite();
                ((AskStatus) this.instance).clearFileSize();
                return this;
            }

            public Builder clearFileType() {
                copyOnWrite();
                ((AskStatus) this.instance).clearFileType();
                return this;
            }

            public Builder clearFileUnique() {
                copyOnWrite();
                ((AskStatus) this.instance).clearFileUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
            public int getFileSize() {
                return ((AskStatus) this.instance).getFileSize();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
            public int getFileType() {
                return ((AskStatus) this.instance).getFileType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
            public String getFileUnique() {
                return ((AskStatus) this.instance).getFileUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
            public ByteString getFileUniqueBytes() {
                return ((AskStatus) this.instance).getFileUniqueBytes();
            }

            public Builder setFileSize(int i) {
                copyOnWrite();
                ((AskStatus) this.instance).setFileSize(i);
                return this;
            }

            public Builder setFileType(int i) {
                copyOnWrite();
                ((AskStatus) this.instance).setFileType(i);
                return this;
            }

            public Builder setFileUnique(String str) {
                copyOnWrite();
                ((AskStatus) this.instance).setFileUnique(str);
                return this;
            }

            public Builder setFileUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AskStatus) this.instance).setFileUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(AskStatus.DEFAULT_INSTANCE);
            }
        }

        static {
            AskStatus askStatus = new AskStatus();
            DEFAULT_INSTANCE = askStatus;
            GeneratedMessageLite.registerDefaultInstance(AskStatus.class, askStatus);
        }

        private AskStatus() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileSize() {
            this.fileSize_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileType() {
            this.fileType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileUnique() {
            this.fileUnique_ = getDefaultInstance().getFileUnique();
        }

        public static AskStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AskStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AskStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AskStatus> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileSize(int i) {
            this.fileSize_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileType(int i) {
            this.fileType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileUnique(String str) {
            str.getClass();
            this.fileUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.fileUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AskStatus();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ", new Object[]{"fileSize_", "fileType_", "fileUnique_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AskStatus> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AskStatus.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
        public int getFileSize() {
            return this.fileSize_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
        public int getFileType() {
            return this.fileType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
        public String getFileUnique() {
            return this.fileUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusOrBuilder
        public ByteString getFileUniqueBytes() {
            return ByteString.copyFromUtf8(this.fileUnique_);
        }

        public static Builder newBuilder(AskStatus askStatus) {
            return DEFAULT_INSTANCE.createBuilder(askStatus);
        }

        public static AskStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AskStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AskStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AskStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AskStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AskStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AskStatus parseFrom(InputStream inputStream) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AskStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AskStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AskStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AskStatusOrBuilder extends MessageLiteOrBuilder {
        int getFileSize();

        int getFileType();

        String getFileUnique();

        ByteString getFileUniqueBytes();
    }

    public static final class AskStatusResp extends GeneratedMessageLite<AskStatusResp, Builder> implements AskStatusRespOrBuilder {
        private static final AskStatusResp DEFAULT_INSTANCE;
        public static final int FILE_UNIQUE_FIELD_NUMBER = 1;
        private static volatile Parser<AskStatusResp> PARSER = null;
        public static final int RESULT_FIELD_NUMBER = 2;
        private String fileUnique_ = "";
        private int result_;

        public static final class Builder extends GeneratedMessageLite.Builder<AskStatusResp, Builder> implements AskStatusRespOrBuilder {
            public Builder clearFileUnique() {
                copyOnWrite();
                ((AskStatusResp) this.instance).clearFileUnique();
                return this;
            }

            public Builder clearResult() {
                copyOnWrite();
                ((AskStatusResp) this.instance).clearResult();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
            public String getFileUnique() {
                return ((AskStatusResp) this.instance).getFileUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
            public ByteString getFileUniqueBytes() {
                return ((AskStatusResp) this.instance).getFileUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
            public int getResult() {
                return ((AskStatusResp) this.instance).getResult();
            }

            public Builder setFileUnique(String str) {
                copyOnWrite();
                ((AskStatusResp) this.instance).setFileUnique(str);
                return this;
            }

            public Builder setFileUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AskStatusResp) this.instance).setFileUniqueBytes(byteString);
                return this;
            }

            public Builder setResult(int i) {
                copyOnWrite();
                ((AskStatusResp) this.instance).setResult(i);
                return this;
            }

            private Builder() {
                super(AskStatusResp.DEFAULT_INSTANCE);
            }
        }

        static {
            AskStatusResp askStatusResp = new AskStatusResp();
            DEFAULT_INSTANCE = askStatusResp;
            GeneratedMessageLite.registerDefaultInstance(AskStatusResp.class, askStatusResp);
        }

        private AskStatusResp() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileUnique() {
            this.fileUnique_ = getDefaultInstance().getFileUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResult() {
            this.result_ = 0;
        }

        public static AskStatusResp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AskStatusResp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AskStatusResp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AskStatusResp> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileUnique(String str) {
            str.getClass();
            this.fileUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.fileUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResult(int i) {
            this.result_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AskStatusResp();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"fileUnique_", "result_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AskStatusResp> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AskStatusResp.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
        public String getFileUnique() {
            return this.fileUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
        public ByteString getFileUniqueBytes() {
            return ByteString.copyFromUtf8(this.fileUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.AskStatusRespOrBuilder
        public int getResult() {
            return this.result_;
        }

        public static Builder newBuilder(AskStatusResp askStatusResp) {
            return DEFAULT_INSTANCE.createBuilder(askStatusResp);
        }

        public static AskStatusResp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AskStatusResp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AskStatusResp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AskStatusResp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AskStatusResp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AskStatusResp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AskStatusResp parseFrom(InputStream inputStream) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AskStatusResp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AskStatusResp parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AskStatusResp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AskStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AskStatusRespOrBuilder extends MessageLiteOrBuilder {
        String getFileUnique();

        ByteString getFileUniqueBytes();

        int getResult();
    }

    public enum AskStatusRespResultCode implements Internal.EnumLite {
        UNKNOWN(0),
        OK(1),
        LOW_POWER(2),
        LOW_MEMORY(3),
        UNRECOGNIZED(-1);

        public static final int LOW_MEMORY_VALUE = 3;
        public static final int LOW_POWER_VALUE = 2;
        public static final int OK_VALUE = 1;
        public static final int UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<AskStatusRespResultCode> internalValueMap = new Internal.EnumLiteMap<AskStatusRespResultCode>() { // from class: com.heytap.health.watch.watchface.proto.Proto.AskStatusRespResultCode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AskStatusRespResultCode findValueByNumber(int i) {
                return AskStatusRespResultCode.forNumber(i);
            }
        };
        private final int value;

        public static final class AskStatusRespResultCodeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new AskStatusRespResultCodeVerifier();

            private AskStatusRespResultCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return AskStatusRespResultCode.forNumber(i) != null;
            }
        }

        AskStatusRespResultCode(int i) {
            this.value = i;
        }

        public static AskStatusRespResultCode forNumber(int i) {
            if (i == 0) {
                return UNKNOWN;
            }
            if (i == 1) {
                return OK;
            }
            if (i == 2) {
                return LOW_POWER;
            }
            if (i != 3) {
                return null;
            }
            return LOW_MEMORY;
        }

        public static Internal.EnumLiteMap<AskStatusRespResultCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AskStatusRespResultCodeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static AskStatusRespResultCode valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class CreationResourceSync extends GeneratedMessageLite<CreationResourceSync, Builder> implements CreationResourceSyncOrBuilder {
        private static final CreationResourceSync DEFAULT_INSTANCE;
        public static final int IMGS_FIELD_NUMBER = 2;
        private static volatile Parser<CreationResourceSync> PARSER = null;
        public static final int VIDEOS_FIELD_NUMBER = 3;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        private String wfUnique_ = "";
        private Internal.ProtobufList<String> imgs_ = GeneratedMessageLite.emptyProtobufList();
        private Internal.ProtobufList<String> videos_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<CreationResourceSync, Builder> implements CreationResourceSyncOrBuilder {
            public Builder addAllImgs(Iterable<String> iterable) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addAllImgs(iterable);
                return this;
            }

            public Builder addAllVideos(Iterable<String> iterable) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addAllVideos(iterable);
                return this;
            }

            public Builder addImgs(String str) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addImgs(str);
                return this;
            }

            public Builder addImgsBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addImgsBytes(byteString);
                return this;
            }

            public Builder addVideos(String str) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addVideos(str);
                return this;
            }

            public Builder addVideosBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CreationResourceSync) this.instance).addVideosBytes(byteString);
                return this;
            }

            public Builder clearImgs() {
                copyOnWrite();
                ((CreationResourceSync) this.instance).clearImgs();
                return this;
            }

            public Builder clearVideos() {
                copyOnWrite();
                ((CreationResourceSync) this.instance).clearVideos();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((CreationResourceSync) this.instance).clearWfUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public String getImgs(int i) {
                return ((CreationResourceSync) this.instance).getImgs(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public ByteString getImgsBytes(int i) {
                return ((CreationResourceSync) this.instance).getImgsBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public int getImgsCount() {
                return ((CreationResourceSync) this.instance).getImgsCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public List<String> getImgsList() {
                return Collections.unmodifiableList(((CreationResourceSync) this.instance).getImgsList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public String getVideos(int i) {
                return ((CreationResourceSync) this.instance).getVideos(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public ByteString getVideosBytes(int i) {
                return ((CreationResourceSync) this.instance).getVideosBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public int getVideosCount() {
                return ((CreationResourceSync) this.instance).getVideosCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public List<String> getVideosList() {
                return Collections.unmodifiableList(((CreationResourceSync) this.instance).getVideosList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public String getWfUnique() {
                return ((CreationResourceSync) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((CreationResourceSync) this.instance).getWfUniqueBytes();
            }

            public Builder setImgs(int i, String str) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).setImgs(i, str);
                return this;
            }

            public Builder setVideos(int i, String str) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).setVideos(i, str);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((CreationResourceSync) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CreationResourceSync) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(CreationResourceSync.DEFAULT_INSTANCE);
            }
        }

        static {
            CreationResourceSync creationResourceSync = new CreationResourceSync();
            DEFAULT_INSTANCE = creationResourceSync;
            GeneratedMessageLite.registerDefaultInstance(CreationResourceSync.class, creationResourceSync);
        }

        private CreationResourceSync() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllImgs(Iterable<String> iterable) {
            ensureImgsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.imgs_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllVideos(Iterable<String> iterable) {
            ensureVideosIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.videos_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImgs(String str) {
            str.getClass();
            ensureImgsIsMutable();
            this.imgs_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addImgsBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureImgsIsMutable();
            this.imgs_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVideos(String str) {
            str.getClass();
            ensureVideosIsMutable();
            this.videos_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVideosBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureVideosIsMutable();
            this.videos_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImgs() {
            this.imgs_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVideos() {
            this.videos_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        private void ensureImgsIsMutable() {
            Internal.ProtobufList<String> protobufList = this.imgs_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.imgs_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void ensureVideosIsMutable() {
            Internal.ProtobufList<String> protobufList = this.videos_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.videos_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static CreationResourceSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CreationResourceSync parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreationResourceSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CreationResourceSync> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImgs(int i, String str) {
            str.getClass();
            ensureImgsIsMutable();
            this.imgs_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideos(int i, String str) {
            str.getClass();
            ensureVideosIsMutable();
            this.videos_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new CreationResourceSync();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001Ȉ\u0002Ț\u0003Ț", new Object[]{"wfUnique_", "imgs_", "videos_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CreationResourceSync> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CreationResourceSync.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public String getImgs(int i) {
            return this.imgs_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public ByteString getImgsBytes(int i) {
            return ByteString.copyFromUtf8(this.imgs_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public int getImgsCount() {
            return this.imgs_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public List<String> getImgsList() {
            return this.imgs_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public String getVideos(int i) {
            return this.videos_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public ByteString getVideosBytes(int i) {
            return ByteString.copyFromUtf8(this.videos_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public int getVideosCount() {
            return this.videos_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public List<String> getVideosList() {
            return this.videos_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationResourceSyncOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        public static Builder newBuilder(CreationResourceSync creationResourceSync) {
            return DEFAULT_INSTANCE.createBuilder(creationResourceSync);
        }

        public static CreationResourceSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CreationResourceSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CreationResourceSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CreationResourceSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CreationResourceSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CreationResourceSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CreationResourceSync parseFrom(InputStream inputStream) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreationResourceSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CreationResourceSync parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CreationResourceSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationResourceSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CreationResourceSyncOrBuilder extends MessageLiteOrBuilder {
        String getImgs(int i);

        ByteString getImgsBytes(int i);

        int getImgsCount();

        List<String> getImgsList();

        String getVideos(int i);

        ByteString getVideosBytes(int i);

        int getVideosCount();

        List<String> getVideosList();

        String getWfUnique();

        ByteString getWfUniqueBytes();
    }

    public enum CreationStyleEventType implements Internal.EnumLite {
        EVENT_TYPE_DEFAULT(0),
        EVENT_TYPE_DELETE(1),
        EVENT_TYPE_SYNC(2),
        UNRECOGNIZED(-1);

        public static final int EVENT_TYPE_DEFAULT_VALUE = 0;
        public static final int EVENT_TYPE_DELETE_VALUE = 1;
        public static final int EVENT_TYPE_SYNC_VALUE = 2;
        private static final Internal.EnumLiteMap<CreationStyleEventType> internalValueMap = new Internal.EnumLiteMap<CreationStyleEventType>() { // from class: com.heytap.health.watch.watchface.proto.Proto.CreationStyleEventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CreationStyleEventType findValueByNumber(int i) {
                return CreationStyleEventType.forNumber(i);
            }
        };
        private final int value;

        public static final class CreationStyleEventTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CreationStyleEventTypeVerifier();

            private CreationStyleEventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return CreationStyleEventType.forNumber(i) != null;
            }
        }

        CreationStyleEventType(int i) {
            this.value = i;
        }

        public static CreationStyleEventType forNumber(int i) {
            if (i == 0) {
                return EVENT_TYPE_DEFAULT;
            }
            if (i == 1) {
                return EVENT_TYPE_DELETE;
            }
            if (i != 2) {
                return null;
            }
            return EVENT_TYPE_SYNC;
        }

        public static Internal.EnumLiteMap<CreationStyleEventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CreationStyleEventTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CreationStyleEventType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class CreationStyleSync extends GeneratedMessageLite<CreationStyleSync, Builder> implements CreationStyleSyncOrBuilder {
        private static final CreationStyleSync DEFAULT_INSTANCE;
        public static final int EVENT_TYPE_FIELD_NUMBER = 2;
        private static volatile Parser<CreationStyleSync> PARSER = null;
        public static final int STYLE_ZIPS_FIELD_NUMBER = 3;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        private int eventType_;
        private String wfUnique_ = "";
        private Internal.ProtobufList<String> styleZips_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<CreationStyleSync, Builder> implements CreationStyleSyncOrBuilder {
            public Builder addAllStyleZips(Iterable<String> iterable) {
                copyOnWrite();
                ((CreationStyleSync) this.instance).addAllStyleZips(iterable);
                return this;
            }

            public Builder addStyleZips(String str) {
                copyOnWrite();
                ((CreationStyleSync) this.instance).addStyleZips(str);
                return this;
            }

            public Builder addStyleZipsBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CreationStyleSync) this.instance).addStyleZipsBytes(byteString);
                return this;
            }

            public Builder clearEventType() {
                copyOnWrite();
                ((CreationStyleSync) this.instance).clearEventType();
                return this;
            }

            public Builder clearStyleZips() {
                copyOnWrite();
                ((CreationStyleSync) this.instance).clearStyleZips();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((CreationStyleSync) this.instance).clearWfUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public int getEventType() {
                return ((CreationStyleSync) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public String getStyleZips(int i) {
                return ((CreationStyleSync) this.instance).getStyleZips(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public ByteString getStyleZipsBytes(int i) {
                return ((CreationStyleSync) this.instance).getStyleZipsBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public int getStyleZipsCount() {
                return ((CreationStyleSync) this.instance).getStyleZipsCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public List<String> getStyleZipsList() {
                return Collections.unmodifiableList(((CreationStyleSync) this.instance).getStyleZipsList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public String getWfUnique() {
                return ((CreationStyleSync) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((CreationStyleSync) this.instance).getWfUniqueBytes();
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((CreationStyleSync) this.instance).setEventType(i);
                return this;
            }

            public Builder setStyleZips(int i, String str) {
                copyOnWrite();
                ((CreationStyleSync) this.instance).setStyleZips(i, str);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((CreationStyleSync) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CreationStyleSync) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(CreationStyleSync.DEFAULT_INSTANCE);
            }
        }

        static {
            CreationStyleSync creationStyleSync = new CreationStyleSync();
            DEFAULT_INSTANCE = creationStyleSync;
            GeneratedMessageLite.registerDefaultInstance(CreationStyleSync.class, creationStyleSync);
        }

        private CreationStyleSync() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStyleZips(Iterable<String> iterable) {
            ensureStyleZipsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.styleZips_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStyleZips(String str) {
            str.getClass();
            ensureStyleZipsIsMutable();
            this.styleZips_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStyleZipsBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureStyleZipsIsMutable();
            this.styleZips_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleZips() {
            this.styleZips_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        private void ensureStyleZipsIsMutable() {
            Internal.ProtobufList<String> protobufList = this.styleZips_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.styleZips_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static CreationStyleSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CreationStyleSync parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreationStyleSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CreationStyleSync> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleZips(int i, String str) {
            str.getClass();
            ensureStyleZipsIsMutable();
            this.styleZips_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new CreationStyleSync();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003Ț", new Object[]{"wfUnique_", "eventType_", "styleZips_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CreationStyleSync> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CreationStyleSync.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public String getStyleZips(int i) {
            return this.styleZips_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public ByteString getStyleZipsBytes(int i) {
            return ByteString.copyFromUtf8(this.styleZips_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public int getStyleZipsCount() {
            return this.styleZips_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public List<String> getStyleZipsList() {
            return this.styleZips_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.CreationStyleSyncOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        public static Builder newBuilder(CreationStyleSync creationStyleSync) {
            return DEFAULT_INSTANCE.createBuilder(creationStyleSync);
        }

        public static CreationStyleSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CreationStyleSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CreationStyleSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CreationStyleSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CreationStyleSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CreationStyleSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CreationStyleSync parseFrom(InputStream inputStream) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreationStyleSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CreationStyleSync parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CreationStyleSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CreationStyleSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CreationStyleSyncOrBuilder extends MessageLiteOrBuilder {
        int getEventType();

        String getStyleZips(int i);

        ByteString getStyleZipsBytes(int i);

        int getStyleZipsCount();

        List<String> getStyleZipsList();

        String getWfUnique();

        ByteString getWfUniqueBytes();
    }

    public enum DeviceCategory implements Internal.EnumLite {
        DEVICE_CATEGORY_DEFAULT(0),
        WATCH_OPLUS(1),
        BAND_LX(2),
        WATCH_RS(3),
        WATCH_OPLUS_V2(4),
        WATCH_FREE(5),
        WATCH_V3(6),
        BAND_V2(7),
        WATCH_V4(8),
        WATCH_V4_OVAL(9),
        WATCH_WEAR_OS(10),
        UNRECOGNIZED(-1);

        public static final int BAND_LX_VALUE = 2;
        public static final int BAND_V2_VALUE = 7;
        public static final int DEVICE_CATEGORY_DEFAULT_VALUE = 0;
        public static final int WATCH_FREE_VALUE = 5;
        public static final int WATCH_OPLUS_V2_VALUE = 4;
        public static final int WATCH_OPLUS_VALUE = 1;
        public static final int WATCH_RS_VALUE = 3;
        public static final int WATCH_V3_VALUE = 6;
        public static final int WATCH_V4_OVAL_VALUE = 9;
        public static final int WATCH_V4_VALUE = 8;
        public static final int WATCH_WEAR_OS_VALUE = 10;
        private static final Internal.EnumLiteMap<DeviceCategory> internalValueMap = new Internal.EnumLiteMap<DeviceCategory>() { // from class: com.heytap.health.watch.watchface.proto.Proto.DeviceCategory.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DeviceCategory findValueByNumber(int i) {
                return DeviceCategory.forNumber(i);
            }
        };
        private final int value;

        public static final class DeviceCategoryVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DeviceCategoryVerifier();

            private DeviceCategoryVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DeviceCategory.forNumber(i) != null;
            }
        }

        DeviceCategory(int i) {
            this.value = i;
        }

        public static DeviceCategory forNumber(int i) {
            switch (i) {
                case 0:
                    return DEVICE_CATEGORY_DEFAULT;
                case 1:
                    return WATCH_OPLUS;
                case 2:
                    return BAND_LX;
                case 3:
                    return WATCH_RS;
                case 4:
                    return WATCH_OPLUS_V2;
                case 5:
                    return WATCH_FREE;
                case 6:
                    return WATCH_V3;
                case 7:
                    return BAND_V2;
                case 8:
                    return WATCH_V4;
                case 9:
                    return WATCH_V4_OVAL;
                case 10:
                    return WATCH_WEAR_OS;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DeviceCategory> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DeviceCategoryVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DeviceCategory valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class DeviceInfo extends GeneratedMessageLite<DeviceInfo, Builder> implements DeviceInfoOrBuilder {
        private static final DeviceInfo DEFAULT_INSTANCE;
        public static final int DENSITY_FIELD_NUMBER = 19;
        public static final int DEVICE_APP_VERSION_FIELD_NUMBER = 23;
        public static final int DEVICE_CATEGORY_FIELD_NUMBER = 1;
        public static final int DEVICE_MAC_FIELD_NUMBER = 16;
        public static final int DEVICE_SN_FIELD_NUMBER = 9;
        public static final int DEVICE_UNIQUE_ID_FIELD_NUMBER = 6;
        public static final int FIRMWARE_VERSION_FIELD_NUMBER = 7;
        public static final int HARDWARE_VERSION_FIELD_NUMBER = 8;
        public static final int MODEL_FIELD_NUMBER = 2;
        public static final int MODEL_NAME_FIELD_NUMBER = 3;
        private static volatile Parser<DeviceInfo> PARSER = null;
        public static final int SCALED_DENSITY_FIELD_NUMBER = 20;
        public static final int SCREEN_HEIGHT_FIELD_NUMBER = 18;
        public static final int SCREEN_RADIUS_FIELD_NUMBER = 21;
        public static final int SCREEN_TYPE_FIELD_NUMBER = 22;
        public static final int SCREEN_WIDTH_FIELD_NUMBER = 17;
        public static final int SECRET_KEY_FIELD_NUMBER = 24;
        public static final int SKU_FIELD_NUMBER = 4;
        public static final int SKU_NAME_FIELD_NUMBER = 5;
        private float density_;
        private int deviceAppVersion_;
        private float scaledDensity_;
        private int screenHeight_;
        private int screenRadius_;
        private int screenType_;
        private int screenWidth_;
        private String deviceCategory_ = "";
        private String model_ = "";
        private String modelName_ = "";
        private String sku_ = "";
        private String skuName_ = "";
        private String deviceUniqueId_ = "";
        private String firmwareVersion_ = "";
        private String hardwareVersion_ = "";
        private String deviceSn_ = "";
        private String deviceMac_ = "";
        private String secretKey_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<DeviceInfo, Builder> implements DeviceInfoOrBuilder {
            public Builder clearDensity() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDensity();
                return this;
            }

            public Builder clearDeviceAppVersion() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceAppVersion();
                return this;
            }

            public Builder clearDeviceCategory() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceCategory();
                return this;
            }

            public Builder clearDeviceMac() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceMac();
                return this;
            }

            public Builder clearDeviceSn() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceSn();
                return this;
            }

            public Builder clearDeviceUniqueId() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceUniqueId();
                return this;
            }

            public Builder clearFirmwareVersion() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearFirmwareVersion();
                return this;
            }

            public Builder clearHardwareVersion() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearHardwareVersion();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearModel();
                return this;
            }

            public Builder clearModelName() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearModelName();
                return this;
            }

            public Builder clearScaledDensity() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearScaledDensity();
                return this;
            }

            public Builder clearScreenHeight() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearScreenHeight();
                return this;
            }

            public Builder clearScreenRadius() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearScreenRadius();
                return this;
            }

            public Builder clearScreenType() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearScreenType();
                return this;
            }

            public Builder clearScreenWidth() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearScreenWidth();
                return this;
            }

            public Builder clearSecretKey() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearSecretKey();
                return this;
            }

            public Builder clearSku() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearSku();
                return this;
            }

            public Builder clearSkuName() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearSkuName();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public float getDensity() {
                return ((DeviceInfo) this.instance).getDensity();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public int getDeviceAppVersion() {
                return ((DeviceInfo) this.instance).getDeviceAppVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getDeviceCategory() {
                return ((DeviceInfo) this.instance).getDeviceCategory();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getDeviceCategoryBytes() {
                return ((DeviceInfo) this.instance).getDeviceCategoryBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getDeviceMac() {
                return ((DeviceInfo) this.instance).getDeviceMac();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getDeviceMacBytes() {
                return ((DeviceInfo) this.instance).getDeviceMacBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getDeviceSn() {
                return ((DeviceInfo) this.instance).getDeviceSn();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getDeviceSnBytes() {
                return ((DeviceInfo) this.instance).getDeviceSnBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getDeviceUniqueId() {
                return ((DeviceInfo) this.instance).getDeviceUniqueId();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getDeviceUniqueIdBytes() {
                return ((DeviceInfo) this.instance).getDeviceUniqueIdBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getFirmwareVersion() {
                return ((DeviceInfo) this.instance).getFirmwareVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getFirmwareVersionBytes() {
                return ((DeviceInfo) this.instance).getFirmwareVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getHardwareVersion() {
                return ((DeviceInfo) this.instance).getHardwareVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getHardwareVersionBytes() {
                return ((DeviceInfo) this.instance).getHardwareVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getModel() {
                return ((DeviceInfo) this.instance).getModel();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getModelBytes() {
                return ((DeviceInfo) this.instance).getModelBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getModelName() {
                return ((DeviceInfo) this.instance).getModelName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getModelNameBytes() {
                return ((DeviceInfo) this.instance).getModelNameBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public float getScaledDensity() {
                return ((DeviceInfo) this.instance).getScaledDensity();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public int getScreenHeight() {
                return ((DeviceInfo) this.instance).getScreenHeight();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public int getScreenRadius() {
                return ((DeviceInfo) this.instance).getScreenRadius();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ScreenType getScreenType() {
                return ((DeviceInfo) this.instance).getScreenType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public int getScreenTypeValue() {
                return ((DeviceInfo) this.instance).getScreenTypeValue();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public int getScreenWidth() {
                return ((DeviceInfo) this.instance).getScreenWidth();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getSecretKey() {
                return ((DeviceInfo) this.instance).getSecretKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getSecretKeyBytes() {
                return ((DeviceInfo) this.instance).getSecretKeyBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getSku() {
                return ((DeviceInfo) this.instance).getSku();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getSkuBytes() {
                return ((DeviceInfo) this.instance).getSkuBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public String getSkuName() {
                return ((DeviceInfo) this.instance).getSkuName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
            public ByteString getSkuNameBytes() {
                return ((DeviceInfo) this.instance).getSkuNameBytes();
            }

            public Builder setDensity(float f) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDensity(f);
                return this;
            }

            public Builder setDeviceAppVersion(int i) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceAppVersion(i);
                return this;
            }

            public Builder setDeviceCategory(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceCategory(str);
                return this;
            }

            public Builder setDeviceCategoryBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceCategoryBytes(byteString);
                return this;
            }

            public Builder setDeviceMac(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceMac(str);
                return this;
            }

            public Builder setDeviceMacBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceMacBytes(byteString);
                return this;
            }

            public Builder setDeviceSn(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceSn(str);
                return this;
            }

            public Builder setDeviceSnBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceSnBytes(byteString);
                return this;
            }

            public Builder setDeviceUniqueId(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceUniqueId(str);
                return this;
            }

            public Builder setDeviceUniqueIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceUniqueIdBytes(byteString);
                return this;
            }

            public Builder setFirmwareVersion(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setFirmwareVersion(str);
                return this;
            }

            public Builder setFirmwareVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setFirmwareVersionBytes(byteString);
                return this;
            }

            public Builder setHardwareVersion(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setHardwareVersion(str);
                return this;
            }

            public Builder setHardwareVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setHardwareVersionBytes(byteString);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setModelBytes(byteString);
                return this;
            }

            public Builder setModelName(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setModelName(str);
                return this;
            }

            public Builder setModelNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setModelNameBytes(byteString);
                return this;
            }

            public Builder setScaledDensity(float f) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScaledDensity(f);
                return this;
            }

            public Builder setScreenHeight(int i) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScreenHeight(i);
                return this;
            }

            public Builder setScreenRadius(int i) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScreenRadius(i);
                return this;
            }

            public Builder setScreenType(ScreenType screenType) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScreenType(screenType);
                return this;
            }

            public Builder setScreenTypeValue(int i) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScreenTypeValue(i);
                return this;
            }

            public Builder setScreenWidth(int i) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setScreenWidth(i);
                return this;
            }

            public Builder setSecretKey(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSecretKey(str);
                return this;
            }

            public Builder setSecretKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSecretKeyBytes(byteString);
                return this;
            }

            public Builder setSku(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSku(str);
                return this;
            }

            public Builder setSkuBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSkuBytes(byteString);
                return this;
            }

            public Builder setSkuName(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSkuName(str);
                return this;
            }

            public Builder setSkuNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSkuNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(DeviceInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            DeviceInfo deviceInfo = new DeviceInfo();
            DEFAULT_INSTANCE = deviceInfo;
            GeneratedMessageLite.registerDefaultInstance(DeviceInfo.class, deviceInfo);
        }

        private DeviceInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDensity() {
            this.density_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceAppVersion() {
            this.deviceAppVersion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceCategory() {
            this.deviceCategory_ = getDefaultInstance().getDeviceCategory();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceMac() {
            this.deviceMac_ = getDefaultInstance().getDeviceMac();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceSn() {
            this.deviceSn_ = getDefaultInstance().getDeviceSn();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceUniqueId() {
            this.deviceUniqueId_ = getDefaultInstance().getDeviceUniqueId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFirmwareVersion() {
            this.firmwareVersion_ = getDefaultInstance().getFirmwareVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHardwareVersion() {
            this.hardwareVersion_ = getDefaultInstance().getHardwareVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModelName() {
            this.modelName_ = getDefaultInstance().getModelName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScaledDensity() {
            this.scaledDensity_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenHeight() {
            this.screenHeight_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenRadius() {
            this.screenRadius_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenType() {
            this.screenType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenWidth() {
            this.screenWidth_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecretKey() {
            this.secretKey_ = getDefaultInstance().getSecretKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSku() {
            this.sku_ = getDefaultInstance().getSku();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSkuName() {
            this.skuName_ = getDefaultInstance().getSkuName();
        }

        public static DeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DeviceInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDensity(float f) {
            this.density_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceAppVersion(int i) {
            this.deviceAppVersion_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceCategory(String str) {
            str.getClass();
            this.deviceCategory_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceCategoryBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceCategory_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceMac(String str) {
            str.getClass();
            this.deviceMac_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceMacBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceMac_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceSn(String str) {
            str.getClass();
            this.deviceSn_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceSnBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceSn_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceUniqueId(String str) {
            str.getClass();
            this.deviceUniqueId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceUniqueIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceUniqueId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirmwareVersion(String str) {
            str.getClass();
            this.firmwareVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirmwareVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.firmwareVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHardwareVersion(String str) {
            str.getClass();
            this.hardwareVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHardwareVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.hardwareVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.model_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelName(String str) {
            str.getClass();
            this.modelName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.modelName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScaledDensity(float f) {
            this.scaledDensity_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenHeight(int i) {
            this.screenHeight_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenRadius(int i) {
            this.screenRadius_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenType(ScreenType screenType) {
            this.screenType_ = screenType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenTypeValue(int i) {
            this.screenType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenWidth(int i) {
            this.screenWidth_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecretKey(String str) {
            str.getClass();
            this.secretKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecretKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.secretKey_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSku(String str) {
            str.getClass();
            this.sku_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkuBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sku_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkuName(String str) {
            str.getClass();
            this.skuName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkuNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.skuName_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new DeviceInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0000\u0001\u0018\u0012\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\u0010Ȉ\u0011\u0004\u0012\u0004\u0013\u0001\u0014\u0001\u0015\u0004\u0016\f\u0017\u0004\u0018Ȉ", new Object[]{"deviceCategory_", "model_", "modelName_", "sku_", "skuName_", "deviceUniqueId_", "firmwareVersion_", "hardwareVersion_", "deviceSn_", "deviceMac_", "screenWidth_", "screenHeight_", "density_", "scaledDensity_", "screenRadius_", "screenType_", "deviceAppVersion_", "secretKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DeviceInfo.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public float getDensity() {
            return this.density_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public int getDeviceAppVersion() {
            return this.deviceAppVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getDeviceCategory() {
            return this.deviceCategory_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getDeviceCategoryBytes() {
            return ByteString.copyFromUtf8(this.deviceCategory_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getDeviceMac() {
            return this.deviceMac_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getDeviceMacBytes() {
            return ByteString.copyFromUtf8(this.deviceMac_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getDeviceSn() {
            return this.deviceSn_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getDeviceSnBytes() {
            return ByteString.copyFromUtf8(this.deviceSn_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getDeviceUniqueId() {
            return this.deviceUniqueId_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getDeviceUniqueIdBytes() {
            return ByteString.copyFromUtf8(this.deviceUniqueId_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getFirmwareVersion() {
            return this.firmwareVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getFirmwareVersionBytes() {
            return ByteString.copyFromUtf8(this.firmwareVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getHardwareVersion() {
            return this.hardwareVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getHardwareVersionBytes() {
            return ByteString.copyFromUtf8(this.hardwareVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getModelName() {
            return this.modelName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getModelNameBytes() {
            return ByteString.copyFromUtf8(this.modelName_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public float getScaledDensity() {
            return this.scaledDensity_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public int getScreenHeight() {
            return this.screenHeight_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public int getScreenRadius() {
            return this.screenRadius_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ScreenType getScreenType() {
            ScreenType screenTypeForNumber = ScreenType.forNumber(this.screenType_);
            return screenTypeForNumber == null ? ScreenType.UNRECOGNIZED : screenTypeForNumber;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public int getScreenTypeValue() {
            return this.screenType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public int getScreenWidth() {
            return this.screenWidth_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getSecretKey() {
            return this.secretKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getSecretKeyBytes() {
            return ByteString.copyFromUtf8(this.secretKey_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getSku() {
            return this.sku_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getSkuBytes() {
            return ByteString.copyFromUtf8(this.sku_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public String getSkuName() {
            return this.skuName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.DeviceInfoOrBuilder
        public ByteString getSkuNameBytes() {
            return ByteString.copyFromUtf8(this.skuName_);
        }

        public static Builder newBuilder(DeviceInfo deviceInfo) {
            return DEFAULT_INSTANCE.createBuilder(deviceInfo);
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(InputStream inputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DeviceInfoOrBuilder extends MessageLiteOrBuilder {
        float getDensity();

        int getDeviceAppVersion();

        String getDeviceCategory();

        ByteString getDeviceCategoryBytes();

        String getDeviceMac();

        ByteString getDeviceMacBytes();

        String getDeviceSn();

        ByteString getDeviceSnBytes();

        String getDeviceUniqueId();

        ByteString getDeviceUniqueIdBytes();

        String getFirmwareVersion();

        ByteString getFirmwareVersionBytes();

        String getHardwareVersion();

        ByteString getHardwareVersionBytes();

        String getModel();

        ByteString getModelBytes();

        String getModelName();

        ByteString getModelNameBytes();

        float getScaledDensity();

        int getScreenHeight();

        int getScreenRadius();

        ScreenType getScreenType();

        int getScreenTypeValue();

        int getScreenWidth();

        String getSecretKey();

        ByteString getSecretKeyBytes();

        String getSku();

        ByteString getSkuBytes();

        String getSkuName();

        ByteString getSkuNameBytes();
    }

    public static final class InstallStatusResp extends GeneratedMessageLite<InstallStatusResp, Builder> implements InstallStatusRespOrBuilder {
        private static final InstallStatusResp DEFAULT_INSTANCE;
        public static final int INSTALL_RESULT_FIELD_NUMBER = 2;
        private static volatile Parser<InstallStatusResp> PARSER = null;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        private int installResult_;
        private String wfUnique_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<InstallStatusResp, Builder> implements InstallStatusRespOrBuilder {
            public Builder clearInstallResult() {
                copyOnWrite();
                ((InstallStatusResp) this.instance).clearInstallResult();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((InstallStatusResp) this.instance).clearWfUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
            public int getInstallResult() {
                return ((InstallStatusResp) this.instance).getInstallResult();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
            public String getWfUnique() {
                return ((InstallStatusResp) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((InstallStatusResp) this.instance).getWfUniqueBytes();
            }

            public Builder setInstallResult(int i) {
                copyOnWrite();
                ((InstallStatusResp) this.instance).setInstallResult(i);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((InstallStatusResp) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((InstallStatusResp) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(InstallStatusResp.DEFAULT_INSTANCE);
            }
        }

        static {
            InstallStatusResp installStatusResp = new InstallStatusResp();
            DEFAULT_INSTANCE = installStatusResp;
            GeneratedMessageLite.registerDefaultInstance(InstallStatusResp.class, installStatusResp);
        }

        private InstallStatusResp() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInstallResult() {
            this.installResult_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        public static InstallStatusResp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InstallStatusResp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InstallStatusResp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<InstallStatusResp> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInstallResult(int i) {
            this.installResult_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new InstallStatusResp();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"wfUnique_", "installResult_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<InstallStatusResp> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (InstallStatusResp.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
        public int getInstallResult() {
            return this.installResult_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        public static Builder newBuilder(InstallStatusResp installStatusResp) {
            return DEFAULT_INSTANCE.createBuilder(installStatusResp);
        }

        public static InstallStatusResp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InstallStatusResp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static InstallStatusResp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static InstallStatusResp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static InstallStatusResp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static InstallStatusResp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static InstallStatusResp parseFrom(InputStream inputStream) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InstallStatusResp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static InstallStatusResp parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static InstallStatusResp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InstallStatusResp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public enum InstallStatusRespCode implements Internal.EnumLite {
        CHECK_FAILED(0),
        CHECK_SUCCESS(1),
        START_INSTALL(2),
        INSTALL_SUCCESS(3),
        INSTALL_FAILED(4),
        UNRECOGNIZED(-1);

        public static final int CHECK_FAILED_VALUE = 0;
        public static final int CHECK_SUCCESS_VALUE = 1;
        public static final int INSTALL_FAILED_VALUE = 4;
        public static final int INSTALL_SUCCESS_VALUE = 3;
        public static final int START_INSTALL_VALUE = 2;
        private static final Internal.EnumLiteMap<InstallStatusRespCode> internalValueMap = new Internal.EnumLiteMap<InstallStatusRespCode>() { // from class: com.heytap.health.watch.watchface.proto.Proto.InstallStatusRespCode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public InstallStatusRespCode findValueByNumber(int i) {
                return InstallStatusRespCode.forNumber(i);
            }
        };
        private final int value;

        public static final class InstallStatusRespCodeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new InstallStatusRespCodeVerifier();

            private InstallStatusRespCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return InstallStatusRespCode.forNumber(i) != null;
            }
        }

        InstallStatusRespCode(int i) {
            this.value = i;
        }

        public static InstallStatusRespCode forNumber(int i) {
            if (i == 0) {
                return CHECK_FAILED;
            }
            if (i == 1) {
                return CHECK_SUCCESS;
            }
            if (i == 2) {
                return START_INSTALL;
            }
            if (i == 3) {
                return INSTALL_SUCCESS;
            }
            if (i != 4) {
                return null;
            }
            return INSTALL_FAILED;
        }

        public static Internal.EnumLiteMap<InstallStatusRespCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return InstallStatusRespCodeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static InstallStatusRespCode valueOf(int i) {
            return forNumber(i);
        }
    }

    public interface InstallStatusRespOrBuilder extends MessageLiteOrBuilder {
        int getInstallResult();

        String getWfUnique();

        ByteString getWfUniqueBytes();
    }

    public static final class LocationEvent extends GeneratedMessageLite<LocationEvent, Builder> implements LocationEventOrBuilder {
        public static final int ADDRESS_FIELD_NUMBER = 6;
        public static final int CANLOCATION_FIELD_NUMBER = 7;
        public static final int CITY_FIELD_NUMBER = 4;
        private static final LocationEvent DEFAULT_INSTANCE;
        public static final int DISTRICT_FIELD_NUMBER = 5;
        public static final int LATITUDE_FIELD_NUMBER = 1;
        public static final int LONGITUDE_FIELD_NUMBER = 2;
        private static volatile Parser<LocationEvent> PARSER = null;
        public static final int PROVINCE_FIELD_NUMBER = 3;
        private boolean canLocation_;
        private double latitude_;
        private double longitude_;
        private String province_ = "";
        private String city_ = "";
        private String district_ = "";
        private String address_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<LocationEvent, Builder> implements LocationEventOrBuilder {
            public Builder clearAddress() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearAddress();
                return this;
            }

            public Builder clearCanLocation() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearCanLocation();
                return this;
            }

            public Builder clearCity() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearCity();
                return this;
            }

            public Builder clearDistrict() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearDistrict();
                return this;
            }

            public Builder clearLatitude() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearLatitude();
                return this;
            }

            public Builder clearLongitude() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearLongitude();
                return this;
            }

            public Builder clearProvince() {
                copyOnWrite();
                ((LocationEvent) this.instance).clearProvince();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public String getAddress() {
                return ((LocationEvent) this.instance).getAddress();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public ByteString getAddressBytes() {
                return ((LocationEvent) this.instance).getAddressBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public boolean getCanLocation() {
                return ((LocationEvent) this.instance).getCanLocation();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public String getCity() {
                return ((LocationEvent) this.instance).getCity();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public ByteString getCityBytes() {
                return ((LocationEvent) this.instance).getCityBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public String getDistrict() {
                return ((LocationEvent) this.instance).getDistrict();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public ByteString getDistrictBytes() {
                return ((LocationEvent) this.instance).getDistrictBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public double getLatitude() {
                return ((LocationEvent) this.instance).getLatitude();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public double getLongitude() {
                return ((LocationEvent) this.instance).getLongitude();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public String getProvince() {
                return ((LocationEvent) this.instance).getProvince();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
            public ByteString getProvinceBytes() {
                return ((LocationEvent) this.instance).getProvinceBytes();
            }

            public Builder setAddress(String str) {
                copyOnWrite();
                ((LocationEvent) this.instance).setAddress(str);
                return this;
            }

            public Builder setAddressBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocationEvent) this.instance).setAddressBytes(byteString);
                return this;
            }

            public Builder setCanLocation(boolean z) {
                copyOnWrite();
                ((LocationEvent) this.instance).setCanLocation(z);
                return this;
            }

            public Builder setCity(String str) {
                copyOnWrite();
                ((LocationEvent) this.instance).setCity(str);
                return this;
            }

            public Builder setCityBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocationEvent) this.instance).setCityBytes(byteString);
                return this;
            }

            public Builder setDistrict(String str) {
                copyOnWrite();
                ((LocationEvent) this.instance).setDistrict(str);
                return this;
            }

            public Builder setDistrictBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocationEvent) this.instance).setDistrictBytes(byteString);
                return this;
            }

            public Builder setLatitude(double d) {
                copyOnWrite();
                ((LocationEvent) this.instance).setLatitude(d);
                return this;
            }

            public Builder setLongitude(double d) {
                copyOnWrite();
                ((LocationEvent) this.instance).setLongitude(d);
                return this;
            }

            public Builder setProvince(String str) {
                copyOnWrite();
                ((LocationEvent) this.instance).setProvince(str);
                return this;
            }

            public Builder setProvinceBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocationEvent) this.instance).setProvinceBytes(byteString);
                return this;
            }

            private Builder() {
                super(LocationEvent.DEFAULT_INSTANCE);
            }
        }

        static {
            LocationEvent locationEvent = new LocationEvent();
            DEFAULT_INSTANCE = locationEvent;
            GeneratedMessageLite.registerDefaultInstance(LocationEvent.class, locationEvent);
        }

        private LocationEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAddress() {
            this.address_ = getDefaultInstance().getAddress();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanLocation() {
            this.canLocation_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCity() {
            this.city_ = getDefaultInstance().getCity();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDistrict() {
            this.district_ = getDefaultInstance().getDistrict();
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
        public void clearProvince() {
            this.province_ = getDefaultInstance().getProvince();
        }

        public static LocationEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LocationEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocationEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LocationEvent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAddress(String str) {
            str.getClass();
            this.address_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAddressBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.address_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanLocation(boolean z) {
            this.canLocation_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCity(String str) {
            str.getClass();
            this.city_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCityBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.city_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistrict(String str) {
            str.getClass();
            this.district_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDistrictBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.district_ = byteString.toStringUtf8();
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
        public void setProvince(String str) {
            str.getClass();
            this.province_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProvinceBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.province_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LocationEvent();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u0007", new Object[]{"latitude_", "longitude_", "province_", "city_", "district_", "address_", "canLocation_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LocationEvent> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LocationEvent.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public String getAddress() {
            return this.address_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public ByteString getAddressBytes() {
            return ByteString.copyFromUtf8(this.address_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public boolean getCanLocation() {
            return this.canLocation_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public String getCity() {
            return this.city_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public ByteString getCityBytes() {
            return ByteString.copyFromUtf8(this.city_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public String getDistrict() {
            return this.district_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public ByteString getDistrictBytes() {
            return ByteString.copyFromUtf8(this.district_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public String getProvince() {
            return this.province_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.LocationEventOrBuilder
        public ByteString getProvinceBytes() {
            return ByteString.copyFromUtf8(this.province_);
        }

        public static Builder newBuilder(LocationEvent locationEvent) {
            return DEFAULT_INSTANCE.createBuilder(locationEvent);
        }

        public static LocationEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocationEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LocationEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LocationEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LocationEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LocationEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LocationEvent parseFrom(InputStream inputStream) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocationEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocationEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LocationEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocationEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LocationEventOrBuilder extends MessageLiteOrBuilder {
        String getAddress();

        ByteString getAddressBytes();

        boolean getCanLocation();

        String getCity();

        ByteString getCityBytes();

        String getDistrict();

        ByteString getDistrictBytes();

        double getLatitude();

        double getLongitude();

        String getProvince();

        ByteString getProvinceBytes();
    }

    public static final class MessageBody extends GeneratedMessageLite<MessageBody, Builder> implements MessageBodyOrBuilder {
        public static final int ACTION_EVENT_FIELD_NUMBER = 2;
        public static final int ALBUM_EVENT_FIELD_NUMBER = 3;
        private static final MessageBody DEFAULT_INSTANCE;
        public static final int LOCATION_EVENT_FIELD_NUMBER = 5;
        private static volatile Parser<MessageBody> PARSER = null;
        public static final int RESERVED_EXTRA_FIELD_NUMBER = 4;
        public static final int STATUS_SYNC_FIELD_NUMBER = 1;
        public static final int WATCH_FACE_CHANGED_EVENT_FIELD_NUMBER = 7;
        private WatchFacesActionEvent actionEvent_;
        private AlbumEvent albumEvent_;
        private int bitField0_;
        private LocationEvent locationEvent_;
        private String reservedExtra_ = "";
        private WatchFacesStatusSync statusSync_;
        private WatchFaceChangedEvent watchFaceChangedEvent_;

        public static final class Builder extends GeneratedMessageLite.Builder<MessageBody, Builder> implements MessageBodyOrBuilder {
            public Builder clearActionEvent() {
                copyOnWrite();
                ((MessageBody) this.instance).clearActionEvent();
                return this;
            }

            public Builder clearAlbumEvent() {
                copyOnWrite();
                ((MessageBody) this.instance).clearAlbumEvent();
                return this;
            }

            public Builder clearLocationEvent() {
                copyOnWrite();
                ((MessageBody) this.instance).clearLocationEvent();
                return this;
            }

            public Builder clearReservedExtra() {
                copyOnWrite();
                ((MessageBody) this.instance).clearReservedExtra();
                return this;
            }

            public Builder clearStatusSync() {
                copyOnWrite();
                ((MessageBody) this.instance).clearStatusSync();
                return this;
            }

            public Builder clearWatchFaceChangedEvent() {
                copyOnWrite();
                ((MessageBody) this.instance).clearWatchFaceChangedEvent();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public WatchFacesActionEvent getActionEvent() {
                return ((MessageBody) this.instance).getActionEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public AlbumEvent getAlbumEvent() {
                return ((MessageBody) this.instance).getAlbumEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public LocationEvent getLocationEvent() {
                return ((MessageBody) this.instance).getLocationEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public String getReservedExtra() {
                return ((MessageBody) this.instance).getReservedExtra();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public ByteString getReservedExtraBytes() {
                return ((MessageBody) this.instance).getReservedExtraBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public WatchFacesStatusSync getStatusSync() {
                return ((MessageBody) this.instance).getStatusSync();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public WatchFaceChangedEvent getWatchFaceChangedEvent() {
                return ((MessageBody) this.instance).getWatchFaceChangedEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public boolean hasActionEvent() {
                return ((MessageBody) this.instance).hasActionEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public boolean hasAlbumEvent() {
                return ((MessageBody) this.instance).hasAlbumEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public boolean hasLocationEvent() {
                return ((MessageBody) this.instance).hasLocationEvent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public boolean hasStatusSync() {
                return ((MessageBody) this.instance).hasStatusSync();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
            public boolean hasWatchFaceChangedEvent() {
                return ((MessageBody) this.instance).hasWatchFaceChangedEvent();
            }

            public Builder mergeActionEvent(WatchFacesActionEvent watchFacesActionEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).mergeActionEvent(watchFacesActionEvent);
                return this;
            }

            public Builder mergeAlbumEvent(AlbumEvent albumEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).mergeAlbumEvent(albumEvent);
                return this;
            }

            public Builder mergeLocationEvent(LocationEvent locationEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).mergeLocationEvent(locationEvent);
                return this;
            }

            public Builder mergeStatusSync(WatchFacesStatusSync watchFacesStatusSync) {
                copyOnWrite();
                ((MessageBody) this.instance).mergeStatusSync(watchFacesStatusSync);
                return this;
            }

            public Builder mergeWatchFaceChangedEvent(WatchFaceChangedEvent watchFaceChangedEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).mergeWatchFaceChangedEvent(watchFaceChangedEvent);
                return this;
            }

            public Builder setActionEvent(WatchFacesActionEvent watchFacesActionEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).setActionEvent(watchFacesActionEvent);
                return this;
            }

            public Builder setAlbumEvent(AlbumEvent albumEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).setAlbumEvent(albumEvent);
                return this;
            }

            public Builder setLocationEvent(LocationEvent locationEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).setLocationEvent(locationEvent);
                return this;
            }

            public Builder setReservedExtra(String str) {
                copyOnWrite();
                ((MessageBody) this.instance).setReservedExtra(str);
                return this;
            }

            public Builder setReservedExtraBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MessageBody) this.instance).setReservedExtraBytes(byteString);
                return this;
            }

            public Builder setStatusSync(WatchFacesStatusSync watchFacesStatusSync) {
                copyOnWrite();
                ((MessageBody) this.instance).setStatusSync(watchFacesStatusSync);
                return this;
            }

            public Builder setWatchFaceChangedEvent(WatchFaceChangedEvent watchFaceChangedEvent) {
                copyOnWrite();
                ((MessageBody) this.instance).setWatchFaceChangedEvent(watchFaceChangedEvent);
                return this;
            }

            private Builder() {
                super(MessageBody.DEFAULT_INSTANCE);
            }

            public Builder setActionEvent(WatchFacesActionEvent.Builder builder) {
                copyOnWrite();
                ((MessageBody) this.instance).setActionEvent(builder.build());
                return this;
            }

            public Builder setAlbumEvent(AlbumEvent.Builder builder) {
                copyOnWrite();
                ((MessageBody) this.instance).setAlbumEvent(builder.build());
                return this;
            }

            public Builder setLocationEvent(LocationEvent.Builder builder) {
                copyOnWrite();
                ((MessageBody) this.instance).setLocationEvent(builder.build());
                return this;
            }

            public Builder setStatusSync(WatchFacesStatusSync.Builder builder) {
                copyOnWrite();
                ((MessageBody) this.instance).setStatusSync(builder.build());
                return this;
            }

            public Builder setWatchFaceChangedEvent(WatchFaceChangedEvent.Builder builder) {
                copyOnWrite();
                ((MessageBody) this.instance).setWatchFaceChangedEvent(builder.build());
                return this;
            }
        }

        static {
            MessageBody messageBody = new MessageBody();
            DEFAULT_INSTANCE = messageBody;
            GeneratedMessageLite.registerDefaultInstance(MessageBody.class, messageBody);
        }

        private MessageBody() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionEvent() {
            this.actionEvent_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlbumEvent() {
            this.albumEvent_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocationEvent() {
            this.locationEvent_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedExtra() {
            this.reservedExtra_ = getDefaultInstance().getReservedExtra();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatusSync() {
            this.statusSync_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaceChangedEvent() {
            this.watchFaceChangedEvent_ = null;
            this.bitField0_ &= -17;
        }

        public static MessageBody getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeActionEvent(WatchFacesActionEvent watchFacesActionEvent) {
            watchFacesActionEvent.getClass();
            WatchFacesActionEvent watchFacesActionEvent2 = this.actionEvent_;
            if (watchFacesActionEvent2 == null || watchFacesActionEvent2 == WatchFacesActionEvent.getDefaultInstance()) {
                this.actionEvent_ = watchFacesActionEvent;
            } else {
                this.actionEvent_ = WatchFacesActionEvent.newBuilder(this.actionEvent_).mergeFrom((WatchFacesActionEvent.Builder) watchFacesActionEvent).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAlbumEvent(AlbumEvent albumEvent) {
            albumEvent.getClass();
            AlbumEvent albumEvent2 = this.albumEvent_;
            if (albumEvent2 == null || albumEvent2 == AlbumEvent.getDefaultInstance()) {
                this.albumEvent_ = albumEvent;
            } else {
                this.albumEvent_ = AlbumEvent.newBuilder(this.albumEvent_).mergeFrom((AlbumEvent.Builder) albumEvent).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeLocationEvent(LocationEvent locationEvent) {
            locationEvent.getClass();
            LocationEvent locationEvent2 = this.locationEvent_;
            if (locationEvent2 == null || locationEvent2 == LocationEvent.getDefaultInstance()) {
                this.locationEvent_ = locationEvent;
            } else {
                this.locationEvent_ = LocationEvent.newBuilder(this.locationEvent_).mergeFrom((LocationEvent.Builder) locationEvent).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStatusSync(WatchFacesStatusSync watchFacesStatusSync) {
            watchFacesStatusSync.getClass();
            WatchFacesStatusSync watchFacesStatusSync2 = this.statusSync_;
            if (watchFacesStatusSync2 == null || watchFacesStatusSync2 == WatchFacesStatusSync.getDefaultInstance()) {
                this.statusSync_ = watchFacesStatusSync;
            } else {
                this.statusSync_ = WatchFacesStatusSync.newBuilder(this.statusSync_).mergeFrom((WatchFacesStatusSync.Builder) watchFacesStatusSync).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchFaceChangedEvent(WatchFaceChangedEvent watchFaceChangedEvent) {
            watchFaceChangedEvent.getClass();
            WatchFaceChangedEvent watchFaceChangedEvent2 = this.watchFaceChangedEvent_;
            if (watchFaceChangedEvent2 == null || watchFaceChangedEvent2 == WatchFaceChangedEvent.getDefaultInstance()) {
                this.watchFaceChangedEvent_ = watchFaceChangedEvent;
            } else {
                this.watchFaceChangedEvent_ = WatchFaceChangedEvent.newBuilder(this.watchFaceChangedEvent_).mergeFrom((WatchFaceChangedEvent.Builder) watchFaceChangedEvent).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MessageBody parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageBody parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MessageBody> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionEvent(WatchFacesActionEvent watchFacesActionEvent) {
            watchFacesActionEvent.getClass();
            this.actionEvent_ = watchFacesActionEvent;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumEvent(AlbumEvent albumEvent) {
            albumEvent.getClass();
            this.albumEvent_ = albumEvent;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocationEvent(LocationEvent locationEvent) {
            locationEvent.getClass();
            this.locationEvent_ = locationEvent;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedExtra(String str) {
            str.getClass();
            this.reservedExtra_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedExtraBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.reservedExtra_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusSync(WatchFacesStatusSync watchFacesStatusSync) {
            watchFacesStatusSync.getClass();
            this.statusSync_ = watchFacesStatusSync;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceChangedEvent(WatchFaceChangedEvent watchFaceChangedEvent) {
            watchFaceChangedEvent.getClass();
            this.watchFaceChangedEvent_ = watchFaceChangedEvent;
            this.bitField0_ |= 16;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MessageBody();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004Ȉ\u0005ဉ\u0003\u0007ဉ\u0004", new Object[]{"bitField0_", "statusSync_", "actionEvent_", "albumEvent_", "reservedExtra_", "locationEvent_", "watchFaceChangedEvent_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageBody> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MessageBody.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public WatchFacesActionEvent getActionEvent() {
            WatchFacesActionEvent watchFacesActionEvent = this.actionEvent_;
            return watchFacesActionEvent == null ? WatchFacesActionEvent.getDefaultInstance() : watchFacesActionEvent;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public AlbumEvent getAlbumEvent() {
            AlbumEvent albumEvent = this.albumEvent_;
            return albumEvent == null ? AlbumEvent.getDefaultInstance() : albumEvent;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public LocationEvent getLocationEvent() {
            LocationEvent locationEvent = this.locationEvent_;
            return locationEvent == null ? LocationEvent.getDefaultInstance() : locationEvent;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public String getReservedExtra() {
            return this.reservedExtra_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public ByteString getReservedExtraBytes() {
            return ByteString.copyFromUtf8(this.reservedExtra_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public WatchFacesStatusSync getStatusSync() {
            WatchFacesStatusSync watchFacesStatusSync = this.statusSync_;
            return watchFacesStatusSync == null ? WatchFacesStatusSync.getDefaultInstance() : watchFacesStatusSync;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public WatchFaceChangedEvent getWatchFaceChangedEvent() {
            WatchFaceChangedEvent watchFaceChangedEvent = this.watchFaceChangedEvent_;
            return watchFaceChangedEvent == null ? WatchFaceChangedEvent.getDefaultInstance() : watchFaceChangedEvent;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public boolean hasActionEvent() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public boolean hasAlbumEvent() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public boolean hasLocationEvent() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public boolean hasStatusSync() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageBodyOrBuilder
        public boolean hasWatchFaceChangedEvent() {
            return (this.bitField0_ & 16) != 0;
        }

        public static Builder newBuilder(MessageBody messageBody) {
            return DEFAULT_INSTANCE.createBuilder(messageBody);
        }

        public static MessageBody parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageBody parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MessageBody parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MessageBody parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MessageBody parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MessageBody parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MessageBody parseFrom(InputStream inputStream) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageBody parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageBody parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MessageBody parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MessageBodyOrBuilder extends MessageLiteOrBuilder {
        WatchFacesActionEvent getActionEvent();

        AlbumEvent getAlbumEvent();

        LocationEvent getLocationEvent();

        String getReservedExtra();

        ByteString getReservedExtraBytes();

        WatchFacesStatusSync getStatusSync();

        WatchFaceChangedEvent getWatchFaceChangedEvent();

        boolean hasActionEvent();

        boolean hasAlbumEvent();

        boolean hasLocationEvent();

        boolean hasStatusSync();

        boolean hasWatchFaceChangedEvent();
    }

    public static final class MessageEnhanceBody extends GeneratedMessageLite<MessageEnhanceBody, Builder> implements MessageEnhanceBodyOrBuilder {
        public static final int ALBUM_EVENT_MSG_FIELD_NUMBER = 3;
        public static final int APP_CHANGE_EVENT_MSG_FIELD_NUMBER = 6;
        public static final int ASK_STATUS_MSG_FIELD_NUMBER = 7;
        public static final int ASK_STATUS_RESP_MSG_FIELD_NUMBER = 8;
        public static final int BASE_EVENT_MSG_FIELD_NUMBER = 2;
        private static final MessageEnhanceBody DEFAULT_INSTANCE;
        public static final int DEVICE_INFO_FIELD_NUMBER = 1;
        public static final int EDIT_CONFIG_REQUEST_FIELD_NUMBER = 14;
        public static final int EDIT_CONFIG_RESPONSE_FIELD_NUMBER = 15;
        public static final int INSTALL_STATUS_RESP_MSG_FIELD_NUMBER = 9;
        public static final int OUTFIT_EVENT_MSG_FIELD_NUMBER = 4;
        private static volatile Parser<MessageEnhanceBody> PARSER = null;
        public static final int PAY_INFO_FIELD_NUMBER = 13;
        public static final int RESERVED_EXTRA_FIELD_NUMBER = 153;
        public static final int RESOURCE_SYNC_MSG_FIELD_NUMBER = 10;
        public static final int STYLE_SYNC_MSG_FIELD_NUMBER = 11;
        public static final int SYNC_EVENT_MSG_FIELD_NUMBER = 5;
        public static final int SYNC_MODE_FIELD_NUMBER = 12;
        public static final int WATCH_PULL_EDIT_REQUEST_FIELD_NUMBER = 18;
        public static final int WIDGET_LIST_RESPONSE_FIELD_NUMBER = 17;
        public static final int WIDGET_LIST_SUPPORT_REQUEST_FIELD_NUMBER = 16;
        public static final int WRISTFREESCREENONSTATUSSYNC_FIELD_NUMBER = 19;
        private AlbumEventMessage albumEventMsg_;
        private AppChangeEventMessage appChangeEventMsg_;
        private AskStatus askStatusMsg_;
        private AskStatusResp askStatusRespMsg_;
        private WfBaseEventMessage baseEventMsg_;
        private int bitField0_;
        private DeviceInfo deviceInfo_;
        private WfEditConfigRequest editConfigRequest_;
        private WfEditConfigMessage editConfigResponse_;
        private InstallStatusResp installStatusRespMsg_;
        private OutfitEventMessage outfitEventMsg_;
        private WfPayInfo payInfo_;
        private String reservedExtra_ = "";
        private CreationResourceSync resourceSyncMsg_;
        private CreationStyleSync styleSyncMsg_;
        private SyncEventMessage syncEventMsg_;
        private SyncMode syncMode_;
        private WatchPullEditRequest watchPullEditRequest_;
        private WidgetListSupportResponse widgetListResponse_;
        private WidgetListSupportRequest widgetListSupportRequest_;
        private WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync_;

        public static final class Builder extends GeneratedMessageLite.Builder<MessageEnhanceBody, Builder> implements MessageEnhanceBodyOrBuilder {
            public Builder clearAlbumEventMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearAlbumEventMsg();
                return this;
            }

            public Builder clearAppChangeEventMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearAppChangeEventMsg();
                return this;
            }

            public Builder clearAskStatusMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearAskStatusMsg();
                return this;
            }

            public Builder clearAskStatusRespMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearAskStatusRespMsg();
                return this;
            }

            public Builder clearBaseEventMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearBaseEventMsg();
                return this;
            }

            public Builder clearDeviceInfo() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearDeviceInfo();
                return this;
            }

            public Builder clearEditConfigRequest() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearEditConfigRequest();
                return this;
            }

            public Builder clearEditConfigResponse() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearEditConfigResponse();
                return this;
            }

            public Builder clearInstallStatusRespMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearInstallStatusRespMsg();
                return this;
            }

            public Builder clearOutfitEventMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearOutfitEventMsg();
                return this;
            }

            public Builder clearPayInfo() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearPayInfo();
                return this;
            }

            public Builder clearReservedExtra() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearReservedExtra();
                return this;
            }

            public Builder clearResourceSyncMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearResourceSyncMsg();
                return this;
            }

            public Builder clearStyleSyncMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearStyleSyncMsg();
                return this;
            }

            public Builder clearSyncEventMsg() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearSyncEventMsg();
                return this;
            }

            public Builder clearSyncMode() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearSyncMode();
                return this;
            }

            public Builder clearWatchPullEditRequest() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearWatchPullEditRequest();
                return this;
            }

            public Builder clearWidgetListResponse() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearWidgetListResponse();
                return this;
            }

            public Builder clearWidgetListSupportRequest() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearWidgetListSupportRequest();
                return this;
            }

            public Builder clearWristFreeScreenOnStatusSync() {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).clearWristFreeScreenOnStatusSync();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public AlbumEventMessage getAlbumEventMsg() {
                return ((MessageEnhanceBody) this.instance).getAlbumEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public AppChangeEventMessage getAppChangeEventMsg() {
                return ((MessageEnhanceBody) this.instance).getAppChangeEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public AskStatus getAskStatusMsg() {
                return ((MessageEnhanceBody) this.instance).getAskStatusMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public AskStatusResp getAskStatusRespMsg() {
                return ((MessageEnhanceBody) this.instance).getAskStatusRespMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WfBaseEventMessage getBaseEventMsg() {
                return ((MessageEnhanceBody) this.instance).getBaseEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public DeviceInfo getDeviceInfo() {
                return ((MessageEnhanceBody) this.instance).getDeviceInfo();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WfEditConfigRequest getEditConfigRequest() {
                return ((MessageEnhanceBody) this.instance).getEditConfigRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WfEditConfigMessage getEditConfigResponse() {
                return ((MessageEnhanceBody) this.instance).getEditConfigResponse();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public InstallStatusResp getInstallStatusRespMsg() {
                return ((MessageEnhanceBody) this.instance).getInstallStatusRespMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public OutfitEventMessage getOutfitEventMsg() {
                return ((MessageEnhanceBody) this.instance).getOutfitEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WfPayInfo getPayInfo() {
                return ((MessageEnhanceBody) this.instance).getPayInfo();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public String getReservedExtra() {
                return ((MessageEnhanceBody) this.instance).getReservedExtra();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public ByteString getReservedExtraBytes() {
                return ((MessageEnhanceBody) this.instance).getReservedExtraBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public CreationResourceSync getResourceSyncMsg() {
                return ((MessageEnhanceBody) this.instance).getResourceSyncMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public CreationStyleSync getStyleSyncMsg() {
                return ((MessageEnhanceBody) this.instance).getStyleSyncMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public SyncEventMessage getSyncEventMsg() {
                return ((MessageEnhanceBody) this.instance).getSyncEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public SyncMode getSyncMode() {
                return ((MessageEnhanceBody) this.instance).getSyncMode();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WatchPullEditRequest getWatchPullEditRequest() {
                return ((MessageEnhanceBody) this.instance).getWatchPullEditRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WidgetListSupportResponse getWidgetListResponse() {
                return ((MessageEnhanceBody) this.instance).getWidgetListResponse();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WidgetListSupportRequest getWidgetListSupportRequest() {
                return ((MessageEnhanceBody) this.instance).getWidgetListSupportRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public WristFreeScreenOnStatusSync getWristFreeScreenOnStatusSync() {
                return ((MessageEnhanceBody) this.instance).getWristFreeScreenOnStatusSync();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasAlbumEventMsg() {
                return ((MessageEnhanceBody) this.instance).hasAlbumEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasAppChangeEventMsg() {
                return ((MessageEnhanceBody) this.instance).hasAppChangeEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasAskStatusMsg() {
                return ((MessageEnhanceBody) this.instance).hasAskStatusMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasAskStatusRespMsg() {
                return ((MessageEnhanceBody) this.instance).hasAskStatusRespMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasBaseEventMsg() {
                return ((MessageEnhanceBody) this.instance).hasBaseEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasDeviceInfo() {
                return ((MessageEnhanceBody) this.instance).hasDeviceInfo();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasEditConfigRequest() {
                return ((MessageEnhanceBody) this.instance).hasEditConfigRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasEditConfigResponse() {
                return ((MessageEnhanceBody) this.instance).hasEditConfigResponse();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasInstallStatusRespMsg() {
                return ((MessageEnhanceBody) this.instance).hasInstallStatusRespMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasOutfitEventMsg() {
                return ((MessageEnhanceBody) this.instance).hasOutfitEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasPayInfo() {
                return ((MessageEnhanceBody) this.instance).hasPayInfo();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasResourceSyncMsg() {
                return ((MessageEnhanceBody) this.instance).hasResourceSyncMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasStyleSyncMsg() {
                return ((MessageEnhanceBody) this.instance).hasStyleSyncMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasSyncEventMsg() {
                return ((MessageEnhanceBody) this.instance).hasSyncEventMsg();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasSyncMode() {
                return ((MessageEnhanceBody) this.instance).hasSyncMode();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasWatchPullEditRequest() {
                return ((MessageEnhanceBody) this.instance).hasWatchPullEditRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasWidgetListResponse() {
                return ((MessageEnhanceBody) this.instance).hasWidgetListResponse();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasWidgetListSupportRequest() {
                return ((MessageEnhanceBody) this.instance).hasWidgetListSupportRequest();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
            public boolean hasWristFreeScreenOnStatusSync() {
                return ((MessageEnhanceBody) this.instance).hasWristFreeScreenOnStatusSync();
            }

            public Builder mergeAlbumEventMsg(AlbumEventMessage albumEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeAlbumEventMsg(albumEventMessage);
                return this;
            }

            public Builder mergeAppChangeEventMsg(AppChangeEventMessage appChangeEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeAppChangeEventMsg(appChangeEventMessage);
                return this;
            }

            public Builder mergeAskStatusMsg(AskStatus askStatus) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeAskStatusMsg(askStatus);
                return this;
            }

            public Builder mergeAskStatusRespMsg(AskStatusResp askStatusResp) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeAskStatusRespMsg(askStatusResp);
                return this;
            }

            public Builder mergeBaseEventMsg(WfBaseEventMessage wfBaseEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeBaseEventMsg(wfBaseEventMessage);
                return this;
            }

            public Builder mergeDeviceInfo(DeviceInfo deviceInfo) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeDeviceInfo(deviceInfo);
                return this;
            }

            public Builder mergeEditConfigRequest(WfEditConfigRequest wfEditConfigRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeEditConfigRequest(wfEditConfigRequest);
                return this;
            }

            public Builder mergeEditConfigResponse(WfEditConfigMessage wfEditConfigMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeEditConfigResponse(wfEditConfigMessage);
                return this;
            }

            public Builder mergeInstallStatusRespMsg(InstallStatusResp installStatusResp) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeInstallStatusRespMsg(installStatusResp);
                return this;
            }

            public Builder mergeOutfitEventMsg(OutfitEventMessage outfitEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeOutfitEventMsg(outfitEventMessage);
                return this;
            }

            public Builder mergePayInfo(WfPayInfo wfPayInfo) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergePayInfo(wfPayInfo);
                return this;
            }

            public Builder mergeResourceSyncMsg(CreationResourceSync creationResourceSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeResourceSyncMsg(creationResourceSync);
                return this;
            }

            public Builder mergeStyleSyncMsg(CreationStyleSync creationStyleSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeStyleSyncMsg(creationStyleSync);
                return this;
            }

            public Builder mergeSyncEventMsg(SyncEventMessage syncEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeSyncEventMsg(syncEventMessage);
                return this;
            }

            public Builder mergeSyncMode(SyncMode syncMode) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeSyncMode(syncMode);
                return this;
            }

            public Builder mergeWatchPullEditRequest(WatchPullEditRequest watchPullEditRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeWatchPullEditRequest(watchPullEditRequest);
                return this;
            }

            public Builder mergeWidgetListResponse(WidgetListSupportResponse widgetListSupportResponse) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeWidgetListResponse(widgetListSupportResponse);
                return this;
            }

            public Builder mergeWidgetListSupportRequest(WidgetListSupportRequest widgetListSupportRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeWidgetListSupportRequest(widgetListSupportRequest);
                return this;
            }

            public Builder mergeWristFreeScreenOnStatusSync(WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).mergeWristFreeScreenOnStatusSync(wristFreeScreenOnStatusSync);
                return this;
            }

            public Builder setAlbumEventMsg(AlbumEventMessage albumEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAlbumEventMsg(albumEventMessage);
                return this;
            }

            public Builder setAppChangeEventMsg(AppChangeEventMessage appChangeEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAppChangeEventMsg(appChangeEventMessage);
                return this;
            }

            public Builder setAskStatusMsg(AskStatus askStatus) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAskStatusMsg(askStatus);
                return this;
            }

            public Builder setAskStatusRespMsg(AskStatusResp askStatusResp) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAskStatusRespMsg(askStatusResp);
                return this;
            }

            public Builder setBaseEventMsg(WfBaseEventMessage wfBaseEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setBaseEventMsg(wfBaseEventMessage);
                return this;
            }

            public Builder setDeviceInfo(DeviceInfo deviceInfo) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setDeviceInfo(deviceInfo);
                return this;
            }

            public Builder setEditConfigRequest(WfEditConfigRequest wfEditConfigRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setEditConfigRequest(wfEditConfigRequest);
                return this;
            }

            public Builder setEditConfigResponse(WfEditConfigMessage wfEditConfigMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setEditConfigResponse(wfEditConfigMessage);
                return this;
            }

            public Builder setInstallStatusRespMsg(InstallStatusResp installStatusResp) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setInstallStatusRespMsg(installStatusResp);
                return this;
            }

            public Builder setOutfitEventMsg(OutfitEventMessage outfitEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setOutfitEventMsg(outfitEventMessage);
                return this;
            }

            public Builder setPayInfo(WfPayInfo wfPayInfo) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setPayInfo(wfPayInfo);
                return this;
            }

            public Builder setReservedExtra(String str) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setReservedExtra(str);
                return this;
            }

            public Builder setReservedExtraBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setReservedExtraBytes(byteString);
                return this;
            }

            public Builder setResourceSyncMsg(CreationResourceSync creationResourceSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setResourceSyncMsg(creationResourceSync);
                return this;
            }

            public Builder setStyleSyncMsg(CreationStyleSync creationStyleSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setStyleSyncMsg(creationStyleSync);
                return this;
            }

            public Builder setSyncEventMsg(SyncEventMessage syncEventMessage) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setSyncEventMsg(syncEventMessage);
                return this;
            }

            public Builder setSyncMode(SyncMode syncMode) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setSyncMode(syncMode);
                return this;
            }

            public Builder setWatchPullEditRequest(WatchPullEditRequest watchPullEditRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWatchPullEditRequest(watchPullEditRequest);
                return this;
            }

            public Builder setWidgetListResponse(WidgetListSupportResponse widgetListSupportResponse) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWidgetListResponse(widgetListSupportResponse);
                return this;
            }

            public Builder setWidgetListSupportRequest(WidgetListSupportRequest widgetListSupportRequest) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWidgetListSupportRequest(widgetListSupportRequest);
                return this;
            }

            public Builder setWristFreeScreenOnStatusSync(WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWristFreeScreenOnStatusSync(wristFreeScreenOnStatusSync);
                return this;
            }

            private Builder() {
                super(MessageEnhanceBody.DEFAULT_INSTANCE);
            }

            public Builder setAlbumEventMsg(AlbumEventMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAlbumEventMsg(builder.build());
                return this;
            }

            public Builder setAppChangeEventMsg(AppChangeEventMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAppChangeEventMsg(builder.build());
                return this;
            }

            public Builder setAskStatusMsg(AskStatus.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAskStatusMsg(builder.build());
                return this;
            }

            public Builder setAskStatusRespMsg(AskStatusResp.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setAskStatusRespMsg(builder.build());
                return this;
            }

            public Builder setBaseEventMsg(WfBaseEventMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setBaseEventMsg(builder.build());
                return this;
            }

            public Builder setDeviceInfo(DeviceInfo.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setDeviceInfo(builder.build());
                return this;
            }

            public Builder setEditConfigRequest(WfEditConfigRequest.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setEditConfigRequest(builder.build());
                return this;
            }

            public Builder setEditConfigResponse(WfEditConfigMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setEditConfigResponse(builder.build());
                return this;
            }

            public Builder setInstallStatusRespMsg(InstallStatusResp.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setInstallStatusRespMsg(builder.build());
                return this;
            }

            public Builder setOutfitEventMsg(OutfitEventMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setOutfitEventMsg(builder.build());
                return this;
            }

            public Builder setPayInfo(WfPayInfo.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setPayInfo(builder.build());
                return this;
            }

            public Builder setResourceSyncMsg(CreationResourceSync.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setResourceSyncMsg(builder.build());
                return this;
            }

            public Builder setStyleSyncMsg(CreationStyleSync.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setStyleSyncMsg(builder.build());
                return this;
            }

            public Builder setSyncEventMsg(SyncEventMessage.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setSyncEventMsg(builder.build());
                return this;
            }

            public Builder setSyncMode(SyncMode.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setSyncMode(builder.build());
                return this;
            }

            public Builder setWatchPullEditRequest(WatchPullEditRequest.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWatchPullEditRequest(builder.build());
                return this;
            }

            public Builder setWidgetListResponse(WidgetListSupportResponse.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWidgetListResponse(builder.build());
                return this;
            }

            public Builder setWidgetListSupportRequest(WidgetListSupportRequest.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWidgetListSupportRequest(builder.build());
                return this;
            }

            public Builder setWristFreeScreenOnStatusSync(WristFreeScreenOnStatusSync.Builder builder) {
                copyOnWrite();
                ((MessageEnhanceBody) this.instance).setWristFreeScreenOnStatusSync(builder.build());
                return this;
            }
        }

        static {
            MessageEnhanceBody messageEnhanceBody = new MessageEnhanceBody();
            DEFAULT_INSTANCE = messageEnhanceBody;
            GeneratedMessageLite.registerDefaultInstance(MessageEnhanceBody.class, messageEnhanceBody);
        }

        private MessageEnhanceBody() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlbumEventMsg() {
            this.albumEventMsg_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppChangeEventMsg() {
            this.appChangeEventMsg_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAskStatusMsg() {
            this.askStatusMsg_ = null;
            this.bitField0_ &= -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAskStatusRespMsg() {
            this.askStatusRespMsg_ = null;
            this.bitField0_ &= -129;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseEventMsg() {
            this.baseEventMsg_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceInfo() {
            this.deviceInfo_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEditConfigRequest() {
            this.editConfigRequest_ = null;
            this.bitField0_ &= -8193;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEditConfigResponse() {
            this.editConfigResponse_ = null;
            this.bitField0_ &= -16385;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInstallStatusRespMsg() {
            this.installStatusRespMsg_ = null;
            this.bitField0_ &= -257;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutfitEventMsg() {
            this.outfitEventMsg_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPayInfo() {
            this.payInfo_ = null;
            this.bitField0_ &= -4097;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedExtra() {
            this.reservedExtra_ = getDefaultInstance().getReservedExtra();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResourceSyncMsg() {
            this.resourceSyncMsg_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleSyncMsg() {
            this.styleSyncMsg_ = null;
            this.bitField0_ &= -1025;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncEventMsg() {
            this.syncEventMsg_ = null;
            this.bitField0_ &= -17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncMode() {
            this.syncMode_ = null;
            this.bitField0_ &= -2049;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchPullEditRequest() {
            this.watchPullEditRequest_ = null;
            this.bitField0_ &= -131073;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgetListResponse() {
            this.widgetListResponse_ = null;
            this.bitField0_ &= -65537;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgetListSupportRequest() {
            this.widgetListSupportRequest_ = null;
            this.bitField0_ &= -32769;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWristFreeScreenOnStatusSync() {
            this.wristFreeScreenOnStatusSync_ = null;
            this.bitField0_ &= -262145;
        }

        public static MessageEnhanceBody getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAlbumEventMsg(AlbumEventMessage albumEventMessage) {
            albumEventMessage.getClass();
            AlbumEventMessage albumEventMessage2 = this.albumEventMsg_;
            if (albumEventMessage2 == null || albumEventMessage2 == AlbumEventMessage.getDefaultInstance()) {
                this.albumEventMsg_ = albumEventMessage;
            } else {
                this.albumEventMsg_ = AlbumEventMessage.newBuilder(this.albumEventMsg_).mergeFrom((AlbumEventMessage.Builder) albumEventMessage).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAppChangeEventMsg(AppChangeEventMessage appChangeEventMessage) {
            appChangeEventMessage.getClass();
            AppChangeEventMessage appChangeEventMessage2 = this.appChangeEventMsg_;
            if (appChangeEventMessage2 == null || appChangeEventMessage2 == AppChangeEventMessage.getDefaultInstance()) {
                this.appChangeEventMsg_ = appChangeEventMessage;
            } else {
                this.appChangeEventMsg_ = AppChangeEventMessage.newBuilder(this.appChangeEventMsg_).mergeFrom((AppChangeEventMessage.Builder) appChangeEventMessage).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAskStatusMsg(AskStatus askStatus) {
            askStatus.getClass();
            AskStatus askStatus2 = this.askStatusMsg_;
            if (askStatus2 == null || askStatus2 == AskStatus.getDefaultInstance()) {
                this.askStatusMsg_ = askStatus;
            } else {
                this.askStatusMsg_ = AskStatus.newBuilder(this.askStatusMsg_).mergeFrom((AskStatus.Builder) askStatus).buildPartial();
            }
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAskStatusRespMsg(AskStatusResp askStatusResp) {
            askStatusResp.getClass();
            AskStatusResp askStatusResp2 = this.askStatusRespMsg_;
            if (askStatusResp2 == null || askStatusResp2 == AskStatusResp.getDefaultInstance()) {
                this.askStatusRespMsg_ = askStatusResp;
            } else {
                this.askStatusRespMsg_ = AskStatusResp.newBuilder(this.askStatusRespMsg_).mergeFrom((AskStatusResp.Builder) askStatusResp).buildPartial();
            }
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseEventMsg(WfBaseEventMessage wfBaseEventMessage) {
            wfBaseEventMessage.getClass();
            WfBaseEventMessage wfBaseEventMessage2 = this.baseEventMsg_;
            if (wfBaseEventMessage2 == null || wfBaseEventMessage2 == WfBaseEventMessage.getDefaultInstance()) {
                this.baseEventMsg_ = wfBaseEventMessage;
            } else {
                this.baseEventMsg_ = WfBaseEventMessage.newBuilder(this.baseEventMsg_).mergeFrom((WfBaseEventMessage.Builder) wfBaseEventMessage).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDeviceInfo(DeviceInfo deviceInfo) {
            deviceInfo.getClass();
            DeviceInfo deviceInfo2 = this.deviceInfo_;
            if (deviceInfo2 == null || deviceInfo2 == DeviceInfo.getDefaultInstance()) {
                this.deviceInfo_ = deviceInfo;
            } else {
                this.deviceInfo_ = DeviceInfo.newBuilder(this.deviceInfo_).mergeFrom((DeviceInfo.Builder) deviceInfo).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEditConfigRequest(WfEditConfigRequest wfEditConfigRequest) {
            wfEditConfigRequest.getClass();
            WfEditConfigRequest wfEditConfigRequest2 = this.editConfigRequest_;
            if (wfEditConfigRequest2 == null || wfEditConfigRequest2 == WfEditConfigRequest.getDefaultInstance()) {
                this.editConfigRequest_ = wfEditConfigRequest;
            } else {
                this.editConfigRequest_ = WfEditConfigRequest.newBuilder(this.editConfigRequest_).mergeFrom((WfEditConfigRequest.Builder) wfEditConfigRequest).buildPartial();
            }
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEditConfigResponse(WfEditConfigMessage wfEditConfigMessage) {
            wfEditConfigMessage.getClass();
            WfEditConfigMessage wfEditConfigMessage2 = this.editConfigResponse_;
            if (wfEditConfigMessage2 == null || wfEditConfigMessage2 == WfEditConfigMessage.getDefaultInstance()) {
                this.editConfigResponse_ = wfEditConfigMessage;
            } else {
                this.editConfigResponse_ = WfEditConfigMessage.newBuilder(this.editConfigResponse_).mergeFrom((WfEditConfigMessage.Builder) wfEditConfigMessage).buildPartial();
            }
            this.bitField0_ |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInstallStatusRespMsg(InstallStatusResp installStatusResp) {
            installStatusResp.getClass();
            InstallStatusResp installStatusResp2 = this.installStatusRespMsg_;
            if (installStatusResp2 == null || installStatusResp2 == InstallStatusResp.getDefaultInstance()) {
                this.installStatusRespMsg_ = installStatusResp;
            } else {
                this.installStatusRespMsg_ = InstallStatusResp.newBuilder(this.installStatusRespMsg_).mergeFrom((InstallStatusResp.Builder) installStatusResp).buildPartial();
            }
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOutfitEventMsg(OutfitEventMessage outfitEventMessage) {
            outfitEventMessage.getClass();
            OutfitEventMessage outfitEventMessage2 = this.outfitEventMsg_;
            if (outfitEventMessage2 == null || outfitEventMessage2 == OutfitEventMessage.getDefaultInstance()) {
                this.outfitEventMsg_ = outfitEventMessage;
            } else {
                this.outfitEventMsg_ = OutfitEventMessage.newBuilder(this.outfitEventMsg_).mergeFrom((OutfitEventMessage.Builder) outfitEventMessage).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePayInfo(WfPayInfo wfPayInfo) {
            wfPayInfo.getClass();
            WfPayInfo wfPayInfo2 = this.payInfo_;
            if (wfPayInfo2 == null || wfPayInfo2 == WfPayInfo.getDefaultInstance()) {
                this.payInfo_ = wfPayInfo;
            } else {
                this.payInfo_ = WfPayInfo.newBuilder(this.payInfo_).mergeFrom((WfPayInfo.Builder) wfPayInfo).buildPartial();
            }
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResourceSyncMsg(CreationResourceSync creationResourceSync) {
            creationResourceSync.getClass();
            CreationResourceSync creationResourceSync2 = this.resourceSyncMsg_;
            if (creationResourceSync2 == null || creationResourceSync2 == CreationResourceSync.getDefaultInstance()) {
                this.resourceSyncMsg_ = creationResourceSync;
            } else {
                this.resourceSyncMsg_ = CreationResourceSync.newBuilder(this.resourceSyncMsg_).mergeFrom((CreationResourceSync.Builder) creationResourceSync).buildPartial();
            }
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStyleSyncMsg(CreationStyleSync creationStyleSync) {
            creationStyleSync.getClass();
            CreationStyleSync creationStyleSync2 = this.styleSyncMsg_;
            if (creationStyleSync2 == null || creationStyleSync2 == CreationStyleSync.getDefaultInstance()) {
                this.styleSyncMsg_ = creationStyleSync;
            } else {
                this.styleSyncMsg_ = CreationStyleSync.newBuilder(this.styleSyncMsg_).mergeFrom((CreationStyleSync.Builder) creationStyleSync).buildPartial();
            }
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSyncEventMsg(SyncEventMessage syncEventMessage) {
            syncEventMessage.getClass();
            SyncEventMessage syncEventMessage2 = this.syncEventMsg_;
            if (syncEventMessage2 == null || syncEventMessage2 == SyncEventMessage.getDefaultInstance()) {
                this.syncEventMsg_ = syncEventMessage;
            } else {
                this.syncEventMsg_ = SyncEventMessage.newBuilder(this.syncEventMsg_).mergeFrom((SyncEventMessage.Builder) syncEventMessage).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSyncMode(SyncMode syncMode) {
            syncMode.getClass();
            SyncMode syncMode2 = this.syncMode_;
            if (syncMode2 == null || syncMode2 == SyncMode.getDefaultInstance()) {
                this.syncMode_ = syncMode;
            } else {
                this.syncMode_ = SyncMode.newBuilder(this.syncMode_).mergeFrom((SyncMode.Builder) syncMode).buildPartial();
            }
            this.bitField0_ |= 2048;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchPullEditRequest(WatchPullEditRequest watchPullEditRequest) {
            watchPullEditRequest.getClass();
            WatchPullEditRequest watchPullEditRequest2 = this.watchPullEditRequest_;
            if (watchPullEditRequest2 == null || watchPullEditRequest2 == WatchPullEditRequest.getDefaultInstance()) {
                this.watchPullEditRequest_ = watchPullEditRequest;
            } else {
                this.watchPullEditRequest_ = WatchPullEditRequest.newBuilder(this.watchPullEditRequest_).mergeFrom((WatchPullEditRequest.Builder) watchPullEditRequest).buildPartial();
            }
            this.bitField0_ |= 131072;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWidgetListResponse(WidgetListSupportResponse widgetListSupportResponse) {
            widgetListSupportResponse.getClass();
            WidgetListSupportResponse widgetListSupportResponse2 = this.widgetListResponse_;
            if (widgetListSupportResponse2 == null || widgetListSupportResponse2 == WidgetListSupportResponse.getDefaultInstance()) {
                this.widgetListResponse_ = widgetListSupportResponse;
            } else {
                this.widgetListResponse_ = WidgetListSupportResponse.newBuilder(this.widgetListResponse_).mergeFrom((WidgetListSupportResponse.Builder) widgetListSupportResponse).buildPartial();
            }
            this.bitField0_ |= 65536;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWidgetListSupportRequest(WidgetListSupportRequest widgetListSupportRequest) {
            widgetListSupportRequest.getClass();
            WidgetListSupportRequest widgetListSupportRequest2 = this.widgetListSupportRequest_;
            if (widgetListSupportRequest2 == null || widgetListSupportRequest2 == WidgetListSupportRequest.getDefaultInstance()) {
                this.widgetListSupportRequest_ = widgetListSupportRequest;
            } else {
                this.widgetListSupportRequest_ = WidgetListSupportRequest.newBuilder(this.widgetListSupportRequest_).mergeFrom((WidgetListSupportRequest.Builder) widgetListSupportRequest).buildPartial();
            }
            this.bitField0_ |= 32768;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWristFreeScreenOnStatusSync(WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync) {
            wristFreeScreenOnStatusSync.getClass();
            WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync2 = this.wristFreeScreenOnStatusSync_;
            if (wristFreeScreenOnStatusSync2 == null || wristFreeScreenOnStatusSync2 == WristFreeScreenOnStatusSync.getDefaultInstance()) {
                this.wristFreeScreenOnStatusSync_ = wristFreeScreenOnStatusSync;
            } else {
                this.wristFreeScreenOnStatusSync_ = WristFreeScreenOnStatusSync.newBuilder(this.wristFreeScreenOnStatusSync_).mergeFrom((WristFreeScreenOnStatusSync.Builder) wristFreeScreenOnStatusSync).buildPartial();
            }
            this.bitField0_ |= 262144;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MessageEnhanceBody parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageEnhanceBody parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MessageEnhanceBody> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumEventMsg(AlbumEventMessage albumEventMessage) {
            albumEventMessage.getClass();
            this.albumEventMsg_ = albumEventMessage;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppChangeEventMsg(AppChangeEventMessage appChangeEventMessage) {
            appChangeEventMessage.getClass();
            this.appChangeEventMsg_ = appChangeEventMessage;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAskStatusMsg(AskStatus askStatus) {
            askStatus.getClass();
            this.askStatusMsg_ = askStatus;
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAskStatusRespMsg(AskStatusResp askStatusResp) {
            askStatusResp.getClass();
            this.askStatusRespMsg_ = askStatusResp;
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseEventMsg(WfBaseEventMessage wfBaseEventMessage) {
            wfBaseEventMessage.getClass();
            this.baseEventMsg_ = wfBaseEventMessage;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceInfo(DeviceInfo deviceInfo) {
            deviceInfo.getClass();
            this.deviceInfo_ = deviceInfo;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEditConfigRequest(WfEditConfigRequest wfEditConfigRequest) {
            wfEditConfigRequest.getClass();
            this.editConfigRequest_ = wfEditConfigRequest;
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEditConfigResponse(WfEditConfigMessage wfEditConfigMessage) {
            wfEditConfigMessage.getClass();
            this.editConfigResponse_ = wfEditConfigMessage;
            this.bitField0_ |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInstallStatusRespMsg(InstallStatusResp installStatusResp) {
            installStatusResp.getClass();
            this.installStatusRespMsg_ = installStatusResp;
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitEventMsg(OutfitEventMessage outfitEventMessage) {
            outfitEventMessage.getClass();
            this.outfitEventMsg_ = outfitEventMessage;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPayInfo(WfPayInfo wfPayInfo) {
            wfPayInfo.getClass();
            this.payInfo_ = wfPayInfo;
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedExtra(String str) {
            str.getClass();
            this.reservedExtra_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedExtraBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.reservedExtra_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResourceSyncMsg(CreationResourceSync creationResourceSync) {
            creationResourceSync.getClass();
            this.resourceSyncMsg_ = creationResourceSync;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleSyncMsg(CreationStyleSync creationStyleSync) {
            creationStyleSync.getClass();
            this.styleSyncMsg_ = creationStyleSync;
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncEventMsg(SyncEventMessage syncEventMessage) {
            syncEventMessage.getClass();
            this.syncEventMsg_ = syncEventMessage;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncMode(SyncMode syncMode) {
            syncMode.getClass();
            this.syncMode_ = syncMode;
            this.bitField0_ |= 2048;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchPullEditRequest(WatchPullEditRequest watchPullEditRequest) {
            watchPullEditRequest.getClass();
            this.watchPullEditRequest_ = watchPullEditRequest;
            this.bitField0_ |= 131072;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgetListResponse(WidgetListSupportResponse widgetListSupportResponse) {
            widgetListSupportResponse.getClass();
            this.widgetListResponse_ = widgetListSupportResponse;
            this.bitField0_ |= 65536;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgetListSupportRequest(WidgetListSupportRequest widgetListSupportRequest) {
            widgetListSupportRequest.getClass();
            this.widgetListSupportRequest_ = widgetListSupportRequest;
            this.bitField0_ |= 32768;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWristFreeScreenOnStatusSync(WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync) {
            wristFreeScreenOnStatusSync.getClass();
            this.wristFreeScreenOnStatusSync_ = wristFreeScreenOnStatusSync;
            this.bitField0_ |= 262144;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new MessageEnhanceBody();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0014\u0000\u0001\u0001\u0099\u0014\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0099Ȉ", new Object[]{"bitField0_", "deviceInfo_", "baseEventMsg_", "albumEventMsg_", "outfitEventMsg_", "syncEventMsg_", "appChangeEventMsg_", "askStatusMsg_", "askStatusRespMsg_", "installStatusRespMsg_", "resourceSyncMsg_", "styleSyncMsg_", "syncMode_", "payInfo_", "editConfigRequest_", "editConfigResponse_", "widgetListSupportRequest_", "widgetListResponse_", "watchPullEditRequest_", "wristFreeScreenOnStatusSync_", "reservedExtra_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageEnhanceBody> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MessageEnhanceBody.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public AlbumEventMessage getAlbumEventMsg() {
            AlbumEventMessage albumEventMessage = this.albumEventMsg_;
            return albumEventMessage == null ? AlbumEventMessage.getDefaultInstance() : albumEventMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public AppChangeEventMessage getAppChangeEventMsg() {
            AppChangeEventMessage appChangeEventMessage = this.appChangeEventMsg_;
            return appChangeEventMessage == null ? AppChangeEventMessage.getDefaultInstance() : appChangeEventMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public AskStatus getAskStatusMsg() {
            AskStatus askStatus = this.askStatusMsg_;
            return askStatus == null ? AskStatus.getDefaultInstance() : askStatus;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public AskStatusResp getAskStatusRespMsg() {
            AskStatusResp askStatusResp = this.askStatusRespMsg_;
            return askStatusResp == null ? AskStatusResp.getDefaultInstance() : askStatusResp;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WfBaseEventMessage getBaseEventMsg() {
            WfBaseEventMessage wfBaseEventMessage = this.baseEventMsg_;
            return wfBaseEventMessage == null ? WfBaseEventMessage.getDefaultInstance() : wfBaseEventMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public DeviceInfo getDeviceInfo() {
            DeviceInfo deviceInfo = this.deviceInfo_;
            return deviceInfo == null ? DeviceInfo.getDefaultInstance() : deviceInfo;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WfEditConfigRequest getEditConfigRequest() {
            WfEditConfigRequest wfEditConfigRequest = this.editConfigRequest_;
            return wfEditConfigRequest == null ? WfEditConfigRequest.getDefaultInstance() : wfEditConfigRequest;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WfEditConfigMessage getEditConfigResponse() {
            WfEditConfigMessage wfEditConfigMessage = this.editConfigResponse_;
            return wfEditConfigMessage == null ? WfEditConfigMessage.getDefaultInstance() : wfEditConfigMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public InstallStatusResp getInstallStatusRespMsg() {
            InstallStatusResp installStatusResp = this.installStatusRespMsg_;
            return installStatusResp == null ? InstallStatusResp.getDefaultInstance() : installStatusResp;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public OutfitEventMessage getOutfitEventMsg() {
            OutfitEventMessage outfitEventMessage = this.outfitEventMsg_;
            return outfitEventMessage == null ? OutfitEventMessage.getDefaultInstance() : outfitEventMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WfPayInfo getPayInfo() {
            WfPayInfo wfPayInfo = this.payInfo_;
            return wfPayInfo == null ? WfPayInfo.getDefaultInstance() : wfPayInfo;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public String getReservedExtra() {
            return this.reservedExtra_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public ByteString getReservedExtraBytes() {
            return ByteString.copyFromUtf8(this.reservedExtra_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public CreationResourceSync getResourceSyncMsg() {
            CreationResourceSync creationResourceSync = this.resourceSyncMsg_;
            return creationResourceSync == null ? CreationResourceSync.getDefaultInstance() : creationResourceSync;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public CreationStyleSync getStyleSyncMsg() {
            CreationStyleSync creationStyleSync = this.styleSyncMsg_;
            return creationStyleSync == null ? CreationStyleSync.getDefaultInstance() : creationStyleSync;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public SyncEventMessage getSyncEventMsg() {
            SyncEventMessage syncEventMessage = this.syncEventMsg_;
            return syncEventMessage == null ? SyncEventMessage.getDefaultInstance() : syncEventMessage;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public SyncMode getSyncMode() {
            SyncMode syncMode = this.syncMode_;
            return syncMode == null ? SyncMode.getDefaultInstance() : syncMode;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WatchPullEditRequest getWatchPullEditRequest() {
            WatchPullEditRequest watchPullEditRequest = this.watchPullEditRequest_;
            return watchPullEditRequest == null ? WatchPullEditRequest.getDefaultInstance() : watchPullEditRequest;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WidgetListSupportResponse getWidgetListResponse() {
            WidgetListSupportResponse widgetListSupportResponse = this.widgetListResponse_;
            return widgetListSupportResponse == null ? WidgetListSupportResponse.getDefaultInstance() : widgetListSupportResponse;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WidgetListSupportRequest getWidgetListSupportRequest() {
            WidgetListSupportRequest widgetListSupportRequest = this.widgetListSupportRequest_;
            return widgetListSupportRequest == null ? WidgetListSupportRequest.getDefaultInstance() : widgetListSupportRequest;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public WristFreeScreenOnStatusSync getWristFreeScreenOnStatusSync() {
            WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync = this.wristFreeScreenOnStatusSync_;
            return wristFreeScreenOnStatusSync == null ? WristFreeScreenOnStatusSync.getDefaultInstance() : wristFreeScreenOnStatusSync;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasAlbumEventMsg() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasAppChangeEventMsg() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasAskStatusMsg() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasAskStatusRespMsg() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasBaseEventMsg() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasDeviceInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasEditConfigRequest() {
            return (this.bitField0_ & 8192) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasEditConfigResponse() {
            return (this.bitField0_ & 16384) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasInstallStatusRespMsg() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasOutfitEventMsg() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasPayInfo() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasResourceSyncMsg() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasStyleSyncMsg() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasSyncEventMsg() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasSyncMode() {
            return (this.bitField0_ & 2048) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasWatchPullEditRequest() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasWidgetListResponse() {
            return (this.bitField0_ & 65536) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasWidgetListSupportRequest() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageEnhanceBodyOrBuilder
        public boolean hasWristFreeScreenOnStatusSync() {
            return (this.bitField0_ & 262144) != 0;
        }

        public static Builder newBuilder(MessageEnhanceBody messageEnhanceBody) {
            return DEFAULT_INSTANCE.createBuilder(messageEnhanceBody);
        }

        public static MessageEnhanceBody parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageEnhanceBody parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MessageEnhanceBody parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MessageEnhanceBody parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MessageEnhanceBody parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MessageEnhanceBody parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MessageEnhanceBody parseFrom(InputStream inputStream) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageEnhanceBody parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageEnhanceBody parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MessageEnhanceBody parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageEnhanceBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MessageEnhanceBodyOrBuilder extends MessageLiteOrBuilder {
        AlbumEventMessage getAlbumEventMsg();

        AppChangeEventMessage getAppChangeEventMsg();

        AskStatus getAskStatusMsg();

        AskStatusResp getAskStatusRespMsg();

        WfBaseEventMessage getBaseEventMsg();

        DeviceInfo getDeviceInfo();

        WfEditConfigRequest getEditConfigRequest();

        WfEditConfigMessage getEditConfigResponse();

        InstallStatusResp getInstallStatusRespMsg();

        OutfitEventMessage getOutfitEventMsg();

        WfPayInfo getPayInfo();

        String getReservedExtra();

        ByteString getReservedExtraBytes();

        CreationResourceSync getResourceSyncMsg();

        CreationStyleSync getStyleSyncMsg();

        SyncEventMessage getSyncEventMsg();

        SyncMode getSyncMode();

        WatchPullEditRequest getWatchPullEditRequest();

        WidgetListSupportResponse getWidgetListResponse();

        WidgetListSupportRequest getWidgetListSupportRequest();

        WristFreeScreenOnStatusSync getWristFreeScreenOnStatusSync();

        boolean hasAlbumEventMsg();

        boolean hasAppChangeEventMsg();

        boolean hasAskStatusMsg();

        boolean hasAskStatusRespMsg();

        boolean hasBaseEventMsg();

        boolean hasDeviceInfo();

        boolean hasEditConfigRequest();

        boolean hasEditConfigResponse();

        boolean hasInstallStatusRespMsg();

        boolean hasOutfitEventMsg();

        boolean hasPayInfo();

        boolean hasResourceSyncMsg();

        boolean hasStyleSyncMsg();

        boolean hasSyncEventMsg();

        boolean hasSyncMode();

        boolean hasWatchPullEditRequest();

        boolean hasWidgetListResponse();

        boolean hasWidgetListSupportRequest();

        boolean hasWristFreeScreenOnStatusSync();
    }

    public static final class MessageHeader extends GeneratedMessageLite<MessageHeader, Builder> implements MessageHeaderOrBuilder {
        public static final int ACTION_ANCHOR_FIELD_NUMBER = 1;
        public static final int COMMAND_ID_FIELD_NUMBER = 2;
        private static final MessageHeader DEFAULT_INSTANCE;
        public static final int DEVICE_UNIQUE_ID_FIELD_NUMBER = 5;
        public static final int ERROR_CODE_FIELD_NUMBER = 6;
        public static final int IS_ACK_FIELD_NUMBER = 3;
        private static volatile Parser<MessageHeader> PARSER = null;
        public static final int PROTOCOL_VERSION_FIELD_NUMBER = 4;
        private int commandId_;
        private int errorCode_;
        private boolean isAck_;
        private int protocolVersion_;
        private String actionAnchor_ = "";
        private String deviceUniqueId_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<MessageHeader, Builder> implements MessageHeaderOrBuilder {
            public Builder clearActionAnchor() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearActionAnchor();
                return this;
            }

            public Builder clearCommandId() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearCommandId();
                return this;
            }

            public Builder clearDeviceUniqueId() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearDeviceUniqueId();
                return this;
            }

            public Builder clearErrorCode() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearErrorCode();
                return this;
            }

            public Builder clearIsAck() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearIsAck();
                return this;
            }

            public Builder clearProtocolVersion() {
                copyOnWrite();
                ((MessageHeader) this.instance).clearProtocolVersion();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public String getActionAnchor() {
                return ((MessageHeader) this.instance).getActionAnchor();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public ByteString getActionAnchorBytes() {
                return ((MessageHeader) this.instance).getActionAnchorBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public int getCommandId() {
                return ((MessageHeader) this.instance).getCommandId();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public String getDeviceUniqueId() {
                return ((MessageHeader) this.instance).getDeviceUniqueId();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public ByteString getDeviceUniqueIdBytes() {
                return ((MessageHeader) this.instance).getDeviceUniqueIdBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public int getErrorCode() {
                return ((MessageHeader) this.instance).getErrorCode();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public boolean getIsAck() {
                return ((MessageHeader) this.instance).getIsAck();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
            public int getProtocolVersion() {
                return ((MessageHeader) this.instance).getProtocolVersion();
            }

            public Builder setActionAnchor(String str) {
                copyOnWrite();
                ((MessageHeader) this.instance).setActionAnchor(str);
                return this;
            }

            public Builder setActionAnchorBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MessageHeader) this.instance).setActionAnchorBytes(byteString);
                return this;
            }

            public Builder setCommandId(int i) {
                copyOnWrite();
                ((MessageHeader) this.instance).setCommandId(i);
                return this;
            }

            public Builder setDeviceUniqueId(String str) {
                copyOnWrite();
                ((MessageHeader) this.instance).setDeviceUniqueId(str);
                return this;
            }

            public Builder setDeviceUniqueIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MessageHeader) this.instance).setDeviceUniqueIdBytes(byteString);
                return this;
            }

            public Builder setErrorCode(int i) {
                copyOnWrite();
                ((MessageHeader) this.instance).setErrorCode(i);
                return this;
            }

            public Builder setIsAck(boolean z) {
                copyOnWrite();
                ((MessageHeader) this.instance).setIsAck(z);
                return this;
            }

            public Builder setProtocolVersion(int i) {
                copyOnWrite();
                ((MessageHeader) this.instance).setProtocolVersion(i);
                return this;
            }

            private Builder() {
                super(MessageHeader.DEFAULT_INSTANCE);
            }
        }

        static {
            MessageHeader messageHeader = new MessageHeader();
            DEFAULT_INSTANCE = messageHeader;
            GeneratedMessageLite.registerDefaultInstance(MessageHeader.class, messageHeader);
        }

        private MessageHeader() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionAnchor() {
            this.actionAnchor_ = getDefaultInstance().getActionAnchor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCommandId() {
            this.commandId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceUniqueId() {
            this.deviceUniqueId_ = getDefaultInstance().getDeviceUniqueId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorCode() {
            this.errorCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAck() {
            this.isAck_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtocolVersion() {
            this.protocolVersion_ = 0;
        }

        public static MessageHeader getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MessageHeader parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageHeader parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MessageHeader> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionAnchor(String str) {
            str.getClass();
            this.actionAnchor_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionAnchorBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.actionAnchor_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommandId(int i) {
            this.commandId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceUniqueId(String str) {
            str.getClass();
            this.deviceUniqueId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceUniqueIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceUniqueId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCode(int i) {
            this.errorCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAck(boolean z) {
            this.isAck_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProtocolVersion(int i) {
            this.protocolVersion_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MessageHeader();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0007\u0004\u0004\u0005Ȉ\u0006\u0004", new Object[]{"actionAnchor_", "commandId_", "isAck_", "protocolVersion_", "deviceUniqueId_", "errorCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageHeader> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MessageHeader.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public String getActionAnchor() {
            return this.actionAnchor_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public ByteString getActionAnchorBytes() {
            return ByteString.copyFromUtf8(this.actionAnchor_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public int getCommandId() {
            return this.commandId_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public String getDeviceUniqueId() {
            return this.deviceUniqueId_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public ByteString getDeviceUniqueIdBytes() {
            return ByteString.copyFromUtf8(this.deviceUniqueId_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public int getErrorCode() {
            return this.errorCode_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public boolean getIsAck() {
            return this.isAck_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.MessageHeaderOrBuilder
        public int getProtocolVersion() {
            return this.protocolVersion_;
        }

        public static Builder newBuilder(MessageHeader messageHeader) {
            return DEFAULT_INSTANCE.createBuilder(messageHeader);
        }

        public static MessageHeader parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageHeader parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MessageHeader parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MessageHeader parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MessageHeader parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MessageHeader parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MessageHeader parseFrom(InputStream inputStream) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MessageHeader parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MessageHeader parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MessageHeader parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MessageHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MessageHeaderOrBuilder extends MessageLiteOrBuilder {
        String getActionAnchor();

        ByteString getActionAnchorBytes();

        int getCommandId();

        String getDeviceUniqueId();

        ByteString getDeviceUniqueIdBytes();

        int getErrorCode();

        boolean getIsAck();

        int getProtocolVersion();
    }

    public static final class OutfitEventMessage extends GeneratedMessageLite<OutfitEventMessage, Builder> implements OutfitEventMessageOrBuilder {
        private static final OutfitEventMessage DEFAULT_INSTANCE;
        private static volatile Parser<OutfitEventMessage> PARSER;

        public static final class Builder extends GeneratedMessageLite.Builder<OutfitEventMessage, Builder> implements OutfitEventMessageOrBuilder {
            private Builder() {
                super(OutfitEventMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            OutfitEventMessage outfitEventMessage = new OutfitEventMessage();
            DEFAULT_INSTANCE = outfitEventMessage;
            GeneratedMessageLite.registerDefaultInstance(OutfitEventMessage.class, outfitEventMessage);
        }

        private OutfitEventMessage() {
        }

        public static OutfitEventMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static OutfitEventMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutfitEventMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OutfitEventMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new OutfitEventMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OutfitEventMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OutfitEventMessage.class) {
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

        public static Builder newBuilder(OutfitEventMessage outfitEventMessage) {
            return DEFAULT_INSTANCE.createBuilder(outfitEventMessage);
        }

        public static OutfitEventMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutfitEventMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OutfitEventMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OutfitEventMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OutfitEventMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OutfitEventMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OutfitEventMessage parseFrom(InputStream inputStream) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutfitEventMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutfitEventMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OutfitEventMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutfitEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface OutfitEventMessageOrBuilder extends MessageLiteOrBuilder {
    }

    public enum ScreenType implements Internal.EnumLite {
        SCREEN_TYPE_DEFAULT(0),
        SCREEN_TYPE_OVAL(1),
        SCREEN_TYPE_SQUARE(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_TYPE_DEFAULT_VALUE = 0;
        public static final int SCREEN_TYPE_OVAL_VALUE = 1;
        public static final int SCREEN_TYPE_SQUARE_VALUE = 2;
        private static final Internal.EnumLiteMap<ScreenType> internalValueMap = new Internal.EnumLiteMap<ScreenType>() { // from class: com.heytap.health.watch.watchface.proto.Proto.ScreenType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenType findValueByNumber(int i) {
                return ScreenType.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenTypeVerifier();

            private ScreenTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenType.forNumber(i) != null;
            }
        }

        ScreenType(int i) {
            this.value = i;
        }

        public static ScreenType forNumber(int i) {
            if (i == 0) {
                return SCREEN_TYPE_DEFAULT;
            }
            if (i == 1) {
                return SCREEN_TYPE_OVAL;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_TYPE_SQUARE;
        }

        public static Internal.EnumLiteMap<ScreenType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class SyncEventMessage extends GeneratedMessageLite<SyncEventMessage, Builder> implements SyncEventMessageOrBuilder {
        public static final int ALBUM_WF_UNIQUE_FIELD_NUMBER = 3;
        public static final int ALBUM_WF_VERSION_FIELD_NUMBER = 243;
        public static final int AOD_WF_UNIQUE_FIELD_NUMBER = 8;
        public static final int AOD_WF_VERSION_FIELD_NUMBER = 248;
        public static final int CLASSIC_WF_UNIQUE_FIELD_NUMBER = 9;
        public static final int CLASSIC_WF_VERSION_FIELD_NUMBER = 249;
        public static final int CURRENT_WF_FIELD_NUMBER = 1;
        private static final SyncEventMessage DEFAULT_INSTANCE;
        public static final int HAND_PAINT_WF_UNIQUE_FIELD_NUMBER = 6;
        public static final int HAND_PAINT_WF_VERSION_FIELD_NUMBER = 246;
        public static final int MAX_COUNT_FIELD_NUMBER = 2;
        public static final int OMOJI_WF_UNIQUE_FIELD_NUMBER = 10;
        public static final int OMOJI_WF_VERSION_FIELD_NUMBER = 250;
        public static final int OUTFIT_WF_UNIQUE_FIELD_NUMBER = 4;
        public static final int OUTFIT_WF_VERSION_FIELD_NUMBER = 244;
        private static volatile Parser<SyncEventMessage> PARSER = null;
        public static final int VIDEO_WF_UNIQUE_FIELD_NUMBER = 11;
        public static final int VIDEO_WF_VERSION_FIELD_NUMBER = 251;
        public static final int WALLPAPER_WF_UNIQUE_FIELD_NUMBER = 7;
        public static final int WALLPAPER_WF_VERSION_FIELD_NUMBER = 247;
        public static final int WATCH_FACES_FIELD_NUMBER = 5;
        private int maxCount_;
        private String currentWf_ = "";
        private Internal.ProtobufList<WfEntity> watchFaces_ = GeneratedMessageLite.emptyProtobufList();
        private String albumWfUnique_ = "";
        private String albumWfVersion_ = "";
        private String outfitWfUnique_ = "";
        private String outfitWfVersion_ = "";
        private String handPaintWfUnique_ = "";
        private String handPaintWfVersion_ = "";
        private String wallpaperWfUnique_ = "";
        private String wallpaperWfVersion_ = "";
        private String aodWfUnique_ = "";
        private String aodWfVersion_ = "";
        private String classicWfUnique_ = "";
        private String classicWfVersion_ = "";
        private String omojiWfUnique_ = "";
        private String omojiWfVersion_ = "";
        private String videoWfUnique_ = "";
        private String videoWfVersion_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<SyncEventMessage, Builder> implements SyncEventMessageOrBuilder {
            public Builder addAllWatchFaces(Iterable<? extends WfEntity> iterable) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).addAllWatchFaces(iterable);
                return this;
            }

            public Builder addWatchFaces(WfEntity wfEntity) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).addWatchFaces(wfEntity);
                return this;
            }

            public Builder clearAlbumWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearAlbumWfUnique();
                return this;
            }

            public Builder clearAlbumWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearAlbumWfVersion();
                return this;
            }

            public Builder clearAodWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearAodWfUnique();
                return this;
            }

            public Builder clearAodWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearAodWfVersion();
                return this;
            }

            public Builder clearClassicWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearClassicWfUnique();
                return this;
            }

            public Builder clearClassicWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearClassicWfVersion();
                return this;
            }

            public Builder clearCurrentWf() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearCurrentWf();
                return this;
            }

            public Builder clearHandPaintWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearHandPaintWfUnique();
                return this;
            }

            public Builder clearHandPaintWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearHandPaintWfVersion();
                return this;
            }

            public Builder clearMaxCount() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearMaxCount();
                return this;
            }

            public Builder clearOmojiWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearOmojiWfUnique();
                return this;
            }

            public Builder clearOmojiWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearOmojiWfVersion();
                return this;
            }

            public Builder clearOutfitWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearOutfitWfUnique();
                return this;
            }

            public Builder clearOutfitWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearOutfitWfVersion();
                return this;
            }

            public Builder clearVideoWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearVideoWfUnique();
                return this;
            }

            public Builder clearVideoWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearVideoWfVersion();
                return this;
            }

            public Builder clearWallpaperWfUnique() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearWallpaperWfUnique();
                return this;
            }

            public Builder clearWallpaperWfVersion() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearWallpaperWfVersion();
                return this;
            }

            public Builder clearWatchFaces() {
                copyOnWrite();
                ((SyncEventMessage) this.instance).clearWatchFaces();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getAlbumWfUnique() {
                return ((SyncEventMessage) this.instance).getAlbumWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getAlbumWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getAlbumWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getAlbumWfVersion() {
                return ((SyncEventMessage) this.instance).getAlbumWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getAlbumWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getAlbumWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getAodWfUnique() {
                return ((SyncEventMessage) this.instance).getAodWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getAodWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getAodWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getAodWfVersion() {
                return ((SyncEventMessage) this.instance).getAodWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getAodWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getAodWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getClassicWfUnique() {
                return ((SyncEventMessage) this.instance).getClassicWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getClassicWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getClassicWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getClassicWfVersion() {
                return ((SyncEventMessage) this.instance).getClassicWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getClassicWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getClassicWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getCurrentWf() {
                return ((SyncEventMessage) this.instance).getCurrentWf();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getCurrentWfBytes() {
                return ((SyncEventMessage) this.instance).getCurrentWfBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getHandPaintWfUnique() {
                return ((SyncEventMessage) this.instance).getHandPaintWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getHandPaintWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getHandPaintWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getHandPaintWfVersion() {
                return ((SyncEventMessage) this.instance).getHandPaintWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getHandPaintWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getHandPaintWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public int getMaxCount() {
                return ((SyncEventMessage) this.instance).getMaxCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getOmojiWfUnique() {
                return ((SyncEventMessage) this.instance).getOmojiWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getOmojiWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getOmojiWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getOmojiWfVersion() {
                return ((SyncEventMessage) this.instance).getOmojiWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getOmojiWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getOmojiWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getOutfitWfUnique() {
                return ((SyncEventMessage) this.instance).getOutfitWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getOutfitWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getOutfitWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getOutfitWfVersion() {
                return ((SyncEventMessage) this.instance).getOutfitWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getOutfitWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getOutfitWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getVideoWfUnique() {
                return ((SyncEventMessage) this.instance).getVideoWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getVideoWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getVideoWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getVideoWfVersion() {
                return ((SyncEventMessage) this.instance).getVideoWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getVideoWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getVideoWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getWallpaperWfUnique() {
                return ((SyncEventMessage) this.instance).getWallpaperWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getWallpaperWfUniqueBytes() {
                return ((SyncEventMessage) this.instance).getWallpaperWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public String getWallpaperWfVersion() {
                return ((SyncEventMessage) this.instance).getWallpaperWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public ByteString getWallpaperWfVersionBytes() {
                return ((SyncEventMessage) this.instance).getWallpaperWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public WfEntity getWatchFaces(int i) {
                return ((SyncEventMessage) this.instance).getWatchFaces(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public int getWatchFacesCount() {
                return ((SyncEventMessage) this.instance).getWatchFacesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
            public List<WfEntity> getWatchFacesList() {
                return Collections.unmodifiableList(((SyncEventMessage) this.instance).getWatchFacesList());
            }

            public Builder removeWatchFaces(int i) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).removeWatchFaces(i);
                return this;
            }

            public Builder setAlbumWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAlbumWfUnique(str);
                return this;
            }

            public Builder setAlbumWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAlbumWfUniqueBytes(byteString);
                return this;
            }

            public Builder setAlbumWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAlbumWfVersion(str);
                return this;
            }

            public Builder setAlbumWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAlbumWfVersionBytes(byteString);
                return this;
            }

            public Builder setAodWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAodWfUnique(str);
                return this;
            }

            public Builder setAodWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAodWfUniqueBytes(byteString);
                return this;
            }

            public Builder setAodWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAodWfVersion(str);
                return this;
            }

            public Builder setAodWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setAodWfVersionBytes(byteString);
                return this;
            }

            public Builder setClassicWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setClassicWfUnique(str);
                return this;
            }

            public Builder setClassicWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setClassicWfUniqueBytes(byteString);
                return this;
            }

            public Builder setClassicWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setClassicWfVersion(str);
                return this;
            }

            public Builder setClassicWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setClassicWfVersionBytes(byteString);
                return this;
            }

            public Builder setCurrentWf(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setCurrentWf(str);
                return this;
            }

            public Builder setCurrentWfBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setCurrentWfBytes(byteString);
                return this;
            }

            public Builder setHandPaintWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setHandPaintWfUnique(str);
                return this;
            }

            public Builder setHandPaintWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setHandPaintWfUniqueBytes(byteString);
                return this;
            }

            public Builder setHandPaintWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setHandPaintWfVersion(str);
                return this;
            }

            public Builder setHandPaintWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setHandPaintWfVersionBytes(byteString);
                return this;
            }

            public Builder setMaxCount(int i) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setMaxCount(i);
                return this;
            }

            public Builder setOmojiWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOmojiWfUnique(str);
                return this;
            }

            public Builder setOmojiWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOmojiWfUniqueBytes(byteString);
                return this;
            }

            public Builder setOmojiWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOmojiWfVersion(str);
                return this;
            }

            public Builder setOmojiWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOmojiWfVersionBytes(byteString);
                return this;
            }

            public Builder setOutfitWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOutfitWfUnique(str);
                return this;
            }

            public Builder setOutfitWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOutfitWfUniqueBytes(byteString);
                return this;
            }

            public Builder setOutfitWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOutfitWfVersion(str);
                return this;
            }

            public Builder setOutfitWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setOutfitWfVersionBytes(byteString);
                return this;
            }

            public Builder setVideoWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setVideoWfUnique(str);
                return this;
            }

            public Builder setVideoWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setVideoWfUniqueBytes(byteString);
                return this;
            }

            public Builder setVideoWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setVideoWfVersion(str);
                return this;
            }

            public Builder setVideoWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setVideoWfVersionBytes(byteString);
                return this;
            }

            public Builder setWallpaperWfUnique(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWallpaperWfUnique(str);
                return this;
            }

            public Builder setWallpaperWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWallpaperWfUniqueBytes(byteString);
                return this;
            }

            public Builder setWallpaperWfVersion(String str) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWallpaperWfVersion(str);
                return this;
            }

            public Builder setWallpaperWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWallpaperWfVersionBytes(byteString);
                return this;
            }

            public Builder setWatchFaces(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWatchFaces(i, wfEntity);
                return this;
            }

            private Builder() {
                super(SyncEventMessage.DEFAULT_INSTANCE);
            }

            public Builder addWatchFaces(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).addWatchFaces(i, wfEntity);
                return this;
            }

            public Builder setWatchFaces(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).setWatchFaces(i, builder.build());
                return this;
            }

            public Builder addWatchFaces(WfEntity.Builder builder) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).addWatchFaces(builder.build());
                return this;
            }

            public Builder addWatchFaces(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((SyncEventMessage) this.instance).addWatchFaces(i, builder.build());
                return this;
            }
        }

        static {
            SyncEventMessage syncEventMessage = new SyncEventMessage();
            DEFAULT_INSTANCE = syncEventMessage;
            GeneratedMessageLite.registerDefaultInstance(SyncEventMessage.class, syncEventMessage);
        }

        private SyncEventMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWatchFaces(Iterable<? extends WfEntity> iterable) {
            ensureWatchFacesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.watchFaces_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWatchFaces(WfEntity wfEntity) {
            wfEntity.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.add(wfEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlbumWfUnique() {
            this.albumWfUnique_ = getDefaultInstance().getAlbumWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlbumWfVersion() {
            this.albumWfVersion_ = getDefaultInstance().getAlbumWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAodWfUnique() {
            this.aodWfUnique_ = getDefaultInstance().getAodWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAodWfVersion() {
            this.aodWfVersion_ = getDefaultInstance().getAodWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClassicWfUnique() {
            this.classicWfUnique_ = getDefaultInstance().getClassicWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClassicWfVersion() {
            this.classicWfVersion_ = getDefaultInstance().getClassicWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentWf() {
            this.currentWf_ = getDefaultInstance().getCurrentWf();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandPaintWfUnique() {
            this.handPaintWfUnique_ = getDefaultInstance().getHandPaintWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandPaintWfVersion() {
            this.handPaintWfVersion_ = getDefaultInstance().getHandPaintWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxCount() {
            this.maxCount_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOmojiWfUnique() {
            this.omojiWfUnique_ = getDefaultInstance().getOmojiWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOmojiWfVersion() {
            this.omojiWfVersion_ = getDefaultInstance().getOmojiWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutfitWfUnique() {
            this.outfitWfUnique_ = getDefaultInstance().getOutfitWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutfitWfVersion() {
            this.outfitWfVersion_ = getDefaultInstance().getOutfitWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVideoWfUnique() {
            this.videoWfUnique_ = getDefaultInstance().getVideoWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVideoWfVersion() {
            this.videoWfVersion_ = getDefaultInstance().getVideoWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWallpaperWfUnique() {
            this.wallpaperWfUnique_ = getDefaultInstance().getWallpaperWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWallpaperWfVersion() {
            this.wallpaperWfVersion_ = getDefaultInstance().getWallpaperWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaces() {
            this.watchFaces_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureWatchFacesIsMutable() {
            Internal.ProtobufList<WfEntity> protobufList = this.watchFaces_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.watchFaces_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static SyncEventMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SyncEventMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncEventMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SyncEventMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeWatchFaces(int i) {
            ensureWatchFacesIsMutable();
            this.watchFaces_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumWfUnique(String str) {
            str.getClass();
            this.albumWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.albumWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumWfVersion(String str) {
            str.getClass();
            this.albumWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.albumWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAodWfUnique(String str) {
            str.getClass();
            this.aodWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAodWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.aodWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAodWfVersion(String str) {
            str.getClass();
            this.aodWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAodWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.aodWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassicWfUnique(String str) {
            str.getClass();
            this.classicWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassicWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.classicWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassicWfVersion(String str) {
            str.getClass();
            this.classicWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClassicWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.classicWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentWf(String str) {
            str.getClass();
            this.currentWf_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentWfBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.currentWf_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandPaintWfUnique(String str) {
            str.getClass();
            this.handPaintWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandPaintWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.handPaintWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandPaintWfVersion(String str) {
            str.getClass();
            this.handPaintWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandPaintWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.handPaintWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxCount(int i) {
            this.maxCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOmojiWfUnique(String str) {
            str.getClass();
            this.omojiWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOmojiWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.omojiWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOmojiWfVersion(String str) {
            str.getClass();
            this.omojiWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOmojiWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.omojiWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitWfUnique(String str) {
            str.getClass();
            this.outfitWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.outfitWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitWfVersion(String str) {
            str.getClass();
            this.outfitWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.outfitWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoWfUnique(String str) {
            str.getClass();
            this.videoWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.videoWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoWfVersion(String str) {
            str.getClass();
            this.videoWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.videoWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWallpaperWfUnique(String str) {
            str.getClass();
            this.wallpaperWfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWallpaperWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wallpaperWfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWallpaperWfVersion(String str) {
            str.getClass();
            this.wallpaperWfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWallpaperWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wallpaperWfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaces(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.set(i, wfEntity);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SyncEventMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0013\u0000\u0000\u0001û\u0013\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004Ȉ\u0005\u001b\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈóȈôȈöȈ÷ȈøȈùȈúȈûȈ", new Object[]{"currentWf_", "maxCount_", "albumWfUnique_", "outfitWfUnique_", "watchFaces_", WfEntity.class, "handPaintWfUnique_", "wallpaperWfUnique_", "aodWfUnique_", "classicWfUnique_", "omojiWfUnique_", "videoWfUnique_", "albumWfVersion_", "outfitWfVersion_", "handPaintWfVersion_", "wallpaperWfVersion_", "aodWfVersion_", "classicWfVersion_", "omojiWfVersion_", "videoWfVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SyncEventMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SyncEventMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getAlbumWfUnique() {
            return this.albumWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getAlbumWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.albumWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getAlbumWfVersion() {
            return this.albumWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getAlbumWfVersionBytes() {
            return ByteString.copyFromUtf8(this.albumWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getAodWfUnique() {
            return this.aodWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getAodWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.aodWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getAodWfVersion() {
            return this.aodWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getAodWfVersionBytes() {
            return ByteString.copyFromUtf8(this.aodWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getClassicWfUnique() {
            return this.classicWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getClassicWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.classicWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getClassicWfVersion() {
            return this.classicWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getClassicWfVersionBytes() {
            return ByteString.copyFromUtf8(this.classicWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getCurrentWf() {
            return this.currentWf_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getCurrentWfBytes() {
            return ByteString.copyFromUtf8(this.currentWf_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getHandPaintWfUnique() {
            return this.handPaintWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getHandPaintWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.handPaintWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getHandPaintWfVersion() {
            return this.handPaintWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getHandPaintWfVersionBytes() {
            return ByteString.copyFromUtf8(this.handPaintWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public int getMaxCount() {
            return this.maxCount_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getOmojiWfUnique() {
            return this.omojiWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getOmojiWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.omojiWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getOmojiWfVersion() {
            return this.omojiWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getOmojiWfVersionBytes() {
            return ByteString.copyFromUtf8(this.omojiWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getOutfitWfUnique() {
            return this.outfitWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getOutfitWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.outfitWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getOutfitWfVersion() {
            return this.outfitWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getOutfitWfVersionBytes() {
            return ByteString.copyFromUtf8(this.outfitWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getVideoWfUnique() {
            return this.videoWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getVideoWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.videoWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getVideoWfVersion() {
            return this.videoWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getVideoWfVersionBytes() {
            return ByteString.copyFromUtf8(this.videoWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getWallpaperWfUnique() {
            return this.wallpaperWfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getWallpaperWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wallpaperWfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public String getWallpaperWfVersion() {
            return this.wallpaperWfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public ByteString getWallpaperWfVersionBytes() {
            return ByteString.copyFromUtf8(this.wallpaperWfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public WfEntity getWatchFaces(int i) {
            return this.watchFaces_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public int getWatchFacesCount() {
            return this.watchFaces_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncEventMessageOrBuilder
        public List<WfEntity> getWatchFacesList() {
            return this.watchFaces_;
        }

        public WfEntityOrBuilder getWatchFacesOrBuilder(int i) {
            return this.watchFaces_.get(i);
        }

        public List<? extends WfEntityOrBuilder> getWatchFacesOrBuilderList() {
            return this.watchFaces_;
        }

        public static Builder newBuilder(SyncEventMessage syncEventMessage) {
            return DEFAULT_INSTANCE.createBuilder(syncEventMessage);
        }

        public static SyncEventMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncEventMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SyncEventMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWatchFaces(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.add(i, wfEntity);
        }

        public static SyncEventMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SyncEventMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SyncEventMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SyncEventMessage parseFrom(InputStream inputStream) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncEventMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncEventMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SyncEventMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SyncEventMessageOrBuilder extends MessageLiteOrBuilder {
        String getAlbumWfUnique();

        ByteString getAlbumWfUniqueBytes();

        String getAlbumWfVersion();

        ByteString getAlbumWfVersionBytes();

        String getAodWfUnique();

        ByteString getAodWfUniqueBytes();

        String getAodWfVersion();

        ByteString getAodWfVersionBytes();

        String getClassicWfUnique();

        ByteString getClassicWfUniqueBytes();

        String getClassicWfVersion();

        ByteString getClassicWfVersionBytes();

        String getCurrentWf();

        ByteString getCurrentWfBytes();

        String getHandPaintWfUnique();

        ByteString getHandPaintWfUniqueBytes();

        String getHandPaintWfVersion();

        ByteString getHandPaintWfVersionBytes();

        int getMaxCount();

        String getOmojiWfUnique();

        ByteString getOmojiWfUniqueBytes();

        String getOmojiWfVersion();

        ByteString getOmojiWfVersionBytes();

        String getOutfitWfUnique();

        ByteString getOutfitWfUniqueBytes();

        String getOutfitWfVersion();

        ByteString getOutfitWfVersionBytes();

        String getVideoWfUnique();

        ByteString getVideoWfUniqueBytes();

        String getVideoWfVersion();

        ByteString getVideoWfVersionBytes();

        String getWallpaperWfUnique();

        ByteString getWallpaperWfUniqueBytes();

        String getWallpaperWfVersion();

        ByteString getWallpaperWfVersionBytes();

        WfEntity getWatchFaces(int i);

        int getWatchFacesCount();

        List<WfEntity> getWatchFacesList();
    }

    public static final class SyncMode extends GeneratedMessageLite<SyncMode, Builder> implements SyncModeOrBuilder {
        private static final SyncMode DEFAULT_INSTANCE;
        public static final int FORCE_SYNC_FIELD_NUMBER = 1;
        public static final int IS_CLEAR_HEALTH_FIELD_NUMBER = 2;
        private static volatile Parser<SyncMode> PARSER;
        private int forceSync_;
        private int isClearHealth_;

        public static final class Builder extends GeneratedMessageLite.Builder<SyncMode, Builder> implements SyncModeOrBuilder {
            public Builder clearForceSync() {
                copyOnWrite();
                ((SyncMode) this.instance).clearForceSync();
                return this;
            }

            public Builder clearIsClearHealth() {
                copyOnWrite();
                ((SyncMode) this.instance).clearIsClearHealth();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncModeOrBuilder
            public int getForceSync() {
                return ((SyncMode) this.instance).getForceSync();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.SyncModeOrBuilder
            public int getIsClearHealth() {
                return ((SyncMode) this.instance).getIsClearHealth();
            }

            public Builder setForceSync(int i) {
                copyOnWrite();
                ((SyncMode) this.instance).setForceSync(i);
                return this;
            }

            public Builder setIsClearHealth(int i) {
                copyOnWrite();
                ((SyncMode) this.instance).setIsClearHealth(i);
                return this;
            }

            private Builder() {
                super(SyncMode.DEFAULT_INSTANCE);
            }
        }

        static {
            SyncMode syncMode = new SyncMode();
            DEFAULT_INSTANCE = syncMode;
            GeneratedMessageLite.registerDefaultInstance(SyncMode.class, syncMode);
        }

        private SyncMode() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearForceSync() {
            this.forceSync_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsClearHealth() {
            this.isClearHealth_ = 0;
        }

        public static SyncMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SyncMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SyncMode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setForceSync(int i) {
            this.forceSync_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsClearHealth(int i) {
            this.isClearHealth_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new SyncMode();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"forceSync_", "isClearHealth_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SyncMode> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SyncMode.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncModeOrBuilder
        public int getForceSync() {
            return this.forceSync_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.SyncModeOrBuilder
        public int getIsClearHealth() {
            return this.isClearHealth_;
        }

        public static Builder newBuilder(SyncMode syncMode) {
            return DEFAULT_INSTANCE.createBuilder(syncMode);
        }

        public static SyncMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SyncMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SyncMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SyncMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SyncMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SyncMode parseFrom(InputStream inputStream) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncMode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SyncMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SyncModeOrBuilder extends MessageLiteOrBuilder {
        int getForceSync();

        int getIsClearHealth();
    }

    public static final class WatchFace extends GeneratedMessageLite<WatchFace, Builder> implements WatchFaceOrBuilder {
        private static final WatchFace DEFAULT_INSTANCE;
        public static final int IS_CURRENT_FIELD_NUMBER = 6;
        private static volatile Parser<WatchFace> PARSER = null;
        public static final int POSITION_INDEX_FIELD_NUMBER = 2;
        public static final int STYLE_DATA_FIELD_NUMBER = 4;
        public static final int STYLE_INDEX_FIELD_NUMBER = 3;
        public static final int WATCH_FACE_KEY_FIELD_NUMBER = 1;
        public static final int WATCH_FACE_NAME_FIELD_NUMBER = 5;
        private boolean isCurrent_;
        private int positionIndex_;
        private int styleIndex_;
        private String watchFaceKey_ = "";
        private String styleData_ = "";
        private String watchFaceName_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFace, Builder> implements WatchFaceOrBuilder {
            public Builder clearIsCurrent() {
                copyOnWrite();
                ((WatchFace) this.instance).clearIsCurrent();
                return this;
            }

            public Builder clearPositionIndex() {
                copyOnWrite();
                ((WatchFace) this.instance).clearPositionIndex();
                return this;
            }

            public Builder clearStyleData() {
                copyOnWrite();
                ((WatchFace) this.instance).clearStyleData();
                return this;
            }

            public Builder clearStyleIndex() {
                copyOnWrite();
                ((WatchFace) this.instance).clearStyleIndex();
                return this;
            }

            public Builder clearWatchFaceKey() {
                copyOnWrite();
                ((WatchFace) this.instance).clearWatchFaceKey();
                return this;
            }

            public Builder clearWatchFaceName() {
                copyOnWrite();
                ((WatchFace) this.instance).clearWatchFaceName();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public boolean getIsCurrent() {
                return ((WatchFace) this.instance).getIsCurrent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public int getPositionIndex() {
                return ((WatchFace) this.instance).getPositionIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public String getStyleData() {
                return ((WatchFace) this.instance).getStyleData();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public ByteString getStyleDataBytes() {
                return ((WatchFace) this.instance).getStyleDataBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public int getStyleIndex() {
                return ((WatchFace) this.instance).getStyleIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public String getWatchFaceKey() {
                return ((WatchFace) this.instance).getWatchFaceKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public ByteString getWatchFaceKeyBytes() {
                return ((WatchFace) this.instance).getWatchFaceKeyBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public String getWatchFaceName() {
                return ((WatchFace) this.instance).getWatchFaceName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
            public ByteString getWatchFaceNameBytes() {
                return ((WatchFace) this.instance).getWatchFaceNameBytes();
            }

            public Builder setIsCurrent(boolean z) {
                copyOnWrite();
                ((WatchFace) this.instance).setIsCurrent(z);
                return this;
            }

            public Builder setPositionIndex(int i) {
                copyOnWrite();
                ((WatchFace) this.instance).setPositionIndex(i);
                return this;
            }

            public Builder setStyleData(String str) {
                copyOnWrite();
                ((WatchFace) this.instance).setStyleData(str);
                return this;
            }

            public Builder setStyleDataBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFace) this.instance).setStyleDataBytes(byteString);
                return this;
            }

            public Builder setStyleIndex(int i) {
                copyOnWrite();
                ((WatchFace) this.instance).setStyleIndex(i);
                return this;
            }

            public Builder setWatchFaceKey(String str) {
                copyOnWrite();
                ((WatchFace) this.instance).setWatchFaceKey(str);
                return this;
            }

            public Builder setWatchFaceKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFace) this.instance).setWatchFaceKeyBytes(byteString);
                return this;
            }

            public Builder setWatchFaceName(String str) {
                copyOnWrite();
                ((WatchFace) this.instance).setWatchFaceName(str);
                return this;
            }

            public Builder setWatchFaceNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFace) this.instance).setWatchFaceNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(WatchFace.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchFace watchFace = new WatchFace();
            DEFAULT_INSTANCE = watchFace;
            GeneratedMessageLite.registerDefaultInstance(WatchFace.class, watchFace);
        }

        private WatchFace() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsCurrent() {
            this.isCurrent_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositionIndex() {
            this.positionIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleData() {
            this.styleData_ = getDefaultInstance().getStyleData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleIndex() {
            this.styleIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaceKey() {
            this.watchFaceKey_ = getDefaultInstance().getWatchFaceKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaceName() {
            this.watchFaceName_ = getDefaultInstance().getWatchFaceName();
        }

        public static WatchFace getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFace parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFace parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFace> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsCurrent(boolean z) {
            this.isCurrent_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositionIndex(int i) {
            this.positionIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleData(String str) {
            str.getClass();
            this.styleData_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleDataBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.styleData_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleIndex(int i) {
            this.styleIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceKey(String str) {
            str.getClass();
            this.watchFaceKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.watchFaceKey_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceName(String str) {
            str.getClass();
            this.watchFaceName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.watchFaceName_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFace();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006\u0007", new Object[]{"watchFaceKey_", "positionIndex_", "styleIndex_", "styleData_", "watchFaceName_", "isCurrent_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFace> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFace.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public boolean getIsCurrent() {
            return this.isCurrent_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public int getPositionIndex() {
            return this.positionIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public String getStyleData() {
            return this.styleData_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public ByteString getStyleDataBytes() {
            return ByteString.copyFromUtf8(this.styleData_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public int getStyleIndex() {
            return this.styleIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public String getWatchFaceKey() {
            return this.watchFaceKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public ByteString getWatchFaceKeyBytes() {
            return ByteString.copyFromUtf8(this.watchFaceKey_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public String getWatchFaceName() {
            return this.watchFaceName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceOrBuilder
        public ByteString getWatchFaceNameBytes() {
            return ByteString.copyFromUtf8(this.watchFaceName_);
        }

        public static Builder newBuilder(WatchFace watchFace) {
            return DEFAULT_INSTANCE.createBuilder(watchFace);
        }

        public static WatchFace parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFace parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFace parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFace parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFace parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFace parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFace parseFrom(InputStream inputStream) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFace parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFace parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFace parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFace) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class WatchFaceChangedEvent extends GeneratedMessageLite<WatchFaceChangedEvent, Builder> implements WatchFaceChangedEventOrBuilder {
        private static final WatchFaceChangedEvent DEFAULT_INSTANCE;
        public static final int EVENT_TYPE_FIELD_NUMBER = 1;
        private static volatile Parser<WatchFaceChangedEvent> PARSER = null;
        public static final int WATCH_FACE_VERSION_FIELD_NUMBER = 2;
        private int bitField0_;
        private int eventType_;
        private WatchFaceVersion watchFaceVersion_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFaceChangedEvent, Builder> implements WatchFaceChangedEventOrBuilder {
            public Builder clearEventType() {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).clearEventType();
                return this;
            }

            public Builder clearWatchFaceVersion() {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).clearWatchFaceVersion();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
            public int getEventType() {
                return ((WatchFaceChangedEvent) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
            public WatchFaceVersion getWatchFaceVersion() {
                return ((WatchFaceChangedEvent) this.instance).getWatchFaceVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
            public boolean hasWatchFaceVersion() {
                return ((WatchFaceChangedEvent) this.instance).hasWatchFaceVersion();
            }

            public Builder mergeWatchFaceVersion(WatchFaceVersion watchFaceVersion) {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).mergeWatchFaceVersion(watchFaceVersion);
                return this;
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).setEventType(i);
                return this;
            }

            public Builder setWatchFaceVersion(WatchFaceVersion watchFaceVersion) {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).setWatchFaceVersion(watchFaceVersion);
                return this;
            }

            private Builder() {
                super(WatchFaceChangedEvent.DEFAULT_INSTANCE);
            }

            public Builder setWatchFaceVersion(WatchFaceVersion.Builder builder) {
                copyOnWrite();
                ((WatchFaceChangedEvent) this.instance).setWatchFaceVersion(builder.build());
                return this;
            }
        }

        static {
            WatchFaceChangedEvent watchFaceChangedEvent = new WatchFaceChangedEvent();
            DEFAULT_INSTANCE = watchFaceChangedEvent;
            GeneratedMessageLite.registerDefaultInstance(WatchFaceChangedEvent.class, watchFaceChangedEvent);
        }

        private WatchFaceChangedEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaceVersion() {
            this.watchFaceVersion_ = null;
            this.bitField0_ &= -2;
        }

        public static WatchFaceChangedEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchFaceVersion(WatchFaceVersion watchFaceVersion) {
            watchFaceVersion.getClass();
            WatchFaceVersion watchFaceVersion2 = this.watchFaceVersion_;
            if (watchFaceVersion2 == null || watchFaceVersion2 == WatchFaceVersion.getDefaultInstance()) {
                this.watchFaceVersion_ = watchFaceVersion;
            } else {
                this.watchFaceVersion_ = WatchFaceVersion.newBuilder(this.watchFaceVersion_).mergeFrom((WatchFaceVersion.Builder) watchFaceVersion).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFaceChangedEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceChangedEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFaceChangedEvent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceVersion(WatchFaceVersion watchFaceVersion) {
            watchFaceVersion.getClass();
            this.watchFaceVersion_ = watchFaceVersion;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFaceChangedEvent();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000", new Object[]{"bitField0_", "eventType_", "watchFaceVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFaceChangedEvent> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFaceChangedEvent.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
        public WatchFaceVersion getWatchFaceVersion() {
            WatchFaceVersion watchFaceVersion = this.watchFaceVersion_;
            return watchFaceVersion == null ? WatchFaceVersion.getDefaultInstance() : watchFaceVersion;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceChangedEventOrBuilder
        public boolean hasWatchFaceVersion() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(WatchFaceChangedEvent watchFaceChangedEvent) {
            return DEFAULT_INSTANCE.createBuilder(watchFaceChangedEvent);
        }

        public static WatchFaceChangedEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceChangedEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFaceChangedEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFaceChangedEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFaceChangedEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFaceChangedEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFaceChangedEvent parseFrom(InputStream inputStream) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceChangedEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceChangedEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFaceChangedEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceChangedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFaceChangedEventOrBuilder extends MessageLiteOrBuilder {
        int getEventType();

        WatchFaceVersion getWatchFaceVersion();

        boolean hasWatchFaceVersion();
    }

    public static final class WatchFaceMessage extends GeneratedMessageLite<WatchFaceMessage, Builder> implements WatchFaceMessageOrBuilder {
        public static final int BODY_FIELD_NUMBER = 2;
        private static final WatchFaceMessage DEFAULT_INSTANCE;
        public static final int ENHANCE_BODY_FIELD_NUMBER = 3;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<WatchFaceMessage> PARSER;
        private int bitField0_;
        private MessageBody body_;
        private MessageEnhanceBody enhanceBody_;
        private MessageHeader header_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFaceMessage, Builder> implements WatchFaceMessageOrBuilder {
            public Builder clearBody() {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).clearBody();
                return this;
            }

            public Builder clearEnhanceBody() {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).clearEnhanceBody();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).clearHeader();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public MessageBody getBody() {
                return ((WatchFaceMessage) this.instance).getBody();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public MessageEnhanceBody getEnhanceBody() {
                return ((WatchFaceMessage) this.instance).getEnhanceBody();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public MessageHeader getHeader() {
                return ((WatchFaceMessage) this.instance).getHeader();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public boolean hasBody() {
                return ((WatchFaceMessage) this.instance).hasBody();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public boolean hasEnhanceBody() {
                return ((WatchFaceMessage) this.instance).hasEnhanceBody();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
            public boolean hasHeader() {
                return ((WatchFaceMessage) this.instance).hasHeader();
            }

            public Builder mergeBody(MessageBody messageBody) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).mergeBody(messageBody);
                return this;
            }

            public Builder mergeEnhanceBody(MessageEnhanceBody messageEnhanceBody) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).mergeEnhanceBody(messageEnhanceBody);
                return this;
            }

            public Builder mergeHeader(MessageHeader messageHeader) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).mergeHeader(messageHeader);
                return this;
            }

            public Builder setBody(MessageBody messageBody) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setBody(messageBody);
                return this;
            }

            public Builder setEnhanceBody(MessageEnhanceBody messageEnhanceBody) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setEnhanceBody(messageEnhanceBody);
                return this;
            }

            public Builder setHeader(MessageHeader messageHeader) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setHeader(messageHeader);
                return this;
            }

            private Builder() {
                super(WatchFaceMessage.DEFAULT_INSTANCE);
            }

            public Builder setBody(MessageBody.Builder builder) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setBody(builder.build());
                return this;
            }

            public Builder setEnhanceBody(MessageEnhanceBody.Builder builder) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setEnhanceBody(builder.build());
                return this;
            }

            public Builder setHeader(MessageHeader.Builder builder) {
                copyOnWrite();
                ((WatchFaceMessage) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            WatchFaceMessage watchFaceMessage = new WatchFaceMessage();
            DEFAULT_INSTANCE = watchFaceMessage;
            GeneratedMessageLite.registerDefaultInstance(WatchFaceMessage.class, watchFaceMessage);
        }

        private WatchFaceMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBody() {
            this.body_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnhanceBody() {
            this.enhanceBody_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        public static WatchFaceMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBody(MessageBody messageBody) {
            messageBody.getClass();
            MessageBody messageBody2 = this.body_;
            if (messageBody2 == null || messageBody2 == MessageBody.getDefaultInstance()) {
                this.body_ = messageBody;
            } else {
                this.body_ = MessageBody.newBuilder(this.body_).mergeFrom((MessageBody.Builder) messageBody).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEnhanceBody(MessageEnhanceBody messageEnhanceBody) {
            messageEnhanceBody.getClass();
            MessageEnhanceBody messageEnhanceBody2 = this.enhanceBody_;
            if (messageEnhanceBody2 == null || messageEnhanceBody2 == MessageEnhanceBody.getDefaultInstance()) {
                this.enhanceBody_ = messageEnhanceBody;
            } else {
                this.enhanceBody_ = MessageEnhanceBody.newBuilder(this.enhanceBody_).mergeFrom((MessageEnhanceBody.Builder) messageEnhanceBody).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(MessageHeader messageHeader) {
            messageHeader.getClass();
            MessageHeader messageHeader2 = this.header_;
            if (messageHeader2 == null || messageHeader2 == MessageHeader.getDefaultInstance()) {
                this.header_ = messageHeader;
            } else {
                this.header_ = MessageHeader.newBuilder(this.header_).mergeFrom((MessageHeader.Builder) messageHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFaceMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFaceMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBody(MessageBody messageBody) {
            messageBody.getClass();
            this.body_ = messageBody;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnhanceBody(MessageEnhanceBody messageEnhanceBody) {
            messageEnhanceBody.getClass();
            this.enhanceBody_ = messageEnhanceBody;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(MessageHeader messageHeader) {
            messageHeader.getClass();
            this.header_ = messageHeader;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFaceMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "header_", "body_", "enhanceBody_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFaceMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFaceMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public MessageBody getBody() {
            MessageBody messageBody = this.body_;
            return messageBody == null ? MessageBody.getDefaultInstance() : messageBody;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public MessageEnhanceBody getEnhanceBody() {
            MessageEnhanceBody messageEnhanceBody = this.enhanceBody_;
            return messageEnhanceBody == null ? MessageEnhanceBody.getDefaultInstance() : messageEnhanceBody;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public MessageHeader getHeader() {
            MessageHeader messageHeader = this.header_;
            return messageHeader == null ? MessageHeader.getDefaultInstance() : messageHeader;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public boolean hasBody() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public boolean hasEnhanceBody() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceMessageOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(WatchFaceMessage watchFaceMessage) {
            return DEFAULT_INSTANCE.createBuilder(watchFaceMessage);
        }

        public static WatchFaceMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFaceMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFaceMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFaceMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFaceMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFaceMessage parseFrom(InputStream inputStream) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFaceMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFaceMessageOrBuilder extends MessageLiteOrBuilder {
        MessageBody getBody();

        MessageEnhanceBody getEnhanceBody();

        MessageHeader getHeader();

        boolean hasBody();

        boolean hasEnhanceBody();

        boolean hasHeader();
    }

    public interface WatchFaceOrBuilder extends MessageLiteOrBuilder {
        boolean getIsCurrent();

        int getPositionIndex();

        String getStyleData();

        ByteString getStyleDataBytes();

        int getStyleIndex();

        String getWatchFaceKey();

        ByteString getWatchFaceKeyBytes();

        String getWatchFaceName();

        ByteString getWatchFaceNameBytes();
    }

    public static final class WatchFaceVersion extends GeneratedMessageLite<WatchFaceVersion, Builder> implements WatchFaceVersionOrBuilder {
        private static final WatchFaceVersion DEFAULT_INSTANCE;
        public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
        private static volatile Parser<WatchFaceVersion> PARSER = null;
        public static final int VERSION_FIELD_NUMBER = 2;
        private String packageName_ = "";
        private int version_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFaceVersion, Builder> implements WatchFaceVersionOrBuilder {
            public Builder clearPackageName() {
                copyOnWrite();
                ((WatchFaceVersion) this.instance).clearPackageName();
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((WatchFaceVersion) this.instance).clearVersion();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
            public String getPackageName() {
                return ((WatchFaceVersion) this.instance).getPackageName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
            public ByteString getPackageNameBytes() {
                return ((WatchFaceVersion) this.instance).getPackageNameBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
            public int getVersion() {
                return ((WatchFaceVersion) this.instance).getVersion();
            }

            public Builder setPackageName(String str) {
                copyOnWrite();
                ((WatchFaceVersion) this.instance).setPackageName(str);
                return this;
            }

            public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFaceVersion) this.instance).setPackageNameBytes(byteString);
                return this;
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((WatchFaceVersion) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(WatchFaceVersion.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchFaceVersion watchFaceVersion = new WatchFaceVersion();
            DEFAULT_INSTANCE = watchFaceVersion;
            GeneratedMessageLite.registerDefaultInstance(WatchFaceVersion.class, watchFaceVersion);
        }

        private WatchFaceVersion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackageName() {
            this.packageName_ = getDefaultInstance().getPackageName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        public static WatchFaceVersion getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFaceVersion parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceVersion parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFaceVersion> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackageName(String str) {
            str.getClass();
            this.packageName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.packageName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(int i) {
            this.version_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFaceVersion();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"packageName_", "version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFaceVersion> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFaceVersion.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
        public String getPackageName() {
            return this.packageName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
        public ByteString getPackageNameBytes() {
            return ByteString.copyFromUtf8(this.packageName_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFaceVersionOrBuilder
        public int getVersion() {
            return this.version_;
        }

        public static Builder newBuilder(WatchFaceVersion watchFaceVersion) {
            return DEFAULT_INSTANCE.createBuilder(watchFaceVersion);
        }

        public static WatchFaceVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFaceVersion parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFaceVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFaceVersion parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFaceVersion parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFaceVersion parseFrom(InputStream inputStream) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFaceVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFaceVersion parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFaceVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFaceVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFaceVersionOrBuilder extends MessageLiteOrBuilder {
        String getPackageName();

        ByteString getPackageNameBytes();

        int getVersion();
    }

    public static final class WatchFacesActionEvent extends GeneratedMessageLite<WatchFacesActionEvent, Builder> implements WatchFacesActionEventOrBuilder {
        private static final WatchFacesActionEvent DEFAULT_INSTANCE;
        private static volatile Parser<WatchFacesActionEvent> PARSER = null;
        public static final int PRESENT_FIELD_NUMBER = 1;
        public static final int WATCH_FACE_FIELD_NUMBER = 2;
        private int bitField0_;
        private String present_ = "";
        private WatchFace watchFace_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFacesActionEvent, Builder> implements WatchFacesActionEventOrBuilder {
            public Builder clearPresent() {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).clearPresent();
                return this;
            }

            public Builder clearWatchFace() {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).clearWatchFace();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
            public String getPresent() {
                return ((WatchFacesActionEvent) this.instance).getPresent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
            public ByteString getPresentBytes() {
                return ((WatchFacesActionEvent) this.instance).getPresentBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
            public WatchFace getWatchFace() {
                return ((WatchFacesActionEvent) this.instance).getWatchFace();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
            public boolean hasWatchFace() {
                return ((WatchFacesActionEvent) this.instance).hasWatchFace();
            }

            public Builder mergeWatchFace(WatchFace watchFace) {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).mergeWatchFace(watchFace);
                return this;
            }

            public Builder setPresent(String str) {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).setPresent(str);
                return this;
            }

            public Builder setPresentBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).setPresentBytes(byteString);
                return this;
            }

            public Builder setWatchFace(WatchFace watchFace) {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).setWatchFace(watchFace);
                return this;
            }

            private Builder() {
                super(WatchFacesActionEvent.DEFAULT_INSTANCE);
            }

            public Builder setWatchFace(WatchFace.Builder builder) {
                copyOnWrite();
                ((WatchFacesActionEvent) this.instance).setWatchFace(builder.build());
                return this;
            }
        }

        static {
            WatchFacesActionEvent watchFacesActionEvent = new WatchFacesActionEvent();
            DEFAULT_INSTANCE = watchFacesActionEvent;
            GeneratedMessageLite.registerDefaultInstance(WatchFacesActionEvent.class, watchFacesActionEvent);
        }

        private WatchFacesActionEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresent() {
            this.present_ = getDefaultInstance().getPresent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFace() {
            this.watchFace_ = null;
            this.bitField0_ &= -2;
        }

        public static WatchFacesActionEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchFace(WatchFace watchFace) {
            watchFace.getClass();
            WatchFace watchFace2 = this.watchFace_;
            if (watchFace2 == null || watchFace2 == WatchFace.getDefaultInstance()) {
                this.watchFace_ = watchFace;
            } else {
                this.watchFace_ = WatchFace.newBuilder(this.watchFace_).mergeFrom((WatchFace.Builder) watchFace).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFacesActionEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFacesActionEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFacesActionEvent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresent(String str) {
            str.getClass();
            this.present_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresentBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.present_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFace(WatchFace watchFace) {
            watchFace.getClass();
            this.watchFace_ = watchFace;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFacesActionEvent();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "present_", "watchFace_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFacesActionEvent> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFacesActionEvent.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
        public String getPresent() {
            return this.present_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
        public ByteString getPresentBytes() {
            return ByteString.copyFromUtf8(this.present_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
        public WatchFace getWatchFace() {
            WatchFace watchFace = this.watchFace_;
            return watchFace == null ? WatchFace.getDefaultInstance() : watchFace;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesActionEventOrBuilder
        public boolean hasWatchFace() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(WatchFacesActionEvent watchFacesActionEvent) {
            return DEFAULT_INSTANCE.createBuilder(watchFacesActionEvent);
        }

        public static WatchFacesActionEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFacesActionEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFacesActionEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFacesActionEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFacesActionEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFacesActionEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFacesActionEvent parseFrom(InputStream inputStream) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFacesActionEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFacesActionEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFacesActionEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesActionEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFacesActionEventOrBuilder extends MessageLiteOrBuilder {
        String getPresent();

        ByteString getPresentBytes();

        WatchFace getWatchFace();

        boolean hasWatchFace();
    }

    public static final class WatchFacesStatusSync extends GeneratedMessageLite<WatchFacesStatusSync, Builder> implements WatchFacesStatusSyncOrBuilder {
        public static final int AI_RES_MD5_FIELD_NUMBER = 20;
        public static final int ALBUM_KEY_FIELD_NUMBER = 18;
        private static final WatchFacesStatusSync DEFAULT_INSTANCE;
        public static final int DENSITY_FIELD_NUMBER = 16;
        public static final int DEVICE_TYPE_FIELD_NUMBER = 7;
        public static final int MAX_COUNT_FIELD_NUMBER = 2;
        public static final int MODEL_FIELD_NUMBER = 8;
        public static final int OUTFITS_KEY_FIELD_NUMBER = 19;
        private static volatile Parser<WatchFacesStatusSync> PARSER = null;
        public static final int PRESENT_FIELD_NUMBER = 1;
        public static final int PREVIEW_IMAGES_FIELD_NUMBER = 21;
        public static final int SCALED_DENSITY_FIELD_NUMBER = 17;
        public static final int SCREEN_HEIGHT_FIELD_NUMBER = 6;
        public static final int SCREEN_WIDTH_FIELD_NUMBER = 5;
        public static final int SKU_CODE_FIELD_NUMBER = 9;
        public static final int VERSIONS_FIELD_NUMBER = 4;
        public static final int WATCH_FACES_FIELD_NUMBER = 3;
        public static final int WATCH_FACE_VERSION_FIELD_NUMBER = 22;
        private float density_;
        private int maxCount_;
        private float scaledDensity_;
        private int screenHeight_;
        private int screenWidth_;
        private int watchFaceVersion_;
        private String present_ = "";
        private Internal.ProtobufList<WatchFace> watchFaces_ = GeneratedMessageLite.emptyProtobufList();
        private Internal.ProtobufList<WatchFaceVersion> versions_ = GeneratedMessageLite.emptyProtobufList();
        private String deviceType_ = "";
        private String model_ = "";
        private String skuCode_ = "";
        private String albumKey_ = "";
        private String outfitsKey_ = "";
        private String aiResMd5_ = "";
        private Internal.ProtobufList<String> previewImages_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFacesStatusSync, Builder> implements WatchFacesStatusSyncOrBuilder {
            public Builder addAllPreviewImages(Iterable<String> iterable) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addAllPreviewImages(iterable);
                return this;
            }

            public Builder addAllVersions(Iterable<? extends WatchFaceVersion> iterable) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addAllVersions(iterable);
                return this;
            }

            public Builder addAllWatchFaces(Iterable<? extends WatchFace> iterable) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addAllWatchFaces(iterable);
                return this;
            }

            public Builder addPreviewImages(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addPreviewImages(str);
                return this;
            }

            public Builder addPreviewImagesBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addPreviewImagesBytes(byteString);
                return this;
            }

            public Builder addVersions(WatchFaceVersion watchFaceVersion) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addVersions(watchFaceVersion);
                return this;
            }

            public Builder addWatchFaces(WatchFace watchFace) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addWatchFaces(watchFace);
                return this;
            }

            public Builder clearAiResMd5() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearAiResMd5();
                return this;
            }

            public Builder clearAlbumKey() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearAlbumKey();
                return this;
            }

            public Builder clearDensity() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearDensity();
                return this;
            }

            public Builder clearDeviceType() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearDeviceType();
                return this;
            }

            public Builder clearMaxCount() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearMaxCount();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearModel();
                return this;
            }

            public Builder clearOutfitsKey() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearOutfitsKey();
                return this;
            }

            public Builder clearPresent() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearPresent();
                return this;
            }

            public Builder clearPreviewImages() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearPreviewImages();
                return this;
            }

            public Builder clearScaledDensity() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearScaledDensity();
                return this;
            }

            public Builder clearScreenHeight() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearScreenHeight();
                return this;
            }

            public Builder clearScreenWidth() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearScreenWidth();
                return this;
            }

            public Builder clearSkuCode() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearSkuCode();
                return this;
            }

            public Builder clearVersions() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearVersions();
                return this;
            }

            public Builder clearWatchFaceVersion() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearWatchFaceVersion();
                return this;
            }

            public Builder clearWatchFaces() {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).clearWatchFaces();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getAiResMd5() {
                return ((WatchFacesStatusSync) this.instance).getAiResMd5();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getAiResMd5Bytes() {
                return ((WatchFacesStatusSync) this.instance).getAiResMd5Bytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getAlbumKey() {
                return ((WatchFacesStatusSync) this.instance).getAlbumKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getAlbumKeyBytes() {
                return ((WatchFacesStatusSync) this.instance).getAlbumKeyBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public float getDensity() {
                return ((WatchFacesStatusSync) this.instance).getDensity();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getDeviceType() {
                return ((WatchFacesStatusSync) this.instance).getDeviceType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getDeviceTypeBytes() {
                return ((WatchFacesStatusSync) this.instance).getDeviceTypeBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getMaxCount() {
                return ((WatchFacesStatusSync) this.instance).getMaxCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getModel() {
                return ((WatchFacesStatusSync) this.instance).getModel();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getModelBytes() {
                return ((WatchFacesStatusSync) this.instance).getModelBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getOutfitsKey() {
                return ((WatchFacesStatusSync) this.instance).getOutfitsKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getOutfitsKeyBytes() {
                return ((WatchFacesStatusSync) this.instance).getOutfitsKeyBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getPresent() {
                return ((WatchFacesStatusSync) this.instance).getPresent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getPresentBytes() {
                return ((WatchFacesStatusSync) this.instance).getPresentBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getPreviewImages(int i) {
                return ((WatchFacesStatusSync) this.instance).getPreviewImages(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getPreviewImagesBytes(int i) {
                return ((WatchFacesStatusSync) this.instance).getPreviewImagesBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getPreviewImagesCount() {
                return ((WatchFacesStatusSync) this.instance).getPreviewImagesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public List<String> getPreviewImagesList() {
                return Collections.unmodifiableList(((WatchFacesStatusSync) this.instance).getPreviewImagesList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public float getScaledDensity() {
                return ((WatchFacesStatusSync) this.instance).getScaledDensity();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getScreenHeight() {
                return ((WatchFacesStatusSync) this.instance).getScreenHeight();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getScreenWidth() {
                return ((WatchFacesStatusSync) this.instance).getScreenWidth();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public String getSkuCode() {
                return ((WatchFacesStatusSync) this.instance).getSkuCode();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public ByteString getSkuCodeBytes() {
                return ((WatchFacesStatusSync) this.instance).getSkuCodeBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public WatchFaceVersion getVersions(int i) {
                return ((WatchFacesStatusSync) this.instance).getVersions(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getVersionsCount() {
                return ((WatchFacesStatusSync) this.instance).getVersionsCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public List<WatchFaceVersion> getVersionsList() {
                return Collections.unmodifiableList(((WatchFacesStatusSync) this.instance).getVersionsList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getWatchFaceVersion() {
                return ((WatchFacesStatusSync) this.instance).getWatchFaceVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public WatchFace getWatchFaces(int i) {
                return ((WatchFacesStatusSync) this.instance).getWatchFaces(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public int getWatchFacesCount() {
                return ((WatchFacesStatusSync) this.instance).getWatchFacesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
            public List<WatchFace> getWatchFacesList() {
                return Collections.unmodifiableList(((WatchFacesStatusSync) this.instance).getWatchFacesList());
            }

            public Builder removeVersions(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).removeVersions(i);
                return this;
            }

            public Builder removeWatchFaces(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).removeWatchFaces(i);
                return this;
            }

            public Builder setAiResMd5(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setAiResMd5(str);
                return this;
            }

            public Builder setAiResMd5Bytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setAiResMd5Bytes(byteString);
                return this;
            }

            public Builder setAlbumKey(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setAlbumKey(str);
                return this;
            }

            public Builder setAlbumKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setAlbumKeyBytes(byteString);
                return this;
            }

            public Builder setDensity(float f) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setDensity(f);
                return this;
            }

            public Builder setDeviceType(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setDeviceType(str);
                return this;
            }

            public Builder setDeviceTypeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setDeviceTypeBytes(byteString);
                return this;
            }

            public Builder setMaxCount(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setMaxCount(i);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setModelBytes(byteString);
                return this;
            }

            public Builder setOutfitsKey(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setOutfitsKey(str);
                return this;
            }

            public Builder setOutfitsKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setOutfitsKeyBytes(byteString);
                return this;
            }

            public Builder setPresent(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setPresent(str);
                return this;
            }

            public Builder setPresentBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setPresentBytes(byteString);
                return this;
            }

            public Builder setPreviewImages(int i, String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setPreviewImages(i, str);
                return this;
            }

            public Builder setScaledDensity(float f) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setScaledDensity(f);
                return this;
            }

            public Builder setScreenHeight(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setScreenHeight(i);
                return this;
            }

            public Builder setScreenWidth(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setScreenWidth(i);
                return this;
            }

            public Builder setSkuCode(String str) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setSkuCode(str);
                return this;
            }

            public Builder setSkuCodeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setSkuCodeBytes(byteString);
                return this;
            }

            public Builder setVersions(int i, WatchFaceVersion watchFaceVersion) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setVersions(i, watchFaceVersion);
                return this;
            }

            public Builder setWatchFaceVersion(int i) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setWatchFaceVersion(i);
                return this;
            }

            public Builder setWatchFaces(int i, WatchFace watchFace) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setWatchFaces(i, watchFace);
                return this;
            }

            private Builder() {
                super(WatchFacesStatusSync.DEFAULT_INSTANCE);
            }

            public Builder addVersions(int i, WatchFaceVersion watchFaceVersion) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addVersions(i, watchFaceVersion);
                return this;
            }

            public Builder addWatchFaces(int i, WatchFace watchFace) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addWatchFaces(i, watchFace);
                return this;
            }

            public Builder setVersions(int i, WatchFaceVersion.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setVersions(i, builder.build());
                return this;
            }

            public Builder setWatchFaces(int i, WatchFace.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).setWatchFaces(i, builder.build());
                return this;
            }

            public Builder addVersions(WatchFaceVersion.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addVersions(builder.build());
                return this;
            }

            public Builder addWatchFaces(WatchFace.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addWatchFaces(builder.build());
                return this;
            }

            public Builder addVersions(int i, WatchFaceVersion.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addVersions(i, builder.build());
                return this;
            }

            public Builder addWatchFaces(int i, WatchFace.Builder builder) {
                copyOnWrite();
                ((WatchFacesStatusSync) this.instance).addWatchFaces(i, builder.build());
                return this;
            }
        }

        static {
            WatchFacesStatusSync watchFacesStatusSync = new WatchFacesStatusSync();
            DEFAULT_INSTANCE = watchFacesStatusSync;
            GeneratedMessageLite.registerDefaultInstance(WatchFacesStatusSync.class, watchFacesStatusSync);
        }

        private WatchFacesStatusSync() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPreviewImages(Iterable<String> iterable) {
            ensurePreviewImagesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.previewImages_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllVersions(Iterable<? extends WatchFaceVersion> iterable) {
            ensureVersionsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.versions_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWatchFaces(Iterable<? extends WatchFace> iterable) {
            ensureWatchFacesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.watchFaces_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPreviewImages(String str) {
            str.getClass();
            ensurePreviewImagesIsMutable();
            this.previewImages_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPreviewImagesBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensurePreviewImagesIsMutable();
            this.previewImages_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVersions(WatchFaceVersion watchFaceVersion) {
            watchFaceVersion.getClass();
            ensureVersionsIsMutable();
            this.versions_.add(watchFaceVersion);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWatchFaces(WatchFace watchFace) {
            watchFace.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.add(watchFace);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAiResMd5() {
            this.aiResMd5_ = getDefaultInstance().getAiResMd5();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlbumKey() {
            this.albumKey_ = getDefaultInstance().getAlbumKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDensity() {
            this.density_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceType() {
            this.deviceType_ = getDefaultInstance().getDeviceType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxCount() {
            this.maxCount_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutfitsKey() {
            this.outfitsKey_ = getDefaultInstance().getOutfitsKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresent() {
            this.present_ = getDefaultInstance().getPresent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreviewImages() {
            this.previewImages_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScaledDensity() {
            this.scaledDensity_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenHeight() {
            this.screenHeight_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScreenWidth() {
            this.screenWidth_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSkuCode() {
            this.skuCode_ = getDefaultInstance().getSkuCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersions() {
            this.versions_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaceVersion() {
            this.watchFaceVersion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchFaces() {
            this.watchFaces_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensurePreviewImagesIsMutable() {
            Internal.ProtobufList<String> protobufList = this.previewImages_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.previewImages_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void ensureVersionsIsMutable() {
            Internal.ProtobufList<WatchFaceVersion> protobufList = this.versions_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.versions_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void ensureWatchFacesIsMutable() {
            Internal.ProtobufList<WatchFace> protobufList = this.watchFaces_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.watchFaces_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WatchFacesStatusSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFacesStatusSync parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFacesStatusSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFacesStatusSync> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeVersions(int i) {
            ensureVersionsIsMutable();
            this.versions_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeWatchFaces(int i) {
            ensureWatchFacesIsMutable();
            this.watchFaces_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAiResMd5(String str) {
            str.getClass();
            this.aiResMd5_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAiResMd5Bytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.aiResMd5_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumKey(String str) {
            str.getClass();
            this.albumKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlbumKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.albumKey_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDensity(float f) {
            this.density_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceType(String str) {
            str.getClass();
            this.deviceType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceTypeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxCount(int i) {
            this.maxCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.model_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitsKey(String str) {
            str.getClass();
            this.outfitsKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutfitsKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.outfitsKey_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresent(String str) {
            str.getClass();
            this.present_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresentBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.present_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreviewImages(int i, String str) {
            str.getClass();
            ensurePreviewImagesIsMutable();
            this.previewImages_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScaledDensity(float f) {
            this.scaledDensity_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenHeight(int i) {
            this.screenHeight_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScreenWidth(int i) {
            this.screenWidth_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkuCode(String str) {
            str.getClass();
            this.skuCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkuCodeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.skuCode_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersions(int i, WatchFaceVersion watchFaceVersion) {
            watchFaceVersion.getClass();
            ensureVersionsIsMutable();
            this.versions_.set(i, watchFaceVersion);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaceVersion(int i) {
            this.watchFaceVersion_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchFaces(int i, WatchFace watchFace) {
            watchFace.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.set(i, watchFace);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new WatchFacesStatusSync();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0000\u0000\u0001\u0016\u0010\u0000\u0003\u0000\u0001Ȉ\u0002\u0004\u0003\u001b\u0004\u001b\u0005\u0004\u0006\u0004\u0007Ȉ\bȈ\tȈ\u0010\u0001\u0011\u0001\u0012Ȉ\u0013Ȉ\u0014Ȉ\u0015Ț\u0016\u0004", new Object[]{"present_", "maxCount_", "watchFaces_", WatchFace.class, "versions_", WatchFaceVersion.class, "screenWidth_", "screenHeight_", "deviceType_", "model_", "skuCode_", "density_", "scaledDensity_", "albumKey_", "outfitsKey_", "aiResMd5_", "previewImages_", "watchFaceVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFacesStatusSync> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFacesStatusSync.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getAiResMd5() {
            return this.aiResMd5_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getAiResMd5Bytes() {
            return ByteString.copyFromUtf8(this.aiResMd5_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getAlbumKey() {
            return this.albumKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getAlbumKeyBytes() {
            return ByteString.copyFromUtf8(this.albumKey_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public float getDensity() {
            return this.density_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getDeviceTypeBytes() {
            return ByteString.copyFromUtf8(this.deviceType_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getMaxCount() {
            return this.maxCount_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getOutfitsKey() {
            return this.outfitsKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getOutfitsKeyBytes() {
            return ByteString.copyFromUtf8(this.outfitsKey_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getPresent() {
            return this.present_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getPresentBytes() {
            return ByteString.copyFromUtf8(this.present_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getPreviewImages(int i) {
            return this.previewImages_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getPreviewImagesBytes(int i) {
            return ByteString.copyFromUtf8(this.previewImages_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getPreviewImagesCount() {
            return this.previewImages_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public List<String> getPreviewImagesList() {
            return this.previewImages_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public float getScaledDensity() {
            return this.scaledDensity_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getScreenHeight() {
            return this.screenHeight_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getScreenWidth() {
            return this.screenWidth_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public String getSkuCode() {
            return this.skuCode_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public ByteString getSkuCodeBytes() {
            return ByteString.copyFromUtf8(this.skuCode_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public WatchFaceVersion getVersions(int i) {
            return this.versions_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getVersionsCount() {
            return this.versions_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public List<WatchFaceVersion> getVersionsList() {
            return this.versions_;
        }

        public WatchFaceVersionOrBuilder getVersionsOrBuilder(int i) {
            return this.versions_.get(i);
        }

        public List<? extends WatchFaceVersionOrBuilder> getVersionsOrBuilderList() {
            return this.versions_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getWatchFaceVersion() {
            return this.watchFaceVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public WatchFace getWatchFaces(int i) {
            return this.watchFaces_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public int getWatchFacesCount() {
            return this.watchFaces_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchFacesStatusSyncOrBuilder
        public List<WatchFace> getWatchFacesList() {
            return this.watchFaces_;
        }

        public WatchFaceOrBuilder getWatchFacesOrBuilder(int i) {
            return this.watchFaces_.get(i);
        }

        public List<? extends WatchFaceOrBuilder> getWatchFacesOrBuilderList() {
            return this.watchFaces_;
        }

        public static Builder newBuilder(WatchFacesStatusSync watchFacesStatusSync) {
            return DEFAULT_INSTANCE.createBuilder(watchFacesStatusSync);
        }

        public static WatchFacesStatusSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFacesStatusSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFacesStatusSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVersions(int i, WatchFaceVersion watchFaceVersion) {
            watchFaceVersion.getClass();
            ensureVersionsIsMutable();
            this.versions_.add(i, watchFaceVersion);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWatchFaces(int i, WatchFace watchFace) {
            watchFace.getClass();
            ensureWatchFacesIsMutable();
            this.watchFaces_.add(i, watchFace);
        }

        public static WatchFacesStatusSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFacesStatusSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFacesStatusSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFacesStatusSync parseFrom(InputStream inputStream) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFacesStatusSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFacesStatusSync parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFacesStatusSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFacesStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFacesStatusSyncOrBuilder extends MessageLiteOrBuilder {
        String getAiResMd5();

        ByteString getAiResMd5Bytes();

        String getAlbumKey();

        ByteString getAlbumKeyBytes();

        float getDensity();

        String getDeviceType();

        ByteString getDeviceTypeBytes();

        int getMaxCount();

        String getModel();

        ByteString getModelBytes();

        String getOutfitsKey();

        ByteString getOutfitsKeyBytes();

        String getPresent();

        ByteString getPresentBytes();

        String getPreviewImages(int i);

        ByteString getPreviewImagesBytes(int i);

        int getPreviewImagesCount();

        List<String> getPreviewImagesList();

        float getScaledDensity();

        int getScreenHeight();

        int getScreenWidth();

        String getSkuCode();

        ByteString getSkuCodeBytes();

        WatchFaceVersion getVersions(int i);

        int getVersionsCount();

        List<WatchFaceVersion> getVersionsList();

        int getWatchFaceVersion();

        WatchFace getWatchFaces(int i);

        int getWatchFacesCount();

        List<WatchFace> getWatchFacesList();
    }

    public static final class WatchPullEditRequest extends GeneratedMessageLite<WatchPullEditRequest, Builder> implements WatchPullEditRequestOrBuilder {
        private static final WatchPullEditRequest DEFAULT_INSTANCE;
        private static volatile Parser<WatchPullEditRequest> PARSER = null;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        private String wfUnique_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WatchPullEditRequest, Builder> implements WatchPullEditRequestOrBuilder {
            public Builder clearWfUnique() {
                copyOnWrite();
                ((WatchPullEditRequest) this.instance).clearWfUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchPullEditRequestOrBuilder
            public String getWfUnique() {
                return ((WatchPullEditRequest) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WatchPullEditRequestOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((WatchPullEditRequest) this.instance).getWfUniqueBytes();
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((WatchPullEditRequest) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchPullEditRequest) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(WatchPullEditRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchPullEditRequest watchPullEditRequest = new WatchPullEditRequest();
            DEFAULT_INSTANCE = watchPullEditRequest;
            GeneratedMessageLite.registerDefaultInstance(WatchPullEditRequest.class, watchPullEditRequest);
        }

        private WatchPullEditRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        public static WatchPullEditRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchPullEditRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchPullEditRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchPullEditRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchPullEditRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"wfUnique_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchPullEditRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchPullEditRequest.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchPullEditRequestOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WatchPullEditRequestOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        public static Builder newBuilder(WatchPullEditRequest watchPullEditRequest) {
            return DEFAULT_INSTANCE.createBuilder(watchPullEditRequest);
        }

        public static WatchPullEditRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchPullEditRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchPullEditRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchPullEditRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchPullEditRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchPullEditRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchPullEditRequest parseFrom(InputStream inputStream) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchPullEditRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchPullEditRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchPullEditRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchPullEditRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchPullEditRequestOrBuilder extends MessageLiteOrBuilder {
        String getWfUnique();

        ByteString getWfUniqueBytes();
    }

    public enum WfAlbumEventType implements Internal.EnumLite {
        UNDEFINED(0),
        DELETE_PIC(1),
        SYNC_IMAGES(2),
        REPLACE_DIR(3),
        AUTO_PLAY(4),
        TEXT_COLOR(5),
        UNRECOGNIZED(-1);

        public static final int AUTO_PLAY_VALUE = 4;
        public static final int DELETE_PIC_VALUE = 1;
        public static final int REPLACE_DIR_VALUE = 3;
        public static final int SYNC_IMAGES_VALUE = 2;
        public static final int TEXT_COLOR_VALUE = 5;
        public static final int UNDEFINED_VALUE = 0;
        private static final Internal.EnumLiteMap<WfAlbumEventType> internalValueMap = new Internal.EnumLiteMap<WfAlbumEventType>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WfAlbumEventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WfAlbumEventType findValueByNumber(int i) {
                return WfAlbumEventType.forNumber(i);
            }
        };
        private final int value;

        public static final class WfAlbumEventTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WfAlbumEventTypeVerifier();

            private WfAlbumEventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WfAlbumEventType.forNumber(i) != null;
            }
        }

        WfAlbumEventType(int i) {
            this.value = i;
        }

        public static WfAlbumEventType forNumber(int i) {
            if (i == 0) {
                return UNDEFINED;
            }
            if (i == 1) {
                return DELETE_PIC;
            }
            if (i == 2) {
                return SYNC_IMAGES;
            }
            if (i == 3) {
                return REPLACE_DIR;
            }
            if (i == 4) {
                return AUTO_PLAY;
            }
            if (i != 5) {
                return null;
            }
            return TEXT_COLOR;
        }

        public static Internal.EnumLiteMap<WfAlbumEventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WfAlbumEventTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WfAlbumEventType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WfBaseEventMessage extends GeneratedMessageLite<WfBaseEventMessage, Builder> implements WfBaseEventMessageOrBuilder {
        private static final WfBaseEventMessage DEFAULT_INSTANCE;
        public static final int EVENT_TYPE_FIELD_NUMBER = 1;
        public static final int OPERATE_WF_FIELD_NUMBER = 2;
        private static volatile Parser<WfBaseEventMessage> PARSER;
        private int eventType_;
        private Internal.ProtobufList<WfEntity> operateWf_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<WfBaseEventMessage, Builder> implements WfBaseEventMessageOrBuilder {
            public Builder addAllOperateWf(Iterable<? extends WfEntity> iterable) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).addAllOperateWf(iterable);
                return this;
            }

            public Builder addOperateWf(WfEntity wfEntity) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).addOperateWf(wfEntity);
                return this;
            }

            public Builder clearEventType() {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).clearEventType();
                return this;
            }

            public Builder clearOperateWf() {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).clearOperateWf();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
            public int getEventType() {
                return ((WfBaseEventMessage) this.instance).getEventType();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
            public WfEntity getOperateWf(int i) {
                return ((WfBaseEventMessage) this.instance).getOperateWf(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
            public int getOperateWfCount() {
                return ((WfBaseEventMessage) this.instance).getOperateWfCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
            public List<WfEntity> getOperateWfList() {
                return Collections.unmodifiableList(((WfBaseEventMessage) this.instance).getOperateWfList());
            }

            public Builder removeOperateWf(int i) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).removeOperateWf(i);
                return this;
            }

            public Builder setEventType(int i) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).setEventType(i);
                return this;
            }

            public Builder setOperateWf(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).setOperateWf(i, wfEntity);
                return this;
            }

            private Builder() {
                super(WfBaseEventMessage.DEFAULT_INSTANCE);
            }

            public Builder addOperateWf(int i, WfEntity wfEntity) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).addOperateWf(i, wfEntity);
                return this;
            }

            public Builder setOperateWf(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).setOperateWf(i, builder.build());
                return this;
            }

            public Builder addOperateWf(WfEntity.Builder builder) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).addOperateWf(builder.build());
                return this;
            }

            public Builder addOperateWf(int i, WfEntity.Builder builder) {
                copyOnWrite();
                ((WfBaseEventMessage) this.instance).addOperateWf(i, builder.build());
                return this;
            }
        }

        static {
            WfBaseEventMessage wfBaseEventMessage = new WfBaseEventMessage();
            DEFAULT_INSTANCE = wfBaseEventMessage;
            GeneratedMessageLite.registerDefaultInstance(WfBaseEventMessage.class, wfBaseEventMessage);
        }

        private WfBaseEventMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOperateWf(Iterable<? extends WfEntity> iterable) {
            ensureOperateWfIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.operateWf_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOperateWf(WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.add(wfEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventType() {
            this.eventType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperateWf() {
            this.operateWf_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureOperateWfIsMutable() {
            Internal.ProtobufList<WfEntity> protobufList = this.operateWf_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.operateWf_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WfBaseEventMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfBaseEventMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfBaseEventMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfBaseEventMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOperateWf(int i) {
            ensureOperateWfIsMutable();
            this.operateWf_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventType(int i) {
            this.eventType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperateWf(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.set(i, wfEntity);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfBaseEventMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{"eventType_", "operateWf_", WfEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfBaseEventMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfBaseEventMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
        public WfEntity getOperateWf(int i) {
            return this.operateWf_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
        public int getOperateWfCount() {
            return this.operateWf_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfBaseEventMessageOrBuilder
        public List<WfEntity> getOperateWfList() {
            return this.operateWf_;
        }

        public WfEntityOrBuilder getOperateWfOrBuilder(int i) {
            return this.operateWf_.get(i);
        }

        public List<? extends WfEntityOrBuilder> getOperateWfOrBuilderList() {
            return this.operateWf_;
        }

        public static Builder newBuilder(WfBaseEventMessage wfBaseEventMessage) {
            return DEFAULT_INSTANCE.createBuilder(wfBaseEventMessage);
        }

        public static WfBaseEventMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfBaseEventMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfBaseEventMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOperateWf(int i, WfEntity wfEntity) {
            wfEntity.getClass();
            ensureOperateWfIsMutable();
            this.operateWf_.add(i, wfEntity);
        }

        public static WfBaseEventMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfBaseEventMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfBaseEventMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfBaseEventMessage parseFrom(InputStream inputStream) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfBaseEventMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfBaseEventMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfBaseEventMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfBaseEventMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfBaseEventMessageOrBuilder extends MessageLiteOrBuilder {
        int getEventType();

        WfEntity getOperateWf(int i);

        int getOperateWfCount();

        List<WfEntity> getOperateWfList();
    }

    public enum WfBaseEventType implements Internal.EnumLite {
        SET_CURRENT(0),
        ADD_WF(1),
        DELETE_WF(2),
        SORT_WF(3),
        CHANGE_STYLE(4),
        CLEAR_HISTORY(5),
        SYNC_BACKGROUND(6),
        BUY_CHANGED(7),
        UNRECOGNIZED(-1);

        public static final int ADD_WF_VALUE = 1;
        public static final int BUY_CHANGED_VALUE = 7;
        public static final int CHANGE_STYLE_VALUE = 4;
        public static final int CLEAR_HISTORY_VALUE = 5;
        public static final int DELETE_WF_VALUE = 2;
        public static final int SET_CURRENT_VALUE = 0;
        public static final int SORT_WF_VALUE = 3;
        public static final int SYNC_BACKGROUND_VALUE = 6;
        private static final Internal.EnumLiteMap<WfBaseEventType> internalValueMap = new Internal.EnumLiteMap<WfBaseEventType>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WfBaseEventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WfBaseEventType findValueByNumber(int i) {
                return WfBaseEventType.forNumber(i);
            }
        };
        private final int value;

        public static final class WfBaseEventTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WfBaseEventTypeVerifier();

            private WfBaseEventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WfBaseEventType.forNumber(i) != null;
            }
        }

        WfBaseEventType(int i) {
            this.value = i;
        }

        public static WfBaseEventType forNumber(int i) {
            switch (i) {
                case 0:
                    return SET_CURRENT;
                case 1:
                    return ADD_WF;
                case 2:
                    return DELETE_WF;
                case 3:
                    return SORT_WF;
                case 4:
                    return CHANGE_STYLE;
                case 5:
                    return CLEAR_HISTORY;
                case 6:
                    return SYNC_BACKGROUND;
                case 7:
                    return BUY_CHANGED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<WfBaseEventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WfBaseEventTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WfBaseEventType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum WfCommand implements Internal.EnumLite {
        DEFAULT(0),
        SYNC_DEVICE_INFO(1),
        SYNC_REQUEST(2),
        SYNC(3),
        BASE_EVENT(4),
        ALBUM(5),
        LOCATION(6),
        APP_CHANGE(8),
        ASK_STATUS_FOR_SEND_FILE(15),
        ASK_STATUS_RESP(16),
        INSTALL_STATUS_RESP(17),
        CREATION_SYNC_RES(18),
        CREATION_SYNC_STYLE(19),
        CREATION_SYNC_STYLE_BACK(20),
        HISTORY_WATCH_FACES(21),
        APP_CHANGE_V2(22),
        EDIT_SYNC_REQUEST(23),
        EDIT_SYNC_RESPONSE(24),
        DEVICE_NO_STATUS_CHANGE(25),
        PAY_INFO_SYNC(26),
        WIDGET_SUPPORT_LIST_REQUEST(27),
        WIDGET_SUPPORT_LIST_RESPONSE(28),
        WATCH_PULL_EDIT_REQUEST(29),
        WRIST_FREE_SCREEN_ON_STATUS_SYNC(30),
        UNRECOGNIZED(-1);

        public static final int ALBUM_VALUE = 5;
        public static final int APP_CHANGE_V2_VALUE = 22;
        public static final int APP_CHANGE_VALUE = 8;
        public static final int ASK_STATUS_FOR_SEND_FILE_VALUE = 15;
        public static final int ASK_STATUS_RESP_VALUE = 16;
        public static final int BASE_EVENT_VALUE = 4;
        public static final int CREATION_SYNC_RES_VALUE = 18;
        public static final int CREATION_SYNC_STYLE_BACK_VALUE = 20;
        public static final int CREATION_SYNC_STYLE_VALUE = 19;
        public static final int DEFAULT_VALUE = 0;
        public static final int DEVICE_NO_STATUS_CHANGE_VALUE = 25;
        public static final int EDIT_SYNC_REQUEST_VALUE = 23;
        public static final int EDIT_SYNC_RESPONSE_VALUE = 24;
        public static final int HISTORY_WATCH_FACES_VALUE = 21;
        public static final int INSTALL_STATUS_RESP_VALUE = 17;
        public static final int LOCATION_VALUE = 6;
        public static final int PAY_INFO_SYNC_VALUE = 26;
        public static final int SYNC_DEVICE_INFO_VALUE = 1;
        public static final int SYNC_REQUEST_VALUE = 2;
        public static final int SYNC_VALUE = 3;
        public static final int WATCH_PULL_EDIT_REQUEST_VALUE = 29;
        public static final int WIDGET_SUPPORT_LIST_REQUEST_VALUE = 27;
        public static final int WIDGET_SUPPORT_LIST_RESPONSE_VALUE = 28;
        public static final int WRIST_FREE_SCREEN_ON_STATUS_SYNC_VALUE = 30;
        private static final Internal.EnumLiteMap<WfCommand> internalValueMap = new Internal.EnumLiteMap<WfCommand>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WfCommand.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WfCommand findValueByNumber(int i) {
                return WfCommand.forNumber(i);
            }
        };
        private final int value;

        public static final class WfCommandVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WfCommandVerifier();

            private WfCommandVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WfCommand.forNumber(i) != null;
            }
        }

        WfCommand(int i) {
            this.value = i;
        }

        public static WfCommand forNumber(int i) {
            if (i == 8) {
                return APP_CHANGE;
            }
            switch (i) {
                case 0:
                    return DEFAULT;
                case 1:
                    return SYNC_DEVICE_INFO;
                case 2:
                    return SYNC_REQUEST;
                case 3:
                    return SYNC;
                case 4:
                    return BASE_EVENT;
                case 5:
                    return ALBUM;
                case 6:
                    return LOCATION;
                default:
                    switch (i) {
                        case 15:
                            return ASK_STATUS_FOR_SEND_FILE;
                        case 16:
                            return ASK_STATUS_RESP;
                        case 17:
                            return INSTALL_STATUS_RESP;
                        case 18:
                            return CREATION_SYNC_RES;
                        case 19:
                            return CREATION_SYNC_STYLE;
                        case 20:
                            return CREATION_SYNC_STYLE_BACK;
                        case 21:
                            return HISTORY_WATCH_FACES;
                        case 22:
                            return APP_CHANGE_V2;
                        case 23:
                            return EDIT_SYNC_REQUEST;
                        case 24:
                            return EDIT_SYNC_RESPONSE;
                        case 25:
                            return DEVICE_NO_STATUS_CHANGE;
                        case 26:
                            return PAY_INFO_SYNC;
                        case 27:
                            return WIDGET_SUPPORT_LIST_REQUEST;
                        case 28:
                            return WIDGET_SUPPORT_LIST_RESPONSE;
                        case 29:
                            return WATCH_PULL_EDIT_REQUEST;
                        case 30:
                            return WRIST_FREE_SCREEN_ON_STATUS_SYNC;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<WfCommand> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WfCommandVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WfCommand valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WfEditConfig extends GeneratedMessageLite<WfEditConfig, Builder> implements WfEditConfigOrBuilder {
        private static final WfEditConfig DEFAULT_INSTANCE;
        public static final int EXTRA_JSON_FIELD_NUMBER = 16;
        public static final int LAST_SYNC_TIME_FIELD_NUMBER = 8;
        private static volatile Parser<WfEditConfig> PARSER = null;
        public static final int WF_COLOR_INDEX_FIELD_NUMBER = 4;
        public static final int WF_STYLE_INDEX_FIELD_NUMBER = 3;
        public static final int WF_TIME_INDEX_FIELD_NUMBER = 7;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        public static final int WF_VERSION_FIELD_NUMBER = 2;
        public static final int WIDGET_LIST_FIELD_NUMBER = 9;
        private long lastSyncTime_;
        private int wfColorIndex_;
        private int wfStyleIndex_;
        private int wfTimeIndex_;
        private String wfUnique_ = "";
        private String wfVersion_ = "";
        private Internal.ProtobufList<WfWidget> widgetList_ = GeneratedMessageLite.emptyProtobufList();
        private String extraJson_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WfEditConfig, Builder> implements WfEditConfigOrBuilder {
            public Builder addAllWidgetList(Iterable<? extends WfWidget> iterable) {
                copyOnWrite();
                ((WfEditConfig) this.instance).addAllWidgetList(iterable);
                return this;
            }

            public Builder addWidgetList(WfWidget wfWidget) {
                copyOnWrite();
                ((WfEditConfig) this.instance).addWidgetList(wfWidget);
                return this;
            }

            public Builder clearExtraJson() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearExtraJson();
                return this;
            }

            public Builder clearLastSyncTime() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearLastSyncTime();
                return this;
            }

            public Builder clearWfColorIndex() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWfColorIndex();
                return this;
            }

            public Builder clearWfStyleIndex() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWfStyleIndex();
                return this;
            }

            public Builder clearWfTimeIndex() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWfTimeIndex();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWfUnique();
                return this;
            }

            public Builder clearWfVersion() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWfVersion();
                return this;
            }

            public Builder clearWidgetList() {
                copyOnWrite();
                ((WfEditConfig) this.instance).clearWidgetList();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public String getExtraJson() {
                return ((WfEditConfig) this.instance).getExtraJson();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public ByteString getExtraJsonBytes() {
                return ((WfEditConfig) this.instance).getExtraJsonBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public long getLastSyncTime() {
                return ((WfEditConfig) this.instance).getLastSyncTime();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public int getWfColorIndex() {
                return ((WfEditConfig) this.instance).getWfColorIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public int getWfStyleIndex() {
                return ((WfEditConfig) this.instance).getWfStyleIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public int getWfTimeIndex() {
                return ((WfEditConfig) this.instance).getWfTimeIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public String getWfUnique() {
                return ((WfEditConfig) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((WfEditConfig) this.instance).getWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public String getWfVersion() {
                return ((WfEditConfig) this.instance).getWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public ByteString getWfVersionBytes() {
                return ((WfEditConfig) this.instance).getWfVersionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public WfWidget getWidgetList(int i) {
                return ((WfEditConfig) this.instance).getWidgetList(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public int getWidgetListCount() {
                return ((WfEditConfig) this.instance).getWidgetListCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
            public List<WfWidget> getWidgetListList() {
                return Collections.unmodifiableList(((WfEditConfig) this.instance).getWidgetListList());
            }

            public Builder removeWidgetList(int i) {
                copyOnWrite();
                ((WfEditConfig) this.instance).removeWidgetList(i);
                return this;
            }

            public Builder setExtraJson(String str) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setExtraJson(str);
                return this;
            }

            public Builder setExtraJsonBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEditConfig) this.instance).setExtraJsonBytes(byteString);
                return this;
            }

            public Builder setLastSyncTime(long j) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setLastSyncTime(j);
                return this;
            }

            public Builder setWfColorIndex(int i) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfColorIndex(i);
                return this;
            }

            public Builder setWfStyleIndex(int i) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfStyleIndex(i);
                return this;
            }

            public Builder setWfTimeIndex(int i) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfTimeIndex(i);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            public Builder setWfVersion(String str) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfVersion(str);
                return this;
            }

            public Builder setWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWfVersionBytes(byteString);
                return this;
            }

            public Builder setWidgetList(int i, WfWidget wfWidget) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWidgetList(i, wfWidget);
                return this;
            }

            private Builder() {
                super(WfEditConfig.DEFAULT_INSTANCE);
            }

            public Builder addWidgetList(int i, WfWidget wfWidget) {
                copyOnWrite();
                ((WfEditConfig) this.instance).addWidgetList(i, wfWidget);
                return this;
            }

            public Builder setWidgetList(int i, WfWidget.Builder builder) {
                copyOnWrite();
                ((WfEditConfig) this.instance).setWidgetList(i, builder.build());
                return this;
            }

            public Builder addWidgetList(WfWidget.Builder builder) {
                copyOnWrite();
                ((WfEditConfig) this.instance).addWidgetList(builder.build());
                return this;
            }

            public Builder addWidgetList(int i, WfWidget.Builder builder) {
                copyOnWrite();
                ((WfEditConfig) this.instance).addWidgetList(i, builder.build());
                return this;
            }
        }

        static {
            WfEditConfig wfEditConfig = new WfEditConfig();
            DEFAULT_INSTANCE = wfEditConfig;
            GeneratedMessageLite.registerDefaultInstance(WfEditConfig.class, wfEditConfig);
        }

        private WfEditConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWidgetList(Iterable<? extends WfWidget> iterable) {
            ensureWidgetListIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.widgetList_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgetList(WfWidget wfWidget) {
            wfWidget.getClass();
            ensureWidgetListIsMutable();
            this.widgetList_.add(wfWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtraJson() {
            this.extraJson_ = getDefaultInstance().getExtraJson();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastSyncTime() {
            this.lastSyncTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfColorIndex() {
            this.wfColorIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfStyleIndex() {
            this.wfStyleIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfTimeIndex() {
            this.wfTimeIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfVersion() {
            this.wfVersion_ = getDefaultInstance().getWfVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgetList() {
            this.widgetList_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureWidgetListIsMutable() {
            Internal.ProtobufList<WfWidget> protobufList = this.widgetList_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.widgetList_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WfEditConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfEditConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfEditConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeWidgetList(int i) {
            ensureWidgetListIsMutable();
            this.widgetList_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtraJson(String str) {
            str.getClass();
            this.extraJson_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtraJsonBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.extraJson_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLastSyncTime(long j) {
            this.lastSyncTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfColorIndex(int i) {
            this.wfColorIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfStyleIndex(int i) {
            this.wfStyleIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfTimeIndex(int i) {
            this.wfTimeIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfVersion(String str) {
            str.getClass();
            this.wfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgetList(int i, WfWidget wfWidget) {
            wfWidget.getClass();
            ensureWidgetListIsMutable();
            this.widgetList_.set(i, wfWidget);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfEditConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\u0010\b\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004\u0004\u0007\u0004\b\u0002\t\u001b\u0010Ȉ", new Object[]{"wfUnique_", "wfVersion_", "wfStyleIndex_", "wfColorIndex_", "wfTimeIndex_", "lastSyncTime_", "widgetList_", WfWidget.class, "extraJson_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfEditConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfEditConfig.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public String getExtraJson() {
            return this.extraJson_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public ByteString getExtraJsonBytes() {
            return ByteString.copyFromUtf8(this.extraJson_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public long getLastSyncTime() {
            return this.lastSyncTime_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public int getWfColorIndex() {
            return this.wfColorIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public int getWfStyleIndex() {
            return this.wfStyleIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public int getWfTimeIndex() {
            return this.wfTimeIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public String getWfVersion() {
            return this.wfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public ByteString getWfVersionBytes() {
            return ByteString.copyFromUtf8(this.wfVersion_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public WfWidget getWidgetList(int i) {
            return this.widgetList_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public int getWidgetListCount() {
            return this.widgetList_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigOrBuilder
        public List<WfWidget> getWidgetListList() {
            return this.widgetList_;
        }

        public WfWidgetOrBuilder getWidgetListOrBuilder(int i) {
            return this.widgetList_.get(i);
        }

        public List<? extends WfWidgetOrBuilder> getWidgetListOrBuilderList() {
            return this.widgetList_;
        }

        public static Builder newBuilder(WfEditConfig wfEditConfig) {
            return DEFAULT_INSTANCE.createBuilder(wfEditConfig);
        }

        public static WfEditConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfEditConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgetList(int i, WfWidget wfWidget) {
            wfWidget.getClass();
            ensureWidgetListIsMutable();
            this.widgetList_.add(i, wfWidget);
        }

        public static WfEditConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfEditConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfEditConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfEditConfig parseFrom(InputStream inputStream) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfEditConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class WfEditConfigMessage extends GeneratedMessageLite<WfEditConfigMessage, Builder> implements WfEditConfigMessageOrBuilder {
        private static final WfEditConfigMessage DEFAULT_INSTANCE;
        public static final int EDIT_CONFIG_LIST_FIELD_NUMBER = 1;
        private static volatile Parser<WfEditConfigMessage> PARSER;
        private Internal.ProtobufList<WfEditConfig> editConfigList_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<WfEditConfigMessage, Builder> implements WfEditConfigMessageOrBuilder {
            public Builder addAllEditConfigList(Iterable<? extends WfEditConfig> iterable) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).addAllEditConfigList(iterable);
                return this;
            }

            public Builder addEditConfigList(WfEditConfig wfEditConfig) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).addEditConfigList(wfEditConfig);
                return this;
            }

            public Builder clearEditConfigList() {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).clearEditConfigList();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
            public WfEditConfig getEditConfigList(int i) {
                return ((WfEditConfigMessage) this.instance).getEditConfigList(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
            public int getEditConfigListCount() {
                return ((WfEditConfigMessage) this.instance).getEditConfigListCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
            public List<WfEditConfig> getEditConfigListList() {
                return Collections.unmodifiableList(((WfEditConfigMessage) this.instance).getEditConfigListList());
            }

            public Builder removeEditConfigList(int i) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).removeEditConfigList(i);
                return this;
            }

            public Builder setEditConfigList(int i, WfEditConfig wfEditConfig) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).setEditConfigList(i, wfEditConfig);
                return this;
            }

            private Builder() {
                super(WfEditConfigMessage.DEFAULT_INSTANCE);
            }

            public Builder addEditConfigList(int i, WfEditConfig wfEditConfig) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).addEditConfigList(i, wfEditConfig);
                return this;
            }

            public Builder setEditConfigList(int i, WfEditConfig.Builder builder) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).setEditConfigList(i, builder.build());
                return this;
            }

            public Builder addEditConfigList(WfEditConfig.Builder builder) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).addEditConfigList(builder.build());
                return this;
            }

            public Builder addEditConfigList(int i, WfEditConfig.Builder builder) {
                copyOnWrite();
                ((WfEditConfigMessage) this.instance).addEditConfigList(i, builder.build());
                return this;
            }
        }

        static {
            WfEditConfigMessage wfEditConfigMessage = new WfEditConfigMessage();
            DEFAULT_INSTANCE = wfEditConfigMessage;
            GeneratedMessageLite.registerDefaultInstance(WfEditConfigMessage.class, wfEditConfigMessage);
        }

        private WfEditConfigMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEditConfigList(Iterable<? extends WfEditConfig> iterable) {
            ensureEditConfigListIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.editConfigList_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEditConfigList(WfEditConfig wfEditConfig) {
            wfEditConfig.getClass();
            ensureEditConfigListIsMutable();
            this.editConfigList_.add(wfEditConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEditConfigList() {
            this.editConfigList_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureEditConfigListIsMutable() {
            Internal.ProtobufList<WfEditConfig> protobufList = this.editConfigList_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.editConfigList_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WfEditConfigMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfEditConfigMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfigMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfEditConfigMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEditConfigList(int i) {
            ensureEditConfigListIsMutable();
            this.editConfigList_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEditConfigList(int i, WfEditConfig wfEditConfig) {
            wfEditConfig.getClass();
            ensureEditConfigListIsMutable();
            this.editConfigList_.set(i, wfEditConfig);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfEditConfigMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"editConfigList_", WfEditConfig.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfEditConfigMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfEditConfigMessage.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
        public WfEditConfig getEditConfigList(int i) {
            return this.editConfigList_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
        public int getEditConfigListCount() {
            return this.editConfigList_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigMessageOrBuilder
        public List<WfEditConfig> getEditConfigListList() {
            return this.editConfigList_;
        }

        public WfEditConfigOrBuilder getEditConfigListOrBuilder(int i) {
            return this.editConfigList_.get(i);
        }

        public List<? extends WfEditConfigOrBuilder> getEditConfigListOrBuilderList() {
            return this.editConfigList_;
        }

        public static Builder newBuilder(WfEditConfigMessage wfEditConfigMessage) {
            return DEFAULT_INSTANCE.createBuilder(wfEditConfigMessage);
        }

        public static WfEditConfigMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfigMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfEditConfigMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEditConfigList(int i, WfEditConfig wfEditConfig) {
            wfEditConfig.getClass();
            ensureEditConfigListIsMutable();
            this.editConfigList_.add(i, wfEditConfig);
        }

        public static WfEditConfigMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfEditConfigMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfEditConfigMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfEditConfigMessage parseFrom(InputStream inputStream) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfigMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfigMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfEditConfigMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfEditConfigMessageOrBuilder extends MessageLiteOrBuilder {
        WfEditConfig getEditConfigList(int i);

        int getEditConfigListCount();

        List<WfEditConfig> getEditConfigListList();
    }

    public interface WfEditConfigOrBuilder extends MessageLiteOrBuilder {
        String getExtraJson();

        ByteString getExtraJsonBytes();

        long getLastSyncTime();

        int getWfColorIndex();

        int getWfStyleIndex();

        int getWfTimeIndex();

        String getWfUnique();

        ByteString getWfUniqueBytes();

        String getWfVersion();

        ByteString getWfVersionBytes();

        WfWidget getWidgetList(int i);

        int getWidgetListCount();

        List<WfWidget> getWidgetListList();
    }

    public static final class WfEditConfigRequest extends GeneratedMessageLite<WfEditConfigRequest, Builder> implements WfEditConfigRequestOrBuilder {
        private static final WfEditConfigRequest DEFAULT_INSTANCE;
        private static volatile Parser<WfEditConfigRequest> PARSER = null;
        public static final int WF_UNIQUE_LIST_FIELD_NUMBER = 1;
        private Internal.ProtobufList<String> wfUniqueList_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<WfEditConfigRequest, Builder> implements WfEditConfigRequestOrBuilder {
            public Builder addAllWfUniqueList(Iterable<String> iterable) {
                copyOnWrite();
                ((WfEditConfigRequest) this.instance).addAllWfUniqueList(iterable);
                return this;
            }

            public Builder addWfUniqueList(String str) {
                copyOnWrite();
                ((WfEditConfigRequest) this.instance).addWfUniqueList(str);
                return this;
            }

            public Builder addWfUniqueListBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEditConfigRequest) this.instance).addWfUniqueListBytes(byteString);
                return this;
            }

            public Builder clearWfUniqueList() {
                copyOnWrite();
                ((WfEditConfigRequest) this.instance).clearWfUniqueList();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
            public String getWfUniqueList(int i) {
                return ((WfEditConfigRequest) this.instance).getWfUniqueList(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
            public ByteString getWfUniqueListBytes(int i) {
                return ((WfEditConfigRequest) this.instance).getWfUniqueListBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
            public int getWfUniqueListCount() {
                return ((WfEditConfigRequest) this.instance).getWfUniqueListCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
            public List<String> getWfUniqueListList() {
                return Collections.unmodifiableList(((WfEditConfigRequest) this.instance).getWfUniqueListList());
            }

            public Builder setWfUniqueList(int i, String str) {
                copyOnWrite();
                ((WfEditConfigRequest) this.instance).setWfUniqueList(i, str);
                return this;
            }

            private Builder() {
                super(WfEditConfigRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            WfEditConfigRequest wfEditConfigRequest = new WfEditConfigRequest();
            DEFAULT_INSTANCE = wfEditConfigRequest;
            GeneratedMessageLite.registerDefaultInstance(WfEditConfigRequest.class, wfEditConfigRequest);
        }

        private WfEditConfigRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWfUniqueList(Iterable<String> iterable) {
            ensureWfUniqueListIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.wfUniqueList_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWfUniqueList(String str) {
            str.getClass();
            ensureWfUniqueListIsMutable();
            this.wfUniqueList_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWfUniqueListBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureWfUniqueListIsMutable();
            this.wfUniqueList_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUniqueList() {
            this.wfUniqueList_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureWfUniqueListIsMutable() {
            Internal.ProtobufList<String> protobufList = this.wfUniqueList_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.wfUniqueList_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WfEditConfigRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfEditConfigRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfigRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfEditConfigRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueList(int i, String str) {
            str.getClass();
            ensureWfUniqueListIsMutable();
            this.wfUniqueList_.set(i, str);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfEditConfigRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"wfUniqueList_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfEditConfigRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfEditConfigRequest.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
        public String getWfUniqueList(int i) {
            return this.wfUniqueList_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
        public ByteString getWfUniqueListBytes(int i) {
            return ByteString.copyFromUtf8(this.wfUniqueList_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
        public int getWfUniqueListCount() {
            return this.wfUniqueList_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEditConfigRequestOrBuilder
        public List<String> getWfUniqueListList() {
            return this.wfUniqueList_;
        }

        public static Builder newBuilder(WfEditConfigRequest wfEditConfigRequest) {
            return DEFAULT_INSTANCE.createBuilder(wfEditConfigRequest);
        }

        public static WfEditConfigRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfigRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfEditConfigRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WfEditConfigRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfEditConfigRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfEditConfigRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfEditConfigRequest parseFrom(InputStream inputStream) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEditConfigRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEditConfigRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfEditConfigRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEditConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfEditConfigRequestOrBuilder extends MessageLiteOrBuilder {
        String getWfUniqueList(int i);

        ByteString getWfUniqueListBytes(int i);

        int getWfUniqueListCount();

        List<String> getWfUniqueListList();
    }

    public static final class WfEntity extends GeneratedMessageLite<WfEntity, Builder> implements WfEntityOrBuilder {
        public static final int BACKGROUND_INDEX_FIELD_NUMBER = 19;
        public static final int CAN_EDIT_FIELD_NUMBER = 21;
        private static final WfEntity DEFAULT_INSTANCE;
        public static final int IS_CURRENT_FIELD_NUMBER = 18;
        public static final int IS_HIDDEN_FIELD_NUMBER = 22;
        private static volatile Parser<WfEntity> PARSER = null;
        public static final int POSITION_INDEX_FIELD_NUMBER = 9;
        public static final int PREVIEW_RES_NAMES_FIELD_NUMBER = 17;
        public static final int STYLE_INDEX_FIELD_NUMBER = 16;
        public static final int STYLE_UNIQUE_FIELD_NUMBER = 20;
        public static final int WF_AUTHOR_FIELD_NUMBER = 7;
        public static final int WF_DESCRIPTION_EN_FIELD_NUMBER = 6;
        public static final int WF_DESCRIPTION_FIELD_NUMBER = 5;
        public static final int WF_DESIGNER_FIELD_NUMBER = 8;
        public static final int WF_NAME_EN_FIELD_NUMBER = 4;
        public static final int WF_NAME_FIELD_NUMBER = 3;
        public static final int WF_PKG_NAME_FIELD_NUMBER = 23;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        public static final int WF_VERSION_FIELD_NUMBER = 2;
        private int backgroundIndex_;
        private boolean canEdit_;
        private boolean isCurrent_;
        private boolean isHidden_;
        private int positionIndex_;
        private int styleIndex_;
        private String wfUnique_ = "";
        private String wfVersion_ = "";
        private ByteString wfName_ = ByteString.EMPTY;
        private String wfNameEn_ = "";
        private String wfDescription_ = "";
        private String wfDescriptionEn_ = "";
        private String wfAuthor_ = "";
        private String wfDesigner_ = "";
        private Internal.ProtobufList<String> previewResNames_ = GeneratedMessageLite.emptyProtobufList();
        private String styleUnique_ = "";
        private String wfPkgName_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WfEntity, Builder> implements WfEntityOrBuilder {
            public Builder addAllPreviewResNames(Iterable<String> iterable) {
                copyOnWrite();
                ((WfEntity) this.instance).addAllPreviewResNames(iterable);
                return this;
            }

            public Builder addPreviewResNames(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).addPreviewResNames(str);
                return this;
            }

            public Builder addPreviewResNamesBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).addPreviewResNamesBytes(byteString);
                return this;
            }

            public Builder clearBackgroundIndex() {
                copyOnWrite();
                ((WfEntity) this.instance).clearBackgroundIndex();
                return this;
            }

            public Builder clearCanEdit() {
                copyOnWrite();
                ((WfEntity) this.instance).clearCanEdit();
                return this;
            }

            public Builder clearIsCurrent() {
                copyOnWrite();
                ((WfEntity) this.instance).clearIsCurrent();
                return this;
            }

            public Builder clearIsHidden() {
                copyOnWrite();
                ((WfEntity) this.instance).clearIsHidden();
                return this;
            }

            public Builder clearPositionIndex() {
                copyOnWrite();
                ((WfEntity) this.instance).clearPositionIndex();
                return this;
            }

            public Builder clearPreviewResNames() {
                copyOnWrite();
                ((WfEntity) this.instance).clearPreviewResNames();
                return this;
            }

            public Builder clearStyleIndex() {
                copyOnWrite();
                ((WfEntity) this.instance).clearStyleIndex();
                return this;
            }

            public Builder clearStyleUnique() {
                copyOnWrite();
                ((WfEntity) this.instance).clearStyleUnique();
                return this;
            }

            public Builder clearWfAuthor() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfAuthor();
                return this;
            }

            public Builder clearWfDescription() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfDescription();
                return this;
            }

            public Builder clearWfDescriptionEn() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfDescriptionEn();
                return this;
            }

            public Builder clearWfDesigner() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfDesigner();
                return this;
            }

            public Builder clearWfName() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfName();
                return this;
            }

            public Builder clearWfNameEn() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfNameEn();
                return this;
            }

            public Builder clearWfPkgName() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfPkgName();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfUnique();
                return this;
            }

            public Builder clearWfVersion() {
                copyOnWrite();
                ((WfEntity) this.instance).clearWfVersion();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public int getBackgroundIndex() {
                return ((WfEntity) this.instance).getBackgroundIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public boolean getCanEdit() {
                return ((WfEntity) this.instance).getCanEdit();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public boolean getIsCurrent() {
                return ((WfEntity) this.instance).getIsCurrent();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public boolean getIsHidden() {
                return ((WfEntity) this.instance).getIsHidden();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public int getPositionIndex() {
                return ((WfEntity) this.instance).getPositionIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getPreviewResNames(int i) {
                return ((WfEntity) this.instance).getPreviewResNames(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getPreviewResNamesBytes(int i) {
                return ((WfEntity) this.instance).getPreviewResNamesBytes(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public int getPreviewResNamesCount() {
                return ((WfEntity) this.instance).getPreviewResNamesCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public List<String> getPreviewResNamesList() {
                return Collections.unmodifiableList(((WfEntity) this.instance).getPreviewResNamesList());
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public int getStyleIndex() {
                return ((WfEntity) this.instance).getStyleIndex();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getStyleUnique() {
                return ((WfEntity) this.instance).getStyleUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getStyleUniqueBytes() {
                return ((WfEntity) this.instance).getStyleUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfAuthor() {
                return ((WfEntity) this.instance).getWfAuthor();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfAuthorBytes() {
                return ((WfEntity) this.instance).getWfAuthorBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfDescription() {
                return ((WfEntity) this.instance).getWfDescription();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfDescriptionBytes() {
                return ((WfEntity) this.instance).getWfDescriptionBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfDescriptionEn() {
                return ((WfEntity) this.instance).getWfDescriptionEn();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfDescriptionEnBytes() {
                return ((WfEntity) this.instance).getWfDescriptionEnBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfDesigner() {
                return ((WfEntity) this.instance).getWfDesigner();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfDesignerBytes() {
                return ((WfEntity) this.instance).getWfDesignerBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfName() {
                return ((WfEntity) this.instance).getWfName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfNameEn() {
                return ((WfEntity) this.instance).getWfNameEn();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfNameEnBytes() {
                return ((WfEntity) this.instance).getWfNameEnBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfPkgName() {
                return ((WfEntity) this.instance).getWfPkgName();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfPkgNameBytes() {
                return ((WfEntity) this.instance).getWfPkgNameBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfUnique() {
                return ((WfEntity) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((WfEntity) this.instance).getWfUniqueBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public String getWfVersion() {
                return ((WfEntity) this.instance).getWfVersion();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
            public ByteString getWfVersionBytes() {
                return ((WfEntity) this.instance).getWfVersionBytes();
            }

            public Builder setBackgroundIndex(int i) {
                copyOnWrite();
                ((WfEntity) this.instance).setBackgroundIndex(i);
                return this;
            }

            public Builder setCanEdit(boolean z) {
                copyOnWrite();
                ((WfEntity) this.instance).setCanEdit(z);
                return this;
            }

            public Builder setIsCurrent(boolean z) {
                copyOnWrite();
                ((WfEntity) this.instance).setIsCurrent(z);
                return this;
            }

            public Builder setIsHidden(boolean z) {
                copyOnWrite();
                ((WfEntity) this.instance).setIsHidden(z);
                return this;
            }

            public Builder setPositionIndex(int i) {
                copyOnWrite();
                ((WfEntity) this.instance).setPositionIndex(i);
                return this;
            }

            public Builder setPreviewResNames(int i, String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setPreviewResNames(i, str);
                return this;
            }

            public Builder setStyleIndex(int i) {
                copyOnWrite();
                ((WfEntity) this.instance).setStyleIndex(i);
                return this;
            }

            public Builder setStyleUnique(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setStyleUnique(str);
                return this;
            }

            public Builder setStyleUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setStyleUniqueBytes(byteString);
                return this;
            }

            public Builder setWfAuthor(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfAuthor(str);
                return this;
            }

            public Builder setWfAuthorBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfAuthorBytes(byteString);
                return this;
            }

            public Builder setWfDescription(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDescription(str);
                return this;
            }

            public Builder setWfDescriptionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDescriptionBytes(byteString);
                return this;
            }

            public Builder setWfDescriptionEn(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDescriptionEn(str);
                return this;
            }

            public Builder setWfDescriptionEnBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDescriptionEnBytes(byteString);
                return this;
            }

            public Builder setWfDesigner(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDesigner(str);
                return this;
            }

            public Builder setWfDesignerBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfDesignerBytes(byteString);
                return this;
            }

            public Builder setWfName(ByteString byteString) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfName(byteString);
                return this;
            }

            public Builder setWfNameEn(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfNameEn(str);
                return this;
            }

            public Builder setWfNameEnBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfNameEnBytes(byteString);
                return this;
            }

            public Builder setWfPkgName(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfPkgName(str);
                return this;
            }

            public Builder setWfPkgNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfPkgNameBytes(byteString);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            public Builder setWfVersion(String str) {
                copyOnWrite();
                ((WfEntity) this.instance).setWfVersion(str);
                return this;
            }

            public Builder setWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfEntity) this.instance).setWfVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(WfEntity.DEFAULT_INSTANCE);
            }
        }

        static {
            WfEntity wfEntity = new WfEntity();
            DEFAULT_INSTANCE = wfEntity;
            GeneratedMessageLite.registerDefaultInstance(WfEntity.class, wfEntity);
        }

        private WfEntity() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPreviewResNames(Iterable<String> iterable) {
            ensurePreviewResNamesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.previewResNames_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPreviewResNames(String str) {
            str.getClass();
            ensurePreviewResNamesIsMutable();
            this.previewResNames_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPreviewResNamesBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensurePreviewResNamesIsMutable();
            this.previewResNames_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBackgroundIndex() {
            this.backgroundIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanEdit() {
            this.canEdit_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsCurrent() {
            this.isCurrent_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsHidden() {
            this.isHidden_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositionIndex() {
            this.positionIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreviewResNames() {
            this.previewResNames_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleIndex() {
            this.styleIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStyleUnique() {
            this.styleUnique_ = getDefaultInstance().getStyleUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfAuthor() {
            this.wfAuthor_ = getDefaultInstance().getWfAuthor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfDescription() {
            this.wfDescription_ = getDefaultInstance().getWfDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfDescriptionEn() {
            this.wfDescriptionEn_ = getDefaultInstance().getWfDescriptionEn();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfDesigner() {
            this.wfDesigner_ = getDefaultInstance().getWfDesigner();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfName() {
            this.wfName_ = getDefaultInstance().getWfName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfNameEn() {
            this.wfNameEn_ = getDefaultInstance().getWfNameEn();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfPkgName() {
            this.wfPkgName_ = getDefaultInstance().getWfPkgName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfVersion() {
            this.wfVersion_ = getDefaultInstance().getWfVersion();
        }

        private void ensurePreviewResNamesIsMutable() {
            Internal.ProtobufList<String> protobufList = this.previewResNames_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.previewResNames_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static WfEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBackgroundIndex(int i) {
            this.backgroundIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanEdit(boolean z) {
            this.canEdit_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsCurrent(boolean z) {
            this.isCurrent_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsHidden(boolean z) {
            this.isHidden_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositionIndex(int i) {
            this.positionIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreviewResNames(int i, String str) {
            str.getClass();
            ensurePreviewResNamesIsMutable();
            this.previewResNames_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleIndex(int i) {
            this.styleIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleUnique(String str) {
            str.getClass();
            this.styleUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStyleUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.styleUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfAuthor(String str) {
            str.getClass();
            this.wfAuthor_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfAuthorBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfAuthor_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDescription(String str) {
            str.getClass();
            this.wfDescription_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDescriptionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfDescription_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDescriptionEn(String str) {
            str.getClass();
            this.wfDescriptionEn_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDescriptionEnBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfDescriptionEn_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDesigner(String str) {
            str.getClass();
            this.wfDesigner_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfDesignerBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfDesigner_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfName(ByteString byteString) {
            byteString.getClass();
            this.wfName_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfNameEn(String str) {
            str.getClass();
            this.wfNameEn_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfNameEnBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfNameEn_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfPkgName(String str) {
            str.getClass();
            this.wfPkgName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfPkgNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfPkgName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfVersion(String str) {
            str.getClass();
            this.wfVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfVersion_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new WfEntity();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0000\u0001\u0017\u0011\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\t\u0004\u0010\u0004\u0011Ț\u0012\u0007\u0013\u0004\u0014Ȉ\u0015\u0007\u0016\u0007\u0017Ȉ", new Object[]{"wfUnique_", "wfVersion_", "wfName_", "wfNameEn_", "wfDescription_", "wfDescriptionEn_", "wfAuthor_", "wfDesigner_", "positionIndex_", "styleIndex_", "previewResNames_", "isCurrent_", "backgroundIndex_", "styleUnique_", "canEdit_", "isHidden_", "wfPkgName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfEntity.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public int getBackgroundIndex() {
            return this.backgroundIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public boolean getCanEdit() {
            return this.canEdit_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public boolean getIsCurrent() {
            return this.isCurrent_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public boolean getIsHidden() {
            return this.isHidden_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public int getPositionIndex() {
            return this.positionIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getPreviewResNames(int i) {
            return this.previewResNames_.get(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getPreviewResNamesBytes(int i) {
            return ByteString.copyFromUtf8(this.previewResNames_.get(i));
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public int getPreviewResNamesCount() {
            return this.previewResNames_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public List<String> getPreviewResNamesList() {
            return this.previewResNames_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public int getStyleIndex() {
            return this.styleIndex_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getStyleUnique() {
            return this.styleUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getStyleUniqueBytes() {
            return ByteString.copyFromUtf8(this.styleUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfAuthor() {
            return this.wfAuthor_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfAuthorBytes() {
            return ByteString.copyFromUtf8(this.wfAuthor_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfDescription() {
            return this.wfDescription_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfDescriptionBytes() {
            return ByteString.copyFromUtf8(this.wfDescription_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfDescriptionEn() {
            return this.wfDescriptionEn_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfDescriptionEnBytes() {
            return ByteString.copyFromUtf8(this.wfDescriptionEn_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfDesigner() {
            return this.wfDesigner_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfDesignerBytes() {
            return ByteString.copyFromUtf8(this.wfDesigner_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfName() {
            return this.wfName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfNameEn() {
            return this.wfNameEn_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfNameEnBytes() {
            return ByteString.copyFromUtf8(this.wfNameEn_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfPkgName() {
            return this.wfPkgName_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfPkgNameBytes() {
            return ByteString.copyFromUtf8(this.wfPkgName_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public String getWfVersion() {
            return this.wfVersion_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfEntityOrBuilder
        public ByteString getWfVersionBytes() {
            return ByteString.copyFromUtf8(this.wfVersion_);
        }

        public static Builder newBuilder(WfEntity wfEntity) {
            return DEFAULT_INSTANCE.createBuilder(wfEntity);
        }

        public static WfEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WfEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfEntity parseFrom(InputStream inputStream) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfEntityOrBuilder extends MessageLiteOrBuilder {
        int getBackgroundIndex();

        boolean getCanEdit();

        boolean getIsCurrent();

        boolean getIsHidden();

        int getPositionIndex();

        String getPreviewResNames(int i);

        ByteString getPreviewResNamesBytes(int i);

        int getPreviewResNamesCount();

        List<String> getPreviewResNamesList();

        int getStyleIndex();

        String getStyleUnique();

        ByteString getStyleUniqueBytes();

        String getWfAuthor();

        ByteString getWfAuthorBytes();

        String getWfDescription();

        ByteString getWfDescriptionBytes();

        String getWfDescriptionEn();

        ByteString getWfDescriptionEnBytes();

        String getWfDesigner();

        ByteString getWfDesignerBytes();

        ByteString getWfName();

        String getWfNameEn();

        ByteString getWfNameEnBytes();

        String getWfPkgName();

        ByteString getWfPkgNameBytes();

        String getWfUnique();

        ByteString getWfUniqueBytes();

        String getWfVersion();

        ByteString getWfVersionBytes();
    }

    public static final class WfPayInfo extends GeneratedMessageLite<WfPayInfo, Builder> implements WfPayInfoOrBuilder {
        private static final WfPayInfo DEFAULT_INSTANCE;
        private static volatile Parser<WfPayInfo> PARSER = null;
        public static final int PAY_STATUS_FIELD_NUMBER = 1;
        public static final int SECRET_KEY_FIELD_NUMBER = 2;
        private String payStatus_ = "";
        private String secretKey_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WfPayInfo, Builder> implements WfPayInfoOrBuilder {
            public Builder clearPayStatus() {
                copyOnWrite();
                ((WfPayInfo) this.instance).clearPayStatus();
                return this;
            }

            public Builder clearSecretKey() {
                copyOnWrite();
                ((WfPayInfo) this.instance).clearSecretKey();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
            public String getPayStatus() {
                return ((WfPayInfo) this.instance).getPayStatus();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
            public ByteString getPayStatusBytes() {
                return ((WfPayInfo) this.instance).getPayStatusBytes();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
            public String getSecretKey() {
                return ((WfPayInfo) this.instance).getSecretKey();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
            public ByteString getSecretKeyBytes() {
                return ((WfPayInfo) this.instance).getSecretKeyBytes();
            }

            public Builder setPayStatus(String str) {
                copyOnWrite();
                ((WfPayInfo) this.instance).setPayStatus(str);
                return this;
            }

            public Builder setPayStatusBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfPayInfo) this.instance).setPayStatusBytes(byteString);
                return this;
            }

            public Builder setSecretKey(String str) {
                copyOnWrite();
                ((WfPayInfo) this.instance).setSecretKey(str);
                return this;
            }

            public Builder setSecretKeyBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WfPayInfo) this.instance).setSecretKeyBytes(byteString);
                return this;
            }

            private Builder() {
                super(WfPayInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            WfPayInfo wfPayInfo = new WfPayInfo();
            DEFAULT_INSTANCE = wfPayInfo;
            GeneratedMessageLite.registerDefaultInstance(WfPayInfo.class, wfPayInfo);
        }

        private WfPayInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPayStatus() {
            this.payStatus_ = getDefaultInstance().getPayStatus();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecretKey() {
            this.secretKey_ = getDefaultInstance().getSecretKey();
        }

        public static WfPayInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfPayInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfPayInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfPayInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPayStatus(String str) {
            str.getClass();
            this.payStatus_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPayStatusBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.payStatus_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecretKey(String str) {
            str.getClass();
            this.secretKey_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecretKeyBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.secretKey_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfPayInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"payStatus_", "secretKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfPayInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfPayInfo.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
        public String getPayStatus() {
            return this.payStatus_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
        public ByteString getPayStatusBytes() {
            return ByteString.copyFromUtf8(this.payStatus_);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
        public String getSecretKey() {
            return this.secretKey_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfPayInfoOrBuilder
        public ByteString getSecretKeyBytes() {
            return ByteString.copyFromUtf8(this.secretKey_);
        }

        public static Builder newBuilder(WfPayInfo wfPayInfo) {
            return DEFAULT_INSTANCE.createBuilder(wfPayInfo);
        }

        public static WfPayInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfPayInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfPayInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WfPayInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfPayInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfPayInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfPayInfo parseFrom(InputStream inputStream) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfPayInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfPayInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfPayInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfPayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfPayInfoOrBuilder extends MessageLiteOrBuilder {
        String getPayStatus();

        ByteString getPayStatusBytes();

        String getSecretKey();

        ByteString getSecretKeyBytes();
    }

    public enum WfServiceId implements Internal.EnumLite {
        S_DEFAULT(0),
        S_ID(13),
        UNRECOGNIZED(-1);

        public static final int S_DEFAULT_VALUE = 0;
        public static final int S_ID_VALUE = 13;
        private static final Internal.EnumLiteMap<WfServiceId> internalValueMap = new Internal.EnumLiteMap<WfServiceId>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WfServiceId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WfServiceId findValueByNumber(int i) {
                return WfServiceId.forNumber(i);
            }
        };
        private final int value;

        public static final class WfServiceIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WfServiceIdVerifier();

            private WfServiceIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WfServiceId.forNumber(i) != null;
            }
        }

        WfServiceId(int i) {
            this.value = i;
        }

        public static WfServiceId forNumber(int i) {
            if (i == 0) {
                return S_DEFAULT;
            }
            if (i != 13) {
                return null;
            }
            return S_ID;
        }

        public static Internal.EnumLiteMap<WfServiceId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WfServiceIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WfServiceId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WfWidget extends GeneratedMessageLite<WfWidget, Builder> implements WfWidgetOrBuilder {
        private static final WfWidget DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        private static volatile Parser<WfWidget> PARSER = null;
        public static final int PROVIDER_ID_FIELD_NUMBER = 2;
        private int id_;
        private int providerId_;

        public static final class Builder extends GeneratedMessageLite.Builder<WfWidget, Builder> implements WfWidgetOrBuilder {
            public Builder clearId() {
                copyOnWrite();
                ((WfWidget) this.instance).clearId();
                return this;
            }

            public Builder clearProviderId() {
                copyOnWrite();
                ((WfWidget) this.instance).clearProviderId();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfWidgetOrBuilder
            public int getId() {
                return ((WfWidget) this.instance).getId();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WfWidgetOrBuilder
            public int getProviderId() {
                return ((WfWidget) this.instance).getProviderId();
            }

            public Builder setId(int i) {
                copyOnWrite();
                ((WfWidget) this.instance).setId(i);
                return this;
            }

            public Builder setProviderId(int i) {
                copyOnWrite();
                ((WfWidget) this.instance).setProviderId(i);
                return this;
            }

            private Builder() {
                super(WfWidget.DEFAULT_INSTANCE);
            }
        }

        static {
            WfWidget wfWidget = new WfWidget();
            DEFAULT_INSTANCE = wfWidget;
            GeneratedMessageLite.registerDefaultInstance(WfWidget.class, wfWidget);
        }

        private WfWidget() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProviderId() {
            this.providerId_ = 0;
        }

        public static WfWidget getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WfWidget parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfWidget parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WfWidget> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(int i) {
            this.id_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProviderId(int i) {
            this.providerId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WfWidget();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"id_", "providerId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WfWidget> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WfWidget.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfWidgetOrBuilder
        public int getId() {
            return this.id_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WfWidgetOrBuilder
        public int getProviderId() {
            return this.providerId_;
        }

        public static Builder newBuilder(WfWidget wfWidget) {
            return DEFAULT_INSTANCE.createBuilder(wfWidget);
        }

        public static WfWidget parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfWidget parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WfWidget parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WfWidget parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WfWidget parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WfWidget parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WfWidget parseFrom(InputStream inputStream) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WfWidget parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WfWidget parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WfWidget parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WfWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WfWidgetOrBuilder extends MessageLiteOrBuilder {
        int getId();

        int getProviderId();
    }

    public enum WidgetColorMode implements Internal.EnumLite {
        COLOR(0),
        CHANGE(1),
        UNRECOGNIZED(-1);

        public static final int CHANGE_VALUE = 1;
        public static final int COLOR_VALUE = 0;
        private static final Internal.EnumLiteMap<WidgetColorMode> internalValueMap = new Internal.EnumLiteMap<WidgetColorMode>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WidgetColorMode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WidgetColorMode findValueByNumber(int i) {
                return WidgetColorMode.forNumber(i);
            }
        };
        private final int value;

        public static final class WidgetColorModeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WidgetColorModeVerifier();

            private WidgetColorModeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WidgetColorMode.forNumber(i) != null;
            }
        }

        WidgetColorMode(int i) {
            this.value = i;
        }

        public static WidgetColorMode forNumber(int i) {
            if (i == 0) {
                return COLOR;
            }
            if (i != 1) {
                return null;
            }
            return CHANGE;
        }

        public static Internal.EnumLiteMap<WidgetColorMode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WidgetColorModeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WidgetColorMode valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WidgetListSupportRequest extends GeneratedMessageLite<WidgetListSupportRequest, Builder> implements WidgetListSupportRequestOrBuilder {
        private static final WidgetListSupportRequest DEFAULT_INSTANCE;
        private static volatile Parser<WidgetListSupportRequest> PARSER = null;
        public static final int SLOT_ID_FIELD_NUMBER = 1;
        public static final int WIDGET_MODE_FIELD_NUMBER = 2;
        private int slotId_;
        private int widgetMode_;

        public static final class Builder extends GeneratedMessageLite.Builder<WidgetListSupportRequest, Builder> implements WidgetListSupportRequestOrBuilder {
            public Builder clearSlotId() {
                copyOnWrite();
                ((WidgetListSupportRequest) this.instance).clearSlotId();
                return this;
            }

            public Builder clearWidgetMode() {
                copyOnWrite();
                ((WidgetListSupportRequest) this.instance).clearWidgetMode();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportRequestOrBuilder
            public int getSlotId() {
                return ((WidgetListSupportRequest) this.instance).getSlotId();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportRequestOrBuilder
            public int getWidgetMode() {
                return ((WidgetListSupportRequest) this.instance).getWidgetMode();
            }

            public Builder setSlotId(int i) {
                copyOnWrite();
                ((WidgetListSupportRequest) this.instance).setSlotId(i);
                return this;
            }

            public Builder setWidgetMode(int i) {
                copyOnWrite();
                ((WidgetListSupportRequest) this.instance).setWidgetMode(i);
                return this;
            }

            private Builder() {
                super(WidgetListSupportRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            WidgetListSupportRequest widgetListSupportRequest = new WidgetListSupportRequest();
            DEFAULT_INSTANCE = widgetListSupportRequest;
            GeneratedMessageLite.registerDefaultInstance(WidgetListSupportRequest.class, widgetListSupportRequest);
        }

        private WidgetListSupportRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotId() {
            this.slotId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgetMode() {
            this.widgetMode_ = 0;
        }

        public static WidgetListSupportRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WidgetListSupportRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WidgetListSupportRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WidgetListSupportRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotId(int i) {
            this.slotId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgetMode(int i) {
            this.widgetMode_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WidgetListSupportRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"slotId_", "widgetMode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WidgetListSupportRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WidgetListSupportRequest.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportRequestOrBuilder
        public int getSlotId() {
            return this.slotId_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportRequestOrBuilder
        public int getWidgetMode() {
            return this.widgetMode_;
        }

        public static Builder newBuilder(WidgetListSupportRequest widgetListSupportRequest) {
            return DEFAULT_INSTANCE.createBuilder(widgetListSupportRequest);
        }

        public static WidgetListSupportRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WidgetListSupportRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WidgetListSupportRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WidgetListSupportRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WidgetListSupportRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WidgetListSupportRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WidgetListSupportRequest parseFrom(InputStream inputStream) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WidgetListSupportRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WidgetListSupportRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WidgetListSupportRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WidgetListSupportRequestOrBuilder extends MessageLiteOrBuilder {
        int getSlotId();

        int getWidgetMode();
    }

    public static final class WidgetListSupportResponse extends GeneratedMessageLite<WidgetListSupportResponse, Builder> implements WidgetListSupportResponseOrBuilder {
        private static final WidgetListSupportResponse DEFAULT_INSTANCE;
        private static volatile Parser<WidgetListSupportResponse> PARSER = null;
        public static final int WIDGET_LIST_FIELD_NUMBER = 1;
        private int widgetListMemoizedSerializedSize = -1;
        private Internal.IntList widgetList_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<WidgetListSupportResponse, Builder> implements WidgetListSupportResponseOrBuilder {
            public Builder addAllWidgetList(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((WidgetListSupportResponse) this.instance).addAllWidgetList(iterable);
                return this;
            }

            public Builder addWidgetList(int i) {
                copyOnWrite();
                ((WidgetListSupportResponse) this.instance).addWidgetList(i);
                return this;
            }

            public Builder clearWidgetList() {
                copyOnWrite();
                ((WidgetListSupportResponse) this.instance).clearWidgetList();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
            public int getWidgetList(int i) {
                return ((WidgetListSupportResponse) this.instance).getWidgetList(i);
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
            public int getWidgetListCount() {
                return ((WidgetListSupportResponse) this.instance).getWidgetListCount();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
            public List<Integer> getWidgetListList() {
                return Collections.unmodifiableList(((WidgetListSupportResponse) this.instance).getWidgetListList());
            }

            public Builder setWidgetList(int i, int i2) {
                copyOnWrite();
                ((WidgetListSupportResponse) this.instance).setWidgetList(i, i2);
                return this;
            }

            private Builder() {
                super(WidgetListSupportResponse.DEFAULT_INSTANCE);
            }
        }

        static {
            WidgetListSupportResponse widgetListSupportResponse = new WidgetListSupportResponse();
            DEFAULT_INSTANCE = widgetListSupportResponse;
            GeneratedMessageLite.registerDefaultInstance(WidgetListSupportResponse.class, widgetListSupportResponse);
        }

        private WidgetListSupportResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWidgetList(Iterable<? extends Integer> iterable) {
            ensureWidgetListIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.widgetList_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgetList(int i) {
            ensureWidgetListIsMutable();
            this.widgetList_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgetList() {
            this.widgetList_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensureWidgetListIsMutable() {
            Internal.IntList intList = this.widgetList_;
            if (intList.isModifiable()) {
                return;
            }
            this.widgetList_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static WidgetListSupportResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WidgetListSupportResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WidgetListSupportResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WidgetListSupportResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgetList(int i, int i2) {
            ensureWidgetListIsMutable();
            this.widgetList_.setInt(i, i2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WidgetListSupportResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001'", new Object[]{"widgetList_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WidgetListSupportResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WidgetListSupportResponse.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
        public int getWidgetList(int i) {
            return this.widgetList_.getInt(i);
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
        public int getWidgetListCount() {
            return this.widgetList_.size();
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WidgetListSupportResponseOrBuilder
        public List<Integer> getWidgetListList() {
            return this.widgetList_;
        }

        public static Builder newBuilder(WidgetListSupportResponse widgetListSupportResponse) {
            return DEFAULT_INSTANCE.createBuilder(widgetListSupportResponse);
        }

        public static WidgetListSupportResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WidgetListSupportResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WidgetListSupportResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WidgetListSupportResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WidgetListSupportResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WidgetListSupportResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WidgetListSupportResponse parseFrom(InputStream inputStream) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WidgetListSupportResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WidgetListSupportResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WidgetListSupportResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WidgetListSupportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WidgetListSupportResponseOrBuilder extends MessageLiteOrBuilder {
        int getWidgetList(int i);

        int getWidgetListCount();

        List<Integer> getWidgetListList();
    }

    public enum WidgetProviderMode implements Internal.EnumLite {
        WIDGET_SMALL(0),
        WIDGET_MEDIUM(1),
        WIDGET_LARGE(2),
        WIDGET_ARC_TOP(8),
        WIDGET_ARC_BOTTOM(11),
        WIDGET_ARC_LEFT_TOP(7),
        WIDGET_ARC_LEFT_BOTTOM(10),
        WIDGET_ARC_RIGHT_TOP(9),
        WIDGET_ARC_RIGHT_BOTTOM(12),
        WIDGET_TEXT_LEFT(4),
        WIDGET_TEXT_CENTER(5),
        WIDGET_TEXT_RIGHT(6),
        UNRECOGNIZED(-1);

        public static final int WIDGET_ARC_BOTTOM_VALUE = 11;
        public static final int WIDGET_ARC_LEFT_BOTTOM_VALUE = 10;
        public static final int WIDGET_ARC_LEFT_TOP_VALUE = 7;
        public static final int WIDGET_ARC_RIGHT_BOTTOM_VALUE = 12;
        public static final int WIDGET_ARC_RIGHT_TOP_VALUE = 9;
        public static final int WIDGET_ARC_TOP_VALUE = 8;
        public static final int WIDGET_LARGE_VALUE = 2;
        public static final int WIDGET_MEDIUM_VALUE = 1;
        public static final int WIDGET_SMALL_VALUE = 0;
        public static final int WIDGET_TEXT_CENTER_VALUE = 5;
        public static final int WIDGET_TEXT_LEFT_VALUE = 4;
        public static final int WIDGET_TEXT_RIGHT_VALUE = 6;
        private static final Internal.EnumLiteMap<WidgetProviderMode> internalValueMap = new Internal.EnumLiteMap<WidgetProviderMode>() { // from class: com.heytap.health.watch.watchface.proto.Proto.WidgetProviderMode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WidgetProviderMode findValueByNumber(int i) {
                return WidgetProviderMode.forNumber(i);
            }
        };
        private final int value;

        public static final class WidgetProviderModeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WidgetProviderModeVerifier();

            private WidgetProviderModeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WidgetProviderMode.forNumber(i) != null;
            }
        }

        WidgetProviderMode(int i) {
            this.value = i;
        }

        public static WidgetProviderMode forNumber(int i) {
            switch (i) {
                case 0:
                    return WIDGET_SMALL;
                case 1:
                    return WIDGET_MEDIUM;
                case 2:
                    return WIDGET_LARGE;
                case 3:
                default:
                    return null;
                case 4:
                    return WIDGET_TEXT_LEFT;
                case 5:
                    return WIDGET_TEXT_CENTER;
                case 6:
                    return WIDGET_TEXT_RIGHT;
                case 7:
                    return WIDGET_ARC_LEFT_TOP;
                case 8:
                    return WIDGET_ARC_TOP;
                case 9:
                    return WIDGET_ARC_RIGHT_TOP;
                case 10:
                    return WIDGET_ARC_LEFT_BOTTOM;
                case 11:
                    return WIDGET_ARC_BOTTOM;
                case 12:
                    return WIDGET_ARC_RIGHT_BOTTOM;
            }
        }

        public static Internal.EnumLiteMap<WidgetProviderMode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WidgetProviderModeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WidgetProviderMode valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WristFreeScreenOnStatusSync extends GeneratedMessageLite<WristFreeScreenOnStatusSync, Builder> implements WristFreeScreenOnStatusSyncOrBuilder {
        private static final WristFreeScreenOnStatusSync DEFAULT_INSTANCE;
        public static final int IS_ON_FIELD_NUMBER = 2;
        private static volatile Parser<WristFreeScreenOnStatusSync> PARSER = null;
        public static final int WF_UNIQUE_FIELD_NUMBER = 1;
        private boolean isOn_;
        private String wfUnique_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<WristFreeScreenOnStatusSync, Builder> implements WristFreeScreenOnStatusSyncOrBuilder {
            public Builder clearIsOn() {
                copyOnWrite();
                ((WristFreeScreenOnStatusSync) this.instance).clearIsOn();
                return this;
            }

            public Builder clearWfUnique() {
                copyOnWrite();
                ((WristFreeScreenOnStatusSync) this.instance).clearWfUnique();
                return this;
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
            public boolean getIsOn() {
                return ((WristFreeScreenOnStatusSync) this.instance).getIsOn();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
            public String getWfUnique() {
                return ((WristFreeScreenOnStatusSync) this.instance).getWfUnique();
            }

            @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
            public ByteString getWfUniqueBytes() {
                return ((WristFreeScreenOnStatusSync) this.instance).getWfUniqueBytes();
            }

            public Builder setIsOn(boolean z) {
                copyOnWrite();
                ((WristFreeScreenOnStatusSync) this.instance).setIsOn(z);
                return this;
            }

            public Builder setWfUnique(String str) {
                copyOnWrite();
                ((WristFreeScreenOnStatusSync) this.instance).setWfUnique(str);
                return this;
            }

            public Builder setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WristFreeScreenOnStatusSync) this.instance).setWfUniqueBytes(byteString);
                return this;
            }

            private Builder() {
                super(WristFreeScreenOnStatusSync.DEFAULT_INSTANCE);
            }
        }

        static {
            WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync = new WristFreeScreenOnStatusSync();
            DEFAULT_INSTANCE = wristFreeScreenOnStatusSync;
            GeneratedMessageLite.registerDefaultInstance(WristFreeScreenOnStatusSync.class, wristFreeScreenOnStatusSync);
        }

        private WristFreeScreenOnStatusSync() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsOn() {
            this.isOn_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWfUnique() {
            this.wfUnique_ = getDefaultInstance().getWfUnique();
        }

        public static WristFreeScreenOnStatusSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WristFreeScreenOnStatusSync parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WristFreeScreenOnStatusSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WristFreeScreenOnStatusSync> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsOn(boolean z) {
            this.isOn_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUnique(String str) {
            str.getClass();
            this.wfUnique_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWfUniqueBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.wfUnique_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WristFreeScreenOnStatusSync();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0007", new Object[]{"wfUnique_", "isOn_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WristFreeScreenOnStatusSync> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WristFreeScreenOnStatusSync.class) {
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

        @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
        public boolean getIsOn() {
            return this.isOn_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
        public String getWfUnique() {
            return this.wfUnique_;
        }

        @Override // com.heytap.health.watch.watchface.proto.Proto.WristFreeScreenOnStatusSyncOrBuilder
        public ByteString getWfUniqueBytes() {
            return ByteString.copyFromUtf8(this.wfUnique_);
        }

        public static Builder newBuilder(WristFreeScreenOnStatusSync wristFreeScreenOnStatusSync) {
            return DEFAULT_INSTANCE.createBuilder(wristFreeScreenOnStatusSync);
        }

        public static WristFreeScreenOnStatusSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WristFreeScreenOnStatusSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WristFreeScreenOnStatusSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WristFreeScreenOnStatusSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WristFreeScreenOnStatusSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WristFreeScreenOnStatusSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WristFreeScreenOnStatusSync parseFrom(InputStream inputStream) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WristFreeScreenOnStatusSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WristFreeScreenOnStatusSync parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WristFreeScreenOnStatusSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WristFreeScreenOnStatusSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WristFreeScreenOnStatusSyncOrBuilder extends MessageLiteOrBuilder {
        boolean getIsOn();

        String getWfUnique();

        ByteString getWfUniqueBytes();
    }

    private Proto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
