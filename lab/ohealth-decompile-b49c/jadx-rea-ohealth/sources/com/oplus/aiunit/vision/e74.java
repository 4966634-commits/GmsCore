package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/e74;", "", "<init>", "()V", "Ljava/io/File;", "file", "", "", "coords", "", "b", "(Ljava/io/File;Ljava/util/List;)V", "", "path", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContourMaskFileWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContourMaskFileWriter.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ContourMaskFileWriter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1878#2,3:40\n*S KotlinDebug\n*F\n+ 1 ContourMaskFileWriter.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ContourMaskFileWriter\n*L\n17#1:40,3\n*E\n"})
/* loaded from: classes2.dex */
public final class e74 {

    @NotNull
    public static final e74 a = new e74();

    public final boolean a(@Nullable String path) {
        if (path == null || StringsKt.isBlank(path) || !new File(path).isFile()) {
            return false;
        }
        return !d74.a.b(path).isEmpty();
    }

    public final void b(@NotNull File file, @NotNull List<? extends List<Integer>> coords) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(coords, "coords");
        if (coords.isEmpty()) {
            yr6.a.c("ContourMaskFileWriter", "writeMappedCoordinates empty coords path=" + file.getAbsolutePath());
            return;
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8), 8192);
        try {
            int i = 0;
            for (Object obj : coords) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list = (List) obj;
                if (list.size() >= 2) {
                    Writer writerAppend = bufferedWriter.append((CharSequence) String.valueOf(i)).append(AbstractJsonLexerKt.COMMA).append((CharSequence) String.valueOf(((Number) list.get(0)).intValue())).append(AbstractJsonLexerKt.COMMA).append((CharSequence) String.valueOf(((Number) list.get(1)).intValue()));
                    Intrinsics.checkNotNullExpressionValue(writerAppend, "append(...)");
                    writerAppend.append('\n');
                }
                i = i2;
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedWriter, null);
            yr6.a.d("ContourMaskFileWriter", "writeMappedCoordinates path=" + file.getAbsolutePath() + " count=" + coords.size());
        } finally {
        }
    }
}
