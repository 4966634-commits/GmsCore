package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.ChatMessageProto;
import com.heytap.health.ntf.proto.MsgPictureProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class MessagingStyleProto extends GeneratedMessageLite<MessagingStyleProto, Builder> implements MessagingStyleProtoOrBuilder {
    public static final int BODY_FIELD_NUMBER = 1;
    private static final MessagingStyleProto DEFAULT_INSTANCE;
    public static final int DEVICEUSERAVATAR_FIELD_NUMBER = 5;
    public static final int DEVICEUSERKEY_FIELD_NUMBER = 4;
    public static final int DEVICEUSER_FIELD_NUMBER = 3;
    public static final int ISGROUPCONVERSATION_FIELD_NUMBER = 6;
    public static final int MESSAGES_FIELD_NUMBER = 7;
    private static volatile Parser<MessagingStyleProto> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 2;
    private int bitField0_;
    private MsgPictureProto deviceUserAvatar_;
    private boolean isGroupConversation_;
    private String body_ = "";
    private String title_ = "";
    private String deviceUser_ = "";
    private String deviceUserKey_ = "";
    private Internal.ProtobufList<ChatMessageProto> messages_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<MessagingStyleProto, Builder> implements MessagingStyleProtoOrBuilder {
        public Builder addAllMessages(Iterable<? extends ChatMessageProto> iterable) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).addAllMessages(iterable);
            return this;
        }

        public Builder addMessages(ChatMessageProto chatMessageProto) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).addMessages(chatMessageProto);
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearBody();
            return this;
        }

        public Builder clearDeviceUser() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearDeviceUser();
            return this;
        }

        public Builder clearDeviceUserAvatar() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearDeviceUserAvatar();
            return this;
        }

        public Builder clearDeviceUserKey() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearDeviceUserKey();
            return this;
        }

        public Builder clearIsGroupConversation() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearIsGroupConversation();
            return this;
        }

        public Builder clearMessages() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearMessages();
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).clearTitle();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public String getBody() {
            return ((MessagingStyleProto) this.instance).getBody();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public ByteString getBodyBytes() {
            return ((MessagingStyleProto) this.instance).getBodyBytes();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public String getDeviceUser() {
            return ((MessagingStyleProto) this.instance).getDeviceUser();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public MsgPictureProto getDeviceUserAvatar() {
            return ((MessagingStyleProto) this.instance).getDeviceUserAvatar();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public ByteString getDeviceUserBytes() {
            return ((MessagingStyleProto) this.instance).getDeviceUserBytes();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public String getDeviceUserKey() {
            return ((MessagingStyleProto) this.instance).getDeviceUserKey();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public ByteString getDeviceUserKeyBytes() {
            return ((MessagingStyleProto) this.instance).getDeviceUserKeyBytes();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public boolean getIsGroupConversation() {
            return ((MessagingStyleProto) this.instance).getIsGroupConversation();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public ChatMessageProto getMessages(int i) {
            return ((MessagingStyleProto) this.instance).getMessages(i);
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public int getMessagesCount() {
            return ((MessagingStyleProto) this.instance).getMessagesCount();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public List<ChatMessageProto> getMessagesList() {
            return Collections.unmodifiableList(((MessagingStyleProto) this.instance).getMessagesList());
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public String getTitle() {
            return ((MessagingStyleProto) this.instance).getTitle();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public ByteString getTitleBytes() {
            return ((MessagingStyleProto) this.instance).getTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
        public boolean hasDeviceUserAvatar() {
            return ((MessagingStyleProto) this.instance).hasDeviceUserAvatar();
        }

        public Builder mergeDeviceUserAvatar(MsgPictureProto msgPictureProto) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).mergeDeviceUserAvatar(msgPictureProto);
            return this;
        }

        public Builder removeMessages(int i) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).removeMessages(i);
            return this;
        }

        public Builder setBody(String str) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setBody(str);
            return this;
        }

        public Builder setBodyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setBodyBytes(byteString);
            return this;
        }

        public Builder setDeviceUser(String str) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUser(str);
            return this;
        }

        public Builder setDeviceUserAvatar(MsgPictureProto msgPictureProto) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUserAvatar(msgPictureProto);
            return this;
        }

        public Builder setDeviceUserBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUserBytes(byteString);
            return this;
        }

        public Builder setDeviceUserKey(String str) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUserKey(str);
            return this;
        }

        public Builder setDeviceUserKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUserKeyBytes(byteString);
            return this;
        }

        public Builder setIsGroupConversation(boolean z) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setIsGroupConversation(z);
            return this;
        }

        public Builder setMessages(int i, ChatMessageProto chatMessageProto) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setMessages(i, chatMessageProto);
            return this;
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setTitle(str);
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setTitleBytes(byteString);
            return this;
        }

        private Builder() {
            super(MessagingStyleProto.DEFAULT_INSTANCE);
        }

        public Builder addMessages(int i, ChatMessageProto chatMessageProto) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).addMessages(i, chatMessageProto);
            return this;
        }

        public Builder setDeviceUserAvatar(MsgPictureProto.Builder builder) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setDeviceUserAvatar(builder.build());
            return this;
        }

        public Builder setMessages(int i, ChatMessageProto.Builder builder) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).setMessages(i, builder.build());
            return this;
        }

        public Builder addMessages(ChatMessageProto.Builder builder) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).addMessages(builder.build());
            return this;
        }

        public Builder addMessages(int i, ChatMessageProto.Builder builder) {
            copyOnWrite();
            ((MessagingStyleProto) this.instance).addMessages(i, builder.build());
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
        MessagingStyleProto messagingStyleProto = new MessagingStyleProto();
        DEFAULT_INSTANCE = messagingStyleProto;
        GeneratedMessageLite.registerDefaultInstance(MessagingStyleProto.class, messagingStyleProto);
    }

    private MessagingStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMessages(Iterable<? extends ChatMessageProto> iterable) {
        ensureMessagesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.messages_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMessages(ChatMessageProto chatMessageProto) {
        chatMessageProto.getClass();
        ensureMessagesIsMutable();
        this.messages_.add(chatMessageProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceUser() {
        this.deviceUser_ = getDefaultInstance().getDeviceUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceUserAvatar() {
        this.deviceUserAvatar_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceUserKey() {
        this.deviceUserKey_ = getDefaultInstance().getDeviceUserKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsGroupConversation() {
        this.isGroupConversation_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessages() {
        this.messages_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    private void ensureMessagesIsMutable() {
        Internal.ProtobufList<ChatMessageProto> protobufList = this.messages_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.messages_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static MessagingStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDeviceUserAvatar(MsgPictureProto msgPictureProto) {
        msgPictureProto.getClass();
        MsgPictureProto msgPictureProto2 = this.deviceUserAvatar_;
        if (msgPictureProto2 == null || msgPictureProto2 == MsgPictureProto.getDefaultInstance()) {
            this.deviceUserAvatar_ = msgPictureProto;
        } else {
            this.deviceUserAvatar_ = MsgPictureProto.newBuilder(this.deviceUserAvatar_).mergeFrom((MsgPictureProto.Builder) msgPictureProto).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MessagingStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MessagingStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MessagingStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMessages(int i) {
        ensureMessagesIsMutable();
        this.messages_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBody(String str) {
        str.getClass();
        this.body_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBodyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.body_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceUser(String str) {
        str.getClass();
        this.deviceUser_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceUserAvatar(MsgPictureProto msgPictureProto) {
        msgPictureProto.getClass();
        this.deviceUserAvatar_ = msgPictureProto;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceUserBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceUser_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceUserKey(String str) {
        str.getClass();
        this.deviceUserKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceUserKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceUserKey_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsGroupConversation(boolean z) {
        this.isGroupConversation_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessages(int i, ChatMessageProto chatMessageProto) {
        chatMessageProto.getClass();
        ensureMessagesIsMutable();
        this.messages_.set(i, chatMessageProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.title_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MessagingStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005ဉ\u0000\u0006\u0007\u0007\u001b", new Object[]{"bitField0_", "body_", "title_", "deviceUser_", "deviceUserKey_", "deviceUserAvatar_", "isGroupConversation_", "messages_", ChatMessageProto.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MessagingStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MessagingStyleProto.class) {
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

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public String getBody() {
        return this.body_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public ByteString getBodyBytes() {
        return ByteString.copyFromUtf8(this.body_);
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public String getDeviceUser() {
        return this.deviceUser_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public MsgPictureProto getDeviceUserAvatar() {
        MsgPictureProto msgPictureProto = this.deviceUserAvatar_;
        return msgPictureProto == null ? MsgPictureProto.getDefaultInstance() : msgPictureProto;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public ByteString getDeviceUserBytes() {
        return ByteString.copyFromUtf8(this.deviceUser_);
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public String getDeviceUserKey() {
        return this.deviceUserKey_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public ByteString getDeviceUserKeyBytes() {
        return ByteString.copyFromUtf8(this.deviceUserKey_);
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public boolean getIsGroupConversation() {
        return this.isGroupConversation_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public ChatMessageProto getMessages(int i) {
        return this.messages_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public int getMessagesCount() {
        return this.messages_.size();
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public List<ChatMessageProto> getMessagesList() {
        return this.messages_;
    }

    public ChatMessageProtoOrBuilder getMessagesOrBuilder(int i) {
        return this.messages_.get(i);
    }

    public List<? extends ChatMessageProtoOrBuilder> getMessagesOrBuilderList() {
        return this.messages_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    @Override // com.heytap.health.ntf.proto.MessagingStyleProtoOrBuilder
    public boolean hasDeviceUserAvatar() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(MessagingStyleProto messagingStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(messagingStyleProto);
    }

    public static MessagingStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MessagingStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MessagingStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMessages(int i, ChatMessageProto chatMessageProto) {
        chatMessageProto.getClass();
        ensureMessagesIsMutable();
        this.messages_.add(i, chatMessageProto);
    }

    public static MessagingStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MessagingStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MessagingStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MessagingStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MessagingStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MessagingStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MessagingStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MessagingStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
