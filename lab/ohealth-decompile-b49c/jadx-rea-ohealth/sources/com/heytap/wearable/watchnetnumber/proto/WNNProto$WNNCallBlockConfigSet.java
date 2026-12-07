package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.xqo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class WNNProto$WNNCallBlockConfigSet extends GeneratedMessageLite<WNNProto$WNNCallBlockConfigSet, Builder> implements WNNProto$WNNCallBlockConfigSetOrBuilder {
    public static final int ADVERSTING_FIELD_NUMBER = 3;
    private static final WNNProto$WNNCallBlockConfigSet DEFAULT_INSTANCE;
    public static final int HARASS_FIELD_NUMBER = 2;
    private static volatile Parser<WNNProto$WNNCallBlockConfigSet> PARSER = null;
    public static final int PHISHING_FIELD_NUMBER = 1;
    public static final int REALESTATE_FIELD_NUMBER = 4;
    public static final int REPEATED_FIELD_NUMBER = 5;
    public static final int THRESHOLD_FIELD_NUMBER = 6;
    private boolean adversting_;
    private boolean harass_;
    private boolean phishing_;
    private boolean realEstate_;
    private boolean repeated_;
    private int threshold_;

    public static final class Builder extends GeneratedMessageLite.Builder<WNNProto$WNNCallBlockConfigSet, Builder> implements WNNProto$WNNCallBlockConfigSetOrBuilder {
        public Builder clearAdversting() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearAdversting();
            return this;
        }

        public Builder clearHarass() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearHarass();
            return this;
        }

        public Builder clearPhishing() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearPhishing();
            return this;
        }

        public Builder clearRealEstate() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearRealEstate();
            return this;
        }

        public Builder clearRepeated() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearRepeated();
            return this;
        }

        public Builder clearThreshold() {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).clearThreshold();
            return this;
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public boolean getAdversting() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getAdversting();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public boolean getHarass() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getHarass();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public boolean getPhishing() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getPhishing();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public boolean getRealEstate() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getRealEstate();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public boolean getRepeated() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getRepeated();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
        public int getThreshold() {
            return ((WNNProto$WNNCallBlockConfigSet) this.instance).getThreshold();
        }

        public Builder setAdversting(boolean z) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setAdversting(z);
            return this;
        }

        public Builder setHarass(boolean z) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setHarass(z);
            return this;
        }

        public Builder setPhishing(boolean z) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setPhishing(z);
            return this;
        }

        public Builder setRealEstate(boolean z) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setRealEstate(z);
            return this;
        }

        public Builder setRepeated(boolean z) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setRepeated(z);
            return this;
        }

        public Builder setThreshold(int i) {
            copyOnWrite();
            ((WNNProto$WNNCallBlockConfigSet) this.instance).setThreshold(i);
            return this;
        }

        private Builder() {
            super(WNNProto$WNNCallBlockConfigSet.DEFAULT_INSTANCE);
        }
    }

    static {
        WNNProto$WNNCallBlockConfigSet wNNProto$WNNCallBlockConfigSet = new WNNProto$WNNCallBlockConfigSet();
        DEFAULT_INSTANCE = wNNProto$WNNCallBlockConfigSet;
        GeneratedMessageLite.registerDefaultInstance(WNNProto$WNNCallBlockConfigSet.class, wNNProto$WNNCallBlockConfigSet);
    }

    private WNNProto$WNNCallBlockConfigSet() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAdversting() {
        this.adversting_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHarass() {
        this.harass_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPhishing() {
        this.phishing_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRealEstate() {
        this.realEstate_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRepeated() {
        this.repeated_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearThreshold() {
        this.threshold_ = 0;
    }

    public static WNNProto$WNNCallBlockConfigSet getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WNNProto$WNNCallBlockConfigSet parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WNNProto$WNNCallBlockConfigSet> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdversting(boolean z) {
        this.adversting_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHarass(boolean z) {
        this.harass_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPhishing(boolean z) {
        this.phishing_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRealEstate(boolean z) {
        this.realEstate_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRepeated(boolean z) {
        this.repeated_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThreshold(int i) {
        this.threshold_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = xqo.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WNNProto$WNNCallBlockConfigSet();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0004", new Object[]{"phishing_", "harass_", "adversting_", "realEstate_", "repeated_", "threshold_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WNNProto$WNNCallBlockConfigSet> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WNNProto$WNNCallBlockConfigSet.class) {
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

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public boolean getAdversting() {
        return this.adversting_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public boolean getHarass() {
        return this.harass_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public boolean getPhishing() {
        return this.phishing_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public boolean getRealEstate() {
        return this.realEstate_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public boolean getRepeated() {
        return this.repeated_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockConfigSetOrBuilder
    public int getThreshold() {
        return this.threshold_;
    }

    public static Builder newBuilder(WNNProto$WNNCallBlockConfigSet wNNProto$WNNCallBlockConfigSet) {
        return DEFAULT_INSTANCE.createBuilder(wNNProto$WNNCallBlockConfigSet);
    }

    public static WNNProto$WNNCallBlockConfigSet parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WNNProto$WNNCallBlockConfigSet parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNCallBlockConfigSet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
