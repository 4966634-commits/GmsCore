package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ovo;", "Lkotlinx/serialization/KSerializer;", "Lcom/oplus/aiunit/vision/nvo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/encoding/Decoder;)Lcom/oplus/aiunit/vision/nvo;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/Encoder;Lcom/oplus/aiunit/vision/nvo;)V", "Lcom/oplus/aiunit/vision/pvo;", "Lkotlinx/serialization/KSerializer;", "surrogateSerializer", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "c", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceManifestSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceManifestSerializer.kt\ncom/heytap/facekit/manifest/WatchFaceManifestSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1864#2,2:111\n1866#2:114\n1864#2,3:115\n1549#2:118\n1620#2,3:119\n1549#2:122\n1620#2,3:123\n1#3:113\n*S KotlinDebug\n*F\n+ 1 WatchFaceManifestSerializer.kt\ncom/heytap/facekit/manifest/WatchFaceManifestSerializer\n*L\n79#1:111,2\n79#1:114\n82#1:115,3\n89#1:118\n89#1:119,3\n90#1:122\n90#1:123,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ovo implements KSerializer<WatchFaceManifest> {

    @NotNull
    public static final ovo a = new ovo();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final KSerializer<WatchFaceManifestSurrogate> surrogateSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final SerialDescriptor descriptor;

    static {
        KSerializer<WatchFaceManifestSurrogate> kSerializerSerializer = WatchFaceManifestSurrogate.INSTANCE.serializer();
        surrogateSerializer = kSerializerSerializer;
        descriptor = kSerializerSerializer.getDescriptor();
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WatchFaceManifest deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        WatchFaceManifestSurrogate pvoVar = (WatchFaceManifestSurrogate) decoder.decodeSerializableValue(surrogateSerializer);
        WatchFaceManifest watchFaceManifest = new WatchFaceManifest(pvoVar.getWatchName(), pvoVar.getName(), pvoVar.getUuid(), pvoVar.getColorDepth(), pvoVar.getWfType(), pvoVar.getHasVideo(), pvoVar.getImgFill(), pvoVar.getPreviewSmall(), pvoVar.getWfVersion(), pvoVar.getLcdSize(), pvoVar.getStrings(), pvoVar.g());
        int i = 0;
        int i2 = 0;
        for (JsonElement jsonElement : pvoVar.getStyle()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<ssl> listI = watchFaceManifest.i();
            ssl sslVar = new ssl();
            sslVar.b(JsonElementKt.getJsonArray(jsonElement), i2);
            listI.add(sslVar);
            i2 = i3;
        }
        for (JsonElement jsonElement2 : pvoVar.getAodStyle()) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<ssl> listH = watchFaceManifest.h();
            ssl sslVar2 = new ssl();
            sslVar2.b(JsonElementKt.getJsonArray(jsonElement2), i);
            listH.add(sslVar2);
            i = i4;
        }
        return watchFaceManifest;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull Encoder encoder, @NotNull WatchFaceManifest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        List<ssl> listI = value.i();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listI, 10));
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(ath.a((ssl) it.next()));
        }
        JsonArray jsonArray = new JsonArray(arrayList);
        List<ssl> listH = value.h();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listH, 10));
        Iterator<T> it2 = listH.iterator();
        while (it2.hasNext()) {
            arrayList2.add(ath.a((ssl) it2.next()));
        }
        encoder.encodeSerializableValue(surrogateSerializer, new WatchFaceManifestSurrogate(value.getWatchName(), value.getName(), value.getUuid(), value.getColorDepth(), value.getWfType(), value.getHasVideo(), value.getImgFill(), value.getPreviewSmall(), value.getWfVersion(), value.getLcdSize(), value.getStrings(), value.j(), jsonArray, new JsonArray(arrayList2)));
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
