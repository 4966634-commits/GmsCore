package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002!#BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fBa\b\u0017\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014HÇ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b'\u0010%R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b*\u0010\u001a¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/jto;", "", "", "mBgColor", "", "mColor2", "mDataColor", "", "mGradient", "mMoreElementColors", "mTintColor", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/oplus/aiunit/vision/jto;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "d", "I", "getMGradient", "e", "Companion", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* renamed from: com.oplus.aiunit.vision.jto, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WatchFaceEditColorItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mBgColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> mColor2;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mDataColor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int mGradient;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> mMoreElementColors;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mTintColor;

    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/heytap/facekit/manifest/WatchFaceEditColorItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/oplus/aiunit/vision/jto;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/encoding/Decoder;)Lcom/oplus/aiunit/vision/jto;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/Encoder;Lcom/oplus/aiunit/vision/jto;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    /* renamed from: com.oplus.aiunit.vision.jto$a */
    public static final class a implements GeneratedSerializer<WatchFaceEditColorItem> {

        @NotNull
        public static final a a;
        public static final /* synthetic */ PluginGeneratedSerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.heytap.facekit.manifest.WatchFaceEditColorItem", aVar, 6);
            pluginGeneratedSerialDescriptor.addElement("mBgColor", true);
            pluginGeneratedSerialDescriptor.addElement("mColor2", true);
            pluginGeneratedSerialDescriptor.addElement("mDataColor", true);
            pluginGeneratedSerialDescriptor.addElement("mGradient", true);
            pluginGeneratedSerialDescriptor.addElement("mMoreElementColors", true);
            pluginGeneratedSerialDescriptor.addElement("mTintColor", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatchFaceEditColorItem deserialize(@NotNull Decoder decoder) {
            int i;
            int i2;
            String str;
            Object objDecodeSerializableElement;
            String str2;
            Object objDecodeSerializableElement2;
            String strDecodeStringElement;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
            int i3 = 5;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                StringSerializer stringSerializer = StringSerializer.INSTANCE;
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 1, new ArrayListSerializer(stringSerializer), null);
                String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor, 3);
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 4, new ArrayListSerializer(stringSerializer), null);
                str = strDecodeStringElement2;
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor, 5);
                i = iDecodeIntElement;
                str2 = strDecodeStringElement3;
                i2 = 63;
            } else {
                boolean z = true;
                int iDecodeIntElement2 = 0;
                String strDecodeStringElement4 = null;
                Object objDecodeSerializableElement3 = null;
                String strDecodeStringElement5 = null;
                Object objDecodeSerializableElement4 = null;
                String strDecodeStringElement6 = null;
                int i4 = 0;
                while (z) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z = false;
                            i3 = 5;
                        case 0:
                            strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                            i4 |= 1;
                            i3 = 5;
                        case 1:
                            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 1, new ArrayListSerializer(StringSerializer.INSTANCE), objDecodeSerializableElement3);
                            i4 |= 2;
                            i3 = 5;
                        case 2:
                            strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                            i4 |= 4;
                            i3 = 5;
                        case 3:
                            iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor, 3);
                            i4 |= 8;
                            i3 = 5;
                        case 4:
                            objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 4, new ArrayListSerializer(StringSerializer.INSTANCE), objDecodeSerializableElement4);
                            i4 |= 16;
                            i3 = 5;
                        case 5:
                            strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(descriptor, i3);
                            i4 |= 32;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i = iDecodeIntElement2;
                i2 = i4;
                str = strDecodeStringElement4;
                objDecodeSerializableElement = objDecodeSerializableElement3;
                str2 = strDecodeStringElement5;
                objDecodeSerializableElement2 = objDecodeSerializableElement4;
                strDecodeStringElement = strDecodeStringElement6;
            }
            compositeDecoderBeginStructure.endStructure(descriptor);
            return new WatchFaceEditColorItem(i2, str, (List) objDecodeSerializableElement, str2, i, (List) objDecodeSerializableElement2, strDecodeStringElement, (SerializationConstructorMarker) null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(@NotNull Encoder encoder, @NotNull WatchFaceEditColorItem value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
            WatchFaceEditColorItem.f(value, compositeEncoderBeginStructure, descriptor);
            compositeEncoderBeginStructure.endStructure(descriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, new ArrayListSerializer(stringSerializer), stringSerializer, IntSerializer.INSTANCE, new ArrayListSerializer(stringSerializer), stringSerializer};
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public SerialDescriptor getDescriptor() {
            return b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/jto$b;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/oplus/aiunit/vision/jto;", "serializer", "()Lkotlinx/serialization/KSerializer;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jto$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<WatchFaceEditColorItem> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public WatchFaceEditColorItem() {
        this((String) null, (List) null, (String) null, 0, (List) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final void f(@NotNull WatchFaceEditColorItem self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.mBgColor, "")) {
            output.encodeStringElement(serialDesc, 0, self.mBgColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.mColor2, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, new ArrayListSerializer(StringSerializer.INSTANCE), self.mColor2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.mDataColor, "")) {
            output.encodeStringElement(serialDesc, 2, self.mDataColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mGradient != 0) {
            output.encodeIntElement(serialDesc, 3, self.mGradient);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.mMoreElementColors, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, new ArrayListSerializer(StringSerializer.INSTANCE), self.mMoreElementColors);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.mTintColor, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 5, self.mTintColor);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMBgColor() {
        return this.mBgColor;
    }

    @NotNull
    public final List<String> b() {
        return this.mColor2;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMDataColor() {
        return this.mDataColor;
    }

    @NotNull
    public final List<String> d() {
        return this.mMoreElementColors;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMTintColor() {
        return this.mTintColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceEditColorItem)) {
            return false;
        }
        WatchFaceEditColorItem watchFaceEditColorItem = (WatchFaceEditColorItem) other;
        return Intrinsics.areEqual(this.mBgColor, watchFaceEditColorItem.mBgColor) && Intrinsics.areEqual(this.mColor2, watchFaceEditColorItem.mColor2) && Intrinsics.areEqual(this.mDataColor, watchFaceEditColorItem.mDataColor) && this.mGradient == watchFaceEditColorItem.mGradient && Intrinsics.areEqual(this.mMoreElementColors, watchFaceEditColorItem.mMoreElementColors) && Intrinsics.areEqual(this.mTintColor, watchFaceEditColorItem.mTintColor);
    }

    public int hashCode() {
        return (((((((((this.mBgColor.hashCode() * 31) + this.mColor2.hashCode()) * 31) + this.mDataColor.hashCode()) * 31) + Integer.hashCode(this.mGradient)) * 31) + this.mMoreElementColors.hashCode()) * 31) + this.mTintColor.hashCode();
    }

    @NotNull
    public String toString() {
        return "WatchFaceEditColorItem(mBgColor=" + this.mBgColor + ", mColor2=" + this.mColor2 + ", mDataColor=" + this.mDataColor + ", mGradient=" + this.mGradient + ", mMoreElementColors=" + this.mMoreElementColors + ", mTintColor=" + this.mTintColor + ")";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ WatchFaceEditColorItem(int i, String str, List list, String str2, int i2, List list2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mBgColor = "";
        } else {
            this.mBgColor = str;
        }
        if ((i & 2) == 0) {
            this.mColor2 = CollectionsKt.emptyList();
        } else {
            this.mColor2 = list;
        }
        if ((i & 4) == 0) {
            this.mDataColor = "";
        } else {
            this.mDataColor = str2;
        }
        if ((i & 8) == 0) {
            this.mGradient = 0;
        } else {
            this.mGradient = i2;
        }
        if ((i & 16) == 0) {
            this.mMoreElementColors = CollectionsKt.emptyList();
        } else {
            this.mMoreElementColors = list2;
        }
        if ((i & 32) == 0) {
            this.mTintColor = "";
        } else {
            this.mTintColor = str3;
        }
    }

    public WatchFaceEditColorItem(@NotNull String mBgColor, @NotNull List<String> mColor2, @NotNull String mDataColor, int i, @NotNull List<String> mMoreElementColors, @NotNull String mTintColor) {
        Intrinsics.checkNotNullParameter(mBgColor, "mBgColor");
        Intrinsics.checkNotNullParameter(mColor2, "mColor2");
        Intrinsics.checkNotNullParameter(mDataColor, "mDataColor");
        Intrinsics.checkNotNullParameter(mMoreElementColors, "mMoreElementColors");
        Intrinsics.checkNotNullParameter(mTintColor, "mTintColor");
        this.mBgColor = mBgColor;
        this.mColor2 = mColor2;
        this.mDataColor = mDataColor;
        this.mGradient = i;
        this.mMoreElementColors = mMoreElementColors;
        this.mTintColor = mTintColor;
    }

    public /* synthetic */ WatchFaceEditColorItem(String str, List list, String str2, int i, List list2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? "" : str3);
    }
}
