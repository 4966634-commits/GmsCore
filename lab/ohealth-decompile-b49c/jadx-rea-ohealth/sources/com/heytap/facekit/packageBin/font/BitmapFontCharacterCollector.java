package com.heytap.facekit.packageBin.font;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.StringPoolExportEntry;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/facekit/packageBin/font/BitmapFontCharacterCollector;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/ppl;", "entries", "", "fontId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapFontCharacterCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapFontCharacterCollector.kt\ncom/heytap/facekit/packageBin/font/BitmapFontCharacterCollector\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,43:1\n1295#2:44\n1296#2:47\n1174#3,2:45\n*S KotlinDebug\n*F\n+ 1 BitmapFontCharacterCollector.kt\ncom/heytap/facekit/packageBin/font/BitmapFontCharacterCollector\n*L\n28#1:44\n28#1:47\n29#1:45,2\n*E\n"})
/* loaded from: classes8.dex */
public final class BitmapFontCharacterCollector {

    @NotNull
    public static final BitmapFontCharacterCollector a = new BitmapFontCharacterCollector();

    @NotNull
    public final List<Integer> a(@NotNull List<StringPoolExportEntry> entries, @NotNull final String fontId) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(fontId, "fontId");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : SequencesKt.flatMapIterable(SequencesKt.filter(CollectionsKt.asSequence(entries), new Function1<StringPoolExportEntry, Boolean>() { // from class: com.heytap.facekit.packageBin.font.BitmapFontCharacterCollector$collect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull StringPoolExportEntry it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.getFont(), fontId));
            }
        }), new Function1<StringPoolExportEntry, List<? extends String>>() { // from class: com.heytap.facekit.packageBin.font.BitmapFontCharacterCollector$collect$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<String> invoke(@NotNull StringPoolExportEntry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                return CollectionsKt.listOf((Object[]) new String[]{entry.getCn(), entry.getEn(), entry.getHk(), entry.getTw()});
            }
        })) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (' ' <= cCharAt && cCharAt < 65535) {
                    linkedHashSet.add(Integer.valueOf(cCharAt));
                }
            }
        }
        return CollectionsKt.sorted(linkedHashSet);
    }
}
