package coconut;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class cranberry extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final cranberry f = new cranberry();
    public static final coconut g = new coconut();
    public int a;
    public boolean b;
    public int blueberry;
    public LazyStringArrayList c;

    /* renamed from: coconut, reason: collision with root package name */
    public volatile Object f45coconut;
    public int cranberry;
    public volatile Object d;
    public byte e;

    /* renamed from: jackFruit, reason: collision with root package name */
    public long f46jackFruit;
    public int kiwifruit;
    public boolean mango;
    public int pineapple;
    public boolean pitaya;
    public volatile Object prunes;
    public int raspberry;

    public class coconut extends AbstractParser<cranberry> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = cranberry.f.toBuilder();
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

    public static final class jackFruit extends GeneratedMessageV3.Builder<jackFruit> implements MessageOrBuilder {
        public int a;
        public int b;
        public Object blueberry;
        public boolean c;

        /* renamed from: coconut, reason: collision with root package name */
        public int f47coconut;
        public int cranberry;
        public LazyStringArrayList d;
        public Object e;

        /* renamed from: jackFruit, reason: collision with root package name */
        public Object f48jackFruit;
        public int kiwifruit;
        public int mango;
        public boolean pineapple;
        public boolean pitaya;
        public long prunes;
        public int raspberry;

        public jackFruit() {
            this.f48jackFruit = "";
            this.blueberry = "";
            this.mango = 0;
            this.kiwifruit = 0;
            this.a = 0;
            this.b = 0;
            this.d = LazyStringArrayList.emptyList();
            this.e = "";
        }

        public final jackFruit blueberry(String str) {
            str.getClass();
            this.e = str;
            this.f47coconut |= 8192;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit clear() {
            super.clear();
            this.f47coconut = 0;
            this.f48jackFruit = "";
            this.prunes = 0L;
            this.blueberry = "";
            this.cranberry = 0;
            this.raspberry = 0;
            this.mango = 0;
            this.pitaya = false;
            this.pineapple = false;
            this.kiwifruit = 0;
            this.a = 0;
            this.b = 0;
            this.c = false;
            this.d = LazyStringArrayList.emptyList();
            this.e = "";
            return this;
        }

        public final void coconut(String str) {
            str.getClass();
            if (!this.d.isModifiable()) {
                this.d = new LazyStringArrayList((LazyStringList) this.d);
            }
            this.f47coconut |= 4096;
            this.d.add(str);
            this.f47coconut |= 4096;
            onChanged();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return cranberry.f;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.a;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.b.ensureFieldAccessorsInitialized(cranberry.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final cranberry buildPartial() {
            cranberry cranberryVar = new cranberry(this);
            int i = this.f47coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    cranberryVar.f45coconut = this.f48jackFruit;
                }
                if ((i & 2) != 0) {
                    cranberryVar.f46jackFruit = this.prunes;
                }
                if ((i & 4) != 0) {
                    cranberryVar.prunes = this.blueberry;
                }
                if ((i & 8) != 0) {
                    cranberryVar.blueberry = this.cranberry;
                }
                if ((i & 16) != 0) {
                    cranberryVar.cranberry = this.raspberry;
                }
                if ((i & 32) != 0) {
                    cranberryVar.raspberry = this.mango;
                }
                if ((i & 64) != 0) {
                    cranberryVar.mango = this.pitaya;
                }
                if ((i & 128) != 0) {
                    cranberryVar.pitaya = this.pineapple;
                }
                if ((i & 256) != 0) {
                    cranberryVar.pineapple = this.kiwifruit;
                }
                if ((i & 512) != 0) {
                    cranberryVar.kiwifruit = this.a;
                }
                if ((i & 1024) != 0) {
                    cranberryVar.a = this.b;
                }
                if ((i & 2048) != 0) {
                    cranberryVar.b = this.c;
                }
                if ((i & 4096) != 0) {
                    this.d.makeImmutable();
                    cranberryVar.c = this.d;
                }
                if ((i & 8192) != 0) {
                    cranberryVar.d = this.e;
                }
            }
            onBuilt();
            return cranberryVar;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                z = true;
                            case 10:
                                this.f48jackFruit = codedInputStream.readStringRequireUtf8();
                                this.f47coconut |= 1;
                            case 16:
                                this.prunes = codedInputStream.readInt64();
                                this.f47coconut |= 2;
                            case 26:
                                this.blueberry = codedInputStream.readStringRequireUtf8();
                                this.f47coconut |= 4;
                            case 32:
                                this.cranberry = codedInputStream.readInt32();
                                this.f47coconut |= 8;
                            case 40:
                                this.raspberry = codedInputStream.readInt32();
                                this.f47coconut |= 16;
                            case 48:
                                this.mango = codedInputStream.readEnum();
                                this.f47coconut |= 32;
                            case 56:
                                this.pitaya = codedInputStream.readBool();
                                this.f47coconut |= 64;
                            case 64:
                                this.pineapple = codedInputStream.readBool();
                                this.f47coconut |= 128;
                            case 72:
                                this.kiwifruit = codedInputStream.readEnum();
                                this.f47coconut |= 256;
                            case 80:
                                this.a = codedInputStream.readEnum();
                                this.f47coconut |= 512;
                            case 88:
                                this.b = codedInputStream.readEnum();
                                this.f47coconut |= 1024;
                            case 96:
                                this.c = codedInputStream.readBool();
                                this.f47coconut |= 2048;
                            case 106:
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                if (!this.d.isModifiable()) {
                                    this.d = new LazyStringArrayList((LazyStringList) this.d);
                                }
                                this.f47coconut |= 4096;
                                this.d.add(stringRequireUtf8);
                            case 114:
                                this.e = codedInputStream.readStringRequireUtf8();
                                this.f47coconut |= 8192;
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
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        public final jackFruit prunes(boolean z) {
            this.c = z;
            this.f47coconut |= 2048;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            return cranberry.f;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.mergeUnknownFields(unknownFieldSet);
        }

        public final jackFruit prunes(String str) {
            str.getClass();
            this.blueberry = str;
            this.f47coconut |= 4;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final cranberry build() {
            cranberry cranberryVarBuildPartial = buildPartial();
            if (cranberryVarBuildPartial.isInitialized()) {
                return cranberryVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) cranberryVarBuildPartial);
        }

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.f48jackFruit = "";
            this.blueberry = "";
            this.mango = 0;
            this.kiwifruit = 0;
            this.a = 0;
            this.b = 0;
            this.d = LazyStringArrayList.emptyList();
            this.e = "";
        }

        public final jackFruit coconut(pineapple pineappleVar) {
            pineappleVar.getClass();
            this.f47coconut |= 512;
            this.a = pineappleVar.getNumber();
            onChanged();
            return this;
        }

        public final jackFruit coconut(kiwifruit kiwifruitVar) {
            kiwifruitVar.getClass();
            this.f47coconut |= 32;
            this.mango = kiwifruitVar.getNumber();
            onChanged();
            return this;
        }

        public final jackFruit coconut(int i) {
            this.raspberry = i;
            this.f47coconut |= 16;
            onChanged();
            return this;
        }

        public final jackFruit coconut(a aVar) {
            aVar.getClass();
            this.f47coconut |= 1024;
            this.b = aVar.getNumber();
            onChanged();
            return this;
        }

        public final jackFruit coconut(long j) {
            this.prunes = j;
            this.f47coconut |= 2;
            onChanged();
            return this;
        }

        public final jackFruit coconut(boolean z) {
            this.pineapple = z;
            this.f47coconut |= 128;
            onChanged();
            return this;
        }

        public final jackFruit coconut(b bVar) {
            bVar.getClass();
            this.f47coconut |= 256;
            this.kiwifruit = bVar.getNumber();
            onChanged();
            return this;
        }

        public final jackFruit jackFruit(String str) {
            str.getClass();
            this.f48jackFruit = str;
            this.f47coconut |= 1;
            onChanged();
            return this;
        }

        public final jackFruit coconut(cranberry cranberryVar) {
            String stringUtf8;
            String stringUtf82;
            String stringUtf83;
            if (cranberryVar == cranberry.f) {
                return this;
            }
            Object obj = cranberryVar.f45coconut;
            if (obj instanceof String) {
                stringUtf8 = (String) obj;
            } else {
                stringUtf8 = ((ByteString) obj).toStringUtf8();
                cranberryVar.f45coconut = stringUtf8;
            }
            if (!stringUtf8.isEmpty()) {
                this.f48jackFruit = cranberryVar.f45coconut;
                this.f47coconut |= 1;
                onChanged();
            }
            long j = cranberryVar.f46jackFruit;
            if (j != 0) {
                coconut(j);
            }
            Object obj2 = cranberryVar.prunes;
            if (obj2 instanceof String) {
                stringUtf82 = (String) obj2;
            } else {
                stringUtf82 = ((ByteString) obj2).toStringUtf8();
                cranberryVar.prunes = stringUtf82;
            }
            if (!stringUtf82.isEmpty()) {
                this.blueberry = cranberryVar.prunes;
                this.f47coconut |= 4;
                onChanged();
            }
            int i = cranberryVar.blueberry;
            if (i != 0) {
                jackFruit(i);
            }
            int i2 = cranberryVar.cranberry;
            if (i2 != 0) {
                coconut(i2);
            }
            int i3 = cranberryVar.raspberry;
            if (i3 != 0) {
                this.mango = i3;
                this.f47coconut |= 32;
                onChanged();
            }
            boolean z = cranberryVar.mango;
            if (z) {
                jackFruit(z);
            }
            boolean z2 = cranberryVar.pitaya;
            if (z2) {
                coconut(z2);
            }
            int i4 = cranberryVar.pineapple;
            if (i4 != 0) {
                this.kiwifruit = i4;
                this.f47coconut |= 256;
                onChanged();
            }
            int i5 = cranberryVar.kiwifruit;
            if (i5 != 0) {
                this.a = i5;
                this.f47coconut |= 512;
                onChanged();
            }
            int i6 = cranberryVar.a;
            if (i6 != 0) {
                this.b = i6;
                this.f47coconut |= 1024;
                onChanged();
            }
            boolean z3 = cranberryVar.b;
            if (z3) {
                prunes(z3);
            }
            if (!cranberryVar.c.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = cranberryVar.c;
                    this.f47coconut |= 4096;
                } else {
                    if (!this.d.isModifiable()) {
                        this.d = new LazyStringArrayList((LazyStringList) this.d);
                    }
                    this.f47coconut |= 4096;
                    this.d.addAll(cranberryVar.c);
                }
                onChanged();
            }
            Object obj3 = cranberryVar.d;
            if (obj3 instanceof String) {
                stringUtf83 = (String) obj3;
            } else {
                stringUtf83 = ((ByteString) obj3).toStringUtf8();
                cranberryVar.d = stringUtf83;
            }
            if (!stringUtf83.isEmpty()) {
                this.e = cranberryVar.d;
                this.f47coconut |= 8192;
                onChanged();
            }
            onChanged();
            return this;
        }

        public final jackFruit jackFruit(int i) {
            this.cranberry = i;
            this.f47coconut |= 8;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof cranberry) {
                return coconut((cranberry) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public final jackFruit jackFruit(boolean z) {
            this.pitaya = z;
            this.f47coconut |= 64;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof cranberry) {
                return coconut((cranberry) message);
            }
            super.mergeFrom(message);
            return this;
        }
    }

    public cranberry() {
        this.f45coconut = "";
        this.f46jackFruit = 0L;
        this.prunes = "";
        this.blueberry = 0;
        this.cranberry = 0;
        this.raspberry = 0;
        this.mango = false;
        this.pitaya = false;
        this.pineapple = 0;
        this.kiwifruit = 0;
        this.a = 0;
        this.b = false;
        this.c = LazyStringArrayList.emptyList();
        this.d = "";
        this.e = (byte) -1;
        this.f45coconut = "";
        this.prunes = "";
        this.raspberry = 0;
        this.pineapple = 0;
        this.kiwifruit = 0;
        this.a = 0;
        this.c = LazyStringArrayList.emptyList();
        this.d = "";
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == f ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        String stringUtf8;
        String stringUtf82;
        String stringUtf83;
        String stringUtf84;
        String stringUtf85;
        String stringUtf86;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cranberry)) {
            return super.equals(obj);
        }
        cranberry cranberryVar = (cranberry) obj;
        Object obj2 = this.f45coconut;
        if (obj2 instanceof String) {
            stringUtf8 = (String) obj2;
        } else {
            stringUtf8 = ((ByteString) obj2).toStringUtf8();
            this.f45coconut = stringUtf8;
        }
        Object obj3 = cranberryVar.f45coconut;
        if (obj3 instanceof String) {
            stringUtf82 = (String) obj3;
        } else {
            stringUtf82 = ((ByteString) obj3).toStringUtf8();
            cranberryVar.f45coconut = stringUtf82;
        }
        if (!stringUtf8.equals(stringUtf82) || this.f46jackFruit != cranberryVar.f46jackFruit) {
            return false;
        }
        Object obj4 = this.prunes;
        if (obj4 instanceof String) {
            stringUtf83 = (String) obj4;
        } else {
            stringUtf83 = ((ByteString) obj4).toStringUtf8();
            this.prunes = stringUtf83;
        }
        Object obj5 = cranberryVar.prunes;
        if (obj5 instanceof String) {
            stringUtf84 = (String) obj5;
        } else {
            stringUtf84 = ((ByteString) obj5).toStringUtf8();
            cranberryVar.prunes = stringUtf84;
        }
        if (!stringUtf83.equals(stringUtf84) || this.blueberry != cranberryVar.blueberry || this.cranberry != cranberryVar.cranberry || this.raspberry != cranberryVar.raspberry || this.mango != cranberryVar.mango || this.pitaya != cranberryVar.pitaya || this.pineapple != cranberryVar.pineapple || this.kiwifruit != cranberryVar.kiwifruit || this.a != cranberryVar.a || this.b != cranberryVar.b || !this.c.equals(cranberryVar.c)) {
            return false;
        }
        Object obj6 = this.d;
        if (obj6 instanceof String) {
            stringUtf85 = (String) obj6;
        } else {
            stringUtf85 = ((ByteString) obj6).toStringUtf8();
            this.d = stringUtf85;
        }
        Object obj7 = cranberryVar.d;
        if (obj7 instanceof String) {
            stringUtf86 = (String) obj7;
        } else {
            stringUtf86 = ((ByteString) obj7).toStringUtf8();
            cranberryVar.d = stringUtf86;
        }
        return stringUtf85.equals(stringUtf86) && getUnknownFields().equals(cranberryVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return f;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<cranberry> getParserForType() {
        return g;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.f45coconut) ? GeneratedMessageV3.computeStringSize(1, this.f45coconut) : 0;
        long j = this.f46jackFruit;
        if (j != 0) {
            iComputeStringSize += CodedOutputStream.computeInt64Size(2, j);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.prunes)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.prunes);
        }
        int i2 = this.blueberry;
        if (i2 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(4, i2);
        }
        int i3 = this.cranberry;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(5, i3);
        }
        if (this.raspberry != kiwifruit.DISCOVERY_MODEL_ID.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(6, this.raspberry);
        }
        boolean z = this.mango;
        if (z) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(7, z);
        }
        boolean z2 = this.pitaya;
        if (z2) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(8, z2);
        }
        if (this.pineapple != b.DIALOG_ALL.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(9, this.pineapple);
        }
        if (this.kiwifruit != pineapple.LOW_POWER.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(10, this.kiwifruit);
        }
        if (this.a != a.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(11, this.a);
        }
        boolean z3 = this.b;
        if (z3) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(12, z3);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i4 = 0; i4 < this.c.size(); i4++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.c.getRaw(i4));
        }
        int size = this.c.size() + iComputeStringSize + iComputeStringSizeNoTag;
        if (!GeneratedMessageV3.isStringEmpty(this.d)) {
            size += GeneratedMessageV3.computeStringSize(14, this.d);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        String stringUtf8;
        String stringUtf82;
        String stringUtf83;
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = (((u5q.a.hashCode() + 779) * 37) + 1) * 53;
        Object obj = this.f45coconut;
        if (obj instanceof String) {
            stringUtf8 = (String) obj;
        } else {
            stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f45coconut = stringUtf8;
        }
        int iHashLong = (((Internal.hashLong(this.f46jackFruit) + ((((stringUtf8.hashCode() + iHashCode) * 37) + 2) * 53)) * 37) + 3) * 53;
        Object obj2 = this.prunes;
        if (obj2 instanceof String) {
            stringUtf82 = (String) obj2;
        } else {
            stringUtf82 = ((ByteString) obj2).toStringUtf8();
            this.prunes = stringUtf82;
        }
        int iHashBoolean = Internal.hashBoolean(this.b) + ((((((((((((((((Internal.hashBoolean(this.pitaya) + ((((Internal.hashBoolean(this.mango) + ((((((((((((((((stringUtf82.hashCode() + iHashLong) * 37) + 4) * 53) + this.blueberry) * 37) + 5) * 53) + this.cranberry) * 37) + 6) * 53) + this.raspberry) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53) + this.pineapple) * 37) + 10) * 53) + this.kiwifruit) * 37) + 11) * 53) + this.a) * 37) + 12) * 53);
        if (this.c.size() > 0) {
            iHashBoolean = (((iHashBoolean * 37) + 13) * 53) + this.c.hashCode();
        }
        int i2 = ((iHashBoolean * 37) + 14) * 53;
        Object obj3 = this.d;
        if (obj3 instanceof String) {
            stringUtf83 = (String) obj3;
        } else {
            stringUtf83 = ((ByteString) obj3).toStringUtf8();
            this.d = stringUtf83;
        }
        int iHashCode2 = getUnknownFields().hashCode() + ((stringUtf83.hashCode() + i2) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.b.ensureFieldAccessorsInitialized(cranberry.class, jackFruit.class);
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
        return new cranberry();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.f45coconut)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.f45coconut);
        }
        long j = this.f46jackFruit;
        if (j != 0) {
            codedOutputStream.writeInt64(2, j);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.prunes)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.prunes);
        }
        int i = this.blueberry;
        if (i != 0) {
            codedOutputStream.writeInt32(4, i);
        }
        int i2 = this.cranberry;
        if (i2 != 0) {
            codedOutputStream.writeInt32(5, i2);
        }
        if (this.raspberry != kiwifruit.DISCOVERY_MODEL_ID.getNumber()) {
            codedOutputStream.writeEnum(6, this.raspberry);
        }
        boolean z = this.mango;
        if (z) {
            codedOutputStream.writeBool(7, z);
        }
        boolean z2 = this.pitaya;
        if (z2) {
            codedOutputStream.writeBool(8, z2);
        }
        if (this.pineapple != b.DIALOG_ALL.getNumber()) {
            codedOutputStream.writeEnum(9, this.pineapple);
        }
        if (this.kiwifruit != pineapple.LOW_POWER.getNumber()) {
            codedOutputStream.writeEnum(10, this.kiwifruit);
        }
        if (this.a != a.BLE.getNumber()) {
            codedOutputStream.writeEnum(11, this.a);
        }
        boolean z3 = this.b;
        if (z3) {
            codedOutputStream.writeBool(12, z3);
        }
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            GeneratedMessageV3.writeString(codedOutputStream, 13, this.c.getRaw(i3));
        }
        if (!GeneratedMessageV3.isStringEmpty(this.d)) {
            GeneratedMessageV3.writeString(codedOutputStream, 14, this.d);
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
        return new jackFruit(builderParent);
    }

    public cranberry(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f45coconut = "";
        this.f46jackFruit = 0L;
        this.prunes = "";
        this.blueberry = 0;
        this.cranberry = 0;
        this.raspberry = 0;
        this.mango = false;
        this.pitaya = false;
        this.pineapple = 0;
        this.kiwifruit = 0;
        this.a = 0;
        this.b = false;
        this.c = LazyStringArrayList.emptyList();
        this.d = "";
        this.e = (byte) -1;
    }
}
