package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvFocusBehaviorItem;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$TimeToIntValueInfo;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$HrvInfo extends GeneratedMessageLite<CardiovascularProto$HrvInfo, Builder> implements CardiovascularProto$HrvInfoOrBuilder {
    private static final CardiovascularProto$HrvInfo DEFAULT_INSTANCE;
    public static final int HRVFOCUSBEHAVIORLIST_FIELD_NUMBER = 4;
    public static final int HRVLATESTVALUE_FIELD_NUMBER = 5;
    public static final int HRVSTATE_FIELD_NUMBER = 2;
    public static final int HRVVALUELIST_FIELD_NUMBER = 1;
    public static final int HRVWEEKSTATE_FIELD_NUMBER = 3;
    private static volatile Parser<CardiovascularProto$HrvInfo> PARSER;
    private int hrvLatestValue_;
    private int hrvState_;
    private int hrvWeekState_;
    private Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> hrvValueList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<CardiovascularProto$HrvFocusBehaviorItem> hrvFocusBehaviorList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$HrvInfo, Builder> implements CardiovascularProto$HrvInfoOrBuilder {
        public Builder addAllHrvFocusBehaviorList(Iterable<? extends CardiovascularProto$HrvFocusBehaviorItem> iterable) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addAllHrvFocusBehaviorList(iterable);
            return this;
        }

        public Builder addAllHrvValueList(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addAllHrvValueList(iterable);
            return this;
        }

        public Builder addHrvFocusBehaviorList(CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvFocusBehaviorList(cardiovascularProto$HrvFocusBehaviorItem);
            return this;
        }

        public Builder addHrvValueList(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvValueList(cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder clearHrvFocusBehaviorList() {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).clearHrvFocusBehaviorList();
            return this;
        }

        public Builder clearHrvLatestValue() {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).clearHrvLatestValue();
            return this;
        }

        public Builder clearHrvState() {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).clearHrvState();
            return this;
        }

        public Builder clearHrvValueList() {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).clearHrvValueList();
            return this;
        }

        public Builder clearHrvWeekState() {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).clearHrvWeekState();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public CardiovascularProto$HrvFocusBehaviorItem getHrvFocusBehaviorList(int i) {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvFocusBehaviorList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public int getHrvFocusBehaviorListCount() {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvFocusBehaviorListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public List<CardiovascularProto$HrvFocusBehaviorItem> getHrvFocusBehaviorListList() {
            return Collections.unmodifiableList(((CardiovascularProto$HrvInfo) this.instance).getHrvFocusBehaviorListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public int getHrvLatestValue() {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvLatestValue();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public int getHrvState() {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvState();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public CardiovascularProto$TimeToIntValueInfo getHrvValueList(int i) {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvValueList(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public int getHrvValueListCount() {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvValueListCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public List<CardiovascularProto$TimeToIntValueInfo> getHrvValueListList() {
            return Collections.unmodifiableList(((CardiovascularProto$HrvInfo) this.instance).getHrvValueListList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
        public int getHrvWeekState() {
            return ((CardiovascularProto$HrvInfo) this.instance).getHrvWeekState();
        }

        public Builder removeHrvFocusBehaviorList(int i) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).removeHrvFocusBehaviorList(i);
            return this;
        }

        public Builder removeHrvValueList(int i) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).removeHrvValueList(i);
            return this;
        }

        public Builder setHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvFocusBehaviorList(i, cardiovascularProto$HrvFocusBehaviorItem);
            return this;
        }

        public Builder setHrvLatestValue(int i) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvLatestValue(i);
            return this;
        }

        public Builder setHrvState(int i) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvState(i);
            return this;
        }

        public Builder setHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvValueList(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder setHrvWeekState(int i) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvWeekState(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$HrvInfo.DEFAULT_INSTANCE);
        }

        public Builder addHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvFocusBehaviorList(i, cardiovascularProto$HrvFocusBehaviorItem);
            return this;
        }

        public Builder addHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvValueList(i, cardiovascularProto$TimeToIntValueInfo);
            return this;
        }

        public Builder setHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvFocusBehaviorList(i, builder.build());
            return this;
        }

        public Builder setHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).setHrvValueList(i, builder.build());
            return this;
        }

        public Builder addHrvFocusBehaviorList(CardiovascularProto$HrvFocusBehaviorItem.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvFocusBehaviorList(builder.build());
            return this;
        }

        public Builder addHrvValueList(CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvValueList(builder.build());
            return this;
        }

        public Builder addHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvFocusBehaviorList(i, builder.build());
            return this;
        }

        public Builder addHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$HrvInfo) this.instance).addHrvValueList(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$HrvInfo cardiovascularProto$HrvInfo = new CardiovascularProto$HrvInfo();
        DEFAULT_INSTANCE = cardiovascularProto$HrvInfo;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$HrvInfo.class, cardiovascularProto$HrvInfo);
    }

    private CardiovascularProto$HrvInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHrvFocusBehaviorList(Iterable<? extends CardiovascularProto$HrvFocusBehaviorItem> iterable) {
        ensureHrvFocusBehaviorListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.hrvFocusBehaviorList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHrvValueList(Iterable<? extends CardiovascularProto$TimeToIntValueInfo> iterable) {
        ensureHrvValueListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.hrvValueList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHrvFocusBehaviorList(CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
        cardiovascularProto$HrvFocusBehaviorItem.getClass();
        ensureHrvFocusBehaviorListIsMutable();
        this.hrvFocusBehaviorList_.add(cardiovascularProto$HrvFocusBehaviorItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHrvValueList(CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureHrvValueListIsMutable();
        this.hrvValueList_.add(cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHrvFocusBehaviorList() {
        this.hrvFocusBehaviorList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHrvLatestValue() {
        this.hrvLatestValue_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHrvState() {
        this.hrvState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHrvValueList() {
        this.hrvValueList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHrvWeekState() {
        this.hrvWeekState_ = 0;
    }

    private void ensureHrvFocusBehaviorListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$HrvFocusBehaviorItem> protobufList = this.hrvFocusBehaviorList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.hrvFocusBehaviorList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureHrvValueListIsMutable() {
        Internal.ProtobufList<CardiovascularProto$TimeToIntValueInfo> protobufList = this.hrvValueList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.hrvValueList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$HrvInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$HrvInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$HrvInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$HrvInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeHrvFocusBehaviorList(int i) {
        ensureHrvFocusBehaviorListIsMutable();
        this.hrvFocusBehaviorList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeHrvValueList(int i) {
        ensureHrvValueListIsMutable();
        this.hrvValueList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
        cardiovascularProto$HrvFocusBehaviorItem.getClass();
        ensureHrvFocusBehaviorListIsMutable();
        this.hrvFocusBehaviorList_.set(i, cardiovascularProto$HrvFocusBehaviorItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHrvLatestValue(int i) {
        this.hrvLatestValue_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHrvState(int i) {
        this.hrvState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureHrvValueListIsMutable();
        this.hrvValueList_.set(i, cardiovascularProto$TimeToIntValueInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHrvWeekState(int i) {
        this.hrvWeekState_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$HrvInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u001b\u0002\u000b\u0003\u000b\u0004\u001b\u0005\u000b", new Object[]{"hrvValueList_", CardiovascularProto$TimeToIntValueInfo.class, "hrvState_", "hrvWeekState_", "hrvFocusBehaviorList_", CardiovascularProto$HrvFocusBehaviorItem.class, "hrvLatestValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$HrvInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$HrvInfo.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public CardiovascularProto$HrvFocusBehaviorItem getHrvFocusBehaviorList(int i) {
        return this.hrvFocusBehaviorList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public int getHrvFocusBehaviorListCount() {
        return this.hrvFocusBehaviorList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public List<CardiovascularProto$HrvFocusBehaviorItem> getHrvFocusBehaviorListList() {
        return this.hrvFocusBehaviorList_;
    }

    public CardiovascularProto$HrvFocusBehaviorItemOrBuilder getHrvFocusBehaviorListOrBuilder(int i) {
        return this.hrvFocusBehaviorList_.get(i);
    }

    public List<? extends CardiovascularProto$HrvFocusBehaviorItemOrBuilder> getHrvFocusBehaviorListOrBuilderList() {
        return this.hrvFocusBehaviorList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public int getHrvLatestValue() {
        return this.hrvLatestValue_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public int getHrvState() {
        return this.hrvState_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public CardiovascularProto$TimeToIntValueInfo getHrvValueList(int i) {
        return this.hrvValueList_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public int getHrvValueListCount() {
        return this.hrvValueList_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public List<CardiovascularProto$TimeToIntValueInfo> getHrvValueListList() {
        return this.hrvValueList_;
    }

    public CardiovascularProto$TimeToIntValueInfoOrBuilder getHrvValueListOrBuilder(int i) {
        return this.hrvValueList_.get(i);
    }

    public List<? extends CardiovascularProto$TimeToIntValueInfoOrBuilder> getHrvValueListOrBuilderList() {
        return this.hrvValueList_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$HrvInfoOrBuilder
    public int getHrvWeekState() {
        return this.hrvWeekState_;
    }

    public static Builder newBuilder(CardiovascularProto$HrvInfo cardiovascularProto$HrvInfo) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$HrvInfo);
    }

    public static CardiovascularProto$HrvInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$HrvInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$HrvInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHrvFocusBehaviorList(int i, CardiovascularProto$HrvFocusBehaviorItem cardiovascularProto$HrvFocusBehaviorItem) {
        cardiovascularProto$HrvFocusBehaviorItem.getClass();
        ensureHrvFocusBehaviorListIsMutable();
        this.hrvFocusBehaviorList_.add(i, cardiovascularProto$HrvFocusBehaviorItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHrvValueList(int i, CardiovascularProto$TimeToIntValueInfo cardiovascularProto$TimeToIntValueInfo) {
        cardiovascularProto$TimeToIntValueInfo.getClass();
        ensureHrvValueListIsMutable();
        this.hrvValueList_.add(i, cardiovascularProto$TimeToIntValueInfo);
    }

    public static CardiovascularProto$HrvInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$HrvInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$HrvInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$HrvInfo parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$HrvInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$HrvInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$HrvInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$HrvInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
