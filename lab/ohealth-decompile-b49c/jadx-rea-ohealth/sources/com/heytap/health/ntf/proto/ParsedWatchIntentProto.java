package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes10.dex */
public final class ParsedWatchIntentProto extends GeneratedMessageLite<ParsedWatchIntentProto, Builder> implements ParsedWatchIntentProtoOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 2;
    private static final ParsedWatchIntentProto DEFAULT_INSTANCE;
    public static final int EXTRAS_FIELD_NUMBER = 4;
    public static final int FLAGS_FIELD_NUMBER = 5;
    public static final int PACKAGENAME_FIELD_NUMBER = 3;
    private static volatile Parser<ParsedWatchIntentProto> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int flags_;
    private int type_;
    private MapFieldLite<String, String> extras_ = MapFieldLite.emptyMapField();
    private String action_ = "";
    private String packageName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<ParsedWatchIntentProto, Builder> implements ParsedWatchIntentProtoOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).clearAction();
            return this;
        }

        public Builder clearExtras() {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).getMutableExtrasMap().clear();
            return this;
        }

        public Builder clearFlags() {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).clearFlags();
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).clearPackageName();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public boolean containsExtras(String str) {
            str.getClass();
            return ((ParsedWatchIntentProto) this.instance).getExtrasMap().containsKey(str);
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public String getAction() {
            return ((ParsedWatchIntentProto) this.instance).getAction();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public ByteString getActionBytes() {
            return ((ParsedWatchIntentProto) this.instance).getActionBytes();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        @Deprecated
        public Map<String, String> getExtras() {
            return getExtrasMap();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public int getExtrasCount() {
            return ((ParsedWatchIntentProto) this.instance).getExtrasMap().size();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public Map<String, String> getExtrasMap() {
            return Collections.unmodifiableMap(((ParsedWatchIntentProto) this.instance).getExtrasMap());
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public String getExtrasOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> extrasMap = ((ParsedWatchIntentProto) this.instance).getExtrasMap();
            return extrasMap.containsKey(str) ? extrasMap.get(str) : str2;
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public String getExtrasOrThrow(String str) {
            str.getClass();
            Map<String, String> extrasMap = ((ParsedWatchIntentProto) this.instance).getExtrasMap();
            if (extrasMap.containsKey(str)) {
                return extrasMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public int getFlags() {
            return ((ParsedWatchIntentProto) this.instance).getFlags();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public String getPackageName() {
            return ((ParsedWatchIntentProto) this.instance).getPackageName();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public ByteString getPackageNameBytes() {
            return ((ParsedWatchIntentProto) this.instance).getPackageNameBytes();
        }

        @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
        public int getType() {
            return ((ParsedWatchIntentProto) this.instance).getType();
        }

        public Builder putAllExtras(Map<String, String> map) {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).getMutableExtrasMap().putAll(map);
            return this;
        }

        public Builder putExtras(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).getMutableExtrasMap().put(str, str2);
            return this;
        }

        public Builder removeExtras(String str) {
            str.getClass();
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).getMutableExtrasMap().remove(str);
            return this;
        }

        public Builder setAction(String str) {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setAction(str);
            return this;
        }

        public Builder setActionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setActionBytes(byteString);
            return this;
        }

        public Builder setFlags(int i) {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setFlags(i);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setPackageName(str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setPackageNameBytes(byteString);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((ParsedWatchIntentProto) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(ParsedWatchIntentProto.DEFAULT_INSTANCE);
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

    public static final class b {
        public static final MapEntryLite<String, String> a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            a = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    static {
        ParsedWatchIntentProto parsedWatchIntentProto = new ParsedWatchIntentProto();
        DEFAULT_INSTANCE = parsedWatchIntentProto;
        GeneratedMessageLite.registerDefaultInstance(ParsedWatchIntentProto.class, parsedWatchIntentProto);
    }

    private ParsedWatchIntentProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = getDefaultInstance().getAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlags() {
        this.flags_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageName() {
        this.packageName_ = getDefaultInstance().getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static ParsedWatchIntentProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableExtrasMap() {
        return internalGetMutableExtras();
    }

    private MapFieldLite<String, String> internalGetExtras() {
        return this.extras_;
    }

    private MapFieldLite<String, String> internalGetMutableExtras() {
        if (!this.extras_.isMutable()) {
            this.extras_ = this.extras_.mutableCopy();
        }
        return this.extras_;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ParsedWatchIntentProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ParsedWatchIntentProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ParsedWatchIntentProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(String str) {
        str.getClass();
        this.action_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.action_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlags(int i) {
        this.flags_ = i;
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
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public boolean containsExtras(String str) {
        str.getClass();
        return internalGetExtras().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ParsedWatchIntentProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u00042\u0005\u0004", new Object[]{"type_", "action_", "packageName_", "extras_", b.a, "flags_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ParsedWatchIntentProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ParsedWatchIntentProto.class) {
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

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public String getAction() {
        return this.action_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public ByteString getActionBytes() {
        return ByteString.copyFromUtf8(this.action_);
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    @Deprecated
    public Map<String, String> getExtras() {
        return getExtrasMap();
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public int getExtrasCount() {
        return internalGetExtras().size();
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public Map<String, String> getExtrasMap() {
        return Collections.unmodifiableMap(internalGetExtras());
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public String getExtrasOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetExtras = internalGetExtras();
        return mapFieldLiteInternalGetExtras.containsKey(str) ? mapFieldLiteInternalGetExtras.get(str) : str2;
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public String getExtrasOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetExtras = internalGetExtras();
        if (mapFieldLiteInternalGetExtras.containsKey(str)) {
            return mapFieldLiteInternalGetExtras.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public int getFlags() {
        return this.flags_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    @Override // com.heytap.health.ntf.proto.ParsedWatchIntentProtoOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(ParsedWatchIntentProto parsedWatchIntentProto) {
        return DEFAULT_INSTANCE.createBuilder(parsedWatchIntentProto);
    }

    public static ParsedWatchIntentProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ParsedWatchIntentProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ParsedWatchIntentProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ParsedWatchIntentProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ParsedWatchIntentProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ParsedWatchIntentProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ParsedWatchIntentProto parseFrom(InputStream inputStream) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ParsedWatchIntentProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ParsedWatchIntentProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ParsedWatchIntentProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ParsedWatchIntentProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
