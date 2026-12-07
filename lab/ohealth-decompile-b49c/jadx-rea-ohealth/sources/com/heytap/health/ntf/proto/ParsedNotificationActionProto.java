package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.ParsedRemoteInputProto;
import com.heytap.health.ntf.proto.ParsedWatchIntentProto;
import com.heytap.health.ntf.proto.RemoteInputProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class ParsedNotificationActionProto extends GeneratedMessageLite<ParsedNotificationActionProto, Builder> implements ParsedNotificationActionProtoOrBuilder {
    public static final int ALLOWGENERATEDREPLIES_FIELD_NUMBER = 3;
    public static final int BACKINGREMOTEINPUTS_FIELD_NUMBER = 5;
    private static final ParsedNotificationActionProto DEFAULT_INSTANCE;
    public static final int HINTDISPLAYACTIONINLINE_FIELD_NUMBER = 6;
    public static final int INTENTID_FIELD_NUMBER = 2;
    public static final int ISWATCHCONTENTINTENT_FIELD_NUMBER = 8;
    private static volatile Parser<ParsedNotificationActionProto> PARSER = null;
    public static final int REMOTEINPUTS_FIELD_NUMBER = 4;
    public static final int REPLY_FIELD_NUMBER = 9;
    public static final int TITLE_FIELD_NUMBER = 1;
    public static final int WATCHINTENT_FIELD_NUMBER = 7;
    private boolean allowGeneratedReplies_;
    private int bitField0_;
    private boolean hintDisplayActionInline_;
    private boolean isWatchContentIntent_;
    private ParsedWatchIntentProto watchIntent_;
    private String title_ = "";
    private String intentId_ = "";
    private Internal.ProtobufList<ParsedRemoteInputProto> remoteInputs_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<RemoteInputProto> backingRemoteInputs_ = GeneratedMessageLite.emptyProtobufList();
    private String reply_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<ParsedNotificationActionProto, Builder> implements ParsedNotificationActionProtoOrBuilder {
        public Builder addAllBackingRemoteInputs(Iterable<? extends RemoteInputProto> iterable) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addAllBackingRemoteInputs(iterable);
            return this;
        }

        public Builder addAllRemoteInputs(Iterable<? extends ParsedRemoteInputProto> iterable) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addAllRemoteInputs(iterable);
            return this;
        }

        public Builder addBackingRemoteInputs(RemoteInputProto remoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addBackingRemoteInputs(remoteInputProto);
            return this;
        }

        public Builder addRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addRemoteInputs(parsedRemoteInputProto);
            return this;
        }

        public Builder clearAllowGeneratedReplies() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearAllowGeneratedReplies();
            return this;
        }

        public Builder clearBackingRemoteInputs() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearBackingRemoteInputs();
            return this;
        }

        public Builder clearHintDisplayActionInline() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearHintDisplayActionInline();
            return this;
        }

        public Builder clearIntentId() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearIntentId();
            return this;
        }

        public Builder clearIsWatchContentIntent() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearIsWatchContentIntent();
            return this;
        }

        public Builder clearRemoteInputs() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearRemoteInputs();
            return this;
        }

        public Builder clearReply() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearReply();
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearTitle();
            return this;
        }

        public Builder clearWatchIntent() {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).clearWatchIntent();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public boolean getAllowGeneratedReplies() {
            return ((ParsedNotificationActionProto) this.instance).getAllowGeneratedReplies();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public RemoteInputProto getBackingRemoteInputs(int i) {
            return ((ParsedNotificationActionProto) this.instance).getBackingRemoteInputs(i);
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public int getBackingRemoteInputsCount() {
            return ((ParsedNotificationActionProto) this.instance).getBackingRemoteInputsCount();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public List<RemoteInputProto> getBackingRemoteInputsList() {
            return Collections.unmodifiableList(((ParsedNotificationActionProto) this.instance).getBackingRemoteInputsList());
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public boolean getHintDisplayActionInline() {
            return ((ParsedNotificationActionProto) this.instance).getHintDisplayActionInline();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public String getIntentId() {
            return ((ParsedNotificationActionProto) this.instance).getIntentId();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public ByteString getIntentIdBytes() {
            return ((ParsedNotificationActionProto) this.instance).getIntentIdBytes();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public boolean getIsWatchContentIntent() {
            return ((ParsedNotificationActionProto) this.instance).getIsWatchContentIntent();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public ParsedRemoteInputProto getRemoteInputs(int i) {
            return ((ParsedNotificationActionProto) this.instance).getRemoteInputs(i);
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public int getRemoteInputsCount() {
            return ((ParsedNotificationActionProto) this.instance).getRemoteInputsCount();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public List<ParsedRemoteInputProto> getRemoteInputsList() {
            return Collections.unmodifiableList(((ParsedNotificationActionProto) this.instance).getRemoteInputsList());
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public String getReply() {
            return ((ParsedNotificationActionProto) this.instance).getReply();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public ByteString getReplyBytes() {
            return ((ParsedNotificationActionProto) this.instance).getReplyBytes();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public String getTitle() {
            return ((ParsedNotificationActionProto) this.instance).getTitle();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public ByteString getTitleBytes() {
            return ((ParsedNotificationActionProto) this.instance).getTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public ParsedWatchIntentProto getWatchIntent() {
            return ((ParsedNotificationActionProto) this.instance).getWatchIntent();
        }

        @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
        public boolean hasWatchIntent() {
            return ((ParsedNotificationActionProto) this.instance).hasWatchIntent();
        }

        public Builder mergeWatchIntent(ParsedWatchIntentProto parsedWatchIntentProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).mergeWatchIntent(parsedWatchIntentProto);
            return this;
        }

        public Builder removeBackingRemoteInputs(int i) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).removeBackingRemoteInputs(i);
            return this;
        }

        public Builder removeRemoteInputs(int i) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).removeRemoteInputs(i);
            return this;
        }

        public Builder setAllowGeneratedReplies(boolean z) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setAllowGeneratedReplies(z);
            return this;
        }

        public Builder setBackingRemoteInputs(int i, RemoteInputProto remoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setBackingRemoteInputs(i, remoteInputProto);
            return this;
        }

        public Builder setHintDisplayActionInline(boolean z) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setHintDisplayActionInline(z);
            return this;
        }

        public Builder setIntentId(String str) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setIntentId(str);
            return this;
        }

        public Builder setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setIntentIdBytes(byteString);
            return this;
        }

        public Builder setIsWatchContentIntent(boolean z) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setIsWatchContentIntent(z);
            return this;
        }

        public Builder setRemoteInputs(int i, ParsedRemoteInputProto parsedRemoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setRemoteInputs(i, parsedRemoteInputProto);
            return this;
        }

        public Builder setReply(String str) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setReply(str);
            return this;
        }

        public Builder setReplyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setReplyBytes(byteString);
            return this;
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setTitle(str);
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setTitleBytes(byteString);
            return this;
        }

        public Builder setWatchIntent(ParsedWatchIntentProto parsedWatchIntentProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setWatchIntent(parsedWatchIntentProto);
            return this;
        }

        private Builder() {
            super(ParsedNotificationActionProto.DEFAULT_INSTANCE);
        }

        public Builder addBackingRemoteInputs(int i, RemoteInputProto remoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addBackingRemoteInputs(i, remoteInputProto);
            return this;
        }

        public Builder addRemoteInputs(int i, ParsedRemoteInputProto parsedRemoteInputProto) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addRemoteInputs(i, parsedRemoteInputProto);
            return this;
        }

        public Builder setBackingRemoteInputs(int i, RemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setBackingRemoteInputs(i, builder.build());
            return this;
        }

        public Builder setRemoteInputs(int i, ParsedRemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setRemoteInputs(i, builder.build());
            return this;
        }

        public Builder setWatchIntent(ParsedWatchIntentProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).setWatchIntent(builder.build());
            return this;
        }

        public Builder addBackingRemoteInputs(RemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addBackingRemoteInputs(builder.build());
            return this;
        }

        public Builder addRemoteInputs(ParsedRemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addRemoteInputs(builder.build());
            return this;
        }

        public Builder addBackingRemoteInputs(int i, RemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addBackingRemoteInputs(i, builder.build());
            return this;
        }

        public Builder addRemoteInputs(int i, ParsedRemoteInputProto.Builder builder) {
            copyOnWrite();
            ((ParsedNotificationActionProto) this.instance).addRemoteInputs(i, builder.build());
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
        ParsedNotificationActionProto parsedNotificationActionProto = new ParsedNotificationActionProto();
        DEFAULT_INSTANCE = parsedNotificationActionProto;
        GeneratedMessageLite.registerDefaultInstance(ParsedNotificationActionProto.class, parsedNotificationActionProto);
    }

    private ParsedNotificationActionProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllBackingRemoteInputs(Iterable<? extends RemoteInputProto> iterable) {
        ensureBackingRemoteInputsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.backingRemoteInputs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRemoteInputs(Iterable<? extends ParsedRemoteInputProto> iterable) {
        ensureRemoteInputsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.remoteInputs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBackingRemoteInputs(RemoteInputProto remoteInputProto) {
        remoteInputProto.getClass();
        ensureBackingRemoteInputsIsMutable();
        this.backingRemoteInputs_.add(remoteInputProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
        parsedRemoteInputProto.getClass();
        ensureRemoteInputsIsMutable();
        this.remoteInputs_.add(parsedRemoteInputProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowGeneratedReplies() {
        this.allowGeneratedReplies_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBackingRemoteInputs() {
        this.backingRemoteInputs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHintDisplayActionInline() {
        this.hintDisplayActionInline_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntentId() {
        this.intentId_ = getDefaultInstance().getIntentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsWatchContentIntent() {
        this.isWatchContentIntent_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoteInputs() {
        this.remoteInputs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReply() {
        this.reply_ = getDefaultInstance().getReply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchIntent() {
        this.watchIntent_ = null;
        this.bitField0_ &= -2;
    }

    private void ensureBackingRemoteInputsIsMutable() {
        Internal.ProtobufList<RemoteInputProto> protobufList = this.backingRemoteInputs_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.backingRemoteInputs_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureRemoteInputsIsMutable() {
        Internal.ProtobufList<ParsedRemoteInputProto> protobufList = this.remoteInputs_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.remoteInputs_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static ParsedNotificationActionProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWatchIntent(ParsedWatchIntentProto parsedWatchIntentProto) {
        parsedWatchIntentProto.getClass();
        ParsedWatchIntentProto parsedWatchIntentProto2 = this.watchIntent_;
        if (parsedWatchIntentProto2 == null || parsedWatchIntentProto2 == ParsedWatchIntentProto.getDefaultInstance()) {
            this.watchIntent_ = parsedWatchIntentProto;
        } else {
            this.watchIntent_ = ParsedWatchIntentProto.newBuilder(this.watchIntent_).mergeFrom((ParsedWatchIntentProto.Builder) parsedWatchIntentProto).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ParsedNotificationActionProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ParsedNotificationActionProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ParsedNotificationActionProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeBackingRemoteInputs(int i) {
        ensureBackingRemoteInputsIsMutable();
        this.backingRemoteInputs_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRemoteInputs(int i) {
        ensureRemoteInputsIsMutable();
        this.remoteInputs_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowGeneratedReplies(boolean z) {
        this.allowGeneratedReplies_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackingRemoteInputs(int i, RemoteInputProto remoteInputProto) {
        remoteInputProto.getClass();
        ensureBackingRemoteInputsIsMutable();
        this.backingRemoteInputs_.set(i, remoteInputProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintDisplayActionInline(boolean z) {
        this.hintDisplayActionInline_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentId(String str) {
        str.getClass();
        this.intentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intentId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsWatchContentIntent(boolean z) {
        this.isWatchContentIntent_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoteInputs(int i, ParsedRemoteInputProto parsedRemoteInputProto) {
        parsedRemoteInputProto.getClass();
        ensureRemoteInputsIsMutable();
        this.remoteInputs_.set(i, parsedRemoteInputProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReply(String str) {
        str.getClass();
        this.reply_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReplyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reply_ = byteString.toStringUtf8();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchIntent(ParsedWatchIntentProto parsedWatchIntentProto) {
        parsedWatchIntentProto.getClass();
        this.watchIntent_ = parsedWatchIntentProto;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ParsedNotificationActionProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004\u001b\u0005\u001b\u0006\u0007\u0007ဉ\u0000\b\u0007\tȈ", new Object[]{"bitField0_", "title_", "intentId_", "allowGeneratedReplies_", "remoteInputs_", ParsedRemoteInputProto.class, "backingRemoteInputs_", RemoteInputProto.class, "hintDisplayActionInline_", "watchIntent_", "isWatchContentIntent_", "reply_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ParsedNotificationActionProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ParsedNotificationActionProto.class) {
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

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public boolean getAllowGeneratedReplies() {
        return this.allowGeneratedReplies_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public RemoteInputProto getBackingRemoteInputs(int i) {
        return this.backingRemoteInputs_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public int getBackingRemoteInputsCount() {
        return this.backingRemoteInputs_.size();
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public List<RemoteInputProto> getBackingRemoteInputsList() {
        return this.backingRemoteInputs_;
    }

    public RemoteInputProtoOrBuilder getBackingRemoteInputsOrBuilder(int i) {
        return this.backingRemoteInputs_.get(i);
    }

    public List<? extends RemoteInputProtoOrBuilder> getBackingRemoteInputsOrBuilderList() {
        return this.backingRemoteInputs_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public boolean getHintDisplayActionInline() {
        return this.hintDisplayActionInline_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public String getIntentId() {
        return this.intentId_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public ByteString getIntentIdBytes() {
        return ByteString.copyFromUtf8(this.intentId_);
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public boolean getIsWatchContentIntent() {
        return this.isWatchContentIntent_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public ParsedRemoteInputProto getRemoteInputs(int i) {
        return this.remoteInputs_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public int getRemoteInputsCount() {
        return this.remoteInputs_.size();
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public List<ParsedRemoteInputProto> getRemoteInputsList() {
        return this.remoteInputs_;
    }

    public ParsedRemoteInputProtoOrBuilder getRemoteInputsOrBuilder(int i) {
        return this.remoteInputs_.get(i);
    }

    public List<? extends ParsedRemoteInputProtoOrBuilder> getRemoteInputsOrBuilderList() {
        return this.remoteInputs_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public String getReply() {
        return this.reply_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public ByteString getReplyBytes() {
        return ByteString.copyFromUtf8(this.reply_);
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public ParsedWatchIntentProto getWatchIntent() {
        ParsedWatchIntentProto parsedWatchIntentProto = this.watchIntent_;
        return parsedWatchIntentProto == null ? ParsedWatchIntentProto.getDefaultInstance() : parsedWatchIntentProto;
    }

    @Override // com.heytap.health.ntf.proto.ParsedNotificationActionProtoOrBuilder
    public boolean hasWatchIntent() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(ParsedNotificationActionProto parsedNotificationActionProto) {
        return DEFAULT_INSTANCE.createBuilder(parsedNotificationActionProto);
    }

    public static ParsedNotificationActionProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ParsedNotificationActionProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ParsedNotificationActionProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBackingRemoteInputs(int i, RemoteInputProto remoteInputProto) {
        remoteInputProto.getClass();
        ensureBackingRemoteInputsIsMutable();
        this.backingRemoteInputs_.add(i, remoteInputProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRemoteInputs(int i, ParsedRemoteInputProto parsedRemoteInputProto) {
        parsedRemoteInputProto.getClass();
        ensureRemoteInputsIsMutable();
        this.remoteInputs_.add(i, parsedRemoteInputProto);
    }

    public static ParsedNotificationActionProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ParsedNotificationActionProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ParsedNotificationActionProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ParsedNotificationActionProto parseFrom(InputStream inputStream) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ParsedNotificationActionProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ParsedNotificationActionProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ParsedNotificationActionProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedNotificationActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
