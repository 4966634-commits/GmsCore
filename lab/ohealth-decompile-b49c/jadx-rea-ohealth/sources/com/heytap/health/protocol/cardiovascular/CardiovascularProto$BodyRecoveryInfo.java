package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToIntValueInfo;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$BodyRecoveryInfo extends GeneratedMessageLite<CardiovascularProto$BodyRecoveryInfo, Builder> implements CardiovascularProto$BodyRecoveryInfoOrBuilder {
    private static final CardiovascularProto$BodyRecoveryInfo DEFAULT_INSTANCE;
    private static volatile Parser<CardiovascularProto$BodyRecoveryInfo> PARSER = null;
    public static final int PERCENTLIST_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 1;
    private Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> percentList_ = GeneratedMessageLite.emptyProtobufList();
    private int state_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$BodyRecoveryInfo, Builder> implements CardiovascularProto$BodyRecoveryInfoOrBuilder {
        public Builder addAllPercentList(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).addAllPercentList(iterable);
            return this;
        }

        public Builder addPercentList(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).addPercentList(cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder clearPercentList() {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).clearPercentList();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).clearState();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
        public CardiovascularProto$TimeToIntValueInfo getPercentList(int i) {
            return ((CardiovascularProto$BodyRecoveryInfo) this.instance).getPercentList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
        public int getPercentListCount() {
            return ((CardiovascularProto$BodyRecoveryInfo) this.instance).getPercentListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
        public List<CardiovascularProto$TimeToIntValueInfo> getPercentListList() {
            return Collections.unmodifiableList(((CardiovascularProto$BodyRecoveryInfo) this.instance).getPercentListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
        public int getState() {
            return ((CardiovascularProto$BodyRecoveryInfo) this.instance).getState();
        }

        public Builder removePercentList(int i) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).removePercentList(i);
            return this;
        }

        public Builder setPercentList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).setPercentList(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).setState(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$BodyRecoveryInfo.DEFAULT_INSTANCE);
        }

        public Builder addPercentList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).addPercentList(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder setPercentList(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).setPercentList(i, builder.build());
            return this;
        }

        public Builder addPercentList(CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).addPercentList(builder.build());
            return this;
        }

        public Builder addPercentList(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$BodyRecoveryInfo) this.instance).addPercentList(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$BodyRecoveryInfo cardiovascularProto$BodyRecoveryInfo = new CardiovascularProto$BodyRecoveryInfo();
        DEFAULT_INSTANCE = cardiovascularProto$BodyRecoveryInfo;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$BodyRecoveryInfo.class, cardiovascularProto$BodyRecoveryInfo);
    }

    private CardiovascularProto$BodyRecoveryInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPercentList(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
        ensurePercentListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.percentList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPercentList(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensurePercentListIsMutable();
        this.percentList_.add(cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPercentList() {
        this.percentList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    private void ensurePercentListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> protobufList = this.percentList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.percentList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$BodyRecoveryInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$BodyRecoveryInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$BodyRecoveryInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePercentList(int i) {
        ensurePercentListIsMutable();
        this.percentList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPercentList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensurePercentListIsMutable();
        this.percentList_.set(i, cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.state_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$BodyRecoveryInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"state_", "percentList_", CardiovascularProto$TimeToIntValueInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$BodyRecoveryInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$BodyRecoveryInfo.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
    public CardiovascularProto$TimeToIntValueInfo getPercentList(int i) {
        return this.percentList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
    public int getPercentListCount() {
        return this.percentList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
    public List<CardiovascularProto$TimeToIntValueInfo> getPercentListList() {
        return this.percentList_;
    }

    public CardiovascularProto$TimeToIntValueInfoOrBuilder getPercentListOrBuilder(int i) {
        return this.percentList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToIntValueInfoOrBuilder> getPercentListOrBuilderList() {
        return this.percentList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$BodyRecoveryInfoOrBuilder
    public int getState() {
        return this.state_;
    }

    public static Builder newBuilder(CardiovascularProto$BodyRecoveryInfo cardiovascularProto$BodyRecoveryInfo) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$BodyRecoveryInfo);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPercentList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensurePercentListIsMutable();
        this.percentList_.add(i, cardiovascularProto$TimeToIntValueInfo);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$BodyRecoveryInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$BodyRecoveryInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
