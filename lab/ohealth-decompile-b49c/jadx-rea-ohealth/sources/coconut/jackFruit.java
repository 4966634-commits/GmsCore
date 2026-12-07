package coconut;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class jackFruit extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final jackFruit f = new jackFruit();
    public static final coconut g = new coconut();
    public int a;
    public volatile Object b;
    public volatile Object blueberry;
    public int c;

    /* renamed from: coconut, reason: collision with root package name */
    public int f53coconut;
    public int cranberry;
    public volatile Object d;
    public byte e;

    /* renamed from: jackFruit, reason: collision with root package name */
    public volatile Object f54jackFruit;
    public int kiwifruit;
    public boolean mango;
    public Internal.IntList pineapple;
    public int pitaya;
    public volatile Object prunes;
    public int raspberry;

    public class coconut extends AbstractParser<jackFruit> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            C0145jackFruit builder = jackFruit.f.toBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
                return builder.buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builder.buildPartial());
            } catch (UninitializedMessageException e2) {
                throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            } catch (IOException e3) {
                throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builder.buildPartial());
            }
        }
    }

    /* renamed from: coconut.jackFruit$jackFruit, reason: collision with other inner class name */
    public static final class C0145jackFruit extends GeneratedMessageV3.Builder<C0145jackFruit> implements MessageOrBuilder {
        public int a;
        public Object b;
        public Object blueberry;
        public int c;

        /* renamed from: coconut, reason: collision with root package name */
        public int f55coconut;
        public Object cranberry;
        public Object d;

        /* renamed from: jackFruit, reason: collision with root package name */
        public int f56jackFruit;
        public Internal.IntList kiwifruit;
        public int mango;
        public int pineapple;
        public boolean pitaya;
        public Object prunes;
        public int raspberry;

        public C0145jackFruit() {
            this.prunes = "";
            this.blueberry = "";
            this.cranberry = "";
            this.raspberry = 0;
            this.mango = 0;
            this.kiwifruit = GeneratedMessageV3.emptyIntList();
            this.b = "";
            this.c = 0;
            this.d = "";
        }

        public final C0145jackFruit blueberry(String str) {
            str.getClass();
            this.prunes = str;
            this.f55coconut |= 2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final C0145jackFruit clear() {
            super.clear();
            this.f55coconut = 0;
            this.f56jackFruit = 0;
            this.prunes = "";
            this.blueberry = "";
            this.cranberry = "";
            this.raspberry = 0;
            this.mango = 0;
            this.pitaya = false;
            this.pineapple = 0;
            this.kiwifruit = GeneratedMessageV3.emptyIntList();
            this.a = 0;
            this.b = "";
            this.c = 0;
            this.d = "";
            return this;
        }

        public final C0145jackFruit coconut(ArrayList arrayList) {
            prunes();
            AbstractMessageLite.Builder.addAll((Iterable) arrayList, (List) this.kiwifruit);
            onChanged();
            return this;
        }

        public final C0145jackFruit cranberry(String str) {
            str.getClass();
            this.cranberry = str;
            this.f55coconut |= 8;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return jackFruit.f;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.e;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.f.ensureFieldAccessorsInitialized(jackFruit.class, C0145jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final jackFruit buildPartial() {
            jackFruit jackfruit = new jackFruit(this);
            if ((this.f55coconut & 256) != 0) {
                this.kiwifruit.makeImmutable();
                this.f55coconut &= -257;
            }
            jackfruit.pineapple = this.kiwifruit;
            int i = this.f55coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    jackfruit.f53coconut = this.f56jackFruit;
                }
                if ((i & 2) != 0) {
                    jackfruit.f54jackFruit = this.prunes;
                }
                if ((i & 4) != 0) {
                    jackfruit.prunes = this.blueberry;
                }
                if ((i & 8) != 0) {
                    jackfruit.blueberry = this.cranberry;
                }
                if ((i & 16) != 0) {
                    jackfruit.cranberry = this.raspberry;
                }
                if ((i & 32) != 0) {
                    jackfruit.raspberry = this.mango;
                }
                if ((i & 64) != 0) {
                    jackfruit.mango = this.pitaya;
                }
                if ((i & 128) != 0) {
                    jackfruit.pitaya = this.pineapple;
                }
                if ((i & 512) != 0) {
                    jackfruit.a = this.a;
                }
                if ((i & 1024) != 0) {
                    jackfruit.b = this.b;
                }
                if ((i & 2048) != 0) {
                    jackfruit.c = this.c;
                }
                if ((i & 4096) != 0) {
                    jackfruit.d = this.d;
                }
            }
            onBuilt();
            return jackfruit;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final C0145jackFruit mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                z = true;
                            case 8:
                                this.f56jackFruit = codedInputStream.readInt32();
                                this.f55coconut |= 1;
                            case 18:
                                this.prunes = codedInputStream.readStringRequireUtf8();
                                this.f55coconut |= 2;
                            case 26:
                                this.blueberry = codedInputStream.readStringRequireUtf8();
                                this.f55coconut |= 4;
                            case 34:
                                this.cranberry = codedInputStream.readStringRequireUtf8();
                                this.f55coconut |= 8;
                            case 40:
                                this.raspberry = codedInputStream.readEnum();
                                this.f55coconut |= 16;
                            case 48:
                                this.mango = codedInputStream.readEnum();
                                this.f55coconut |= 32;
                            case 56:
                                this.pitaya = codedInputStream.readBool();
                                this.f55coconut |= 64;
                            case 64:
                                this.pineapple = codedInputStream.readInt32();
                                this.f55coconut |= 128;
                            case 72:
                                int int32 = codedInputStream.readInt32();
                                prunes();
                                this.kiwifruit.addInt(int32);
                            case 74:
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                prunes();
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.kiwifruit.addInt(codedInputStream.readInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            case 80:
                                this.a = codedInputStream.readInt32();
                                this.f55coconut |= 512;
                            case 90:
                                this.b = codedInputStream.readStringRequireUtf8();
                                this.f55coconut |= 1024;
                            case 96:
                                this.c = codedInputStream.readEnum();
                                this.f55coconut |= 2048;
                            case 106:
                                this.d = codedInputStream.readStringRequireUtf8();
                                this.f55coconut |= 4096;
                            default:
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                    z = true;
                                }
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } catch (Throwable th) {
                    onChanged();
                    throw th;
                }
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (C0145jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        public final void prunes() {
            if ((this.f55coconut & 256) == 0) {
                this.kiwifruit = GeneratedMessageV3.mutableCopy(this.kiwifruit);
                this.f55coconut |= 256;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (C0145jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            return jackFruit.f;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (C0145jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (C0145jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (C0145jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final jackFruit build() {
            jackFruit jackfruitBuildPartial = buildPartial();
            if (jackfruitBuildPartial.isInitialized()) {
                return jackfruitBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) jackfruitBuildPartial);
        }

        public final C0145jackFruit prunes(String str) {
            str.getClass();
            this.b = str;
            this.f55coconut |= 1024;
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(int i) {
            this.a = i;
            this.f55coconut |= 512;
            onChanged();
            return this;
        }

        public final C0145jackFruit prunes(int i) {
            this.pineapple = i;
            this.f55coconut |= 128;
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(mango mangoVar) {
            mangoVar.getClass();
            this.f55coconut |= 32;
            this.mango = mangoVar.getNumber();
            onChanged();
            return this;
        }

        public C0145jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.prunes = "";
            this.blueberry = "";
            this.cranberry = "";
            this.raspberry = 0;
            this.mango = 0;
            this.kiwifruit = GeneratedMessageV3.emptyIntList();
            this.b = "";
            this.c = 0;
            this.d = "";
        }

        public final C0145jackFruit coconut(String str) {
            str.getClass();
            this.d = str;
            this.f55coconut |= 4096;
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(pitaya pitayaVar) {
            pitayaVar.getClass();
            this.f55coconut |= 16;
            this.raspberry = pitayaVar.getNumber();
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(a aVar) {
            aVar.getClass();
            this.f55coconut |= 2048;
            this.c = aVar.getNumber();
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(boolean z) {
            this.pitaya = z;
            this.f55coconut |= 64;
            onChanged();
            return this;
        }

        public final C0145jackFruit coconut(jackFruit jackfruit) {
            String stringUtf8;
            String stringUtf82;
            String stringUtf83;
            String stringUtf84;
            String stringUtf85;
            if (jackfruit == jackFruit.f) {
                return this;
            }
            int i = jackfruit.f53coconut;
            if (i != 0) {
                jackFruit(i);
            }
            Object obj = jackfruit.f54jackFruit;
            if (obj instanceof String) {
                stringUtf8 = (String) obj;
            } else {
                stringUtf8 = ((ByteString) obj).toStringUtf8();
                jackfruit.f54jackFruit = stringUtf8;
            }
            if (!stringUtf8.isEmpty()) {
                this.prunes = jackfruit.f54jackFruit;
                this.f55coconut |= 2;
                onChanged();
            }
            Object obj2 = jackfruit.prunes;
            if (obj2 instanceof String) {
                stringUtf82 = (String) obj2;
            } else {
                stringUtf82 = ((ByteString) obj2).toStringUtf8();
                jackfruit.prunes = stringUtf82;
            }
            if (!stringUtf82.isEmpty()) {
                this.blueberry = jackfruit.prunes;
                this.f55coconut |= 4;
                onChanged();
            }
            Object obj3 = jackfruit.blueberry;
            if (obj3 instanceof String) {
                stringUtf83 = (String) obj3;
            } else {
                stringUtf83 = ((ByteString) obj3).toStringUtf8();
                jackfruit.blueberry = stringUtf83;
            }
            if (!stringUtf83.isEmpty()) {
                this.cranberry = jackfruit.blueberry;
                this.f55coconut |= 8;
                onChanged();
            }
            int i2 = jackfruit.cranberry;
            if (i2 != 0) {
                this.raspberry = i2;
                this.f55coconut |= 16;
                onChanged();
            }
            int i3 = jackfruit.raspberry;
            if (i3 != 0) {
                this.mango = i3;
                this.f55coconut |= 32;
                onChanged();
            }
            boolean z = jackfruit.mango;
            if (z) {
                coconut(z);
            }
            int i4 = jackfruit.pitaya;
            if (i4 != 0) {
                prunes(i4);
            }
            if (!jackfruit.pineapple.isEmpty()) {
                if (this.kiwifruit.isEmpty()) {
                    this.kiwifruit = jackfruit.pineapple;
                    this.f55coconut &= -257;
                } else {
                    prunes();
                    this.kiwifruit.addAll(jackfruit.pineapple);
                }
                onChanged();
            }
            int i5 = jackfruit.a;
            if (i5 != 0) {
                coconut(i5);
            }
            Object obj4 = jackfruit.b;
            if (obj4 instanceof String) {
                stringUtf84 = (String) obj4;
            } else {
                stringUtf84 = ((ByteString) obj4).toStringUtf8();
                jackfruit.b = stringUtf84;
            }
            if (!stringUtf84.isEmpty()) {
                this.b = jackfruit.b;
                this.f55coconut |= 1024;
                onChanged();
            }
            int i6 = jackfruit.c;
            if (i6 != 0) {
                this.c = i6;
                this.f55coconut |= 2048;
                onChanged();
            }
            Object obj5 = jackfruit.d;
            if (obj5 instanceof String) {
                stringUtf85 = (String) obj5;
            } else {
                stringUtf85 = ((ByteString) obj5).toStringUtf8();
                jackfruit.d = stringUtf85;
            }
            if (!stringUtf85.isEmpty()) {
                this.d = jackfruit.d;
                this.f55coconut |= 4096;
                onChanged();
            }
            onChanged();
            return this;
        }

        public final C0145jackFruit jackFruit(int i) {
            this.f56jackFruit = i;
            this.f55coconut |= 1;
            onChanged();
            return this;
        }

        public final C0145jackFruit jackFruit(String str) {
            str.getClass();
            this.blueberry = str;
            this.f55coconut |= 4;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof jackFruit) {
                return coconut((jackFruit) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof jackFruit) {
                return coconut((jackFruit) message);
            }
            super.mergeFrom(message);
            return this;
        }
    }

    public jackFruit() {
        this.f53coconut = 0;
        this.f54jackFruit = "";
        this.prunes = "";
        this.blueberry = "";
        this.cranberry = 0;
        this.raspberry = 0;
        this.mango = false;
        this.pitaya = 0;
        this.kiwifruit = -1;
        this.a = 0;
        this.b = "";
        this.c = 0;
        this.d = "";
        this.e = (byte) -1;
        this.f54jackFruit = "";
        this.prunes = "";
        this.blueberry = "";
        this.cranberry = 0;
        this.raspberry = 0;
        this.pineapple = GeneratedMessageV3.emptyIntList();
        this.b = "";
        this.c = 0;
        this.d = "";
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        String stringUtf8;
        String stringUtf82;
        String stringUtf83;
        String stringUtf84;
        String stringUtf85;
        String stringUtf86;
        String stringUtf87;
        String stringUtf88;
        String stringUtf89;
        String stringUtf810;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jackFruit)) {
            return super.equals(obj);
        }
        jackFruit jackfruit = (jackFruit) obj;
        if (this.f53coconut != jackfruit.f53coconut) {
            return false;
        }
        Object obj2 = this.f54jackFruit;
        if (obj2 instanceof String) {
            stringUtf8 = (String) obj2;
        } else {
            stringUtf8 = ((ByteString) obj2).toStringUtf8();
            this.f54jackFruit = stringUtf8;
        }
        Object obj3 = jackfruit.f54jackFruit;
        if (obj3 instanceof String) {
            stringUtf82 = (String) obj3;
        } else {
            stringUtf82 = ((ByteString) obj3).toStringUtf8();
            jackfruit.f54jackFruit = stringUtf82;
        }
        if (!stringUtf8.equals(stringUtf82)) {
            return false;
        }
        Object obj4 = this.prunes;
        if (obj4 instanceof String) {
            stringUtf83 = (String) obj4;
        } else {
            stringUtf83 = ((ByteString) obj4).toStringUtf8();
            this.prunes = stringUtf83;
        }
        Object obj5 = jackfruit.prunes;
        if (obj5 instanceof String) {
            stringUtf84 = (String) obj5;
        } else {
            stringUtf84 = ((ByteString) obj5).toStringUtf8();
            jackfruit.prunes = stringUtf84;
        }
        if (!stringUtf83.equals(stringUtf84)) {
            return false;
        }
        Object obj6 = this.blueberry;
        if (obj6 instanceof String) {
            stringUtf85 = (String) obj6;
        } else {
            stringUtf85 = ((ByteString) obj6).toStringUtf8();
            this.blueberry = stringUtf85;
        }
        Object obj7 = jackfruit.blueberry;
        if (obj7 instanceof String) {
            stringUtf86 = (String) obj7;
        } else {
            stringUtf86 = ((ByteString) obj7).toStringUtf8();
            jackfruit.blueberry = stringUtf86;
        }
        if (!stringUtf85.equals(stringUtf86) || this.cranberry != jackfruit.cranberry || this.raspberry != jackfruit.raspberry || this.mango != jackfruit.mango || this.pitaya != jackfruit.pitaya || !this.pineapple.equals(jackfruit.pineapple) || this.a != jackfruit.a) {
            return false;
        }
        Object obj8 = this.b;
        if (obj8 instanceof String) {
            stringUtf87 = (String) obj8;
        } else {
            stringUtf87 = ((ByteString) obj8).toStringUtf8();
            this.b = stringUtf87;
        }
        Object obj9 = jackfruit.b;
        if (obj9 instanceof String) {
            stringUtf88 = (String) obj9;
        } else {
            stringUtf88 = ((ByteString) obj9).toStringUtf8();
            jackfruit.b = stringUtf88;
        }
        if (!stringUtf87.equals(stringUtf88) || this.c != jackfruit.c) {
            return false;
        }
        Object obj10 = this.d;
        if (obj10 instanceof String) {
            stringUtf89 = (String) obj10;
        } else {
            stringUtf89 = ((ByteString) obj10).toStringUtf8();
            this.d = stringUtf89;
        }
        Object obj11 = jackfruit.d;
        if (obj11 instanceof String) {
            stringUtf810 = (String) obj11;
        } else {
            stringUtf810 = ((ByteString) obj11).toStringUtf8();
            jackfruit.d = stringUtf810;
        }
        return stringUtf89.equals(stringUtf810) && getUnknownFields().equals(jackfruit.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return f;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<jackFruit> getParserForType() {
        return g;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.f53coconut;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.f54jackFruit)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.f54jackFruit);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.prunes)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(3, this.prunes);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.blueberry)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.blueberry);
        }
        if (this.cranberry != pitaya.DISCOVERED.getNumber()) {
            iComputeInt32Size += CodedOutputStream.computeEnumSize(5, this.cranberry);
        }
        if (this.raspberry != mango.NO_ACCOUNT.getNumber()) {
            iComputeInt32Size += CodedOutputStream.computeEnumSize(6, this.raspberry);
        }
        boolean z = this.mango;
        if (z) {
            iComputeInt32Size += CodedOutputStream.computeBoolSize(7, z);
        }
        int i3 = this.pitaya;
        if (i3 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(8, i3);
        }
        int iComputeInt32SizeNoTag = 0;
        for (int i4 = 0; i4 < this.pineapple.size(); i4++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(this.pineapple.getInt(i4));
        }
        int iComputeStringSize = iComputeInt32Size + iComputeInt32SizeNoTag;
        if (!this.pineapple.isEmpty()) {
            iComputeStringSize = iComputeStringSize + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag);
        }
        this.kiwifruit = iComputeInt32SizeNoTag;
        int i5 = this.a;
        if (i5 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(10, i5);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.b)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(11, this.b);
        }
        if (this.c != a.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(12, this.c);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.d)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(13, this.d);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        String stringUtf8;
        String stringUtf82;
        String stringUtf83;
        String stringUtf84;
        String stringUtf85;
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = (((((((u5q.e.hashCode() + 779) * 37) + 1) * 53) + this.f53coconut) * 37) + 2) * 53;
        Object obj = this.f54jackFruit;
        if (obj instanceof String) {
            stringUtf8 = (String) obj;
        } else {
            stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f54jackFruit = stringUtf8;
        }
        int iHashCode2 = (((stringUtf8.hashCode() + iHashCode) * 37) + 3) * 53;
        Object obj2 = this.prunes;
        if (obj2 instanceof String) {
            stringUtf82 = (String) obj2;
        } else {
            stringUtf82 = ((ByteString) obj2).toStringUtf8();
            this.prunes = stringUtf82;
        }
        int iHashCode3 = (((stringUtf82.hashCode() + iHashCode2) * 37) + 4) * 53;
        Object obj3 = this.blueberry;
        if (obj3 instanceof String) {
            stringUtf83 = (String) obj3;
        } else {
            stringUtf83 = ((ByteString) obj3).toStringUtf8();
            this.blueberry = stringUtf83;
        }
        int iHashBoolean = ((((Internal.hashBoolean(this.mango) + ((((((((((((stringUtf83.hashCode() + iHashCode3) * 37) + 5) * 53) + this.cranberry) * 37) + 6) * 53) + this.raspberry) * 37) + 7) * 53)) * 37) + 8) * 53) + this.pitaya;
        if (this.pineapple.size() > 0) {
            iHashBoolean = (((iHashBoolean * 37) + 9) * 53) + this.pineapple.hashCode();
        }
        int i2 = ((((((iHashBoolean * 37) + 10) * 53) + this.a) * 37) + 11) * 53;
        Object obj4 = this.b;
        if (obj4 instanceof String) {
            stringUtf84 = (String) obj4;
        } else {
            stringUtf84 = ((ByteString) obj4).toStringUtf8();
            this.b = stringUtf84;
        }
        int iHashCode4 = (((((((stringUtf84.hashCode() + i2) * 37) + 12) * 53) + this.c) * 37) + 13) * 53;
        Object obj5 = this.d;
        if (obj5 instanceof String) {
            stringUtf85 = (String) obj5;
        } else {
            stringUtf85 = ((ByteString) obj5).toStringUtf8();
            this.d = stringUtf85;
        }
        int iHashCode5 = getUnknownFields().hashCode() + ((stringUtf85.hashCode() + iHashCode4) * 29);
        this.memoizedHashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.f.ensureFieldAccessorsInitialized(jackFruit.class, C0145jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.e;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.e = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return f.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new jackFruit();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: prunes, reason: merged with bridge method [inline-methods] */
    public final C0145jackFruit toBuilder() {
        return this == f ? new C0145jackFruit() : new C0145jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        int i = this.f53coconut;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.f54jackFruit)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.f54jackFruit);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.prunes)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.prunes);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.blueberry)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.blueberry);
        }
        if (this.cranberry != pitaya.DISCOVERED.getNumber()) {
            codedOutputStream.writeEnum(5, this.cranberry);
        }
        if (this.raspberry != mango.NO_ACCOUNT.getNumber()) {
            codedOutputStream.writeEnum(6, this.raspberry);
        }
        boolean z = this.mango;
        if (z) {
            codedOutputStream.writeBool(7, z);
        }
        int i2 = this.pitaya;
        if (i2 != 0) {
            codedOutputStream.writeInt32(8, i2);
        }
        if (this.pineapple.size() > 0) {
            codedOutputStream.writeUInt32NoTag(74);
            codedOutputStream.writeUInt32NoTag(this.kiwifruit);
        }
        for (int i3 = 0; i3 < this.pineapple.size(); i3++) {
            codedOutputStream.writeInt32NoTag(this.pineapple.getInt(i3));
        }
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputStream.writeInt32(10, i4);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.b)) {
            GeneratedMessageV3.writeString(codedOutputStream, 11, this.b);
        }
        if (this.c != a.BLE.getNumber()) {
            codedOutputStream.writeEnum(12, this.c);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.d)) {
            GeneratedMessageV3.writeString(codedOutputStream, 13, this.d);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        return f;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return f.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new C0145jackFruit(builderParent);
    }

    public jackFruit(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f53coconut = 0;
        this.f54jackFruit = "";
        this.prunes = "";
        this.blueberry = "";
        this.cranberry = 0;
        this.raspberry = 0;
        this.mango = false;
        this.pitaya = 0;
        this.kiwifruit = -1;
        this.a = 0;
        this.b = "";
        this.c = 0;
        this.d = "";
        this.e = (byte) -1;
    }
}
