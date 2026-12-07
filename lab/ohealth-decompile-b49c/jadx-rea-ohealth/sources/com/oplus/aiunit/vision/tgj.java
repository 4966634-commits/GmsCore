package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/tgj;", "", "<init>", "()V", "Ljava/io/File;", "requested", "slotRoot", "", "widgetId", "b", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "slotKey", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Ljava/lang/String;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotDraftVideoSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotDraftVideoSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/SlotDraftVideoSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,44:1\n1#2:45\n295#3,2:46\n1999#3,14:51\n3829#4:48\n4344#4,2:49\n*S KotlinDebug\n*F\n+ 1 SlotDraftVideoSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/SlotDraftVideoSource\n*L\n27#1:46,2\n40#1:51,14\n35#1:48\n35#1:49,2\n*E\n"})
/* loaded from: classes2.dex */
public final class tgj {

    @NotNull
    public static final tgj a = new tgj();

    @NotNull
    public final List<File> a(@NotNull File slotRoot, @NotNull String slotKey) {
        Object next;
        Intrinsics.checkNotNullParameter(slotRoot, "slotRoot");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String strL = VideoEditDraftIo.a.l(slotKey);
        listCreateListBuilder.add(new File(new File(slotRoot, "edit"), strL));
        listCreateListBuilder.add(new File(slotRoot, strL));
        File[] fileArrListFiles = slotRoot.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            int length = fileArrListFiles.length;
            int i = 0;
            while (true) {
                next = null;
                if (i >= length) {
                    break;
                }
                File file = fileArrListFiles[i];
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "template_trim_", false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith(name2, ".mp4", true)) {
                            arrayList.add(file);
                        }
                    }
                }
                i++;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long jLastModified = ((File) next).lastModified();
                    do {
                        Object next2 = it.next();
                        long jLastModified2 = ((File) next2).lastModified();
                        if (jLastModified < jLastModified2) {
                            next = next2;
                            jLastModified = jLastModified2;
                        }
                    } while (it.hasNext());
                }
            }
            File file2 = (File) next;
            if (file2 != null) {
                listCreateListBuilder.add(file2);
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Nullable
    public final File b(@Nullable File requested, @NotNull File slotRoot, @Nullable String widgetId) {
        String name;
        File parentFile;
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(slotRoot, "slotRoot");
        Object obj = null;
        if (requested != null) {
            File file = (!requested.isFile() || requested.length() <= 0) ? null : requested;
            if (file != null) {
                return file;
            }
        }
        File file2 = new File(slotRoot, "edit");
        if (requested != null && (name = requested.getName()) != null) {
            if (StringsKt.isBlank(name)) {
                name = null;
            }
            if (name != null && (parentFile = requested.getParentFile()) != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(Intrinsics.areEqual(parentFile.getCanonicalFile(), file2.getCanonicalFile())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = bool;
                }
                if (((Boolean) objM4889constructorimpl).booleanValue()) {
                    File file3 = new File(slotRoot, name);
                    if (!file3.isFile() || file3.length() <= 0) {
                        file3 = null;
                    }
                    if (file3 != null) {
                        return file3;
                    }
                }
            }
        }
        if (widgetId == null) {
            return null;
        }
        if (StringsKt.isBlank(widgetId)) {
            widgetId = null;
        }
        if (widgetId == null) {
            return null;
        }
        Iterator<T> it = a(slotRoot, widgetId).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            File file4 = (File) next;
            if (file4.isFile() && file4.length() > 0) {
                obj = next;
                break;
            }
        }
        return (File) obj;
    }
}
