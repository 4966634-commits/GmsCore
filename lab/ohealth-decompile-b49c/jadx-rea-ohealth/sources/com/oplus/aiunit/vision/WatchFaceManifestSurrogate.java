package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.WatchFaceLcdSize;
import com.oplus.aiunit.vision.WatchFacePreviewItem;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0083\b\u0018\u0000 L2\u00020\u0001:\u0002-0B\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019B¯\u0001\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ(\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!HÇ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010'R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010.\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b0\u0010)R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\b9\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b2\u0010;R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010.\u0012\u0004\b=\u00105\u001a\u0004\b6\u0010'R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010.\u0012\u0004\b?\u00105\u001a\u0004\b>\u0010'R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010.\u001a\u0004\bA\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b8\u0010DR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u0010E\u001a\u0004\b@\u0010FR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b/\u0010G\u001a\u0004\b<\u0010HR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b9\u0010I\u001a\u0004\bB\u0010JR \u0010\u0017\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010I\u0012\u0004\bK\u00105\u001a\u0004\b-\u0010J¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/pvo;", "", "", "watchName", "name", Constants.EXTRA_UUID, "", "colorDepth", "wfType", "", "hasVideo", "imgFill", "previewSmall", "wfVersion", "Lcom/oplus/aiunit/vision/evo;", "lcdSize", "Lkotlinx/serialization/json/JsonObject;", "strings", "", "Lcom/oplus/aiunit/vision/xxo;", "preview", "Lkotlinx/serialization/json/JsonArray;", "style", "aodStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/evo;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Lkotlinx/serialization/json/JsonArray;Lkotlinx/serialization/json/JsonArray;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/evo;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Lkotlinx/serialization/json/JsonArray;Lkotlinx/serialization/json/JsonArray;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "o", "(Lcom/oplus/aiunit/vision/pvo;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "b", "f", "c", "k", "getUuid$annotations", "()V", "d", "I", "e", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "()Z", "g", "getImgFill$annotations", CmcdData.STREAMING_FORMAT_HLS, "getPreviewSmall$annotations", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "n", "j", "Lcom/oplus/aiunit/vision/evo;", "()Lcom/oplus/aiunit/vision/evo;", "Lkotlinx/serialization/json/JsonObject;", "()Lkotlinx/serialization/json/JsonObject;", "Ljava/util/List;", "()Ljava/util/List;", "Lkotlinx/serialization/json/JsonArray;", "()Lkotlinx/serialization/json/JsonArray;", "getAodStyle$annotations", "Companion", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* renamed from: com.oplus.aiunit.vision.pvo, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WatchFaceManifestSurrogate {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String watchName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uuid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int colorDepth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int wfType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean hasVideo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imgFill;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previewSmall;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String wfVersion;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchFaceLcdSize lcdSize;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonObject strings;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WatchFacePreviewItem> preview;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonArray style;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonArray aodStyle;

    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/heytap/facekit/manifest/WatchFaceManifestSurrogate.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/oplus/aiunit/vision/pvo;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/encoding/Decoder;)Lcom/oplus/aiunit/vision/pvo;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/Encoder;Lcom/oplus/aiunit/vision/pvo;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    /* renamed from: com.oplus.aiunit.vision.pvo$a */
    public static final class a implements GeneratedSerializer<WatchFaceManifestSurrogate> {

        @NotNull
        public static final a a;
        public static final /* synthetic */ PluginGeneratedSerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.heytap.facekit.manifest.WatchFaceManifestSurrogate", aVar, 14);
            pluginGeneratedSerialDescriptor.addElement("watchName", true);
            pluginGeneratedSerialDescriptor.addElement("name", true);
            pluginGeneratedSerialDescriptor.addElement("UUID", true);
            pluginGeneratedSerialDescriptor.addElement("colorDepth", true);
            pluginGeneratedSerialDescriptor.addElement("wfType", true);
            pluginGeneratedSerialDescriptor.addElement("hasVideo", true);
            pluginGeneratedSerialDescriptor.addElement("img_fill", true);
            pluginGeneratedSerialDescriptor.addElement("preview_small", true);
            pluginGeneratedSerialDescriptor.addElement("wfVersion", true);
            pluginGeneratedSerialDescriptor.addElement("lcdSize", true);
            pluginGeneratedSerialDescriptor.addElement("strings", true);
            pluginGeneratedSerialDescriptor.addElement("preview", true);
            pluginGeneratedSerialDescriptor.addElement("style", true);
            pluginGeneratedSerialDescriptor.addElement("aodStyle", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatchFaceManifestSurrogate deserialize(@NotNull Decoder decoder) {
            String strDecodeStringElement;
            int i;
            Object objDecodeSerializableElement;
            Object objDecodeSerializableElement2;
            Object objDecodeSerializableElement3;
            Object objDecodeSerializableElement4;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            boolean z;
            int i2;
            int i3;
            Object objDecodeSerializableElement5;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 1);
                String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor, 3);
                int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor, 4);
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor, 5);
                String strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 6);
                String strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 7);
                String strDecodeStringElement7 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 8);
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 9, WatchFaceLcdSize.a.a, null);
                objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 10, JsonObjectSerializer.INSTANCE, null);
                strDecodeStringElement = strDecodeStringElement2;
                objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 11, new ArrayListSerializer(WatchFacePreviewItem.a.a), null);
                JsonArraySerializer jsonArraySerializer = JsonArraySerializer.INSTANCE;
                objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 12, jsonArraySerializer, null);
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 13, jsonArraySerializer, null);
                i = 16383;
                str = strDecodeStringElement3;
                str4 = strDecodeStringElement6;
                str3 = strDecodeStringElement5;
                z = zDecodeBooleanElement;
                i2 = iDecodeIntElement;
                str5 = strDecodeStringElement7;
                i3 = iDecodeIntElement2;
                str2 = strDecodeStringElement4;
            } else {
                int i4 = 13;
                boolean zDecodeBooleanElement2 = false;
                int iDecodeIntElement3 = 0;
                int iDecodeIntElement4 = 0;
                Object objDecodeSerializableElement6 = null;
                Object objDecodeSerializableElement7 = null;
                Object objDecodeSerializableElement8 = null;
                strDecodeStringElement = null;
                String strDecodeStringElement8 = null;
                String strDecodeStringElement9 = null;
                String strDecodeStringElement10 = null;
                String strDecodeStringElement11 = null;
                String strDecodeStringElement12 = null;
                boolean z2 = true;
                i = 0;
                Object objDecodeSerializableElement9 = null;
                Object objDecodeSerializableElement10 = null;
                while (z2) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z2 = false;
                            i4 = 13;
                        case 0:
                            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                            i |= 1;
                            i4 = 13;
                        case 1:
                            strDecodeStringElement8 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 1);
                            i |= 2;
                            i4 = 13;
                        case 2:
                            strDecodeStringElement9 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 2);
                            i |= 4;
                            i4 = 13;
                        case 3:
                            iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor, 3);
                            i |= 8;
                            i4 = 13;
                        case 4:
                            c = 5;
                            iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor, 4);
                            i |= 16;
                            i4 = 13;
                        case 5:
                            c = 5;
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor, 5);
                            i |= 32;
                            i4 = 13;
                        case 6:
                            strDecodeStringElement10 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 6);
                            i |= 64;
                            i4 = 13;
                        case 7:
                            strDecodeStringElement11 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 7);
                            i |= 128;
                            i4 = 13;
                        case 8:
                            strDecodeStringElement12 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 8);
                            i |= 256;
                            i4 = 13;
                        case 9:
                            objDecodeSerializableElement9 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 9, WatchFaceLcdSize.a.a, objDecodeSerializableElement9);
                            i |= 512;
                            i4 = 13;
                        case 10:
                            objDecodeSerializableElement10 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 10, JsonObjectSerializer.INSTANCE, objDecodeSerializableElement10);
                            i |= 1024;
                            i4 = 13;
                        case 11:
                            objDecodeSerializableElement8 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 11, new ArrayListSerializer(WatchFacePreviewItem.a.a), objDecodeSerializableElement8);
                            i |= 2048;
                            i4 = 13;
                        case 12:
                            objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 12, JsonArraySerializer.INSTANCE, objDecodeSerializableElement6);
                            i |= 4096;
                            i4 = 13;
                        case 13:
                            objDecodeSerializableElement7 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, i4, JsonArraySerializer.INSTANCE, objDecodeSerializableElement7);
                            i |= 8192;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                objDecodeSerializableElement = objDecodeSerializableElement9;
                objDecodeSerializableElement2 = objDecodeSerializableElement7;
                objDecodeSerializableElement3 = objDecodeSerializableElement8;
                objDecodeSerializableElement4 = objDecodeSerializableElement10;
                str = strDecodeStringElement8;
                str2 = strDecodeStringElement9;
                str3 = strDecodeStringElement10;
                str4 = strDecodeStringElement11;
                str5 = strDecodeStringElement12;
                z = zDecodeBooleanElement2;
                i2 = iDecodeIntElement3;
                i3 = iDecodeIntElement4;
                objDecodeSerializableElement5 = objDecodeSerializableElement6;
            }
            int i5 = i;
            String str6 = strDecodeStringElement;
            compositeDecoderBeginStructure.endStructure(descriptor);
            return new WatchFaceManifestSurrogate(i5, str6, str, str2, i2, i3, z, str3, str4, str5, (WatchFaceLcdSize) objDecodeSerializableElement, (JsonObject) objDecodeSerializableElement4, (List) objDecodeSerializableElement3, (JsonArray) objDecodeSerializableElement5, (JsonArray) objDecodeSerializableElement2, (SerializationConstructorMarker) null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(@NotNull Encoder encoder, @NotNull WatchFaceManifestSurrogate value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
            WatchFaceManifestSurrogate.o(value, compositeEncoderBeginStructure, descriptor);
            compositeEncoderBeginStructure.endStructure(descriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer<?>[] childSerializers() {
            ArrayListSerializer arrayListSerializer = new ArrayListSerializer(WatchFacePreviewItem.a.a);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            JsonArraySerializer jsonArraySerializer = JsonArraySerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, intSerializer, intSerializer, BooleanSerializer.INSTANCE, stringSerializer, stringSerializer, stringSerializer, WatchFaceLcdSize.a.a, JsonObjectSerializer.INSTANCE, arrayListSerializer, jsonArraySerializer, jsonArraySerializer};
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/pvo$b;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/oplus/aiunit/vision/pvo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pvo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<WatchFaceManifestSurrogate> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public WatchFaceManifestSurrogate() {
        this((String) null, (String) null, (String) null, 0, 0, false, (String) null, (String) null, (String) null, (WatchFaceLcdSize) null, (JsonObject) null, (List) null, (JsonArray) null, (JsonArray) null, 16383, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final void o(@NotNull WatchFaceManifestSurrogate self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.watchName, "")) {
            output.encodeStringElement(serialDesc, 0, self.watchName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.name, "")) {
            output.encodeStringElement(serialDesc, 1, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.uuid, "")) {
            output.encodeStringElement(serialDesc, 2, self.uuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.colorDepth != 0) {
            output.encodeIntElement(serialDesc, 3, self.colorDepth);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.wfType != 0) {
            output.encodeIntElement(serialDesc, 4, self.wfType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.hasVideo) {
            output.encodeBooleanElement(serialDesc, 5, self.hasVideo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.imgFill, "")) {
            output.encodeStringElement(serialDesc, 6, self.imgFill);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.previewSmall, "")) {
            output.encodeStringElement(serialDesc, 7, self.previewSmall);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.wfVersion, "")) {
            output.encodeStringElement(serialDesc, 8, self.wfVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.lcdSize, new WatchFaceLcdSize(0, 0, 3, (DefaultConstructorMarker) null))) {
            output.encodeSerializableElement(serialDesc, 9, WatchFaceLcdSize.a.a, self.lcdSize);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.strings, new JsonObject(MapsKt.emptyMap()))) {
            output.encodeSerializableElement(serialDesc, 10, JsonObjectSerializer.INSTANCE, self.strings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.preview, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 11, new ArrayListSerializer(WatchFacePreviewItem.a.a), self.preview);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.style, new JsonArray(CollectionsKt.emptyList()))) {
            output.encodeSerializableElement(serialDesc, 12, JsonArraySerializer.INSTANCE, self.style);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && Intrinsics.areEqual(self.aodStyle, new JsonArray(CollectionsKt.emptyList()))) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 13, JsonArraySerializer.INSTANCE, self.aodStyle);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final JsonArray getAodStyle() {
        return this.aodStyle;
    }

    /* renamed from: b, reason: from getter */
    public final int getColorDepth() {
        return this.colorDepth;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getImgFill() {
        return this.imgFill;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final WatchFaceLcdSize getLcdSize() {
        return this.lcdSize;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceManifestSurrogate)) {
            return false;
        }
        WatchFaceManifestSurrogate watchFaceManifestSurrogate = (WatchFaceManifestSurrogate) other;
        return Intrinsics.areEqual(this.watchName, watchFaceManifestSurrogate.watchName) && Intrinsics.areEqual(this.name, watchFaceManifestSurrogate.name) && Intrinsics.areEqual(this.uuid, watchFaceManifestSurrogate.uuid) && this.colorDepth == watchFaceManifestSurrogate.colorDepth && this.wfType == watchFaceManifestSurrogate.wfType && this.hasVideo == watchFaceManifestSurrogate.hasVideo && Intrinsics.areEqual(this.imgFill, watchFaceManifestSurrogate.imgFill) && Intrinsics.areEqual(this.previewSmall, watchFaceManifestSurrogate.previewSmall) && Intrinsics.areEqual(this.wfVersion, watchFaceManifestSurrogate.wfVersion) && Intrinsics.areEqual(this.lcdSize, watchFaceManifestSurrogate.lcdSize) && Intrinsics.areEqual(this.strings, watchFaceManifestSurrogate.strings) && Intrinsics.areEqual(this.preview, watchFaceManifestSurrogate.preview) && Intrinsics.areEqual(this.style, watchFaceManifestSurrogate.style) && Intrinsics.areEqual(this.aodStyle, watchFaceManifestSurrogate.aodStyle);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<WatchFacePreviewItem> g() {
        return this.preview;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPreviewSmall() {
        return this.previewSmall;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.watchName.hashCode() * 31) + this.name.hashCode()) * 31) + this.uuid.hashCode()) * 31) + Integer.hashCode(this.colorDepth)) * 31) + Integer.hashCode(this.wfType)) * 31;
        boolean z = this.hasVideo;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((((((((((iHashCode + i) * 31) + this.imgFill.hashCode()) * 31) + this.previewSmall.hashCode()) * 31) + this.wfVersion.hashCode()) * 31) + this.lcdSize.hashCode()) * 31) + this.strings.hashCode()) * 31) + this.preview.hashCode()) * 31) + this.style.hashCode()) * 31) + this.aodStyle.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final JsonObject getStrings() {
        return this.strings;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final JsonArray getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getWatchName() {
        return this.watchName;
    }

    /* renamed from: m, reason: from getter */
    public final int getWfType() {
        return this.wfType;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getWfVersion() {
        return this.wfVersion;
    }

    @NotNull
    public String toString() {
        return "WatchFaceManifestSurrogate(watchName=" + this.watchName + ", name=" + this.name + ", uuid=" + this.uuid + ", colorDepth=" + this.colorDepth + ", wfType=" + this.wfType + ", hasVideo=" + this.hasVideo + ", imgFill=" + this.imgFill + ", previewSmall=" + this.previewSmall + ", wfVersion=" + this.wfVersion + ", lcdSize=" + this.lcdSize + ", strings=" + this.strings + ", preview=" + this.preview + ", style=" + this.style + ", aodStyle=" + this.aodStyle + ")";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ WatchFaceManifestSurrogate(int i, String str, String str2, @SerialName("UUID") String str3, int i2, int i3, boolean z, @SerialName("img_fill") String str4, @SerialName("preview_small") String str5, String str6, WatchFaceLcdSize watchFaceLcdSize, JsonObject jsonObject, List list, JsonArray jsonArray, @SerialName("aodStyle") JsonArray jsonArray2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.watchName = "";
        } else {
            this.watchName = str;
        }
        if ((i & 2) == 0) {
            this.name = "";
        } else {
            this.name = str2;
        }
        if ((i & 4) == 0) {
            this.uuid = "";
        } else {
            this.uuid = str3;
        }
        if ((i & 8) == 0) {
            this.colorDepth = 0;
        } else {
            this.colorDepth = i2;
        }
        if ((i & 16) == 0) {
            this.wfType = 0;
        } else {
            this.wfType = i3;
        }
        if ((i & 32) == 0) {
            this.hasVideo = false;
        } else {
            this.hasVideo = z;
        }
        if ((i & 64) == 0) {
            this.imgFill = "";
        } else {
            this.imgFill = str4;
        }
        if ((i & 128) == 0) {
            this.previewSmall = "";
        } else {
            this.previewSmall = str5;
        }
        if ((i & 256) == 0) {
            this.wfVersion = "";
        } else {
            this.wfVersion = str6;
        }
        if ((i & 512) == 0) {
            this.lcdSize = new WatchFaceLcdSize(0, 0, 3, (DefaultConstructorMarker) null);
        } else {
            this.lcdSize = watchFaceLcdSize;
        }
        if ((i & 1024) == 0) {
            this.strings = new JsonObject(MapsKt.emptyMap());
        } else {
            this.strings = jsonObject;
        }
        if ((i & 2048) == 0) {
            this.preview = CollectionsKt.emptyList();
        } else {
            this.preview = list;
        }
        this.style = (i & 4096) == 0 ? new JsonArray(CollectionsKt.emptyList()) : jsonArray;
        this.aodStyle = (i & 8192) == 0 ? new JsonArray(CollectionsKt.emptyList()) : jsonArray2;
    }

    public WatchFaceManifestSurrogate(@NotNull String watchName, @NotNull String name, @NotNull String uuid, int i, int i2, boolean z, @NotNull String imgFill, @NotNull String previewSmall, @NotNull String wfVersion, @NotNull WatchFaceLcdSize lcdSize, @NotNull JsonObject strings, @NotNull List<WatchFacePreviewItem> preview, @NotNull JsonArray style, @NotNull JsonArray aodStyle) {
        Intrinsics.checkNotNullParameter(watchName, "watchName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imgFill, "imgFill");
        Intrinsics.checkNotNullParameter(previewSmall, "previewSmall");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(lcdSize, "lcdSize");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(aodStyle, "aodStyle");
        this.watchName = watchName;
        this.name = name;
        this.uuid = uuid;
        this.colorDepth = i;
        this.wfType = i2;
        this.hasVideo = z;
        this.imgFill = imgFill;
        this.previewSmall = previewSmall;
        this.wfVersion = wfVersion;
        this.lcdSize = lcdSize;
        this.strings = strings;
        this.preview = preview;
        this.style = style;
        this.aodStyle = aodStyle;
    }

    public /* synthetic */ WatchFaceManifestSurrogate(String str, String str2, String str3, int i, int i2, boolean z, String str4, String str5, String str6, WatchFaceLcdSize watchFaceLcdSize, JsonObject jsonObject, List list, JsonArray jsonArray, JsonArray jsonArray2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? "" : str4, (i3 & 128) != 0 ? "" : str5, (i3 & 256) == 0 ? str6 : "", (i3 & 512) != 0 ? new WatchFaceLcdSize(0, 0, 3, (DefaultConstructorMarker) null) : watchFaceLcdSize, (i3 & 1024) != 0 ? new JsonObject(MapsKt.emptyMap()) : jsonObject, (i3 & 2048) != 0 ? CollectionsKt.emptyList() : list, (i3 & 4096) != 0 ? new JsonArray(CollectionsKt.emptyList()) : jsonArray, (i3 & 8192) != 0 ? new JsonArray(CollectionsKt.emptyList()) : jsonArray2);
    }
}
