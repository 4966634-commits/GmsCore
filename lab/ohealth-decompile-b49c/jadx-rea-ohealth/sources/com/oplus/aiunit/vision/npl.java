package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.EncodingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010!R$\u0010(\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b&\u0010'R$\u0010*\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/npl;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "", "c", "(Lcom/heytap/facekit/converter/context/EncodingMode;)V", "Lcom/oplus/aiunit/vision/lza;", "localizedText", "", "fontName", "", "e", "(Lcom/heytap/facekit/converter/context/EncodingMode;Lcom/oplus/aiunit/vision/lza;Ljava/lang/String;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "localizedTextList", "f", "(Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/util/List;Ljava/lang/String;)I", "Lcom/oplus/aiunit/vision/ppl;", "d", "(Lcom/heytap/facekit/converter/context/EncodingMode;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/opl;", "list", "b", "(Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/util/List;)V", "", "Ljava/util/List;", "normalStringList", "aodStringList", "", "Z", "frozen", "Lkotlinx/serialization/json/JsonArray;", "<set-?>", "Lkotlinx/serialization/json/JsonArray;", "getStrings", "()Lkotlinx/serialization/json/JsonArray;", "strings", "getAodStrings", "aodStrings", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringPool.kt\ncom/heytap/facekit/converter/context/pool/StringPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,375:1\n350#2,7:376\n350#2,7:383\n1549#2:390\n1620#2,3:391\n1855#2:397\n1856#2:402\n50#3,3:394\n27#3,4:398\n53#3:403\n*S KotlinDebug\n*F\n+ 1 StringPool.kt\ncom/heytap/facekit/converter/context/pool/StringPool\n*L\n103#1:376,7\n113#1:383,7\n263#1:390\n263#1:391,3\n277#1:397\n277#1:402\n276#1:394,3\n279#1:398,4\n276#1:403\n*E\n"})
/* loaded from: classes8.dex */
public final class npl {

    /* renamed from: c, reason: from kotlin metadata */
    public boolean frozen;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<StringPoolEntry> normalStringList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<StringPoolEntry> aodStringList = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public JsonArray strings = new JsonArray(CollectionsKt.emptyList());

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public JsonArray aodStrings = new JsonArray(CollectionsKt.emptyList());

    public final void a() {
        if (this.frozen) {
            throw new IllegalStateException("StringPool already frozen");
        }
        this.frozen = true;
    }

    public final void b(EncodingMode encodingMode, List<StringPoolEntry> list) {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (StringPoolEntry stringPoolEntry : list) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            jsonObjectBuilder.put("CN", JsonElementKt.JsonPrimitive(stringPoolEntry.getCn()));
            jsonObjectBuilder.put("EN", JsonElementKt.JsonPrimitive(stringPoolEntry.getEn()));
            jsonObjectBuilder.put("HK", JsonElementKt.JsonPrimitive(stringPoolEntry.getHk()));
            jsonObjectBuilder.put("TW", JsonElementKt.JsonPrimitive(stringPoolEntry.getTw()));
            jsonObjectBuilder.put("FONT", JsonElementKt.JsonPrimitive(stringPoolEntry.getFont()));
            jsonObjectBuilder.put("ID", JsonElementKt.JsonPrimitive(stringPoolEntry.getId()));
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        JsonArray jsonArrayBuild = jsonArrayBuilder.build();
        if (encodingMode == EncodingMode.NORMAL) {
            this.strings = jsonArrayBuild;
        } else {
            this.aodStrings = jsonArrayBuild;
        }
    }

    public final void c(@NotNull EncodingMode encodingMode) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        if (this.frozen) {
            throw new IllegalStateException("StringPool frozen; cannot reserve root name slot");
        }
        List<StringPoolEntry> list = encodingMode == EncodingMode.NORMAL ? this.normalStringList : this.aodStringList;
        List<StringPoolEntry> list2 = list;
        if (list2.isEmpty()) {
            list2.add(StringPoolEntry.INSTANCE.a(qpl.a, "__root_name__", "root_name"));
            b(encodingMode, list);
        } else {
            if (Intrinsics.areEqual(list.get(0).getFont(), "__root_name__")) {
                return;
            }
            throw new IllegalStateException("Root name index slot must be reserved before any widget string is registered (mode=" + encodingMode + ", existingSize=" + list.size() + ")");
        }
    }

    @NotNull
    public final List<StringPoolExportEntry> d(@NotNull EncodingMode encodingMode) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        List<StringPoolEntry> list = encodingMode == EncodingMode.NORMAL ? this.normalStringList : this.aodStringList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StringPoolEntry stringPoolEntry : list) {
            arrayList.add(new StringPoolExportEntry(stringPoolEntry.getId(), stringPoolEntry.getFont(), stringPoolEntry.getCn(), stringPoolEntry.getEn(), stringPoolEntry.getHk(), stringPoolEntry.getTw()));
        }
        return arrayList;
    }

    public final int e(@NotNull EncodingMode encodingMode, @NotNull LocalizedText localizedText, @NotNull String fontName) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        Intrinsics.checkNotNullParameter(localizedText, "localizedText");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        int size = -1;
        if (qpl.b(localizedText)) {
            return -1;
        }
        List<StringPoolEntry> list = encodingMode == EncodingMode.NORMAL ? this.normalStringList : this.aodStringList;
        int i = 0;
        if (this.frozen) {
            Iterator<StringPoolEntry> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StringPoolEntry next = it.next();
                if (next.g(localizedText) && Intrinsics.areEqual(next.getFont(), fontName)) {
                    size = i;
                    break;
                }
                i++;
            }
            if (size >= 0) {
                return size;
            }
            throw new IllegalStateException("StringPool frozen; cannot register new string (mode=" + encodingMode + ", font=" + fontName + "). Pass 1 collection incomplete.");
        }
        Iterator<StringPoolEntry> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            StringPoolEntry next2 = it2.next();
            if (next2.g(localizedText) && Intrinsics.areEqual(next2.getFont(), fontName)) {
                size = i;
                break;
            }
            i++;
        }
        if (size < 0) {
            size = list.size();
            list.add(StringPoolEntry.INSTANCE.a(localizedText, fontName, "string_" + size));
        }
        b(encodingMode, list);
        return size;
    }

    public final int f(@NotNull EncodingMode encodingMode, @NotNull List<LocalizedText> localizedTextList, @NotNull String fontName) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        Intrinsics.checkNotNullParameter(localizedTextList, "localizedTextList");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        if (localizedTextList.isEmpty()) {
            return -1;
        }
        List<StringPoolEntry> list = encodingMode == EncodingMode.NORMAL ? this.normalStringList : this.aodStringList;
        if (this.frozen) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < list.size()) {
                StringPoolEntry stringPoolEntry = list.get(i);
                if (stringPoolEntry.g(localizedTextList.get(i2)) && Intrinsics.areEqual(fontName, stringPoolEntry.getFont())) {
                    if (i2 == 0) {
                        i3 = i;
                    }
                    i2++;
                    if (i2 >= localizedTextList.size()) {
                        break;
                    }
                } else {
                    i2 = 0;
                }
                i++;
            }
            if (i < list.size()) {
                return i3;
            }
            throw new IllegalStateException("StringPool frozen; cannot register new string list (mode=" + encodingMode + ", font=" + fontName + "). Pass 1 collection incomplete.");
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < list.size()) {
            StringPoolEntry stringPoolEntry2 = list.get(i4);
            if (stringPoolEntry2.g(localizedTextList.get(i5)) && Intrinsics.areEqual(fontName, stringPoolEntry2.getFont())) {
                if (i5 == 0) {
                    i6 = i4;
                }
                i5++;
                if (i5 >= localizedTextList.size()) {
                    break;
                }
            } else {
                i5 = 0;
            }
            i4++;
        }
        if (i4 >= list.size()) {
            for (int i7 = 0; i7 < localizedTextList.size(); i7++) {
                LocalizedText localizedText = localizedTextList.get(i7);
                int size = list.size();
                list.add(StringPoolEntry.INSTANCE.a(localizedText, fontName, "string_" + size));
            }
        } else {
            i4 = i6;
        }
        b(encodingMode, list);
        return i4;
    }
}
