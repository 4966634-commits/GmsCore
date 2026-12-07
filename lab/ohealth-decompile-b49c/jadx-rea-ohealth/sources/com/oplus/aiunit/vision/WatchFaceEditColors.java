package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.WatchFaceEditColorItem;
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

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002\u001f\"B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB=\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010\u0018¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/kto;", "", "", "Lcom/oplus/aiunit/vision/jto;", "mEditColors", "", "mEditColorsNum", "", "mExtraJson", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/util/List;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/oplus/aiunit/vision/kto;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "Ljava/lang/String;", "getMExtraJson", "Companion", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* renamed from: com.oplus.aiunit.vision.kto, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WatchFaceEditColors {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WatchFaceEditColorItem> mEditColors;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int mEditColorsNum;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mExtraJson;

    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/heytap/facekit/manifest/WatchFaceEditColors.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/oplus/aiunit/vision/kto;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/encoding/Decoder;)Lcom/oplus/aiunit/vision/kto;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/Encoder;Lcom/oplus/aiunit/vision/kto;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    /* renamed from: com.oplus.aiunit.vision.kto$a */
    public static final class a implements GeneratedSerializer<WatchFaceEditColors> {

        @NotNull
        public static final a a;
        public static final /* synthetic */ PluginGeneratedSerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.heytap.facekit.manifest.WatchFaceEditColors", aVar, 3);
            pluginGeneratedSerialDescriptor.addElement("mEditColors", true);
            pluginGeneratedSerialDescriptor.addElement("mEditColorsNum", true);
            pluginGeneratedSerialDescriptor.addElement("mExtraJson", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatchFaceEditColors deserialize(@NotNull Decoder decoder) {
            int i;
            int i2;
            Object objDecodeSerializableElement;
            String strDecodeStringElement;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 0, new ArrayListSerializer(WatchFaceEditColorItem.a.a), null);
                int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor, 1);
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                i2 = iDecodeIntElement;
                i = 7;
            } else {
                boolean z = true;
                int iDecodeIntElement2 = 0;
                Object objDecodeSerializableElement2 = null;
                String strDecodeStringElement2 = null;
                int i3 = 0;
                while (z) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 0, new ArrayListSerializer(WatchFaceEditColorItem.a.a), objDecodeSerializableElement2);
                        i3 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor, 1);
                        i3 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                        i3 |= 4;
                    }
                }
                i = i3;
                i2 = iDecodeIntElement2;
                objDecodeSerializableElement = objDecodeSerializableElement2;
                strDecodeStringElement = strDecodeStringElement2;
            }
            compositeDecoderBeginStructure.endStructure(descriptor);
            return new WatchFaceEditColors(i, (List) objDecodeSerializableElement, i2, strDecodeStringElement, (SerializationConstructorMarker) null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(@NotNull Encoder encoder, @NotNull WatchFaceEditColors value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
            WatchFaceEditColors.c(value, compositeEncoderBeginStructure, descriptor);
            compositeEncoderBeginStructure.endStructure(descriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer<?>[] childSerializers() {
            return new KSerializer[]{new ArrayListSerializer(WatchFaceEditColorItem.a.a), IntSerializer.INSTANCE, StringSerializer.INSTANCE};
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/kto$b;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/oplus/aiunit/vision/kto;", "serializer", "()Lkotlinx/serialization/KSerializer;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.kto$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<WatchFaceEditColors> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public WatchFaceEditColors() {
        this((List) null, 0, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final void c(@NotNull WatchFaceEditColors self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.mEditColors, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, new ArrayListSerializer(WatchFaceEditColorItem.a.a), self.mEditColors);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mEditColorsNum != 0) {
            output.encodeIntElement(serialDesc, 1, self.mEditColorsNum);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.mExtraJson, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 2, self.mExtraJson);
    }

    @NotNull
    public final List<WatchFaceEditColorItem> a() {
        return this.mEditColors;
    }

    /* renamed from: b, reason: from getter */
    public final int getMEditColorsNum() {
        return this.mEditColorsNum;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceEditColors)) {
            return false;
        }
        WatchFaceEditColors watchFaceEditColors = (WatchFaceEditColors) other;
        return Intrinsics.areEqual(this.mEditColors, watchFaceEditColors.mEditColors) && this.mEditColorsNum == watchFaceEditColors.mEditColorsNum && Intrinsics.areEqual(this.mExtraJson, watchFaceEditColors.mExtraJson);
    }

    public int hashCode() {
        return (((this.mEditColors.hashCode() * 31) + Integer.hashCode(this.mEditColorsNum)) * 31) + this.mExtraJson.hashCode();
    }

    @NotNull
    public String toString() {
        return "WatchFaceEditColors(mEditColors=" + this.mEditColors + ", mEditColorsNum=" + this.mEditColorsNum + ", mExtraJson=" + this.mExtraJson + ")";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ WatchFaceEditColors(int i, List list, int i2, String str, SerializationConstructorMarker serializationConstructorMarker) {
        this.mEditColors = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.mEditColorsNum = 0;
        } else {
            this.mEditColorsNum = i2;
        }
        if ((i & 4) == 0) {
            this.mExtraJson = "";
        } else {
            this.mExtraJson = str;
        }
    }

    public WatchFaceEditColors(@NotNull List<WatchFaceEditColorItem> mEditColors, int i, @NotNull String mExtraJson) {
        Intrinsics.checkNotNullParameter(mEditColors, "mEditColors");
        Intrinsics.checkNotNullParameter(mExtraJson, "mExtraJson");
        this.mEditColors = mEditColors;
        this.mEditColorsNum = i;
        this.mExtraJson = mExtraJson;
    }

    public /* synthetic */ WatchFaceEditColors(List list, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str);
    }
}
