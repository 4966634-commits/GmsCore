package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.context.pool.WidgetLocaleColumn;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/dgl;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/npl;", "stringPool", "Lcom/oplus/aiunit/vision/p5h;", "rootNameTable", "", "tempDir", "", "includeAod", "", "Lcom/oplus/aiunit/vision/rrg;", "d", "(Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/p5h;Ljava/lang/String;Z)Ljava/util/List;", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "", "", "c", "(Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/p5h;Lcom/heytap/facekit/converter/context/EncodingMode;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/ppl;", "widgetEntries", "b", "(Ljava/util/List;Lcom/oplus/aiunit/vision/p5h;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/dgl$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/p5h;)Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrBinGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrBinGenerator.kt\ncom/heytap/facekit/packageBin/font/StrBinGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1549#2:144\n1620#2,3:145\n2624#2,3:148\n1549#2:151\n1620#2,2:152\n1622#2:155\n1#3:154\n*S KotlinDebug\n*F\n+ 1 StrBinGenerator.kt\ncom/heytap/facekit/packageBin/font/StrBinGenerator\n*L\n77#1:144\n77#1:145,3\n78#1:148,3\n80#1:151\n80#1:152,2\n80#1:155\n*E\n"})
/* loaded from: classes8.dex */
public final class dgl {

    @NotNull
    public static final dgl a = new dgl();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\b\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/dgl$a;", "", "<init>", "()V", "", "packKey", "Lcom/oplus/aiunit/vision/p5h;", "table", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/p5h;)Ljava/lang/String;", "b", "Lcom/oplus/aiunit/vision/dgl$a$a;", "Lcom/oplus/aiunit/vision/dgl$a$b;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class a {

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/dgl$a$a;", "Lcom/oplus/aiunit/vision/dgl$a;", "<init>", "()V", "", "packKey", "Lcom/oplus/aiunit/vision/p5h;", "table", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/p5h;)Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.dgl$a$a, reason: collision with other inner class name */
        public static final class C0517a extends a {

            @NotNull
            public static final C0517a a = new C0517a();

            public C0517a() {
                super(null);
            }

            @Override // com.oplus.aiunit.vision.dgl.a
            @NotNull
            public String a(@NotNull String packKey, @NotNull RootNameLocaleTable table) {
                Intrinsics.checkNotNullParameter(packKey, "packKey");
                Intrinsics.checkNotNullParameter(table, "table");
                return table.e(packKey);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/dgl$a$b;", "Lcom/oplus/aiunit/vision/dgl$a;", "Lcom/oplus/aiunit/vision/ppl;", "entry", "<init>", "(Lcom/oplus/aiunit/vision/ppl;)V", "", "packKey", "Lcom/oplus/aiunit/vision/p5h;", "table", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/p5h;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/ppl;", "getEntry", "()Lcom/oplus/aiunit/vision/ppl;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.dgl$a$b, reason: from toString */
        public static final /* data */ class Widget extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final StringPoolExportEntry entry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Widget(@NotNull StringPoolExportEntry entry) {
                super(null);
                Intrinsics.checkNotNullParameter(entry, "entry");
                this.entry = entry;
            }

            @Override // com.oplus.aiunit.vision.dgl.a
            @NotNull
            public String a(@NotNull String packKey, @NotNull RootNameLocaleTable table) {
                Intrinsics.checkNotNullParameter(packKey, "packKey");
                Intrinsics.checkNotNullParameter(table, "table");
                WidgetLocaleColumn widgetLocaleColumn = table.d().get(packKey);
                return widgetLocaleColumn == null ? "" : this.entry.g(widgetLocaleColumn);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Widget) && Intrinsics.areEqual(this.entry, ((Widget) other).entry);
            }

            public int hashCode() {
                return this.entry.hashCode();
            }

            @NotNull
            public String toString() {
                return "Widget(entry=" + this.entry + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract String a(@NotNull String packKey, @NotNull RootNameLocaleTable table);

        public a() {
        }
    }

    public final List<a> a(List<StringPoolExportEntry> widgetEntries, RootNameLocaleTable rootNameTable) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (StringPoolExportEntry stringPoolExportEntry : widgetEntries) {
            if (stringPoolExportEntry.f()) {
                if (rootNameTable.b()) {
                    arrayList.add(a.C0517a.a);
                }
                z = true;
            } else {
                arrayList.add(new a.Widget(stringPoolExportEntry));
            }
        }
        if (!rootNameTable.b() || z) {
            return arrayList;
        }
        if (!widgetEntries.isEmpty()) {
            throw new IllegalStateException("RootNameLocaleTable has root texts but StringPool root slot was not reserved");
        }
        arrayList.add(a.C0517a.a);
        return arrayList;
    }

    @NotNull
    public final Map<String, byte[]> b(@NotNull List<StringPoolExportEntry> widgetEntries, @NotNull RootNameLocaleTable rootNameTable) {
        Intrinsics.checkNotNullParameter(widgetEntries, "widgetEntries");
        Intrinsics.checkNotNullParameter(rootNameTable, "rootNameTable");
        List<StrBinLanguageSpec> listC = rootNameTable.c();
        if (listC.isEmpty()) {
            return MapsKt.emptyMap();
        }
        List<a> listA = a(widgetEntries, rootNameTable);
        if (listA.isEmpty()) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StrBinLanguageSpec strBinLanguageSpec : listC) {
            List<a> list = listA;
            ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((a) it.next()).a(strBinLanguageSpec.getPackKey(), rootNameTable));
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!StringsKt.isBlank((String) it2.next())) {
                        ysa ysaVar = ysa.a;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                        for (String str : arrayList) {
                            if (StringsKt.isBlank(str)) {
                                str = " ";
                            }
                            arrayList2.add(str);
                        }
                        linkedHashMap.put(strBinLanguageSpec.getPackKey(), new wjb(305419896, strBinLanguageSpec.getLanguageId(), listA.size(), ysaVar.a(arrayList2)).a());
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, byte[]> c(@NotNull npl stringPool, @NotNull RootNameLocaleTable rootNameTable, @NotNull EncodingMode encodingMode) {
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        Intrinsics.checkNotNullParameter(rootNameTable, "rootNameTable");
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        return b(stringPool.d(encodingMode), rootNameTable);
    }

    @NotNull
    public final List<RelativeBinFile> d(@NotNull npl stringPool, @NotNull RootNameLocaleTable rootNameTable, @NotNull String tempDir, boolean includeAod) {
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        Intrinsics.checkNotNullParameter(rootNameTable, "rootNameTable");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        ArrayList arrayList = new ArrayList();
        for (EncodingMode encodingMode : includeAod ? CollectionsKt.listOf((Object[]) new EncodingMode[]{EncodingMode.NORMAL, EncodingMode.AOD}) : CollectionsKt.listOf(EncodingMode.NORMAL)) {
            Map<String, byte[]> mapC = c(stringPool, rootNameTable, encodingMode);
            if (!mapC.isEmpty()) {
                String str = encodingMode == EncodingMode.AOD ? "bin/aod" : "bin";
                for (Map.Entry<String, byte[]> entry : mapC.entrySet()) {
                    String key = entry.getKey();
                    byte[] value = entry.getValue();
                    String str2 = str + "/font_" + key + ".bin";
                    String str3 = StringsKt.trimEnd(tempDir, '/', AbstractJsonLexerKt.STRING_ESC) + "/" + str2;
                    PlatformFileIO_androidKt.e(str3);
                    PlatformFileIO_androidKt.j(str3, value);
                    arrayList.add(new RelativeBinFile(str2, str3));
                }
            }
        }
        return arrayList;
    }
}
