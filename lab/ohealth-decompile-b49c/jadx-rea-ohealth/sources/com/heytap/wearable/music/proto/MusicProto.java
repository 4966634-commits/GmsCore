package com.heytap.wearable.music.proto;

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
public final class MusicProto {

    /* renamed from: com.heytap.wearable.music.proto.MusicProto$1, reason: invalid class name */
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

    public static final class BookFileInfo extends GeneratedMessageLite<BookFileInfo, Builder> implements BookFileInfoOrBuilder {
        private static final BookFileInfo DEFAULT_INSTANCE;
        public static final int MUSIC_ARTIST_FIELD_NUMBER = 3;
        public static final int MUSIC_NAME_FIELD_NUMBER = 1;
        public static final int MUSIC_TITLE_FIELD_NUMBER = 2;
        private static volatile Parser<BookFileInfo> PARSER;
        private String musicName_ = "";
        private String musicTitle_ = "";
        private String musicArtist_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<BookFileInfo, Builder> implements BookFileInfoOrBuilder {
            public Builder clearMusicArtist() {
                copyOnWrite();
                ((BookFileInfo) this.instance).clearMusicArtist();
                return this;
            }

            public Builder clearMusicName() {
                copyOnWrite();
                ((BookFileInfo) this.instance).clearMusicName();
                return this;
            }

            public Builder clearMusicTitle() {
                copyOnWrite();
                ((BookFileInfo) this.instance).clearMusicTitle();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public String getMusicArtist() {
                return ((BookFileInfo) this.instance).getMusicArtist();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public ByteString getMusicArtistBytes() {
                return ((BookFileInfo) this.instance).getMusicArtistBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public String getMusicName() {
                return ((BookFileInfo) this.instance).getMusicName();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public ByteString getMusicNameBytes() {
                return ((BookFileInfo) this.instance).getMusicNameBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public String getMusicTitle() {
                return ((BookFileInfo) this.instance).getMusicTitle();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
            public ByteString getMusicTitleBytes() {
                return ((BookFileInfo) this.instance).getMusicTitleBytes();
            }

            public Builder setMusicArtist(String str) {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicArtist(str);
                return this;
            }

            public Builder setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicArtistBytes(byteString);
                return this;
            }

            public Builder setMusicName(String str) {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicName(str);
                return this;
            }

            public Builder setMusicNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicNameBytes(byteString);
                return this;
            }

            public Builder setMusicTitle(String str) {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicTitle(str);
                return this;
            }

            public Builder setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((BookFileInfo) this.instance).setMusicTitleBytes(byteString);
                return this;
            }

            private Builder() {
                super(BookFileInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            BookFileInfo bookFileInfo = new BookFileInfo();
            DEFAULT_INSTANCE = bookFileInfo;
            GeneratedMessageLite.registerDefaultInstance(BookFileInfo.class, bookFileInfo);
        }

        private BookFileInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicArtist() {
            this.musicArtist_ = getDefaultInstance().getMusicArtist();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicName() {
            this.musicName_ = getDefaultInstance().getMusicName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicTitle() {
            this.musicTitle_ = getDefaultInstance().getMusicTitle();
        }

        public static BookFileInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static BookFileInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BookFileInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<BookFileInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtist(String str) {
            str.getClass();
            this.musicArtist_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicArtist_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicName(String str) {
            str.getClass();
            this.musicName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitle(String str) {
            str.getClass();
            this.musicTitle_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicTitle_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new BookFileInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"musicName_", "musicTitle_", "musicArtist_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<BookFileInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (BookFileInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public String getMusicArtist() {
            return this.musicArtist_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public ByteString getMusicArtistBytes() {
            return ByteString.copyFromUtf8(this.musicArtist_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public String getMusicName() {
            return this.musicName_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public ByteString getMusicNameBytes() {
            return ByteString.copyFromUtf8(this.musicName_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public String getMusicTitle() {
            return this.musicTitle_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.BookFileInfoOrBuilder
        public ByteString getMusicTitleBytes() {
            return ByteString.copyFromUtf8(this.musicTitle_);
        }

        public static Builder newBuilder(BookFileInfo bookFileInfo) {
            return DEFAULT_INSTANCE.createBuilder(bookFileInfo);
        }

        public static BookFileInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static BookFileInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static BookFileInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static BookFileInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static BookFileInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static BookFileInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static BookFileInfo parseFrom(InputStream inputStream) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BookFileInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static BookFileInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static BookFileInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BookFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface BookFileInfoOrBuilder extends MessageLiteOrBuilder {
        String getMusicArtist();

        ByteString getMusicArtistBytes();

        String getMusicName();

        ByteString getMusicNameBytes();

        String getMusicTitle();

        ByteString getMusicTitleBytes();
    }

    public static final class ControlConfig extends GeneratedMessageLite<ControlConfig, Builder> implements ControlConfigOrBuilder {
        public static final int CAN_CONTROL_FIELD_NUMBER = 1;
        private static final ControlConfig DEFAULT_INSTANCE;
        private static volatile Parser<ControlConfig> PARSER;
        private boolean canControl_;

        public static final class Builder extends GeneratedMessageLite.Builder<ControlConfig, Builder> implements ControlConfigOrBuilder {
            public Builder clearCanControl() {
                copyOnWrite();
                ((ControlConfig) this.instance).clearCanControl();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ControlConfigOrBuilder
            public boolean getCanControl() {
                return ((ControlConfig) this.instance).getCanControl();
            }

            public Builder setCanControl(boolean z) {
                copyOnWrite();
                ((ControlConfig) this.instance).setCanControl(z);
                return this;
            }

            private Builder() {
                super(ControlConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            ControlConfig controlConfig = new ControlConfig();
            DEFAULT_INSTANCE = controlConfig;
            GeneratedMessageLite.registerDefaultInstance(ControlConfig.class, controlConfig);
        }

        private ControlConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanControl() {
            this.canControl_ = false;
        }

        public static ControlConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ControlConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ControlConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanControl(boolean z) {
            this.canControl_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ControlConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"canControl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ControlConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ControlConfig.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.ControlConfigOrBuilder
        public boolean getCanControl() {
            return this.canControl_;
        }

        public static Builder newBuilder(ControlConfig controlConfig) {
            return DEFAULT_INSTANCE.createBuilder(controlConfig);
        }

        public static ControlConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ControlConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ControlConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ControlConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ControlConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ControlConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ControlConfig parseFrom(InputStream inputStream) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ControlConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ControlConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ControlConfigOrBuilder extends MessageLiteOrBuilder {
        boolean getCanControl();
    }

    public static final class ControlVolumeAction extends GeneratedMessageLite<ControlVolumeAction, Builder> implements ControlVolumeActionOrBuilder {
        public static final int CONTROL_VOLUME_ACTION_TYPE_FIELD_NUMBER = 1;
        private static final ControlVolumeAction DEFAULT_INSTANCE;
        private static volatile Parser<ControlVolumeAction> PARSER;
        private int controlVolumeActionType_;

        public static final class Builder extends GeneratedMessageLite.Builder<ControlVolumeAction, Builder> implements ControlVolumeActionOrBuilder {
            public Builder clearControlVolumeActionType() {
                copyOnWrite();
                ((ControlVolumeAction) this.instance).clearControlVolumeActionType();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ControlVolumeActionOrBuilder
            public ControlVolumeActionType getControlVolumeActionType() {
                return ((ControlVolumeAction) this.instance).getControlVolumeActionType();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ControlVolumeActionOrBuilder
            public int getControlVolumeActionTypeValue() {
                return ((ControlVolumeAction) this.instance).getControlVolumeActionTypeValue();
            }

            public Builder setControlVolumeActionType(ControlVolumeActionType controlVolumeActionType) {
                copyOnWrite();
                ((ControlVolumeAction) this.instance).setControlVolumeActionType(controlVolumeActionType);
                return this;
            }

            public Builder setControlVolumeActionTypeValue(int i) {
                copyOnWrite();
                ((ControlVolumeAction) this.instance).setControlVolumeActionTypeValue(i);
                return this;
            }

            private Builder() {
                super(ControlVolumeAction.DEFAULT_INSTANCE);
            }
        }

        static {
            ControlVolumeAction controlVolumeAction = new ControlVolumeAction();
            DEFAULT_INSTANCE = controlVolumeAction;
            GeneratedMessageLite.registerDefaultInstance(ControlVolumeAction.class, controlVolumeAction);
        }

        private ControlVolumeAction() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearControlVolumeActionType() {
            this.controlVolumeActionType_ = 0;
        }

        public static ControlVolumeAction getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ControlVolumeAction parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlVolumeAction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ControlVolumeAction> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setControlVolumeActionType(ControlVolumeActionType controlVolumeActionType) {
            this.controlVolumeActionType_ = controlVolumeActionType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setControlVolumeActionTypeValue(int i) {
            this.controlVolumeActionType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ControlVolumeAction();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"controlVolumeActionType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ControlVolumeAction> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ControlVolumeAction.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.ControlVolumeActionOrBuilder
        public ControlVolumeActionType getControlVolumeActionType() {
            ControlVolumeActionType controlVolumeActionTypeForNumber = ControlVolumeActionType.forNumber(this.controlVolumeActionType_);
            return controlVolumeActionTypeForNumber == null ? ControlVolumeActionType.UNRECOGNIZED : controlVolumeActionTypeForNumber;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ControlVolumeActionOrBuilder
        public int getControlVolumeActionTypeValue() {
            return this.controlVolumeActionType_;
        }

        public static Builder newBuilder(ControlVolumeAction controlVolumeAction) {
            return DEFAULT_INSTANCE.createBuilder(controlVolumeAction);
        }

        public static ControlVolumeAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ControlVolumeAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ControlVolumeAction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ControlVolumeAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ControlVolumeAction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ControlVolumeAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ControlVolumeAction parseFrom(InputStream inputStream) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ControlVolumeAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ControlVolumeAction parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ControlVolumeAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlVolumeAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ControlVolumeActionOrBuilder extends MessageLiteOrBuilder {
        ControlVolumeActionType getControlVolumeActionType();

        int getControlVolumeActionTypeValue();
    }

    public enum ControlVolumeActionType implements Internal.EnumLite {
        ACTION_TYPE_VOLUME_DOWN(0),
        ACTION_TYPE_VOLUME_UP(1),
        UNRECOGNIZED(-1);

        public static final int ACTION_TYPE_VOLUME_DOWN_VALUE = 0;
        public static final int ACTION_TYPE_VOLUME_UP_VALUE = 1;
        private static final Internal.EnumLiteMap<ControlVolumeActionType> internalValueMap = new Internal.EnumLiteMap<ControlVolumeActionType>() { // from class: com.heytap.wearable.music.proto.MusicProto.ControlVolumeActionType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ControlVolumeActionType findValueByNumber(int i) {
                return ControlVolumeActionType.forNumber(i);
            }
        };
        private final int value;

        public static final class ControlVolumeActionTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ControlVolumeActionTypeVerifier();

            private ControlVolumeActionTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ControlVolumeActionType.forNumber(i) != null;
            }
        }

        ControlVolumeActionType(int i) {
            this.value = i;
        }

        public static ControlVolumeActionType forNumber(int i) {
            if (i == 0) {
                return ACTION_TYPE_VOLUME_DOWN;
            }
            if (i != 1) {
                return null;
            }
            return ACTION_TYPE_VOLUME_UP;
        }

        public static Internal.EnumLiteMap<ControlVolumeActionType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ControlVolumeActionTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ControlVolumeActionType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class DelMusicFiles extends GeneratedMessageLite<DelMusicFiles, Builder> implements DelMusicFilesOrBuilder {
        public static final int DATA_INDEX_FIELD_NUMBER = 2;
        private static final DelMusicFiles DEFAULT_INSTANCE;
        public static final int MUSIC_FILES_FIELD_NUMBER = 3;
        public static final int PACK_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<DelMusicFiles> PARSER;
        private int dataIndex_;
        private Internal.ProtobufList<MusicFileInfo> musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        private int packTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<DelMusicFiles, Builder> implements DelMusicFilesOrBuilder {
            public Builder addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).addAllMusicFiles(iterable);
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).addMusicFiles(musicFileInfo);
                return this;
            }

            public Builder clearDataIndex() {
                copyOnWrite();
                ((DelMusicFiles) this.instance).clearDataIndex();
                return this;
            }

            public Builder clearMusicFiles() {
                copyOnWrite();
                ((DelMusicFiles) this.instance).clearMusicFiles();
                return this;
            }

            public Builder clearPackTotal() {
                copyOnWrite();
                ((DelMusicFiles) this.instance).clearPackTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
            public int getDataIndex() {
                return ((DelMusicFiles) this.instance).getDataIndex();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
            public MusicFileInfo getMusicFiles(int i) {
                return ((DelMusicFiles) this.instance).getMusicFiles(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
            public int getMusicFilesCount() {
                return ((DelMusicFiles) this.instance).getMusicFilesCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
            public List<MusicFileInfo> getMusicFilesList() {
                return Collections.unmodifiableList(((DelMusicFiles) this.instance).getMusicFilesList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
            public int getPackTotal() {
                return ((DelMusicFiles) this.instance).getPackTotal();
            }

            public Builder removeMusicFiles(int i) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).removeMusicFiles(i);
                return this;
            }

            public Builder setDataIndex(int i) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).setDataIndex(i);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).setMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setPackTotal(int i) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).setPackTotal(i);
                return this;
            }

            private Builder() {
                super(DelMusicFiles.DEFAULT_INSTANCE);
            }

            public Builder addMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).addMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).setMusicFiles(i, builder.build());
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).addMusicFiles(builder.build());
                return this;
            }

            public Builder addMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((DelMusicFiles) this.instance).addMusicFiles(i, builder.build());
                return this;
            }
        }

        static {
            DelMusicFiles delMusicFiles = new DelMusicFiles();
            DEFAULT_INSTANCE = delMusicFiles;
            GeneratedMessageLite.registerDefaultInstance(DelMusicFiles.class, delMusicFiles);
        }

        private DelMusicFiles() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
            ensureMusicFilesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.musicFiles_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataIndex() {
            this.dataIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicFiles() {
            this.musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackTotal() {
            this.packTotal_ = 0;
        }

        private void ensureMusicFilesIsMutable() {
            Internal.ProtobufList<MusicFileInfo> protobufList = this.musicFiles_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.musicFiles_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static DelMusicFiles getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DelMusicFiles parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DelMusicFiles parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DelMusicFiles> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMusicFiles(int i) {
            ensureMusicFilesIsMutable();
            this.musicFiles_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataIndex(int i) {
            this.dataIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.set(i, musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackTotal(int i) {
            this.packTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DelMusicFiles();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"packTotal_", "dataIndex_", "musicFiles_", MusicFileInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DelMusicFiles> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DelMusicFiles.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
        public int getDataIndex() {
            return this.dataIndex_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
        public MusicFileInfo getMusicFiles(int i) {
            return this.musicFiles_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
        public int getMusicFilesCount() {
            return this.musicFiles_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
        public List<MusicFileInfo> getMusicFilesList() {
            return this.musicFiles_;
        }

        public MusicFileInfoOrBuilder getMusicFilesOrBuilder(int i) {
            return this.musicFiles_.get(i);
        }

        public List<? extends MusicFileInfoOrBuilder> getMusicFilesOrBuilderList() {
            return this.musicFiles_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.DelMusicFilesOrBuilder
        public int getPackTotal() {
            return this.packTotal_;
        }

        public static Builder newBuilder(DelMusicFiles delMusicFiles) {
            return DEFAULT_INSTANCE.createBuilder(delMusicFiles);
        }

        public static DelMusicFiles parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DelMusicFiles parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DelMusicFiles parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(i, musicFileInfo);
        }

        public static DelMusicFiles parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DelMusicFiles parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DelMusicFiles parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DelMusicFiles parseFrom(InputStream inputStream) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DelMusicFiles parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DelMusicFiles parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DelMusicFiles parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DelMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DelMusicFilesOrBuilder extends MessageLiteOrBuilder {
        int getDataIndex();

        MusicFileInfo getMusicFiles(int i);

        int getMusicFilesCount();

        List<MusicFileInfo> getMusicFilesList();

        int getPackTotal();
    }

    public static final class DeviceMusicControlConfig extends GeneratedMessageLite<DeviceMusicControlConfig, Builder> implements DeviceMusicControlConfigOrBuilder {
        private static final DeviceMusicControlConfig DEFAULT_INSTANCE;
        private static volatile Parser<DeviceMusicControlConfig> PARSER = null;
        public static final int SHOWCONTROLVIEW_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 1;
        private boolean showControlView_;
        private int type_;

        public static final class Builder extends GeneratedMessageLite.Builder<DeviceMusicControlConfig, Builder> implements DeviceMusicControlConfigOrBuilder {
            public Builder clearShowControlView() {
                copyOnWrite();
                ((DeviceMusicControlConfig) this.instance).clearShowControlView();
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((DeviceMusicControlConfig) this.instance).clearType();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DeviceMusicControlConfigOrBuilder
            public boolean getShowControlView() {
                return ((DeviceMusicControlConfig) this.instance).getShowControlView();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.DeviceMusicControlConfigOrBuilder
            public int getType() {
                return ((DeviceMusicControlConfig) this.instance).getType();
            }

            public Builder setShowControlView(boolean z) {
                copyOnWrite();
                ((DeviceMusicControlConfig) this.instance).setShowControlView(z);
                return this;
            }

            public Builder setType(int i) {
                copyOnWrite();
                ((DeviceMusicControlConfig) this.instance).setType(i);
                return this;
            }

            private Builder() {
                super(DeviceMusicControlConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            DeviceMusicControlConfig deviceMusicControlConfig = new DeviceMusicControlConfig();
            DEFAULT_INSTANCE = deviceMusicControlConfig;
            GeneratedMessageLite.registerDefaultInstance(DeviceMusicControlConfig.class, deviceMusicControlConfig);
        }

        private DeviceMusicControlConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearShowControlView() {
            this.showControlView_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        public static DeviceMusicControlConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeviceMusicControlConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceMusicControlConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DeviceMusicControlConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShowControlView(boolean z) {
            this.showControlView_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(int i) {
            this.type_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DeviceMusicControlConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u0007", new Object[]{"type_", "showControlView_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceMusicControlConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DeviceMusicControlConfig.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.DeviceMusicControlConfigOrBuilder
        public boolean getShowControlView() {
            return this.showControlView_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.DeviceMusicControlConfigOrBuilder
        public int getType() {
            return this.type_;
        }

        public static Builder newBuilder(DeviceMusicControlConfig deviceMusicControlConfig) {
            return DEFAULT_INSTANCE.createBuilder(deviceMusicControlConfig);
        }

        public static DeviceMusicControlConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceMusicControlConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DeviceMusicControlConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DeviceMusicControlConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DeviceMusicControlConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeviceMusicControlConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DeviceMusicControlConfig parseFrom(InputStream inputStream) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceMusicControlConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceMusicControlConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DeviceMusicControlConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceMusicControlConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DeviceMusicControlConfigOrBuilder extends MessageLiteOrBuilder {
        boolean getShowControlView();

        int getType();
    }

    public enum ErrorCodeType implements Internal.EnumLite {
        ERROR_CODE_DEFAULT(0),
        ERROR_CODE_SUCCESS(100000),
        ERROR_CODE_BUSY(100005),
        UNRECOGNIZED(-1);

        public static final int ERROR_CODE_BUSY_VALUE = 100005;
        public static final int ERROR_CODE_DEFAULT_VALUE = 0;
        public static final int ERROR_CODE_SUCCESS_VALUE = 100000;
        private static final Internal.EnumLiteMap<ErrorCodeType> internalValueMap = new Internal.EnumLiteMap<ErrorCodeType>() { // from class: com.heytap.wearable.music.proto.MusicProto.ErrorCodeType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ErrorCodeType findValueByNumber(int i) {
                return ErrorCodeType.forNumber(i);
            }
        };
        private final int value;

        public static final class ErrorCodeTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ErrorCodeTypeVerifier();

            private ErrorCodeTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ErrorCodeType.forNumber(i) != null;
            }
        }

        ErrorCodeType(int i) {
            this.value = i;
        }

        public static ErrorCodeType forNumber(int i) {
            if (i == 0) {
                return ERROR_CODE_DEFAULT;
            }
            if (i == 100000) {
                return ERROR_CODE_SUCCESS;
            }
            if (i != 100005) {
                return null;
            }
            return ERROR_CODE_BUSY;
        }

        public static Internal.EnumLiteMap<ErrorCodeType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ErrorCodeTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ErrorCodeType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class MusicBookInfo extends GeneratedMessageLite<MusicBookInfo, Builder> implements MusicBookInfoOrBuilder {
        public static final int BOOK_FILE_FIELD_NUMBER = 1;
        private static final MusicBookInfo DEFAULT_INSTANCE;
        public static final int MUSIC_BOOK_NAME_FIELD_NUMBER = 2;
        private static volatile Parser<MusicBookInfo> PARSER;
        private Internal.ProtobufList<BookFileInfo> bookFile_ = GeneratedMessageLite.emptyProtobufList();
        private String musicBookName_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<MusicBookInfo, Builder> implements MusicBookInfoOrBuilder {
            public Builder addAllBookFile(Iterable<? extends BookFileInfo> iterable) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).addAllBookFile(iterable);
                return this;
            }

            public Builder addBookFile(BookFileInfo bookFileInfo) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).addBookFile(bookFileInfo);
                return this;
            }

            public Builder clearBookFile() {
                copyOnWrite();
                ((MusicBookInfo) this.instance).clearBookFile();
                return this;
            }

            public Builder clearMusicBookName() {
                copyOnWrite();
                ((MusicBookInfo) this.instance).clearMusicBookName();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
            public BookFileInfo getBookFile(int i) {
                return ((MusicBookInfo) this.instance).getBookFile(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
            public int getBookFileCount() {
                return ((MusicBookInfo) this.instance).getBookFileCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
            public List<BookFileInfo> getBookFileList() {
                return Collections.unmodifiableList(((MusicBookInfo) this.instance).getBookFileList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
            public String getMusicBookName() {
                return ((MusicBookInfo) this.instance).getMusicBookName();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
            public ByteString getMusicBookNameBytes() {
                return ((MusicBookInfo) this.instance).getMusicBookNameBytes();
            }

            public Builder removeBookFile(int i) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).removeBookFile(i);
                return this;
            }

            public Builder setBookFile(int i, BookFileInfo bookFileInfo) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).setBookFile(i, bookFileInfo);
                return this;
            }

            public Builder setMusicBookName(String str) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).setMusicBookName(str);
                return this;
            }

            public Builder setMusicBookNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MusicBookInfo) this.instance).setMusicBookNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(MusicBookInfo.DEFAULT_INSTANCE);
            }

            public Builder addBookFile(int i, BookFileInfo bookFileInfo) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).addBookFile(i, bookFileInfo);
                return this;
            }

            public Builder setBookFile(int i, BookFileInfo.Builder builder) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).setBookFile(i, builder.build());
                return this;
            }

            public Builder addBookFile(BookFileInfo.Builder builder) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).addBookFile(builder.build());
                return this;
            }

            public Builder addBookFile(int i, BookFileInfo.Builder builder) {
                copyOnWrite();
                ((MusicBookInfo) this.instance).addBookFile(i, builder.build());
                return this;
            }
        }

        static {
            MusicBookInfo musicBookInfo = new MusicBookInfo();
            DEFAULT_INSTANCE = musicBookInfo;
            GeneratedMessageLite.registerDefaultInstance(MusicBookInfo.class, musicBookInfo);
        }

        private MusicBookInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllBookFile(Iterable<? extends BookFileInfo> iterable) {
            ensureBookFileIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.bookFile_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addBookFile(BookFileInfo bookFileInfo) {
            bookFileInfo.getClass();
            ensureBookFileIsMutable();
            this.bookFile_.add(bookFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBookFile() {
            this.bookFile_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicBookName() {
            this.musicBookName_ = getDefaultInstance().getMusicBookName();
        }

        private void ensureBookFileIsMutable() {
            Internal.ProtobufList<BookFileInfo> protobufList = this.bookFile_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.bookFile_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static MusicBookInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicBookInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicBookInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicBookInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeBookFile(int i) {
            ensureBookFileIsMutable();
            this.bookFile_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBookFile(int i, BookFileInfo bookFileInfo) {
            bookFileInfo.getClass();
            ensureBookFileIsMutable();
            this.bookFile_.set(i, bookFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicBookName(String str) {
            str.getClass();
            this.musicBookName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicBookNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicBookName_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicBookInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"bookFile_", BookFileInfo.class, "musicBookName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicBookInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicBookInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
        public BookFileInfo getBookFile(int i) {
            return this.bookFile_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
        public int getBookFileCount() {
            return this.bookFile_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
        public List<BookFileInfo> getBookFileList() {
            return this.bookFile_;
        }

        public BookFileInfoOrBuilder getBookFileOrBuilder(int i) {
            return this.bookFile_.get(i);
        }

        public List<? extends BookFileInfoOrBuilder> getBookFileOrBuilderList() {
            return this.bookFile_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
        public String getMusicBookName() {
            return this.musicBookName_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicBookInfoOrBuilder
        public ByteString getMusicBookNameBytes() {
            return ByteString.copyFromUtf8(this.musicBookName_);
        }

        public static Builder newBuilder(MusicBookInfo musicBookInfo) {
            return DEFAULT_INSTANCE.createBuilder(musicBookInfo);
        }

        public static MusicBookInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicBookInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicBookInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addBookFile(int i, BookFileInfo bookFileInfo) {
            bookFileInfo.getClass();
            ensureBookFileIsMutable();
            this.bookFile_.add(i, bookFileInfo);
        }

        public static MusicBookInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicBookInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicBookInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicBookInfo parseFrom(InputStream inputStream) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicBookInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicBookInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicBookInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicBookInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicBookInfoOrBuilder extends MessageLiteOrBuilder {
        BookFileInfo getBookFile(int i);

        int getBookFileCount();

        List<BookFileInfo> getBookFileList();

        String getMusicBookName();

        ByteString getMusicBookNameBytes();
    }

    public static final class MusicCloseAction extends GeneratedMessageLite<MusicCloseAction, Builder> implements MusicCloseActionOrBuilder {
        private static final MusicCloseAction DEFAULT_INSTANCE;
        public static final int MUSIC_CLOSE_ACTION_FIELD_NUMBER = 1;
        private static volatile Parser<MusicCloseAction> PARSER;
        private int musicCloseAction_;

        public static final class Builder extends GeneratedMessageLite.Builder<MusicCloseAction, Builder> implements MusicCloseActionOrBuilder {
            public Builder clearMusicCloseAction() {
                copyOnWrite();
                ((MusicCloseAction) this.instance).clearMusicCloseAction();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicCloseActionOrBuilder
            public int getMusicCloseAction() {
                return ((MusicCloseAction) this.instance).getMusicCloseAction();
            }

            public Builder setMusicCloseAction(int i) {
                copyOnWrite();
                ((MusicCloseAction) this.instance).setMusicCloseAction(i);
                return this;
            }

            private Builder() {
                super(MusicCloseAction.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicCloseAction musicCloseAction = new MusicCloseAction();
            DEFAULT_INSTANCE = musicCloseAction;
            GeneratedMessageLite.registerDefaultInstance(MusicCloseAction.class, musicCloseAction);
        }

        private MusicCloseAction() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicCloseAction() {
            this.musicCloseAction_ = 0;
        }

        public static MusicCloseAction getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicCloseAction parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicCloseAction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicCloseAction> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicCloseAction(int i) {
            this.musicCloseAction_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicCloseAction();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"musicCloseAction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicCloseAction> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicCloseAction.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicCloseActionOrBuilder
        public int getMusicCloseAction() {
            return this.musicCloseAction_;
        }

        public static Builder newBuilder(MusicCloseAction musicCloseAction) {
            return DEFAULT_INSTANCE.createBuilder(musicCloseAction);
        }

        public static MusicCloseAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicCloseAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicCloseAction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicCloseAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicCloseAction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicCloseAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicCloseAction parseFrom(InputStream inputStream) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicCloseAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicCloseAction parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicCloseAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicCloseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicCloseActionOrBuilder extends MessageLiteOrBuilder {
        int getMusicCloseAction();
    }

    public enum MusicCmdId implements Internal.EnumLite {
        CMD_ID_MUSIC_CONTROL_UNDEFINE(0),
        CMD_ID_CHANGE_PLAY_STATE(1),
        CMD_ID_PLAY_INFO(2),
        CMD_ID_PLAY_STATE_INFO(3),
        CMD_ID_PLAY_VOLUME(4),
        CMD_ID_CHANGE_PLAY_VOLUME(5),
        CMD_ID_MUSIC_CLOSE(6),
        CMD_ID_SEND_TOTAL_INFO(7),
        CMD_ID_REQUEST_TOTAL_INFO(8),
        CMD_ID_RESPONSE_REQUEST_TOTAL_INFO(9),
        CMD_ID_MUSIC_TRANSFER_REQUEST(10),
        CMD_ID_MUSIC_LIST_INFO(11),
        CMD_ID_MUSIC_DEL_ACTION(12),
        CMD_ID_SYNC_MUSIC_LIST_INFO(13),
        CMD_ID_PLAY_LIST_INFO(14),
        CMD_ID_SYNC_PLAY_LIST_INFO(15),
        CMD_ID_AUTO_MUSIC_CONTROL(16),
        CMD_ID_SLIDE_CHANGE_VOLUME(17),
        CND_ID_CHECK_PERMISSIONS(18),
        CMD_ID_CONTROL_SWITCH(29),
        CMD_ID_MUSIC_CONTROL_STATUS(30),
        UNRECOGNIZED(-1);

        public static final int CMD_ID_AUTO_MUSIC_CONTROL_VALUE = 16;
        public static final int CMD_ID_CHANGE_PLAY_STATE_VALUE = 1;
        public static final int CMD_ID_CHANGE_PLAY_VOLUME_VALUE = 5;
        public static final int CMD_ID_CONTROL_SWITCH_VALUE = 29;
        public static final int CMD_ID_MUSIC_CLOSE_VALUE = 6;
        public static final int CMD_ID_MUSIC_CONTROL_STATUS_VALUE = 30;
        public static final int CMD_ID_MUSIC_CONTROL_UNDEFINE_VALUE = 0;
        public static final int CMD_ID_MUSIC_DEL_ACTION_VALUE = 12;
        public static final int CMD_ID_MUSIC_LIST_INFO_VALUE = 11;
        public static final int CMD_ID_MUSIC_TRANSFER_REQUEST_VALUE = 10;
        public static final int CMD_ID_PLAY_INFO_VALUE = 2;
        public static final int CMD_ID_PLAY_LIST_INFO_VALUE = 14;
        public static final int CMD_ID_PLAY_STATE_INFO_VALUE = 3;
        public static final int CMD_ID_PLAY_VOLUME_VALUE = 4;
        public static final int CMD_ID_REQUEST_TOTAL_INFO_VALUE = 8;
        public static final int CMD_ID_RESPONSE_REQUEST_TOTAL_INFO_VALUE = 9;
        public static final int CMD_ID_SEND_TOTAL_INFO_VALUE = 7;
        public static final int CMD_ID_SLIDE_CHANGE_VOLUME_VALUE = 17;
        public static final int CMD_ID_SYNC_MUSIC_LIST_INFO_VALUE = 13;
        public static final int CMD_ID_SYNC_PLAY_LIST_INFO_VALUE = 15;
        public static final int CND_ID_CHECK_PERMISSIONS_VALUE = 18;
        private static final Internal.EnumLiteMap<MusicCmdId> internalValueMap = new Internal.EnumLiteMap<MusicCmdId>() { // from class: com.heytap.wearable.music.proto.MusicProto.MusicCmdId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MusicCmdId findValueByNumber(int i) {
                return MusicCmdId.forNumber(i);
            }
        };
        private final int value;

        public static final class MusicCmdIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MusicCmdIdVerifier();

            private MusicCmdIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MusicCmdId.forNumber(i) != null;
            }
        }

        MusicCmdId(int i) {
            this.value = i;
        }

        public static MusicCmdId forNumber(int i) {
            if (i == 29) {
                return CMD_ID_CONTROL_SWITCH;
            }
            if (i == 30) {
                return CMD_ID_MUSIC_CONTROL_STATUS;
            }
            switch (i) {
                case 0:
                    return CMD_ID_MUSIC_CONTROL_UNDEFINE;
                case 1:
                    return CMD_ID_CHANGE_PLAY_STATE;
                case 2:
                    return CMD_ID_PLAY_INFO;
                case 3:
                    return CMD_ID_PLAY_STATE_INFO;
                case 4:
                    return CMD_ID_PLAY_VOLUME;
                case 5:
                    return CMD_ID_CHANGE_PLAY_VOLUME;
                case 6:
                    return CMD_ID_MUSIC_CLOSE;
                case 7:
                    return CMD_ID_SEND_TOTAL_INFO;
                case 8:
                    return CMD_ID_REQUEST_TOTAL_INFO;
                case 9:
                    return CMD_ID_RESPONSE_REQUEST_TOTAL_INFO;
                case 10:
                    return CMD_ID_MUSIC_TRANSFER_REQUEST;
                case 11:
                    return CMD_ID_MUSIC_LIST_INFO;
                case 12:
                    return CMD_ID_MUSIC_DEL_ACTION;
                case 13:
                    return CMD_ID_SYNC_MUSIC_LIST_INFO;
                case 14:
                    return CMD_ID_PLAY_LIST_INFO;
                case 15:
                    return CMD_ID_SYNC_PLAY_LIST_INFO;
                case 16:
                    return CMD_ID_AUTO_MUSIC_CONTROL;
                case 17:
                    return CMD_ID_SLIDE_CHANGE_VOLUME;
                case 18:
                    return CND_ID_CHECK_PERMISSIONS;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MusicCmdId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MusicCmdIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MusicCmdId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class MusicControlAction extends GeneratedMessageLite<MusicControlAction, Builder> implements MusicControlActionOrBuilder {
        private static final MusicControlAction DEFAULT_INSTANCE;
        public static final int MUSIC_CONTROL_ACTION_TYPE_FIELD_NUMBER = 1;
        private static volatile Parser<MusicControlAction> PARSER;
        private int musicControlActionType_;

        public static final class Builder extends GeneratedMessageLite.Builder<MusicControlAction, Builder> implements MusicControlActionOrBuilder {
            public Builder clearMusicControlActionType() {
                copyOnWrite();
                ((MusicControlAction) this.instance).clearMusicControlActionType();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicControlActionOrBuilder
            public MusicControlActionType getMusicControlActionType() {
                return ((MusicControlAction) this.instance).getMusicControlActionType();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicControlActionOrBuilder
            public int getMusicControlActionTypeValue() {
                return ((MusicControlAction) this.instance).getMusicControlActionTypeValue();
            }

            public Builder setMusicControlActionType(MusicControlActionType musicControlActionType) {
                copyOnWrite();
                ((MusicControlAction) this.instance).setMusicControlActionType(musicControlActionType);
                return this;
            }

            public Builder setMusicControlActionTypeValue(int i) {
                copyOnWrite();
                ((MusicControlAction) this.instance).setMusicControlActionTypeValue(i);
                return this;
            }

            private Builder() {
                super(MusicControlAction.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicControlAction musicControlAction = new MusicControlAction();
            DEFAULT_INSTANCE = musicControlAction;
            GeneratedMessageLite.registerDefaultInstance(MusicControlAction.class, musicControlAction);
        }

        private MusicControlAction() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicControlActionType() {
            this.musicControlActionType_ = 0;
        }

        public static MusicControlAction getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicControlAction parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicControlAction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicControlAction> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicControlActionType(MusicControlActionType musicControlActionType) {
            this.musicControlActionType_ = musicControlActionType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicControlActionTypeValue(int i) {
            this.musicControlActionType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicControlAction();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"musicControlActionType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicControlAction> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicControlAction.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicControlActionOrBuilder
        public MusicControlActionType getMusicControlActionType() {
            MusicControlActionType musicControlActionTypeForNumber = MusicControlActionType.forNumber(this.musicControlActionType_);
            return musicControlActionTypeForNumber == null ? MusicControlActionType.UNRECOGNIZED : musicControlActionTypeForNumber;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicControlActionOrBuilder
        public int getMusicControlActionTypeValue() {
            return this.musicControlActionType_;
        }

        public static Builder newBuilder(MusicControlAction musicControlAction) {
            return DEFAULT_INSTANCE.createBuilder(musicControlAction);
        }

        public static MusicControlAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicControlAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicControlAction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicControlAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicControlAction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicControlAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicControlAction parseFrom(InputStream inputStream) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicControlAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicControlAction parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicControlAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControlAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicControlActionOrBuilder extends MessageLiteOrBuilder {
        MusicControlActionType getMusicControlActionType();

        int getMusicControlActionTypeValue();
    }

    public enum MusicControlActionType implements Internal.EnumLite {
        MUSIC_ACTION_TYPE_STOP(0),
        MUSIC_ACTION_TYPE_PRE(1),
        MUSIC_ACTION_TYPE_NEXT(2),
        UNRECOGNIZED(-1);

        public static final int MUSIC_ACTION_TYPE_NEXT_VALUE = 2;
        public static final int MUSIC_ACTION_TYPE_PRE_VALUE = 1;
        public static final int MUSIC_ACTION_TYPE_STOP_VALUE = 0;
        private static final Internal.EnumLiteMap<MusicControlActionType> internalValueMap = new Internal.EnumLiteMap<MusicControlActionType>() { // from class: com.heytap.wearable.music.proto.MusicProto.MusicControlActionType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MusicControlActionType findValueByNumber(int i) {
                return MusicControlActionType.forNumber(i);
            }
        };
        private final int value;

        public static final class MusicControlActionTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MusicControlActionTypeVerifier();

            private MusicControlActionTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MusicControlActionType.forNumber(i) != null;
            }
        }

        MusicControlActionType(int i) {
            this.value = i;
        }

        public static MusicControlActionType forNumber(int i) {
            if (i == 0) {
                return MUSIC_ACTION_TYPE_STOP;
            }
            if (i == 1) {
                return MUSIC_ACTION_TYPE_PRE;
            }
            if (i != 2) {
                return null;
            }
            return MUSIC_ACTION_TYPE_NEXT;
        }

        public static Internal.EnumLiteMap<MusicControlActionType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MusicControlActionTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MusicControlActionType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum MusicControlType implements Internal.EnumLite {
        TYPE_REQUEST(0),
        TYPE_SET(1),
        TYPE_RESPONSE(2),
        UNRECOGNIZED(-1);

        public static final int TYPE_REQUEST_VALUE = 0;
        public static final int TYPE_RESPONSE_VALUE = 2;
        public static final int TYPE_SET_VALUE = 1;
        private static final Internal.EnumLiteMap<MusicControlType> internalValueMap = new Internal.EnumLiteMap<MusicControlType>() { // from class: com.heytap.wearable.music.proto.MusicProto.MusicControlType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MusicControlType findValueByNumber(int i) {
                return MusicControlType.forNumber(i);
            }
        };
        private final int value;

        public static final class MusicControlTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MusicControlTypeVerifier();

            private MusicControlTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MusicControlType.forNumber(i) != null;
            }
        }

        MusicControlType(int i) {
            this.value = i;
        }

        public static MusicControlType forNumber(int i) {
            if (i == 0) {
                return TYPE_REQUEST;
            }
            if (i == 1) {
                return TYPE_SET;
            }
            if (i != 2) {
                return null;
            }
            return TYPE_RESPONSE;
        }

        public static Internal.EnumLiteMap<MusicControlType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MusicControlTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MusicControlType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class MusicControllerStatus extends GeneratedMessageLite<MusicControllerStatus, Builder> implements MusicControllerStatusOrBuilder {
        private static final MusicControllerStatus DEFAULT_INSTANCE;
        public static final int IS_FOREGROUND_FIELD_NUMBER = 1;
        private static volatile Parser<MusicControllerStatus> PARSER;
        private boolean isForeground_;

        public static final class Builder extends GeneratedMessageLite.Builder<MusicControllerStatus, Builder> implements MusicControllerStatusOrBuilder {
            public Builder clearIsForeground() {
                copyOnWrite();
                ((MusicControllerStatus) this.instance).clearIsForeground();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicControllerStatusOrBuilder
            public boolean getIsForeground() {
                return ((MusicControllerStatus) this.instance).getIsForeground();
            }

            public Builder setIsForeground(boolean z) {
                copyOnWrite();
                ((MusicControllerStatus) this.instance).setIsForeground(z);
                return this;
            }

            private Builder() {
                super(MusicControllerStatus.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicControllerStatus musicControllerStatus = new MusicControllerStatus();
            DEFAULT_INSTANCE = musicControllerStatus;
            GeneratedMessageLite.registerDefaultInstance(MusicControllerStatus.class, musicControllerStatus);
        }

        private MusicControllerStatus() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsForeground() {
            this.isForeground_ = false;
        }

        public static MusicControllerStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicControllerStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicControllerStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicControllerStatus> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsForeground(boolean z) {
            this.isForeground_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicControllerStatus();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"isForeground_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicControllerStatus> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicControllerStatus.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicControllerStatusOrBuilder
        public boolean getIsForeground() {
            return this.isForeground_;
        }

        public static Builder newBuilder(MusicControllerStatus musicControllerStatus) {
            return DEFAULT_INSTANCE.createBuilder(musicControllerStatus);
        }

        public static MusicControllerStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicControllerStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicControllerStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicControllerStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicControllerStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicControllerStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicControllerStatus parseFrom(InputStream inputStream) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicControllerStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicControllerStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicControllerStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicControllerStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicControllerStatusOrBuilder extends MessageLiteOrBuilder {
        boolean getIsForeground();
    }

    public static final class MusicFileInfo extends GeneratedMessageLite<MusicFileInfo, Builder> implements MusicFileInfoOrBuilder {
        private static final MusicFileInfo DEFAULT_INSTANCE;
        public static final int MUSIC_ALBUM_FIELD_NUMBER = 4;
        public static final int MUSIC_ARTIST_FIELD_NUMBER = 3;
        public static final int MUSIC_NAME_FIELD_NUMBER = 1;
        public static final int MUSIC_TITLE_FIELD_NUMBER = 2;
        private static volatile Parser<MusicFileInfo> PARSER;
        private String musicName_ = "";
        private String musicTitle_ = "";
        private String musicArtist_ = "";
        private String musicAlbum_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<MusicFileInfo, Builder> implements MusicFileInfoOrBuilder {
            public Builder clearMusicAlbum() {
                copyOnWrite();
                ((MusicFileInfo) this.instance).clearMusicAlbum();
                return this;
            }

            public Builder clearMusicArtist() {
                copyOnWrite();
                ((MusicFileInfo) this.instance).clearMusicArtist();
                return this;
            }

            public Builder clearMusicName() {
                copyOnWrite();
                ((MusicFileInfo) this.instance).clearMusicName();
                return this;
            }

            public Builder clearMusicTitle() {
                copyOnWrite();
                ((MusicFileInfo) this.instance).clearMusicTitle();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public String getMusicAlbum() {
                return ((MusicFileInfo) this.instance).getMusicAlbum();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public ByteString getMusicAlbumBytes() {
                return ((MusicFileInfo) this.instance).getMusicAlbumBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public String getMusicArtist() {
                return ((MusicFileInfo) this.instance).getMusicArtist();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public ByteString getMusicArtistBytes() {
                return ((MusicFileInfo) this.instance).getMusicArtistBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public String getMusicName() {
                return ((MusicFileInfo) this.instance).getMusicName();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public ByteString getMusicNameBytes() {
                return ((MusicFileInfo) this.instance).getMusicNameBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public String getMusicTitle() {
                return ((MusicFileInfo) this.instance).getMusicTitle();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
            public ByteString getMusicTitleBytes() {
                return ((MusicFileInfo) this.instance).getMusicTitleBytes();
            }

            public Builder setMusicAlbum(String str) {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicAlbum(str);
                return this;
            }

            public Builder setMusicAlbumBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicAlbumBytes(byteString);
                return this;
            }

            public Builder setMusicArtist(String str) {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicArtist(str);
                return this;
            }

            public Builder setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicArtistBytes(byteString);
                return this;
            }

            public Builder setMusicName(String str) {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicName(str);
                return this;
            }

            public Builder setMusicNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicNameBytes(byteString);
                return this;
            }

            public Builder setMusicTitle(String str) {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicTitle(str);
                return this;
            }

            public Builder setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((MusicFileInfo) this.instance).setMusicTitleBytes(byteString);
                return this;
            }

            private Builder() {
                super(MusicFileInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicFileInfo musicFileInfo = new MusicFileInfo();
            DEFAULT_INSTANCE = musicFileInfo;
            GeneratedMessageLite.registerDefaultInstance(MusicFileInfo.class, musicFileInfo);
        }

        private MusicFileInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicAlbum() {
            this.musicAlbum_ = getDefaultInstance().getMusicAlbum();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicArtist() {
            this.musicArtist_ = getDefaultInstance().getMusicArtist();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicName() {
            this.musicName_ = getDefaultInstance().getMusicName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicTitle() {
            this.musicTitle_ = getDefaultInstance().getMusicTitle();
        }

        public static MusicFileInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicFileInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicFileInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicFileInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAlbum(String str) {
            str.getClass();
            this.musicAlbum_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAlbumBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicAlbum_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtist(String str) {
            str.getClass();
            this.musicArtist_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicArtist_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicName(String str) {
            str.getClass();
            this.musicName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitle(String str) {
            str.getClass();
            this.musicTitle_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicTitle_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicFileInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"musicName_", "musicTitle_", "musicArtist_", "musicAlbum_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicFileInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicFileInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public String getMusicAlbum() {
            return this.musicAlbum_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public ByteString getMusicAlbumBytes() {
            return ByteString.copyFromUtf8(this.musicAlbum_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public String getMusicArtist() {
            return this.musicArtist_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public ByteString getMusicArtistBytes() {
            return ByteString.copyFromUtf8(this.musicArtist_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public String getMusicName() {
            return this.musicName_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public ByteString getMusicNameBytes() {
            return ByteString.copyFromUtf8(this.musicName_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public String getMusicTitle() {
            return this.musicTitle_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicFileInfoOrBuilder
        public ByteString getMusicTitleBytes() {
            return ByteString.copyFromUtf8(this.musicTitle_);
        }

        public static Builder newBuilder(MusicFileInfo musicFileInfo) {
            return DEFAULT_INSTANCE.createBuilder(musicFileInfo);
        }

        public static MusicFileInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicFileInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicFileInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicFileInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicFileInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicFileInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicFileInfo parseFrom(InputStream inputStream) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicFileInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicFileInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicFileInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicFileInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicFileInfoOrBuilder extends MessageLiteOrBuilder {
        String getMusicAlbum();

        ByteString getMusicAlbumBytes();

        String getMusicArtist();

        ByteString getMusicArtistBytes();

        String getMusicName();

        ByteString getMusicNameBytes();

        String getMusicTitle();

        ByteString getMusicTitleBytes();
    }

    public enum MusicServiceId implements Internal.EnumLite {
        SERVICE_ID_UNDEFINE(0),
        SERVICE_ID_MUSIC(8),
        UNRECOGNIZED(-1);

        public static final int SERVICE_ID_MUSIC_VALUE = 8;
        public static final int SERVICE_ID_UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<MusicServiceId> internalValueMap = new Internal.EnumLiteMap<MusicServiceId>() { // from class: com.heytap.wearable.music.proto.MusicProto.MusicServiceId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MusicServiceId findValueByNumber(int i) {
                return MusicServiceId.forNumber(i);
            }
        };
        private final int value;

        public static final class MusicServiceIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MusicServiceIdVerifier();

            private MusicServiceIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MusicServiceId.forNumber(i) != null;
            }
        }

        MusicServiceId(int i) {
            this.value = i;
        }

        public static MusicServiceId forNumber(int i) {
            if (i == 0) {
                return SERVICE_ID_UNDEFINE;
            }
            if (i != 8) {
                return null;
            }
            return SERVICE_ID_MUSIC;
        }

        public static Internal.EnumLiteMap<MusicServiceId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MusicServiceIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MusicServiceId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class MusicSyncHeapInfo extends GeneratedMessageLite<MusicSyncHeapInfo, Builder> implements MusicSyncHeapInfoOrBuilder {
        private static final MusicSyncHeapInfo DEFAULT_INSTANCE;
        public static final int FILE_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<MusicSyncHeapInfo> PARSER;
        private int fileTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<MusicSyncHeapInfo, Builder> implements MusicSyncHeapInfoOrBuilder {
            public Builder clearFileTotal() {
                copyOnWrite();
                ((MusicSyncHeapInfo) this.instance).clearFileTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicSyncHeapInfoOrBuilder
            public int getFileTotal() {
                return ((MusicSyncHeapInfo) this.instance).getFileTotal();
            }

            public Builder setFileTotal(int i) {
                copyOnWrite();
                ((MusicSyncHeapInfo) this.instance).setFileTotal(i);
                return this;
            }

            private Builder() {
                super(MusicSyncHeapInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicSyncHeapInfo musicSyncHeapInfo = new MusicSyncHeapInfo();
            DEFAULT_INSTANCE = musicSyncHeapInfo;
            GeneratedMessageLite.registerDefaultInstance(MusicSyncHeapInfo.class, musicSyncHeapInfo);
        }

        private MusicSyncHeapInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileTotal() {
            this.fileTotal_ = 0;
        }

        public static MusicSyncHeapInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicSyncHeapInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicSyncHeapInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicSyncHeapInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileTotal(int i) {
            this.fileTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicSyncHeapInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"fileTotal_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicSyncHeapInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicSyncHeapInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicSyncHeapInfoOrBuilder
        public int getFileTotal() {
            return this.fileTotal_;
        }

        public static Builder newBuilder(MusicSyncHeapInfo musicSyncHeapInfo) {
            return DEFAULT_INSTANCE.createBuilder(musicSyncHeapInfo);
        }

        public static MusicSyncHeapInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicSyncHeapInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicSyncHeapInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicSyncHeapInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicSyncHeapInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicSyncHeapInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicSyncHeapInfo parseFrom(InputStream inputStream) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicSyncHeapInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicSyncHeapInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicSyncHeapInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicSyncHeapInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicSyncHeapInfoOrBuilder extends MessageLiteOrBuilder {
        int getFileTotal();
    }

    public static final class MusicTransErrorCode extends GeneratedMessageLite<MusicTransErrorCode, Builder> implements MusicTransErrorCodeOrBuilder {
        private static final MusicTransErrorCode DEFAULT_INSTANCE;
        public static final int ERRORCODE_FIELD_NUMBER = 1;
        private static volatile Parser<MusicTransErrorCode> PARSER;
        private int errorCode_;

        public static final class Builder extends GeneratedMessageLite.Builder<MusicTransErrorCode, Builder> implements MusicTransErrorCodeOrBuilder {
            public Builder clearErrorCode() {
                copyOnWrite();
                ((MusicTransErrorCode) this.instance).clearErrorCode();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.MusicTransErrorCodeOrBuilder
            public int getErrorCode() {
                return ((MusicTransErrorCode) this.instance).getErrorCode();
            }

            public Builder setErrorCode(int i) {
                copyOnWrite();
                ((MusicTransErrorCode) this.instance).setErrorCode(i);
                return this;
            }

            private Builder() {
                super(MusicTransErrorCode.DEFAULT_INSTANCE);
            }
        }

        static {
            MusicTransErrorCode musicTransErrorCode = new MusicTransErrorCode();
            DEFAULT_INSTANCE = musicTransErrorCode;
            GeneratedMessageLite.registerDefaultInstance(MusicTransErrorCode.class, musicTransErrorCode);
        }

        private MusicTransErrorCode() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorCode() {
            this.errorCode_ = 0;
        }

        public static MusicTransErrorCode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MusicTransErrorCode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicTransErrorCode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MusicTransErrorCode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCode(int i) {
            this.errorCode_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MusicTransErrorCode();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"errorCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MusicTransErrorCode> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MusicTransErrorCode.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.MusicTransErrorCodeOrBuilder
        public int getErrorCode() {
            return this.errorCode_;
        }

        public static Builder newBuilder(MusicTransErrorCode musicTransErrorCode) {
            return DEFAULT_INSTANCE.createBuilder(musicTransErrorCode);
        }

        public static MusicTransErrorCode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicTransErrorCode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MusicTransErrorCode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MusicTransErrorCode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MusicTransErrorCode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MusicTransErrorCode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MusicTransErrorCode parseFrom(InputStream inputStream) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MusicTransErrorCode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MusicTransErrorCode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MusicTransErrorCode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MusicTransErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MusicTransErrorCodeOrBuilder extends MessageLiteOrBuilder {
        int getErrorCode();
    }

    public static final class PlayInfo extends GeneratedMessageLite<PlayInfo, Builder> implements PlayInfoOrBuilder {
        private static final PlayInfo DEFAULT_INSTANCE;
        public static final int DURATION_FIELD_NUMBER = 6;
        public static final int MUSIC_ALBUM_FIELD_NUMBER = 3;
        public static final int MUSIC_APP_NAME_FIELD_NUMBER = 5;
        public static final int MUSIC_ARTIST_FIELD_NUMBER = 2;
        public static final int MUSIC_PACKAGENAME_FIELD_NUMBER = 4;
        public static final int MUSIC_TITLE_FIELD_NUMBER = 1;
        private static volatile Parser<PlayInfo> PARSER = null;
        public static final int SIGNATURES_FIELD_NUMBER = 7;
        public static final int SUPPORTNEXT_FIELD_NUMBER = 10;
        public static final int SUPPORTPLAYPAUSE_FIELD_NUMBER = 8;
        public static final int SUPPORTPREVIOUS_FIELD_NUMBER = 9;
        private int duration_;
        private boolean supportNext_;
        private boolean supportPlayPause_;
        private boolean supportPrevious_;
        private String musicTitle_ = "";
        private String musicArtist_ = "";
        private String musicAlbum_ = "";
        private String musicPackageName_ = "";
        private String musicAppName_ = "";
        private Internal.ProtobufList<ByteString> signatures_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<PlayInfo, Builder> implements PlayInfoOrBuilder {
            public Builder addAllSignatures(Iterable<? extends ByteString> iterable) {
                copyOnWrite();
                ((PlayInfo) this.instance).addAllSignatures(iterable);
                return this;
            }

            public Builder addSignatures(ByteString byteString) {
                copyOnWrite();
                ((PlayInfo) this.instance).addSignatures(byteString);
                return this;
            }

            public Builder clearDuration() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearDuration();
                return this;
            }

            public Builder clearMusicAlbum() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearMusicAlbum();
                return this;
            }

            public Builder clearMusicAppName() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearMusicAppName();
                return this;
            }

            public Builder clearMusicArtist() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearMusicArtist();
                return this;
            }

            public Builder clearMusicPackageName() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearMusicPackageName();
                return this;
            }

            public Builder clearMusicTitle() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearMusicTitle();
                return this;
            }

            public Builder clearSignatures() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearSignatures();
                return this;
            }

            public Builder clearSupportNext() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearSupportNext();
                return this;
            }

            public Builder clearSupportPlayPause() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearSupportPlayPause();
                return this;
            }

            public Builder clearSupportPrevious() {
                copyOnWrite();
                ((PlayInfo) this.instance).clearSupportPrevious();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public int getDuration() {
                return ((PlayInfo) this.instance).getDuration();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public String getMusicAlbum() {
                return ((PlayInfo) this.instance).getMusicAlbum();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getMusicAlbumBytes() {
                return ((PlayInfo) this.instance).getMusicAlbumBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public String getMusicAppName() {
                return ((PlayInfo) this.instance).getMusicAppName();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getMusicAppNameBytes() {
                return ((PlayInfo) this.instance).getMusicAppNameBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public String getMusicArtist() {
                return ((PlayInfo) this.instance).getMusicArtist();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getMusicArtistBytes() {
                return ((PlayInfo) this.instance).getMusicArtistBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public String getMusicPackageName() {
                return ((PlayInfo) this.instance).getMusicPackageName();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getMusicPackageNameBytes() {
                return ((PlayInfo) this.instance).getMusicPackageNameBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public String getMusicTitle() {
                return ((PlayInfo) this.instance).getMusicTitle();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getMusicTitleBytes() {
                return ((PlayInfo) this.instance).getMusicTitleBytes();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public ByteString getSignatures(int i) {
                return ((PlayInfo) this.instance).getSignatures(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public int getSignaturesCount() {
                return ((PlayInfo) this.instance).getSignaturesCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public List<ByteString> getSignaturesList() {
                return Collections.unmodifiableList(((PlayInfo) this.instance).getSignaturesList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public boolean getSupportNext() {
                return ((PlayInfo) this.instance).getSupportNext();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public boolean getSupportPlayPause() {
                return ((PlayInfo) this.instance).getSupportPlayPause();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
            public boolean getSupportPrevious() {
                return ((PlayInfo) this.instance).getSupportPrevious();
            }

            public Builder setDuration(int i) {
                copyOnWrite();
                ((PlayInfo) this.instance).setDuration(i);
                return this;
            }

            public Builder setMusicAlbum(String str) {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicAlbum(str);
                return this;
            }

            public Builder setMusicAlbumBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicAlbumBytes(byteString);
                return this;
            }

            public Builder setMusicAppName(String str) {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicAppName(str);
                return this;
            }

            public Builder setMusicAppNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicAppNameBytes(byteString);
                return this;
            }

            public Builder setMusicArtist(String str) {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicArtist(str);
                return this;
            }

            public Builder setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicArtistBytes(byteString);
                return this;
            }

            public Builder setMusicPackageName(String str) {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicPackageName(str);
                return this;
            }

            public Builder setMusicPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicPackageNameBytes(byteString);
                return this;
            }

            public Builder setMusicTitle(String str) {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicTitle(str);
                return this;
            }

            public Builder setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlayInfo) this.instance).setMusicTitleBytes(byteString);
                return this;
            }

            public Builder setSignatures(int i, ByteString byteString) {
                copyOnWrite();
                ((PlayInfo) this.instance).setSignatures(i, byteString);
                return this;
            }

            public Builder setSupportNext(boolean z) {
                copyOnWrite();
                ((PlayInfo) this.instance).setSupportNext(z);
                return this;
            }

            public Builder setSupportPlayPause(boolean z) {
                copyOnWrite();
                ((PlayInfo) this.instance).setSupportPlayPause(z);
                return this;
            }

            public Builder setSupportPrevious(boolean z) {
                copyOnWrite();
                ((PlayInfo) this.instance).setSupportPrevious(z);
                return this;
            }

            private Builder() {
                super(PlayInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            PlayInfo playInfo = new PlayInfo();
            DEFAULT_INSTANCE = playInfo;
            GeneratedMessageLite.registerDefaultInstance(PlayInfo.class, playInfo);
        }

        private PlayInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSignatures(Iterable<? extends ByteString> iterable) {
            ensureSignaturesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.signatures_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSignatures(ByteString byteString) {
            byteString.getClass();
            ensureSignaturesIsMutable();
            this.signatures_.add(byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDuration() {
            this.duration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicAlbum() {
            this.musicAlbum_ = getDefaultInstance().getMusicAlbum();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicAppName() {
            this.musicAppName_ = getDefaultInstance().getMusicAppName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicArtist() {
            this.musicArtist_ = getDefaultInstance().getMusicArtist();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicPackageName() {
            this.musicPackageName_ = getDefaultInstance().getMusicPackageName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicTitle() {
            this.musicTitle_ = getDefaultInstance().getMusicTitle();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSignatures() {
            this.signatures_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSupportNext() {
            this.supportNext_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSupportPlayPause() {
            this.supportPlayPause_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSupportPrevious() {
            this.supportPrevious_ = false;
        }

        private void ensureSignaturesIsMutable() {
            Internal.ProtobufList<ByteString> protobufList = this.signatures_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.signatures_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static PlayInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PlayInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlayInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PlayInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDuration(int i) {
            this.duration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAlbum(String str) {
            str.getClass();
            this.musicAlbum_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAlbumBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicAlbum_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAppName(String str) {
            str.getClass();
            this.musicAppName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicAppNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicAppName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtist(String str) {
            str.getClass();
            this.musicArtist_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicArtistBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicArtist_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicPackageName(String str) {
            str.getClass();
            this.musicPackageName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicPackageName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitle(String str) {
            str.getClass();
            this.musicTitle_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicTitleBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.musicTitle_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSignatures(int i, ByteString byteString) {
            byteString.getClass();
            ensureSignaturesIsMutable();
            this.signatures_.set(i, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSupportNext(boolean z) {
            this.supportNext_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSupportPlayPause(boolean z) {
            this.supportPlayPause_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSupportPrevious(boolean z) {
            this.supportPrevious_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PlayInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\n\n\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0004\u0007\u001c\b\u0007\t\u0007\n\u0007", new Object[]{"musicTitle_", "musicArtist_", "musicAlbum_", "musicPackageName_", "musicAppName_", "duration_", "signatures_", "supportPlayPause_", "supportPrevious_", "supportNext_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PlayInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public int getDuration() {
            return this.duration_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public String getMusicAlbum() {
            return this.musicAlbum_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getMusicAlbumBytes() {
            return ByteString.copyFromUtf8(this.musicAlbum_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public String getMusicAppName() {
            return this.musicAppName_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getMusicAppNameBytes() {
            return ByteString.copyFromUtf8(this.musicAppName_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public String getMusicArtist() {
            return this.musicArtist_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getMusicArtistBytes() {
            return ByteString.copyFromUtf8(this.musicArtist_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public String getMusicPackageName() {
            return this.musicPackageName_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getMusicPackageNameBytes() {
            return ByteString.copyFromUtf8(this.musicPackageName_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public String getMusicTitle() {
            return this.musicTitle_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getMusicTitleBytes() {
            return ByteString.copyFromUtf8(this.musicTitle_);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public ByteString getSignatures(int i) {
            return this.signatures_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public int getSignaturesCount() {
            return this.signatures_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public List<ByteString> getSignaturesList() {
            return this.signatures_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public boolean getSupportNext() {
            return this.supportNext_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public boolean getSupportPlayPause() {
            return this.supportPlayPause_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayInfoOrBuilder
        public boolean getSupportPrevious() {
            return this.supportPrevious_;
        }

        public static Builder newBuilder(PlayInfo playInfo) {
            return DEFAULT_INSTANCE.createBuilder(playInfo);
        }

        public static PlayInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlayInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PlayInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PlayInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PlayInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PlayInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PlayInfo parseFrom(InputStream inputStream) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlayInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlayInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PlayInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PlayInfoOrBuilder extends MessageLiteOrBuilder {
        int getDuration();

        String getMusicAlbum();

        ByteString getMusicAlbumBytes();

        String getMusicAppName();

        ByteString getMusicAppNameBytes();

        String getMusicArtist();

        ByteString getMusicArtistBytes();

        String getMusicPackageName();

        ByteString getMusicPackageNameBytes();

        String getMusicTitle();

        ByteString getMusicTitleBytes();

        ByteString getSignatures(int i);

        int getSignaturesCount();

        List<ByteString> getSignaturesList();

        boolean getSupportNext();

        boolean getSupportPlayPause();

        boolean getSupportPrevious();
    }

    public static final class PlayState extends GeneratedMessageLite<PlayState, Builder> implements PlayStateOrBuilder {
        private static final PlayState DEFAULT_INSTANCE;
        private static volatile Parser<PlayState> PARSER = null;
        public static final int PLAY_STATE_TYPE_FIELD_NUMBER = 1;
        public static final int POSITION_FIELD_NUMBER = 2;
        public static final int SPEED_FIELD_NUMBER = 3;
        private int playStateType_;
        private int position_;
        private int speed_;

        public static final class Builder extends GeneratedMessageLite.Builder<PlayState, Builder> implements PlayStateOrBuilder {
            public Builder clearPlayStateType() {
                copyOnWrite();
                ((PlayState) this.instance).clearPlayStateType();
                return this;
            }

            public Builder clearPosition() {
                copyOnWrite();
                ((PlayState) this.instance).clearPosition();
                return this;
            }

            public Builder clearSpeed() {
                copyOnWrite();
                ((PlayState) this.instance).clearSpeed();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
            public PlayStateType getPlayStateType() {
                return ((PlayState) this.instance).getPlayStateType();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
            public int getPlayStateTypeValue() {
                return ((PlayState) this.instance).getPlayStateTypeValue();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
            public int getPosition() {
                return ((PlayState) this.instance).getPosition();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
            public int getSpeed() {
                return ((PlayState) this.instance).getSpeed();
            }

            public Builder setPlayStateType(PlayStateType playStateType) {
                copyOnWrite();
                ((PlayState) this.instance).setPlayStateType(playStateType);
                return this;
            }

            public Builder setPlayStateTypeValue(int i) {
                copyOnWrite();
                ((PlayState) this.instance).setPlayStateTypeValue(i);
                return this;
            }

            public Builder setPosition(int i) {
                copyOnWrite();
                ((PlayState) this.instance).setPosition(i);
                return this;
            }

            public Builder setSpeed(int i) {
                copyOnWrite();
                ((PlayState) this.instance).setSpeed(i);
                return this;
            }

            private Builder() {
                super(PlayState.DEFAULT_INSTANCE);
            }
        }

        static {
            PlayState playState = new PlayState();
            DEFAULT_INSTANCE = playState;
            GeneratedMessageLite.registerDefaultInstance(PlayState.class, playState);
        }

        private PlayState() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlayStateType() {
            this.playStateType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPosition() {
            this.position_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSpeed() {
            this.speed_ = 0;
        }

        public static PlayState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PlayState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PlayState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlayState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PlayState> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayStateType(PlayStateType playStateType) {
            this.playStateType_ = playStateType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayStateTypeValue(int i) {
            this.playStateType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPosition(int i) {
            this.position_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpeed(int i) {
            this.speed_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PlayState();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u0004\u0003\u0004", new Object[]{"playStateType_", "position_", "speed_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayState> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PlayState.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
        public PlayStateType getPlayStateType() {
            PlayStateType playStateTypeForNumber = PlayStateType.forNumber(this.playStateType_);
            return playStateTypeForNumber == null ? PlayStateType.UNRECOGNIZED : playStateTypeForNumber;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
        public int getPlayStateTypeValue() {
            return this.playStateType_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
        public int getPosition() {
            return this.position_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.PlayStateOrBuilder
        public int getSpeed() {
            return this.speed_;
        }

        public static Builder newBuilder(PlayState playState) {
            return DEFAULT_INSTANCE.createBuilder(playState);
        }

        public static PlayState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlayState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PlayState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PlayState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PlayState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PlayState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PlayState parseFrom(InputStream inputStream) throws IOException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlayState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlayState parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PlayState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlayState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PlayStateOrBuilder extends MessageLiteOrBuilder {
        PlayStateType getPlayStateType();

        int getPlayStateTypeValue();

        int getPosition();

        int getSpeed();
    }

    public enum PlayStateType implements Internal.EnumLite {
        PLAY_STATE_PLAYING(0),
        PLAY_STATE_STOP(1),
        PLAY_STATE_CACHE_ING(2),
        UNRECOGNIZED(-1);

        public static final int PLAY_STATE_CACHE_ING_VALUE = 2;
        public static final int PLAY_STATE_PLAYING_VALUE = 0;
        public static final int PLAY_STATE_STOP_VALUE = 1;
        private static final Internal.EnumLiteMap<PlayStateType> internalValueMap = new Internal.EnumLiteMap<PlayStateType>() { // from class: com.heytap.wearable.music.proto.MusicProto.PlayStateType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PlayStateType findValueByNumber(int i) {
                return PlayStateType.forNumber(i);
            }
        };
        private final int value;

        public static final class PlayStateTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new PlayStateTypeVerifier();

            private PlayStateTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return PlayStateType.forNumber(i) != null;
            }
        }

        PlayStateType(int i) {
            this.value = i;
        }

        public static PlayStateType forNumber(int i) {
            if (i == 0) {
                return PLAY_STATE_PLAYING;
            }
            if (i == 1) {
                return PLAY_STATE_STOP;
            }
            if (i != 2) {
                return null;
            }
            return PLAY_STATE_CACHE_ING;
        }

        public static Internal.EnumLiteMap<PlayStateType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PlayStateTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static PlayStateType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ReqSyncMusicBook extends GeneratedMessageLite<ReqSyncMusicBook, Builder> implements ReqSyncMusicBookOrBuilder {
        public static final int DATA_INDEX_FIELD_NUMBER = 2;
        private static final ReqSyncMusicBook DEFAULT_INSTANCE;
        public static final int MUSIC_BOOK_FIELD_NUMBER = 3;
        public static final int PACK_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<ReqSyncMusicBook> PARSER;
        private int dataIndex_;
        private Internal.ProtobufList<MusicBookInfo> musicBook_ = GeneratedMessageLite.emptyProtobufList();
        private int packTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<ReqSyncMusicBook, Builder> implements ReqSyncMusicBookOrBuilder {
            public Builder addAllMusicBook(Iterable<? extends MusicBookInfo> iterable) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).addAllMusicBook(iterable);
                return this;
            }

            public Builder addMusicBook(MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).addMusicBook(musicBookInfo);
                return this;
            }

            public Builder clearDataIndex() {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).clearDataIndex();
                return this;
            }

            public Builder clearMusicBook() {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).clearMusicBook();
                return this;
            }

            public Builder clearPackTotal() {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).clearPackTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
            public int getDataIndex() {
                return ((ReqSyncMusicBook) this.instance).getDataIndex();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
            public MusicBookInfo getMusicBook(int i) {
                return ((ReqSyncMusicBook) this.instance).getMusicBook(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
            public int getMusicBookCount() {
                return ((ReqSyncMusicBook) this.instance).getMusicBookCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
            public List<MusicBookInfo> getMusicBookList() {
                return Collections.unmodifiableList(((ReqSyncMusicBook) this.instance).getMusicBookList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
            public int getPackTotal() {
                return ((ReqSyncMusicBook) this.instance).getPackTotal();
            }

            public Builder removeMusicBook(int i) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).removeMusicBook(i);
                return this;
            }

            public Builder setDataIndex(int i) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).setDataIndex(i);
                return this;
            }

            public Builder setMusicBook(int i, MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).setMusicBook(i, musicBookInfo);
                return this;
            }

            public Builder setPackTotal(int i) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).setPackTotal(i);
                return this;
            }

            private Builder() {
                super(ReqSyncMusicBook.DEFAULT_INSTANCE);
            }

            public Builder addMusicBook(int i, MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).addMusicBook(i, musicBookInfo);
                return this;
            }

            public Builder setMusicBook(int i, MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).setMusicBook(i, builder.build());
                return this;
            }

            public Builder addMusicBook(MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).addMusicBook(builder.build());
                return this;
            }

            public Builder addMusicBook(int i, MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((ReqSyncMusicBook) this.instance).addMusicBook(i, builder.build());
                return this;
            }
        }

        static {
            ReqSyncMusicBook reqSyncMusicBook = new ReqSyncMusicBook();
            DEFAULT_INSTANCE = reqSyncMusicBook;
            GeneratedMessageLite.registerDefaultInstance(ReqSyncMusicBook.class, reqSyncMusicBook);
        }

        private ReqSyncMusicBook() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMusicBook(Iterable<? extends MusicBookInfo> iterable) {
            ensureMusicBookIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.musicBook_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicBook(MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.add(musicBookInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataIndex() {
            this.dataIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicBook() {
            this.musicBook_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackTotal() {
            this.packTotal_ = 0;
        }

        private void ensureMusicBookIsMutable() {
            Internal.ProtobufList<MusicBookInfo> protobufList = this.musicBook_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.musicBook_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static ReqSyncMusicBook getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ReqSyncMusicBook parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReqSyncMusicBook parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ReqSyncMusicBook> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMusicBook(int i) {
            ensureMusicBookIsMutable();
            this.musicBook_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataIndex(int i) {
            this.dataIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicBook(int i, MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.set(i, musicBookInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackTotal(int i) {
            this.packTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ReqSyncMusicBook();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"packTotal_", "dataIndex_", "musicBook_", MusicBookInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ReqSyncMusicBook> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ReqSyncMusicBook.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
        public int getDataIndex() {
            return this.dataIndex_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
        public MusicBookInfo getMusicBook(int i) {
            return this.musicBook_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
        public int getMusicBookCount() {
            return this.musicBook_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
        public List<MusicBookInfo> getMusicBookList() {
            return this.musicBook_;
        }

        public MusicBookInfoOrBuilder getMusicBookOrBuilder(int i) {
            return this.musicBook_.get(i);
        }

        public List<? extends MusicBookInfoOrBuilder> getMusicBookOrBuilderList() {
            return this.musicBook_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ReqSyncMusicBookOrBuilder
        public int getPackTotal() {
            return this.packTotal_;
        }

        public static Builder newBuilder(ReqSyncMusicBook reqSyncMusicBook) {
            return DEFAULT_INSTANCE.createBuilder(reqSyncMusicBook);
        }

        public static ReqSyncMusicBook parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ReqSyncMusicBook parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ReqSyncMusicBook parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicBook(int i, MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.add(i, musicBookInfo);
        }

        public static ReqSyncMusicBook parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ReqSyncMusicBook parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ReqSyncMusicBook parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ReqSyncMusicBook parseFrom(InputStream inputStream) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReqSyncMusicBook parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ReqSyncMusicBook parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ReqSyncMusicBook parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ReqSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ReqSyncMusicBookOrBuilder extends MessageLiteOrBuilder {
        int getDataIndex();

        MusicBookInfo getMusicBook(int i);

        int getMusicBookCount();

        List<MusicBookInfo> getMusicBookList();

        int getPackTotal();
    }

    public static final class RequestTotalInfo extends GeneratedMessageLite<RequestTotalInfo, Builder> implements RequestTotalInfoOrBuilder {
        private static final RequestTotalInfo DEFAULT_INSTANCE;
        private static volatile Parser<RequestTotalInfo> PARSER = null;
        public static final int REQUEST_TOTAL_INFO_FIELD_NUMBER = 1;
        private boolean requestTotalInfo_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestTotalInfo, Builder> implements RequestTotalInfoOrBuilder {
            public Builder clearRequestTotalInfo() {
                copyOnWrite();
                ((RequestTotalInfo) this.instance).clearRequestTotalInfo();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RequestTotalInfoOrBuilder
            public boolean getRequestTotalInfo() {
                return ((RequestTotalInfo) this.instance).getRequestTotalInfo();
            }

            public Builder setRequestTotalInfo(boolean z) {
                copyOnWrite();
                ((RequestTotalInfo) this.instance).setRequestTotalInfo(z);
                return this;
            }

            private Builder() {
                super(RequestTotalInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            RequestTotalInfo requestTotalInfo = new RequestTotalInfo();
            DEFAULT_INSTANCE = requestTotalInfo;
            GeneratedMessageLite.registerDefaultInstance(RequestTotalInfo.class, requestTotalInfo);
        }

        private RequestTotalInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestTotalInfo() {
            this.requestTotalInfo_ = false;
        }

        public static RequestTotalInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestTotalInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestTotalInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RequestTotalInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestTotalInfo(boolean z) {
            this.requestTotalInfo_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new RequestTotalInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"requestTotalInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RequestTotalInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RequestTotalInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.RequestTotalInfoOrBuilder
        public boolean getRequestTotalInfo() {
            return this.requestTotalInfo_;
        }

        public static Builder newBuilder(RequestTotalInfo requestTotalInfo) {
            return DEFAULT_INSTANCE.createBuilder(requestTotalInfo);
        }

        public static RequestTotalInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestTotalInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RequestTotalInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RequestTotalInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RequestTotalInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RequestTotalInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RequestTotalInfo parseFrom(InputStream inputStream) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestTotalInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestTotalInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RequestTotalInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface RequestTotalInfoOrBuilder extends MessageLiteOrBuilder {
        boolean getRequestTotalInfo();
    }

    public static final class ResponseForRequestTotalInfo extends GeneratedMessageLite<ResponseForRequestTotalInfo, Builder> implements ResponseForRequestTotalInfoOrBuilder {
        private static final ResponseForRequestTotalInfo DEFAULT_INSTANCE;
        public static final int HAS_PERMISSION_FIELD_NUMBER = 3;
        public static final int IS_PLAYING_FIELD_NUMBER = 1;
        private static volatile Parser<ResponseForRequestTotalInfo> PARSER = null;
        public static final int TOTAL_INFO_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean hasPermission_;
        private boolean isPlaying_;
        private TotalInfo totalInfo_;

        public static final class Builder extends GeneratedMessageLite.Builder<ResponseForRequestTotalInfo, Builder> implements ResponseForRequestTotalInfoOrBuilder {
            public Builder clearHasPermission() {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).clearHasPermission();
                return this;
            }

            public Builder clearIsPlaying() {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).clearIsPlaying();
                return this;
            }

            public Builder clearTotalInfo() {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).clearTotalInfo();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
            public boolean getHasPermission() {
                return ((ResponseForRequestTotalInfo) this.instance).getHasPermission();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
            public boolean getIsPlaying() {
                return ((ResponseForRequestTotalInfo) this.instance).getIsPlaying();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
            public TotalInfo getTotalInfo() {
                return ((ResponseForRequestTotalInfo) this.instance).getTotalInfo();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
            public boolean hasTotalInfo() {
                return ((ResponseForRequestTotalInfo) this.instance).hasTotalInfo();
            }

            public Builder mergeTotalInfo(TotalInfo totalInfo) {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).mergeTotalInfo(totalInfo);
                return this;
            }

            public Builder setHasPermission(boolean z) {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).setHasPermission(z);
                return this;
            }

            public Builder setIsPlaying(boolean z) {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).setIsPlaying(z);
                return this;
            }

            public Builder setTotalInfo(TotalInfo totalInfo) {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).setTotalInfo(totalInfo);
                return this;
            }

            private Builder() {
                super(ResponseForRequestTotalInfo.DEFAULT_INSTANCE);
            }

            public Builder setTotalInfo(TotalInfo.Builder builder) {
                copyOnWrite();
                ((ResponseForRequestTotalInfo) this.instance).setTotalInfo(builder.build());
                return this;
            }
        }

        static {
            ResponseForRequestTotalInfo responseForRequestTotalInfo = new ResponseForRequestTotalInfo();
            DEFAULT_INSTANCE = responseForRequestTotalInfo;
            GeneratedMessageLite.registerDefaultInstance(ResponseForRequestTotalInfo.class, responseForRequestTotalInfo);
        }

        private ResponseForRequestTotalInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHasPermission() {
            this.hasPermission_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsPlaying() {
            this.isPlaying_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTotalInfo() {
            this.totalInfo_ = null;
            this.bitField0_ &= -2;
        }

        public static ResponseForRequestTotalInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTotalInfo(TotalInfo totalInfo) {
            totalInfo.getClass();
            TotalInfo totalInfo2 = this.totalInfo_;
            if (totalInfo2 == null || totalInfo2 == TotalInfo.getDefaultInstance()) {
                this.totalInfo_ = totalInfo;
            } else {
                this.totalInfo_ = TotalInfo.newBuilder(this.totalInfo_).mergeFrom((TotalInfo.Builder) totalInfo).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ResponseForRequestTotalInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseForRequestTotalInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ResponseForRequestTotalInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHasPermission(boolean z) {
            this.hasPermission_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsPlaying(boolean z) {
            this.isPlaying_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalInfo(TotalInfo totalInfo) {
            totalInfo.getClass();
            this.totalInfo_ = totalInfo;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ResponseForRequestTotalInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002ဉ\u0000\u0003\u0007", new Object[]{"bitField0_", "isPlaying_", "totalInfo_", "hasPermission_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResponseForRequestTotalInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ResponseForRequestTotalInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
        public boolean getHasPermission() {
            return this.hasPermission_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
        public boolean getIsPlaying() {
            return this.isPlaying_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
        public TotalInfo getTotalInfo() {
            TotalInfo totalInfo = this.totalInfo_;
            return totalInfo == null ? TotalInfo.getDefaultInstance() : totalInfo;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.ResponseForRequestTotalInfoOrBuilder
        public boolean hasTotalInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ResponseForRequestTotalInfo responseForRequestTotalInfo) {
            return DEFAULT_INSTANCE.createBuilder(responseForRequestTotalInfo);
        }

        public static ResponseForRequestTotalInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseForRequestTotalInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ResponseForRequestTotalInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ResponseForRequestTotalInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ResponseForRequestTotalInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ResponseForRequestTotalInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ResponseForRequestTotalInfo parseFrom(InputStream inputStream) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseForRequestTotalInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseForRequestTotalInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ResponseForRequestTotalInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseForRequestTotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ResponseForRequestTotalInfoOrBuilder extends MessageLiteOrBuilder {
        boolean getHasPermission();

        boolean getIsPlaying();

        TotalInfo getTotalInfo();

        boolean hasTotalInfo();
    }

    public static final class RspMusicFiles extends GeneratedMessageLite<RspMusicFiles, Builder> implements RspMusicFilesOrBuilder {
        public static final int DATA_INDEX_FIELD_NUMBER = 2;
        private static final RspMusicFiles DEFAULT_INSTANCE;
        public static final int MUSIC_FILES_FIELD_NUMBER = 3;
        public static final int PACK_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<RspMusicFiles> PARSER;
        private int dataIndex_;
        private Internal.ProtobufList<MusicFileInfo> musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        private int packTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<RspMusicFiles, Builder> implements RspMusicFilesOrBuilder {
            public Builder addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).addAllMusicFiles(iterable);
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).addMusicFiles(musicFileInfo);
                return this;
            }

            public Builder clearDataIndex() {
                copyOnWrite();
                ((RspMusicFiles) this.instance).clearDataIndex();
                return this;
            }

            public Builder clearMusicFiles() {
                copyOnWrite();
                ((RspMusicFiles) this.instance).clearMusicFiles();
                return this;
            }

            public Builder clearPackTotal() {
                copyOnWrite();
                ((RspMusicFiles) this.instance).clearPackTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
            public int getDataIndex() {
                return ((RspMusicFiles) this.instance).getDataIndex();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
            public MusicFileInfo getMusicFiles(int i) {
                return ((RspMusicFiles) this.instance).getMusicFiles(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
            public int getMusicFilesCount() {
                return ((RspMusicFiles) this.instance).getMusicFilesCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
            public List<MusicFileInfo> getMusicFilesList() {
                return Collections.unmodifiableList(((RspMusicFiles) this.instance).getMusicFilesList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
            public int getPackTotal() {
                return ((RspMusicFiles) this.instance).getPackTotal();
            }

            public Builder removeMusicFiles(int i) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).removeMusicFiles(i);
                return this;
            }

            public Builder setDataIndex(int i) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).setDataIndex(i);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).setMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setPackTotal(int i) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).setPackTotal(i);
                return this;
            }

            private Builder() {
                super(RspMusicFiles.DEFAULT_INSTANCE);
            }

            public Builder addMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).addMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).setMusicFiles(i, builder.build());
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).addMusicFiles(builder.build());
                return this;
            }

            public Builder addMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((RspMusicFiles) this.instance).addMusicFiles(i, builder.build());
                return this;
            }
        }

        static {
            RspMusicFiles rspMusicFiles = new RspMusicFiles();
            DEFAULT_INSTANCE = rspMusicFiles;
            GeneratedMessageLite.registerDefaultInstance(RspMusicFiles.class, rspMusicFiles);
        }

        private RspMusicFiles() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
            ensureMusicFilesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.musicFiles_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataIndex() {
            this.dataIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicFiles() {
            this.musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackTotal() {
            this.packTotal_ = 0;
        }

        private void ensureMusicFilesIsMutable() {
            Internal.ProtobufList<MusicFileInfo> protobufList = this.musicFiles_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.musicFiles_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static RspMusicFiles getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RspMusicFiles parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspMusicFiles parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RspMusicFiles> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMusicFiles(int i) {
            ensureMusicFilesIsMutable();
            this.musicFiles_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataIndex(int i) {
            this.dataIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.set(i, musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackTotal(int i) {
            this.packTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new RspMusicFiles();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"packTotal_", "dataIndex_", "musicFiles_", MusicFileInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RspMusicFiles> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RspMusicFiles.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
        public int getDataIndex() {
            return this.dataIndex_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
        public MusicFileInfo getMusicFiles(int i) {
            return this.musicFiles_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
        public int getMusicFilesCount() {
            return this.musicFiles_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
        public List<MusicFileInfo> getMusicFilesList() {
            return this.musicFiles_;
        }

        public MusicFileInfoOrBuilder getMusicFilesOrBuilder(int i) {
            return this.musicFiles_.get(i);
        }

        public List<? extends MusicFileInfoOrBuilder> getMusicFilesOrBuilderList() {
            return this.musicFiles_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspMusicFilesOrBuilder
        public int getPackTotal() {
            return this.packTotal_;
        }

        public static Builder newBuilder(RspMusicFiles rspMusicFiles) {
            return DEFAULT_INSTANCE.createBuilder(rspMusicFiles);
        }

        public static RspMusicFiles parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspMusicFiles parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RspMusicFiles parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(i, musicFileInfo);
        }

        public static RspMusicFiles parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RspMusicFiles parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RspMusicFiles parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RspMusicFiles parseFrom(InputStream inputStream) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspMusicFiles parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspMusicFiles parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RspMusicFiles parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface RspMusicFilesOrBuilder extends MessageLiteOrBuilder {
        int getDataIndex();

        MusicFileInfo getMusicFiles(int i);

        int getMusicFilesCount();

        List<MusicFileInfo> getMusicFilesList();

        int getPackTotal();
    }

    public static final class RspPermissionStatus extends GeneratedMessageLite<RspPermissionStatus, Builder> implements RspPermissionStatusOrBuilder {
        private static final RspPermissionStatus DEFAULT_INSTANCE;
        public static final int HASSTORAGEPER_FIELD_NUMBER = 1;
        private static volatile Parser<RspPermissionStatus> PARSER;
        private boolean hasStoragePer_;

        public static final class Builder extends GeneratedMessageLite.Builder<RspPermissionStatus, Builder> implements RspPermissionStatusOrBuilder {
            public Builder clearHasStoragePer() {
                copyOnWrite();
                ((RspPermissionStatus) this.instance).clearHasStoragePer();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspPermissionStatusOrBuilder
            public boolean getHasStoragePer() {
                return ((RspPermissionStatus) this.instance).getHasStoragePer();
            }

            public Builder setHasStoragePer(boolean z) {
                copyOnWrite();
                ((RspPermissionStatus) this.instance).setHasStoragePer(z);
                return this;
            }

            private Builder() {
                super(RspPermissionStatus.DEFAULT_INSTANCE);
            }
        }

        static {
            RspPermissionStatus rspPermissionStatus = new RspPermissionStatus();
            DEFAULT_INSTANCE = rspPermissionStatus;
            GeneratedMessageLite.registerDefaultInstance(RspPermissionStatus.class, rspPermissionStatus);
        }

        private RspPermissionStatus() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHasStoragePer() {
            this.hasStoragePer_ = false;
        }

        public static RspPermissionStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RspPermissionStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspPermissionStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RspPermissionStatus> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHasStoragePer(boolean z) {
            this.hasStoragePer_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new RspPermissionStatus();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"hasStoragePer_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RspPermissionStatus> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RspPermissionStatus.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.RspPermissionStatusOrBuilder
        public boolean getHasStoragePer() {
            return this.hasStoragePer_;
        }

        public static Builder newBuilder(RspPermissionStatus rspPermissionStatus) {
            return DEFAULT_INSTANCE.createBuilder(rspPermissionStatus);
        }

        public static RspPermissionStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspPermissionStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RspPermissionStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RspPermissionStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RspPermissionStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RspPermissionStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RspPermissionStatus parseFrom(InputStream inputStream) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspPermissionStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspPermissionStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RspPermissionStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspPermissionStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface RspPermissionStatusOrBuilder extends MessageLiteOrBuilder {
        boolean getHasStoragePer();
    }

    public static final class RspSyncMusicBook extends GeneratedMessageLite<RspSyncMusicBook, Builder> implements RspSyncMusicBookOrBuilder {
        public static final int DATA_INDEX_FIELD_NUMBER = 2;
        private static final RspSyncMusicBook DEFAULT_INSTANCE;
        public static final int MUSIC_BOOK_FIELD_NUMBER = 3;
        public static final int PACK_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<RspSyncMusicBook> PARSER;
        private int dataIndex_;
        private Internal.ProtobufList<MusicBookInfo> musicBook_ = GeneratedMessageLite.emptyProtobufList();
        private int packTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<RspSyncMusicBook, Builder> implements RspSyncMusicBookOrBuilder {
            public Builder addAllMusicBook(Iterable<? extends MusicBookInfo> iterable) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).addAllMusicBook(iterable);
                return this;
            }

            public Builder addMusicBook(MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).addMusicBook(musicBookInfo);
                return this;
            }

            public Builder clearDataIndex() {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).clearDataIndex();
                return this;
            }

            public Builder clearMusicBook() {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).clearMusicBook();
                return this;
            }

            public Builder clearPackTotal() {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).clearPackTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
            public int getDataIndex() {
                return ((RspSyncMusicBook) this.instance).getDataIndex();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
            public MusicBookInfo getMusicBook(int i) {
                return ((RspSyncMusicBook) this.instance).getMusicBook(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
            public int getMusicBookCount() {
                return ((RspSyncMusicBook) this.instance).getMusicBookCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
            public List<MusicBookInfo> getMusicBookList() {
                return Collections.unmodifiableList(((RspSyncMusicBook) this.instance).getMusicBookList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
            public int getPackTotal() {
                return ((RspSyncMusicBook) this.instance).getPackTotal();
            }

            public Builder removeMusicBook(int i) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).removeMusicBook(i);
                return this;
            }

            public Builder setDataIndex(int i) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).setDataIndex(i);
                return this;
            }

            public Builder setMusicBook(int i, MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).setMusicBook(i, musicBookInfo);
                return this;
            }

            public Builder setPackTotal(int i) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).setPackTotal(i);
                return this;
            }

            private Builder() {
                super(RspSyncMusicBook.DEFAULT_INSTANCE);
            }

            public Builder addMusicBook(int i, MusicBookInfo musicBookInfo) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).addMusicBook(i, musicBookInfo);
                return this;
            }

            public Builder setMusicBook(int i, MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).setMusicBook(i, builder.build());
                return this;
            }

            public Builder addMusicBook(MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).addMusicBook(builder.build());
                return this;
            }

            public Builder addMusicBook(int i, MusicBookInfo.Builder builder) {
                copyOnWrite();
                ((RspSyncMusicBook) this.instance).addMusicBook(i, builder.build());
                return this;
            }
        }

        static {
            RspSyncMusicBook rspSyncMusicBook = new RspSyncMusicBook();
            DEFAULT_INSTANCE = rspSyncMusicBook;
            GeneratedMessageLite.registerDefaultInstance(RspSyncMusicBook.class, rspSyncMusicBook);
        }

        private RspSyncMusicBook() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMusicBook(Iterable<? extends MusicBookInfo> iterable) {
            ensureMusicBookIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.musicBook_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicBook(MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.add(musicBookInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataIndex() {
            this.dataIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicBook() {
            this.musicBook_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackTotal() {
            this.packTotal_ = 0;
        }

        private void ensureMusicBookIsMutable() {
            Internal.ProtobufList<MusicBookInfo> protobufList = this.musicBook_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.musicBook_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static RspSyncMusicBook getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RspSyncMusicBook parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspSyncMusicBook parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RspSyncMusicBook> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMusicBook(int i) {
            ensureMusicBookIsMutable();
            this.musicBook_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataIndex(int i) {
            this.dataIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicBook(int i, MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.set(i, musicBookInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackTotal(int i) {
            this.packTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new RspSyncMusicBook();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"packTotal_", "dataIndex_", "musicBook_", MusicBookInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RspSyncMusicBook> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RspSyncMusicBook.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
        public int getDataIndex() {
            return this.dataIndex_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
        public MusicBookInfo getMusicBook(int i) {
            return this.musicBook_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
        public int getMusicBookCount() {
            return this.musicBook_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
        public List<MusicBookInfo> getMusicBookList() {
            return this.musicBook_;
        }

        public MusicBookInfoOrBuilder getMusicBookOrBuilder(int i) {
            return this.musicBook_.get(i);
        }

        public List<? extends MusicBookInfoOrBuilder> getMusicBookOrBuilderList() {
            return this.musicBook_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.RspSyncMusicBookOrBuilder
        public int getPackTotal() {
            return this.packTotal_;
        }

        public static Builder newBuilder(RspSyncMusicBook rspSyncMusicBook) {
            return DEFAULT_INSTANCE.createBuilder(rspSyncMusicBook);
        }

        public static RspSyncMusicBook parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspSyncMusicBook parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RspSyncMusicBook parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicBook(int i, MusicBookInfo musicBookInfo) {
            musicBookInfo.getClass();
            ensureMusicBookIsMutable();
            this.musicBook_.add(i, musicBookInfo);
        }

        public static RspSyncMusicBook parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RspSyncMusicBook parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RspSyncMusicBook parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RspSyncMusicBook parseFrom(InputStream inputStream) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RspSyncMusicBook parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RspSyncMusicBook parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RspSyncMusicBook parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RspSyncMusicBook) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface RspSyncMusicBookOrBuilder extends MessageLiteOrBuilder {
        int getDataIndex();

        MusicBookInfo getMusicBook(int i);

        int getMusicBookCount();

        List<MusicBookInfo> getMusicBookList();

        int getPackTotal();
    }

    public static final class SyncMusicFiles extends GeneratedMessageLite<SyncMusicFiles, Builder> implements SyncMusicFilesOrBuilder {
        public static final int DATA_INDEX_FIELD_NUMBER = 2;
        private static final SyncMusicFiles DEFAULT_INSTANCE;
        public static final int MUSIC_FILES_FIELD_NUMBER = 3;
        public static final int PACK_TOTAL_FIELD_NUMBER = 1;
        private static volatile Parser<SyncMusicFiles> PARSER;
        private int dataIndex_;
        private Internal.ProtobufList<MusicFileInfo> musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        private int packTotal_;

        public static final class Builder extends GeneratedMessageLite.Builder<SyncMusicFiles, Builder> implements SyncMusicFilesOrBuilder {
            public Builder addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).addAllMusicFiles(iterable);
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).addMusicFiles(musicFileInfo);
                return this;
            }

            public Builder clearDataIndex() {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).clearDataIndex();
                return this;
            }

            public Builder clearMusicFiles() {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).clearMusicFiles();
                return this;
            }

            public Builder clearPackTotal() {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).clearPackTotal();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
            public int getDataIndex() {
                return ((SyncMusicFiles) this.instance).getDataIndex();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
            public MusicFileInfo getMusicFiles(int i) {
                return ((SyncMusicFiles) this.instance).getMusicFiles(i);
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
            public int getMusicFilesCount() {
                return ((SyncMusicFiles) this.instance).getMusicFilesCount();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
            public List<MusicFileInfo> getMusicFilesList() {
                return Collections.unmodifiableList(((SyncMusicFiles) this.instance).getMusicFilesList());
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
            public int getPackTotal() {
                return ((SyncMusicFiles) this.instance).getPackTotal();
            }

            public Builder removeMusicFiles(int i) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).removeMusicFiles(i);
                return this;
            }

            public Builder setDataIndex(int i) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).setDataIndex(i);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).setMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setPackTotal(int i) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).setPackTotal(i);
                return this;
            }

            private Builder() {
                super(SyncMusicFiles.DEFAULT_INSTANCE);
            }

            public Builder addMusicFiles(int i, MusicFileInfo musicFileInfo) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).addMusicFiles(i, musicFileInfo);
                return this;
            }

            public Builder setMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).setMusicFiles(i, builder.build());
                return this;
            }

            public Builder addMusicFiles(MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).addMusicFiles(builder.build());
                return this;
            }

            public Builder addMusicFiles(int i, MusicFileInfo.Builder builder) {
                copyOnWrite();
                ((SyncMusicFiles) this.instance).addMusicFiles(i, builder.build());
                return this;
            }
        }

        static {
            SyncMusicFiles syncMusicFiles = new SyncMusicFiles();
            DEFAULT_INSTANCE = syncMusicFiles;
            GeneratedMessageLite.registerDefaultInstance(SyncMusicFiles.class, syncMusicFiles);
        }

        private SyncMusicFiles() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMusicFiles(Iterable<? extends MusicFileInfo> iterable) {
            ensureMusicFilesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.musicFiles_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataIndex() {
            this.dataIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMusicFiles() {
            this.musicFiles_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackTotal() {
            this.packTotal_ = 0;
        }

        private void ensureMusicFilesIsMutable() {
            Internal.ProtobufList<MusicFileInfo> protobufList = this.musicFiles_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.musicFiles_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static SyncMusicFiles getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SyncMusicFiles parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncMusicFiles parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SyncMusicFiles> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMusicFiles(int i) {
            ensureMusicFilesIsMutable();
            this.musicFiles_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataIndex(int i) {
            this.dataIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.set(i, musicFileInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackTotal(int i) {
            this.packTotal_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new SyncMusicFiles();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"packTotal_", "dataIndex_", "musicFiles_", MusicFileInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SyncMusicFiles> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SyncMusicFiles.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
        public int getDataIndex() {
            return this.dataIndex_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
        public MusicFileInfo getMusicFiles(int i) {
            return this.musicFiles_.get(i);
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
        public int getMusicFilesCount() {
            return this.musicFiles_.size();
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
        public List<MusicFileInfo> getMusicFilesList() {
            return this.musicFiles_;
        }

        public MusicFileInfoOrBuilder getMusicFilesOrBuilder(int i) {
            return this.musicFiles_.get(i);
        }

        public List<? extends MusicFileInfoOrBuilder> getMusicFilesOrBuilderList() {
            return this.musicFiles_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.SyncMusicFilesOrBuilder
        public int getPackTotal() {
            return this.packTotal_;
        }

        public static Builder newBuilder(SyncMusicFiles syncMusicFiles) {
            return DEFAULT_INSTANCE.createBuilder(syncMusicFiles);
        }

        public static SyncMusicFiles parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncMusicFiles parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SyncMusicFiles parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMusicFiles(int i, MusicFileInfo musicFileInfo) {
            musicFileInfo.getClass();
            ensureMusicFilesIsMutable();
            this.musicFiles_.add(i, musicFileInfo);
        }

        public static SyncMusicFiles parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SyncMusicFiles parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SyncMusicFiles parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SyncMusicFiles parseFrom(InputStream inputStream) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SyncMusicFiles parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SyncMusicFiles parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SyncMusicFiles parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SyncMusicFiles) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SyncMusicFilesOrBuilder extends MessageLiteOrBuilder {
        int getDataIndex();

        MusicFileInfo getMusicFiles(int i);

        int getMusicFilesCount();

        List<MusicFileInfo> getMusicFilesList();

        int getPackTotal();
    }

    public static final class TotalInfo extends GeneratedMessageLite<TotalInfo, Builder> implements TotalInfoOrBuilder {
        private static final TotalInfo DEFAULT_INSTANCE;
        private static volatile Parser<TotalInfo> PARSER = null;
        public static final int PLAY_INFO_FIELD_NUMBER = 1;
        public static final int PLAY_STATE_FIELD_NUMBER = 2;
        public static final int VOLUME_INFO_FIELD_NUMBER = 3;
        private int bitField0_;
        private PlayInfo playInfo_;
        private PlayState playState_;
        private VolumeInfo volumeInfo_;

        public static final class Builder extends GeneratedMessageLite.Builder<TotalInfo, Builder> implements TotalInfoOrBuilder {
            public Builder clearPlayInfo() {
                copyOnWrite();
                ((TotalInfo) this.instance).clearPlayInfo();
                return this;
            }

            public Builder clearPlayState() {
                copyOnWrite();
                ((TotalInfo) this.instance).clearPlayState();
                return this;
            }

            public Builder clearVolumeInfo() {
                copyOnWrite();
                ((TotalInfo) this.instance).clearVolumeInfo();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public PlayInfo getPlayInfo() {
                return ((TotalInfo) this.instance).getPlayInfo();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public PlayState getPlayState() {
                return ((TotalInfo) this.instance).getPlayState();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public VolumeInfo getVolumeInfo() {
                return ((TotalInfo) this.instance).getVolumeInfo();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public boolean hasPlayInfo() {
                return ((TotalInfo) this.instance).hasPlayInfo();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public boolean hasPlayState() {
                return ((TotalInfo) this.instance).hasPlayState();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
            public boolean hasVolumeInfo() {
                return ((TotalInfo) this.instance).hasVolumeInfo();
            }

            public Builder mergePlayInfo(PlayInfo playInfo) {
                copyOnWrite();
                ((TotalInfo) this.instance).mergePlayInfo(playInfo);
                return this;
            }

            public Builder mergePlayState(PlayState playState) {
                copyOnWrite();
                ((TotalInfo) this.instance).mergePlayState(playState);
                return this;
            }

            public Builder mergeVolumeInfo(VolumeInfo volumeInfo) {
                copyOnWrite();
                ((TotalInfo) this.instance).mergeVolumeInfo(volumeInfo);
                return this;
            }

            public Builder setPlayInfo(PlayInfo playInfo) {
                copyOnWrite();
                ((TotalInfo) this.instance).setPlayInfo(playInfo);
                return this;
            }

            public Builder setPlayState(PlayState playState) {
                copyOnWrite();
                ((TotalInfo) this.instance).setPlayState(playState);
                return this;
            }

            public Builder setVolumeInfo(VolumeInfo volumeInfo) {
                copyOnWrite();
                ((TotalInfo) this.instance).setVolumeInfo(volumeInfo);
                return this;
            }

            private Builder() {
                super(TotalInfo.DEFAULT_INSTANCE);
            }

            public Builder setPlayInfo(PlayInfo.Builder builder) {
                copyOnWrite();
                ((TotalInfo) this.instance).setPlayInfo(builder.build());
                return this;
            }

            public Builder setPlayState(PlayState.Builder builder) {
                copyOnWrite();
                ((TotalInfo) this.instance).setPlayState(builder.build());
                return this;
            }

            public Builder setVolumeInfo(VolumeInfo.Builder builder) {
                copyOnWrite();
                ((TotalInfo) this.instance).setVolumeInfo(builder.build());
                return this;
            }
        }

        static {
            TotalInfo totalInfo = new TotalInfo();
            DEFAULT_INSTANCE = totalInfo;
            GeneratedMessageLite.registerDefaultInstance(TotalInfo.class, totalInfo);
        }

        private TotalInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlayInfo() {
            this.playInfo_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlayState() {
            this.playState_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVolumeInfo() {
            this.volumeInfo_ = null;
            this.bitField0_ &= -5;
        }

        public static TotalInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePlayInfo(PlayInfo playInfo) {
            playInfo.getClass();
            PlayInfo playInfo2 = this.playInfo_;
            if (playInfo2 == null || playInfo2 == PlayInfo.getDefaultInstance()) {
                this.playInfo_ = playInfo;
            } else {
                this.playInfo_ = PlayInfo.newBuilder(this.playInfo_).mergeFrom((PlayInfo.Builder) playInfo).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePlayState(PlayState playState) {
            playState.getClass();
            PlayState playState2 = this.playState_;
            if (playState2 == null || playState2 == PlayState.getDefaultInstance()) {
                this.playState_ = playState;
            } else {
                this.playState_ = PlayState.newBuilder(this.playState_).mergeFrom((PlayState.Builder) playState).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeVolumeInfo(VolumeInfo volumeInfo) {
            volumeInfo.getClass();
            VolumeInfo volumeInfo2 = this.volumeInfo_;
            if (volumeInfo2 == null || volumeInfo2 == VolumeInfo.getDefaultInstance()) {
                this.volumeInfo_ = volumeInfo;
            } else {
                this.volumeInfo_ = VolumeInfo.newBuilder(this.volumeInfo_).mergeFrom((VolumeInfo.Builder) volumeInfo).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static TotalInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TotalInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<TotalInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayInfo(PlayInfo playInfo) {
            playInfo.getClass();
            this.playInfo_ = playInfo;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayState(PlayState playState) {
            playState.getClass();
            this.playState_ = playState;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVolumeInfo(VolumeInfo volumeInfo) {
            volumeInfo.getClass();
            this.volumeInfo_ = volumeInfo;
            this.bitField0_ |= 4;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new TotalInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "playInfo_", "playState_", "volumeInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TotalInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TotalInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public PlayInfo getPlayInfo() {
            PlayInfo playInfo = this.playInfo_;
            return playInfo == null ? PlayInfo.getDefaultInstance() : playInfo;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public PlayState getPlayState() {
            PlayState playState = this.playState_;
            return playState == null ? PlayState.getDefaultInstance() : playState;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public VolumeInfo getVolumeInfo() {
            VolumeInfo volumeInfo = this.volumeInfo_;
            return volumeInfo == null ? VolumeInfo.getDefaultInstance() : volumeInfo;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public boolean hasPlayInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public boolean hasPlayState() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.TotalInfoOrBuilder
        public boolean hasVolumeInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        public static Builder newBuilder(TotalInfo totalInfo) {
            return DEFAULT_INSTANCE.createBuilder(totalInfo);
        }

        public static TotalInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TotalInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TotalInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TotalInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TotalInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TotalInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TotalInfo parseFrom(InputStream inputStream) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TotalInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TotalInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TotalInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TotalInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface TotalInfoOrBuilder extends MessageLiteOrBuilder {
        PlayInfo getPlayInfo();

        PlayState getPlayState();

        VolumeInfo getVolumeInfo();

        boolean hasPlayInfo();

        boolean hasPlayState();

        boolean hasVolumeInfo();
    }

    public static final class VolumeInfo extends GeneratedMessageLite<VolumeInfo, Builder> implements VolumeInfoOrBuilder {
        public static final int CURRENT_VOLUME_FIELD_NUMBER = 1;
        private static final VolumeInfo DEFAULT_INSTANCE;
        public static final int MAX_VOLUME_FIELD_NUMBER = 2;
        private static volatile Parser<VolumeInfo> PARSER;
        private int currentVolume_;
        private int maxVolume_;

        public static final class Builder extends GeneratedMessageLite.Builder<VolumeInfo, Builder> implements VolumeInfoOrBuilder {
            public Builder clearCurrentVolume() {
                copyOnWrite();
                ((VolumeInfo) this.instance).clearCurrentVolume();
                return this;
            }

            public Builder clearMaxVolume() {
                copyOnWrite();
                ((VolumeInfo) this.instance).clearMaxVolume();
                return this;
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.VolumeInfoOrBuilder
            public int getCurrentVolume() {
                return ((VolumeInfo) this.instance).getCurrentVolume();
            }

            @Override // com.heytap.wearable.music.proto.MusicProto.VolumeInfoOrBuilder
            public int getMaxVolume() {
                return ((VolumeInfo) this.instance).getMaxVolume();
            }

            public Builder setCurrentVolume(int i) {
                copyOnWrite();
                ((VolumeInfo) this.instance).setCurrentVolume(i);
                return this;
            }

            public Builder setMaxVolume(int i) {
                copyOnWrite();
                ((VolumeInfo) this.instance).setMaxVolume(i);
                return this;
            }

            private Builder() {
                super(VolumeInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            VolumeInfo volumeInfo = new VolumeInfo();
            DEFAULT_INSTANCE = volumeInfo;
            GeneratedMessageLite.registerDefaultInstance(VolumeInfo.class, volumeInfo);
        }

        private VolumeInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentVolume() {
            this.currentVolume_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxVolume() {
            this.maxVolume_ = 0;
        }

        public static VolumeInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static VolumeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VolumeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<VolumeInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentVolume(int i) {
            this.currentVolume_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxVolume(int i) {
            this.maxVolume_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new VolumeInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"currentVolume_", "maxVolume_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<VolumeInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (VolumeInfo.class) {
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

        @Override // com.heytap.wearable.music.proto.MusicProto.VolumeInfoOrBuilder
        public int getCurrentVolume() {
            return this.currentVolume_;
        }

        @Override // com.heytap.wearable.music.proto.MusicProto.VolumeInfoOrBuilder
        public int getMaxVolume() {
            return this.maxVolume_;
        }

        public static Builder newBuilder(VolumeInfo volumeInfo) {
            return DEFAULT_INSTANCE.createBuilder(volumeInfo);
        }

        public static VolumeInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VolumeInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static VolumeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static VolumeInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static VolumeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static VolumeInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static VolumeInfo parseFrom(InputStream inputStream) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VolumeInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VolumeInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static VolumeInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VolumeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface VolumeInfoOrBuilder extends MessageLiteOrBuilder {
        int getCurrentVolume();

        int getMaxVolume();
    }

    private MusicProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
