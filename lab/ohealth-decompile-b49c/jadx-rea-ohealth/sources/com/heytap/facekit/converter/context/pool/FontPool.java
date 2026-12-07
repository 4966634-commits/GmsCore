package com.heytap.facekit.converter.context.pool;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.FontPoolExportEntry;
import com.oplus.aiunit.vision.ImageFontEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u0003J\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010)R$\u00101\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R$\u00102\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b-\u00100¨\u00063"}, d2 = {"Lcom/heytap/facekit/converter/context/pool/FontPool;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "", FontOption.TYPE_FONT, "", "size", "b", "(Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;I)I", "", "c", "", "Lcom/oplus/aiunit/vision/b48;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/facekit/converter/context/EncodingMode;)Ljava/util/List;", "", "list", "g", "(Ljava/util/List;Ljava/lang/String;)I", CmcdData.STREAMING_FORMAT_HLS, "imgFontString", "Lcom/oplus/aiunit/vision/e1a;", "f", "(Ljava/lang/String;)Ljava/util/List;", ResourcesUtil.ResourceType.RAW, "j", "(Ljava/lang/String;)I", "k", "(Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/util/List;)V", "rawValue", "index", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;I)Lcom/oplus/aiunit/vision/b48;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "normalFontList", "aodFontList", "", "Z", "frozen", "Lkotlinx/serialization/json/JsonArray;", "<set-?>", "d", "Lkotlinx/serialization/json/JsonArray;", "e", "()Lkotlinx/serialization/json/JsonArray;", "fonts", "aodFonts", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontPool.kt\ncom/heytap/facekit/converter/context/pool/FontPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,293:1\n1774#2,3:294\n1747#2,3:297\n1777#2:300\n1774#2,3:301\n1747#2,3:304\n1777#2:307\n1045#2:308\n1864#2,2:312\n1866#2:318\n1569#2,11:320\n1864#2,2:331\n1866#2:334\n1580#2:335\n50#3,3:309\n27#3,4:314\n53#3:319\n1#4:333\n*S KotlinDebug\n*F\n+ 1 FontPool.kt\ncom/heytap/facekit/converter/context/pool/FontPool\n*L\n125#1:294,3\n126#1:297,3\n125#1:300\n167#1:301,3\n168#1:304,3\n167#1:307\n196#1:308\n211#1:312,2\n211#1:318\n250#1:320,11\n250#1:331,2\n250#1:334\n250#1:335\n210#1:309,3\n222#1:314,4\n210#1:319\n250#1:333\n*E\n"})
/* loaded from: classes8.dex */
public final class FontPool {

