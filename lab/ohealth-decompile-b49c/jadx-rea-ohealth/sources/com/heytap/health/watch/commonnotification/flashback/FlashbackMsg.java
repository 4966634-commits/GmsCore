package com.heytap.health.watch.commonnotification.flashback;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.watch.commonnotification.flashback.ButtonMsg;
import com.heytap.health.watch.commonnotification.flashback.MediaMsg;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class FlashbackMsg extends GeneratedMessageLite<FlashbackMsg, Builder> implements FlashbackMsgOrBuilder {
    public static final int BACKGROUND_FIELD_NUMBER = 6;
    public static final int BUTTON_MSG_FIELD_NUMBER = 11;
    public static final int BYTEICON_FIELD_NUMBER = 4;
    private static final FlashbackMsg DEFAULT_INSTANCE;
    public static final int MEDIA_MSG_FIELD_NUMBER = 12;
    public static final int MSGID_FIELD_NUMBER = 1;
    public static final int PACKAGENAME_FIELD_NUMBER = 7;
    private static volatile Parser<FlashbackMsg> PARSER = null;
    public static final int RINGTONE_FIELD_NUMBER = 9;
    public static final int STATUS_FIELD_NUMBER = 5;
    public static final int STRCONTENT_FIELD_NUMBER = 3;
    public static final int STRTITLE_FIELD_NUMBER = 2;
    public static final int TEMPLATEID_FIELD_NUMBER = 10;
    public static final int VIBRATION_FIELD_NUMBER = 8;
    private boolean background_;
    private int bitField0_;
    private MediaMsg mediaMsg_;
    private int msgId_;
    private int ringtone_;
    private int status_;
    private int templateId_;
    private int vibration_;
    private String strTitle_ = "";
    private String strContent_ = "";
    private ByteString byteIcon_ = ByteString.EMPTY;
    private String packageName_ = "";
    private Internal.ProtobufList<ButtonMsg> buttonMsg_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: com.heytap.health.watch.commonnotification.flashback.FlashbackMsg$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<FlashbackMsg, Builder> implements FlashbackMsgOrBuilder {
        public Builder addAllButtonMsg(Iterable<? extends ButtonMsg> iterable) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).addAllButtonMsg(iterable);
            return this;
        }

        public Builder addButtonMsg(ButtonMsg buttonMsg) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).addButtonMsg(buttonMsg);
            return this;
        }

        public Builder clearBackground() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearBackground();
            return this;
        }

        public Builder clearButtonMsg() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearButtonMsg();
            return this;
        }

        public Builder clearByteIcon() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearByteIcon();
            return this;
        }

        public Builder clearMediaMsg() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearMediaMsg();
            return this;
        }

        public Builder clearMsgId() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearMsgId();
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearPackageName();
            return this;
        }

        public Builder clearRingtone() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearRingtone();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearStatus();
            return this;
        }

        public Builder clearStrContent() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearStrContent();
            return this;
        }

        public Builder clearStrTitle() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearStrTitle();
            return this;
        }

        public Builder clearTemplateId() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearTemplateId();
            return this;
        }

        public Builder clearVibration() {
            copyOnWrite();
            ((FlashbackMsg) this.instance).clearVibration();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public boolean getBackground() {
            return ((FlashbackMsg) this.instance).getBackground();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public ButtonMsg getButtonMsg(int i) {
            return ((FlashbackMsg) this.instance).getButtonMsg(i);
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getButtonMsgCount() {
            return ((FlashbackMsg) this.instance).getButtonMsgCount();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public List<ButtonMsg> getButtonMsgList() {
            return Collections.unmodifiableList(((FlashbackMsg) this.instance).getButtonMsgList());
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public ByteString getByteIcon() {
            return ((FlashbackMsg) this.instance).getByteIcon();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public MediaMsg getMediaMsg() {
            return ((FlashbackMsg) this.instance).getMediaMsg();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getMsgId() {
            return ((FlashbackMsg) this.instance).getMsgId();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public String getPackageName() {
            return ((FlashbackMsg) this.instance).getPackageName();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public ByteString getPackageNameBytes() {
            return ((FlashbackMsg) this.instance).getPackageNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getRingtone() {
            return ((FlashbackMsg) this.instance).getRingtone();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getStatus() {
            return ((FlashbackMsg) this.instance).getStatus();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public String getStrContent() {
            return ((FlashbackMsg) this.instance).getStrContent();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public ByteString getStrContentBytes() {
            return ((FlashbackMsg) this.instance).getStrContentBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public String getStrTitle() {
            return ((FlashbackMsg) this.instance).getStrTitle();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public ByteString getStrTitleBytes() {
            return ((FlashbackMsg) this.instance).getStrTitleBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getTemplateId() {
            return ((FlashbackMsg) this.instance).getTemplateId();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public int getVibration() {
            return ((FlashbackMsg) this.instance).getVibration();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
        public boolean hasMediaMsg() {
            return ((FlashbackMsg) this.instance).hasMediaMsg();
        }

        public Builder mergeMediaMsg(MediaMsg mediaMsg) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).mergeMediaMsg(mediaMsg);
            return this;
        }

        public Builder removeButtonMsg(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).removeButtonMsg(i);
            return this;
        }

        public Builder setBackground(boolean z) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setBackground(z);
            return this;
        }

        public Builder setButtonMsg(int i, ButtonMsg buttonMsg) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setButtonMsg(i, buttonMsg);
            return this;
        }

        public Builder setByteIcon(ByteString byteString) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setByteIcon(byteString);
            return this;
        }

        public Builder setMediaMsg(MediaMsg mediaMsg) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setMediaMsg(mediaMsg);
            return this;
        }

        public Builder setMsgId(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setMsgId(i);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setPackageName(str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setPackageNameBytes(byteString);
            return this;
        }

        public Builder setRingtone(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setRingtone(i);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setStatus(i);
            return this;
        }

        public Builder setStrContent(String str) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setStrContent(str);
            return this;
        }

        public Builder setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setStrContentBytes(byteString);
            return this;
        }

        public Builder setStrTitle(String str) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setStrTitle(str);
            return this;
        }

        public Builder setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setStrTitleBytes(byteString);
            return this;
        }

        public Builder setTemplateId(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setTemplateId(i);
            return this;
        }

        public Builder setVibration(int i) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setVibration(i);
            return this;
        }

        private Builder() {
            super(FlashbackMsg.DEFAULT_INSTANCE);
        }

        public Builder addButtonMsg(int i, ButtonMsg buttonMsg) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).addButtonMsg(i, buttonMsg);
            return this;
        }

        public Builder setButtonMsg(int i, ButtonMsg.Builder builder) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setButtonMsg(i, builder.build());
            return this;
        }

        public Builder setMediaMsg(MediaMsg.Builder builder) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).setMediaMsg(builder.build());
            return this;
        }

        public Builder addButtonMsg(ButtonMsg.Builder builder) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).addButtonMsg(builder.build());
            return this;
        }

        public Builder addButtonMsg(int i, ButtonMsg.Builder builder) {
            copyOnWrite();
            ((FlashbackMsg) this.instance).addButtonMsg(i, builder.build());
            return this;
        }
    }

    static {
        FlashbackMsg flashbackMsg = new FlashbackMsg();
        DEFAULT_INSTANCE = flashbackMsg;
        GeneratedMessageLite.registerDefaultInstance(FlashbackMsg.class, flashbackMsg);
    }

    private FlashbackMsg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllButtonMsg(Iterable<? extends ButtonMsg> iterable) {
        ensureButtonMsgIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.buttonMsg_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addButtonMsg(ButtonMsg buttonMsg) {
        buttonMsg.getClass();
        ensureButtonMsgIsMutable();
        this.buttonMsg_.add(buttonMsg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBackground() {
        this.background_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButtonMsg() {
        this.buttonMsg_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearByteIcon() {
        this.byteIcon_ = getDefaultInstance().getByteIcon();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMediaMsg() {
        this.mediaMsg_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsgId() {
        this.msgId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageName() {
        this.packageName_ = getDefaultInstance().getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRingtone() {
        this.ringtone_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrContent() {
        this.strContent_ = getDefaultInstance().getStrContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrTitle() {
        this.strTitle_ = getDefaultInstance().getStrTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTemplateId() {
        this.templateId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVibration() {
        this.vibration_ = 0;
    }

    private void ensureButtonMsgIsMutable() {
        Internal.ProtobufList<ButtonMsg> protobufList = this.buttonMsg_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.buttonMsg_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FlashbackMsg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMediaMsg(MediaMsg mediaMsg) {
        mediaMsg.getClass();
        MediaMsg mediaMsg2 = this.mediaMsg_;
        if (mediaMsg2 == null || mediaMsg2 == MediaMsg.getDefaultInstance()) {
            this.mediaMsg_ = mediaMsg;
        } else {
            this.mediaMsg_ = MediaMsg.newBuilder(this.mediaMsg_).mergeFrom((MediaMsg.Builder) mediaMsg).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FlashbackMsg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlashbackMsg parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FlashbackMsg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeButtonMsg(int i) {
        ensureButtonMsgIsMutable();
        this.buttonMsg_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackground(boolean z) {
        this.background_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonMsg(int i, ButtonMsg buttonMsg) {
        buttonMsg.getClass();
        ensureButtonMsgIsMutable();
        this.buttonMsg_.set(i, buttonMsg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setByteIcon(ByteString byteString) {
        byteString.getClass();
        this.byteIcon_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaMsg(MediaMsg mediaMsg) {
        mediaMsg.getClass();
        this.mediaMsg_ = mediaMsg;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsgId(int i) {
        this.msgId_ = i;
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
    public void setRingtone(int i) {
        this.ringtone_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContent(String str) {
        str.getClass();
        this.strContent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strContent_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitle(String str) {
        str.getClass();
        this.strTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strTitle_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTemplateId(int i) {
        this.templateId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVibration(int i) {
        this.vibration_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new FlashbackMsg();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004\n\u0005\u0004\u0006\u0007\u0007Ȉ\b\u0004\t\u0004\n\u0004\u000b\u001b\fဉ\u0000", new Object[]{"bitField0_", "msgId_", "strTitle_", "strContent_", "byteIcon_", "status_", "background_", "packageName_", "vibration_", "ringtone_", "templateId_", "buttonMsg_", ButtonMsg.class, "mediaMsg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FlashbackMsg> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FlashbackMsg.class) {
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

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public boolean getBackground() {
        return this.background_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public ButtonMsg getButtonMsg(int i) {
        return this.buttonMsg_.get(i);
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getButtonMsgCount() {
        return this.buttonMsg_.size();
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public List<ButtonMsg> getButtonMsgList() {
        return this.buttonMsg_;
    }

    public ButtonMsgOrBuilder getButtonMsgOrBuilder(int i) {
        return this.buttonMsg_.get(i);
    }

    public List<? extends ButtonMsgOrBuilder> getButtonMsgOrBuilderList() {
        return this.buttonMsg_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public ByteString getByteIcon() {
        return this.byteIcon_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public MediaMsg getMediaMsg() {
        MediaMsg mediaMsg = this.mediaMsg_;
        return mediaMsg == null ? MediaMsg.getDefaultInstance() : mediaMsg;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getMsgId() {
        return this.msgId_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getRingtone() {
        return this.ringtone_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getStatus() {
        return this.status_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public String getStrContent() {
        return this.strContent_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public ByteString getStrContentBytes() {
        return ByteString.copyFromUtf8(this.strContent_);
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public String getStrTitle() {
        return this.strTitle_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public ByteString getStrTitleBytes() {
        return ByteString.copyFromUtf8(this.strTitle_);
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getTemplateId() {
        return this.templateId_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public int getVibration() {
        return this.vibration_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.FlashbackMsgOrBuilder
    public boolean hasMediaMsg() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FlashbackMsg flashbackMsg) {
        return DEFAULT_INSTANCE.createBuilder(flashbackMsg);
    }

    public static FlashbackMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlashbackMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FlashbackMsg parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addButtonMsg(int i, ButtonMsg buttonMsg) {
        buttonMsg.getClass();
        ensureButtonMsgIsMutable();
        this.buttonMsg_.add(i, buttonMsg);
    }

    public static FlashbackMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FlashbackMsg parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlashbackMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FlashbackMsg parseFrom(InputStream inputStream) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlashbackMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlashbackMsg parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FlashbackMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
