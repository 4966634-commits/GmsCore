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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.u5q;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class raspberry extends GeneratedMessageV3 implements MessageOrBuilder {
    public int blueberry;

    /* renamed from: coconut, reason: collision with root package name */
    public volatile Object f69coconut;
    public int cranberry;

    /* renamed from: jackFruit, reason: collision with root package name */
    public int f70jackFruit;
    public byte mango;
    public Internal.IntList prunes;
    public long raspberry;
    public static final raspberry pitaya = new raspberry();
    public static final coconut pineapple = new coconut();

    public class coconut extends AbstractParser<raspberry> {
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            jackFruit builder = raspberry.pitaya.toBuilder();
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
        public Internal.IntList blueberry;

        /* renamed from: coconut, reason: collision with root package name */
        public int f71coconut;
        public int cranberry;

        /* renamed from: jackFruit, reason: collision with root package name */
        public Object f72jackFruit;
        public int prunes;
        public long raspberry;

        public jackFruit() {
            this.f72jackFruit = "";
            this.prunes = 0;
            this.blueberry = GeneratedMessageV3.emptyIntList();
            this.cranberry = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit clear() {
            super.clear();
            this.f71coconut = 0;
            this.f72jackFruit = "";
            this.prunes = 0;
            this.blueberry = GeneratedMessageV3.emptyIntList();
            this.cranberry = 0;
            this.raspberry = 0L;
            return this;
        }

        public final void coconut(int i) {
            prunes();
            this.blueberry.addInt(i);
            onChanged();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final Message getDefaultInstanceForType() {
            return raspberry.pitaya;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return u5q.c;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return u5q.d.ensureFieldAccessorsInitialized(raspberry.class, jackFruit.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: jackFruit, reason: merged with bridge method [inline-methods] */
        public final raspberry buildPartial() {
            raspberry raspberryVar = new raspberry(this);
            if ((this.f71coconut & 4) != 0) {
                this.blueberry.makeImmutable();
                this.f71coconut &= -5;
            }
            raspberryVar.prunes = this.blueberry;
            int i = this.f71coconut;
            if (i != 0) {
                if ((i & 1) != 0) {
                    raspberryVar.f69coconut = this.f72jackFruit;
                }
                if ((i & 2) != 0) {
                    raspberryVar.f70jackFruit = this.prunes;
                }
                if ((i & 8) != 0) {
                    raspberryVar.cranberry = this.cranberry;
                }
                if ((i & 16) != 0) {
                    raspberryVar.raspberry = this.raspberry;
                }
            }
            onBuilt();
            return raspberryVar;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final jackFruit mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.f72jackFruit = codedInputStream.readStringRequireUtf8();
                                this.f71coconut |= 1;
                            } else if (tag == 16) {
                                this.prunes = codedInputStream.readEnum();
                                this.f71coconut |= 2;
                            } else if (tag == 24) {
                                int int32 = codedInputStream.readInt32();
                                prunes();
                                this.blueberry.addInt(int32);
                            } else if (tag == 26) {
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                prunes();
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.blueberry.addInt(codedInputStream.readInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag == 32) {
                                this.cranberry = codedInputStream.readEnum();
                                this.f71coconut |= 8;
                            } else if (tag == 40) {
                                this.raspberry = codedInputStream.readInt64();
                                this.f71coconut |= 16;
                            } else if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                            }
                        }
                        z = true;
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

        public final void prunes() {
            if ((this.f71coconut & 4) == 0) {
                this.blueberry = GeneratedMessageV3.mutableCopy(this.blueberry);
                this.f71coconut |= 4;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (jackFruit) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            return raspberry.pitaya;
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

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* renamed from: coconut, reason: merged with bridge method [inline-methods] */
        public final raspberry build() {
            raspberry raspberryVarBuildPartial = buildPartial();
            if (raspberryVarBuildPartial.isInitialized()) {
                return raspberryVarBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) raspberryVarBuildPartial);
        }

        public jackFruit(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.f72jackFruit = "";
            this.prunes = 0;
            this.blueberry = GeneratedMessageV3.emptyIntList();
            this.cranberry = 0;
        }

        public final jackFruit coconut(raspberry raspberryVar) {
            String stringUtf8;
            if (raspberryVar == raspberry.pitaya) {
                return this;
            }
            Object obj = raspberryVar.f69coconut;
            if (obj instanceof String) {
                stringUtf8 = (String) obj;
            } else {
                stringUtf8 = ((ByteString) obj).toStringUtf8();
                raspberryVar.f69coconut = stringUtf8;
            }
            if (!stringUtf8.isEmpty()) {
                this.f72jackFruit = raspberryVar.f69coconut;
                this.f71coconut |= 1;
                onChanged();
            }
            int i = raspberryVar.f70jackFruit;
            if (i != 0) {
                this.prunes = i;
                this.f71coconut |= 2;
                onChanged();
            }
            if (!raspberryVar.prunes.isEmpty()) {
                if (this.blueberry.isEmpty()) {
                    this.blueberry = raspberryVar.prunes;
                    this.f71coconut &= -5;
                } else {
                    prunes();
                    this.blueberry.addAll(raspberryVar.prunes);
                }
                onChanged();
            }
            int i2 = raspberryVar.cranberry;
            if (i2 != 0) {
                this.cranberry = i2;
                this.f71coconut |= 8;
                onChanged();
            }
            long j = raspberryVar.raspberry;
            if (j != 0) {
                coconut(j);
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final AbstractMessage.Builder mergeFrom(Message message) {
            if (message instanceof raspberry) {
                return coconut((raspberry) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Message.Builder mergeFrom(Message message) {
            if (message instanceof raspberry) {
                return coconut((raspberry) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public final jackFruit coconut(String str) {
            str.getClass();
            this.f72jackFruit = str;
            this.f71coconut |= 1;
            onChanged();
            return this;
        }

        public final jackFruit coconut(a aVar) {
            aVar.getClass();
            this.f71coconut |= 2;
            this.prunes = aVar.getNumber();
            onChanged();
            return this;
        }

        public final jackFruit coconut(long j) {
            this.raspberry = j;
            this.f71coconut |= 16;
            onChanged();
            return this;
        }

        public final jackFruit coconut(c cVar) {
            cVar.getClass();
            this.f71coconut |= 8;
            this.cranberry = cVar.getNumber();
            onChanged();
            return this;
        }
    }

    public raspberry() {
        this.f69coconut = "";
        this.f70jackFruit = 0;
        this.blueberry = -1;
        this.cranberry = 0;
        this.raspberry = 0L;
        this.mango = (byte) -1;
        this.f69coconut = "";
        this.f70jackFruit = 0;
        this.prunes = GeneratedMessageV3.emptyIntList();
        this.cranberry = 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final boolean equals(Object obj) {
        String stringUtf8;
        String stringUtf82;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof raspberry)) {
            return super.equals(obj);
        }
        raspberry raspberryVar = (raspberry) obj;
        Object obj2 = this.f69coconut;
        if (obj2 instanceof String) {
            stringUtf8 = (String) obj2;
        } else {
            stringUtf8 = ((ByteString) obj2).toStringUtf8();
            this.f69coconut = stringUtf8;
        }
        Object obj3 = raspberryVar.f69coconut;
        if (obj3 instanceof String) {
            stringUtf82 = (String) obj3;
        } else {
            stringUtf82 = ((ByteString) obj3).toStringUtf8();
            raspberryVar.f69coconut = stringUtf82;
        }
        return stringUtf8.equals(stringUtf82) && this.f70jackFruit == raspberryVar.f70jackFruit && this.prunes.equals(raspberryVar.prunes) && this.cranberry == raspberryVar.cranberry && this.raspberry == raspberryVar.raspberry && getUnknownFields().equals(raspberryVar.getUnknownFields());
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final Message getDefaultInstanceForType() {
        return pitaya;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Parser<raspberry> getParserForType() {
        return pineapple;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.f69coconut) ? GeneratedMessageV3.computeStringSize(1, this.f69coconut) : 0;
        if (this.f70jackFruit != a.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(2, this.f70jackFruit);
        }
        int iComputeInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < this.prunes.size(); i2++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(this.prunes.getInt(i2));
        }
        int iComputeInt64Size = iComputeStringSize + iComputeInt32SizeNoTag;
        if (!this.prunes.isEmpty()) {
            iComputeInt64Size = iComputeInt64Size + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag);
        }
        this.blueberry = iComputeInt32SizeNoTag;
        if (this.cranberry != c.SCAN_MODE_LOW_POWER.getNumber()) {
            iComputeInt64Size += CodedOutputStream.computeEnumSize(4, this.cranberry);
        }
        long j = this.raspberry;
        if (j != 0) {
            iComputeInt64Size += CodedOutputStream.computeInt64Size(5, j);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt64Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public final int hashCode() {
        String stringUtf8;
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = (((u5q.c.hashCode() + 779) * 37) + 1) * 53;
        Object obj = this.f69coconut;
        if (obj instanceof String) {
            stringUtf8 = (String) obj;
        } else {
            stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f69coconut = stringUtf8;
        }
        int iHashCode2 = ((((stringUtf8.hashCode() + iHashCode) * 37) + 2) * 53) + this.f70jackFruit;
        if (this.prunes.size() > 0) {
            iHashCode2 = (((iHashCode2 * 37) + 3) * 53) + this.prunes.hashCode();
        }
        int iHashCode3 = getUnknownFields().hashCode() + ((Internal.hashLong(this.raspberry) + (((((((iHashCode2 * 37) + 4) * 53) + this.cranberry) * 37) + 5) * 53)) * 29);
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return u5q.d.ensureFieldAccessorsInitialized(raspberry.class, jackFruit.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.mango;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.mango = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return pitaya.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new raspberry();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    /* renamed from: prunes, reason: merged with bridge method [inline-methods] */
    public final jackFruit toBuilder() {
        return this == pitaya ? new jackFruit() : new jackFruit().coconut(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if (!GeneratedMessageV3.isStringEmpty(this.f69coconut)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.f69coconut);
        }
        if (this.f70jackFruit != a.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.f70jackFruit);
        }
        if (this.prunes.size() > 0) {
            codedOutputStream.writeUInt32NoTag(26);
            codedOutputStream.writeUInt32NoTag(this.blueberry);
        }
        for (int i = 0; i < this.prunes.size(); i++) {
            codedOutputStream.writeInt32NoTag(this.prunes.getInt(i));
        }
        if (this.cranberry != c.SCAN_MODE_LOW_POWER.getNumber()) {
            codedOutputStream.writeEnum(4, this.cranberry);
        }
        long j = this.raspberry;
        if (j != 0) {
            codedOutputStream.writeInt64(5, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        return pitaya;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return pitaya.toBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public final Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new jackFruit(builderParent);
    }

    public raspberry(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.f69coconut = "";
        this.f70jackFruit = 0;
        this.blueberry = -1;
        this.cranberry = 0;
        this.raspberry = 0L;
        this.mango = (byte) -1;
    }
}