    /* renamed from: c, reason: from kotlin metadata */
    public boolean frozen;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<String> normalFontList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> aodFontList = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public JsonArray fonts = new JsonArray(CollectionsKt.emptyList());

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public JsonArray aodFonts = new JsonArray(CollectionsKt.emptyList());

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FontPool.kt\ncom/heytap/facekit/converter/context/pool/FontPool\n*L\n1#1,328:1\n197#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(FontPool.this.j(((ImageFontEntry) t).getUnicode())), Integer.valueOf(FontPool.this.j(((ImageFontEntry) t2).getUnicode())));
        }
    }

    public final int b(@NotNull EncodingMode encodingMode, @NotNull String font, int size) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        Intrinsics.checkNotNullParameter(font, "font");
        if (StringsKt.isBlank(font) || size <= 0) {
            return 0;
        }
        List<String> list = encodingMode == EncodingMode.NORMAL ? this.normalFontList : this.aodFontList;
        String str = font + "_" + size;
        if (!this.frozen) {
            int iIndexOf = list.indexOf(str);
            if (iIndexOf < 0) {
                iIndexOf = list.size();
            }
            int iG = g(list, str);
            if (iG >= 0) {
                iIndexOf = iG;
            }
            if (iIndexOf >= list.size()) {
                list.add(str);
            }
            k(encodingMode, list);
            return iIndexOf;
        }
        int iIndexOf2 = list.indexOf(str);
        if (iIndexOf2 >= 0) {
            return iIndexOf2;
        }
        int iH = h(list, str);
        if (iH >= 0) {
            return iH;
        }
        throw new IllegalStateException("FontPool frozen; cannot register new font '" + str + "' (mode=" + encodingMode + "). Pass 1 collection incomplete.");
    }

    public final void c() {
        if (this.frozen) {
            throw new IllegalStateException("FontPool already frozen");
        }
        this.frozen = true;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final JsonArray getAodFonts() {
        return this.aodFonts;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final JsonArray getFonts() {
        return this.fonts;
    }

    public final List<ImageFontEntry> f(String imgFontString) {
        return CollectionsKt.sortedWith(SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(new Regex("\\[(.*?)]"), imgFontString, 0, 2, null), new Function1<MatchResult, ImageFontEntry>() { // from class: com.heytap.facekit.converter.context.pool.FontPool$imgFontHandle$parsed$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final ImageFontEntry invoke(@NotNull MatchResult match) {
                Intrinsics.checkNotNullParameter(match, "match");
                List listSplit$default = StringsKt.split$default((CharSequence) match.getGroupValues().get(1), new String[]{Consistents.CONTACT_DOS}, false, 3, 2, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                if (arrayList.size() < 3) {
                    return null;
                }
                return new ImageFontEntry((String) arrayList.get(0), (String) arrayList.get(1), (String) arrayList.get(2));
            }
        })), new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(List<String> list, String font) {
        int i;
        ?? r14;
        int i2;
        boolean z = false;
        int i3 = 2;
        Object obj = null;
        int i4 = -1;
        if (!StringsKt.startsWith$default(font, "[", false, 2, (Object) null)) {
            return -1;
        }
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            String str = list.get(i5);
            if (StringsKt.startsWith$default(str, "[", z, i3, obj)) {
                List<ImageFontEntry> listF = f(str);
                List<ImageFontEntry> listF2 = f(font);
                if (listF.isEmpty() || listF2.isEmpty()) {
                    i = i4;
                } else {
                    Pair pair = listF.size() > listF2.size() ? TuplesKt.to(listF2, listF) : TuplesKt.to(listF, listF2);
                    List list2 = (List) pair.component1();
                    List list3 = (List) pair.component2();
                    List<ImageFontEntry> list4 = list2;
                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                        r14 = z;
                    } else {
                        r14 = z;
                        for (ImageFontEntry imageFontEntry : list4) {
                            List<ImageFontEntry> list5 = list3;
                            if ((list5 instanceof Collection) && list5.isEmpty()) {
                                i2 = i4;
                            } else {
                                for (ImageFontEntry imageFontEntry2 : list5) {
                                    i2 = i4;
                                    if (Intrinsics.areEqual(imageFontEntry.getUnicode(), imageFontEntry2.getUnicode()) && Intrinsics.areEqual(imageFontEntry.getPic(), imageFontEntry2.getPic())) {
                                        r14++;
                                        if (r14 < 0) {
                                            CollectionsKt.throwCountOverflow();
                                        }
                                    } else {
                                        i4 = i2;
                                    }
                                }
                                i2 = i4;
                            }
                            i4 = i2;
                            r14 = r14;
                        }
                    }
                    i = i4;
                    if (r14 == list2.size()) {
                        if (str.length() < font.length()) {
                            list.set(i5, font);
                        }
                        return i5;
                    }
                }
            }
            i5++;
            i4 = i;
            z = false;
            i3 = 2;
            obj = null;
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    public final int h(List<String> list, String font) {
        ?? r13;
        boolean z = false;
        int i = 2;
        Object obj = null;
        if (!StringsKt.startsWith$default(font, "[", false, 2, (Object) null)) {
            return -1;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            String str = list.get(i2);
            if (StringsKt.startsWith$default(str, "[", z, i, obj)) {
                List<ImageFontEntry> listF = f(str);
                List<ImageFontEntry> listF2 = f(font);
                if (!listF.isEmpty() && !listF2.isEmpty()) {
                    Pair pair = listF.size() > listF2.size() ? TuplesKt.to(listF2, listF) : TuplesKt.to(listF, listF2);
                    List list2 = (List) pair.component1();
                    List list3 = (List) pair.component2();
                    List<ImageFontEntry> list4 = list2;
                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                        r13 = z;
                    } else {
                        r13 = z;
                        for (ImageFontEntry imageFontEntry : list4) {
                            List list5 = list3;
                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                Iterator it = list5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ImageFontEntry imageFontEntry2 = (ImageFontEntry) it.next();
                                        if (Intrinsics.areEqual(imageFontEntry.getUnicode(), imageFontEntry2.getUnicode()) && Intrinsics.areEqual(imageFontEntry.getPic(), imageFontEntry2.getPic())) {
                                            r13++;
                                            if (r13 < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                }
                            }
                            r13 = r13;
                        }
                    }
                    if (r13 == list2.size()) {
                        return i2;
                    }
                }
            }
            i2++;
            z = false;
            i = 2;
            obj = null;
        }
        return -1;
    }

    public final FontPoolExportEntry i(String rawValue, int index) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) rawValue, '_', 0, false, 6, (Object) null);
        String str = null;
        if (iLastIndexOf$default > 0 && iLastIndexOf$default < StringsKt.getLastIndex(rawValue)) {
            String strSubstring = rawValue.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strSubstring2 = rawValue.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            Integer intOrNull = StringsKt.toIntOrNull(strSubstring2);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                boolean zStartsWith$default = StringsKt.startsWith$default(strSubstring, "[", false, 2, (Object) null);
                String str2 = "font_" + index;
                if (!zStartsWith$default) {
                    str = "./fonts/" + strSubstring;
                }
                return new FontPoolExportEntry(str2, rawValue, strSubstring, str, iIntValue, zStartsWith$default);
            }
        }
        return null;
    }

    public final int j(String raw) {
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "0x"), (CharSequence) "0X"), 16);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final void k(EncodingMode encodingMode, List<String> list) {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '_', 0, false, 6, (Object) null);
            if (iLastIndexOf$default > 0 && iLastIndexOf$default < StringsKt.getLastIndex(str)) {
                String strSubstring = str.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                if (!StringsKt.startsWith$default(strSubstring, "[", false, 2, (Object) null)) {
                    strSubstring = "./fonts/" + ((Object) strSubstring);
                }
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                jsonObjectBuilder.put(FontOption.TYPE_FONT, JsonElementKt.JsonPrimitive(strSubstring));
                jsonObjectBuilder.put("font_en", JsonElementKt.JsonPrimitive(strSubstring));
                jsonObjectBuilder.put("font_hk", JsonElementKt.JsonPrimitive(strSubstring));
                jsonObjectBuilder.put("size", JsonElementKt.JsonPrimitive(strSubstring2));
                jsonObjectBuilder.put("name", JsonElementKt.JsonPrimitive("font_" + i));
                jsonObjectBuilder.put(TtmlNode.BOLD, JsonElementKt.JsonPrimitive("0"));
                jsonObjectBuilder.put("range", JsonElementKt.JsonPrimitive(""));
                jsonArrayBuilder.add(jsonObjectBuilder.build());
            }
            i = i2;
        }
        JsonArray jsonArrayBuild = jsonArrayBuilder.build();
        if (encodingMode == EncodingMode.NORMAL) {
            this.fonts = jsonArrayBuild;
        } else {
            this.aodFonts = jsonArrayBuild;
        }
    }

    @NotNull
    public final List<FontPoolExportEntry> l(@NotNull EncodingMode encodingMode) {
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        List<String> list = encodingMode == EncodingMode.NORMAL ? this.normalFontList : this.aodFontList;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FontPoolExportEntry fontPoolExportEntryI = i((String) obj, i);
            if (fontPoolExportEntryI != null) {
                arrayList.add(fontPoolExportEntryI);
            }
            i = i2;
        }
        return arrayList;
    }
}
