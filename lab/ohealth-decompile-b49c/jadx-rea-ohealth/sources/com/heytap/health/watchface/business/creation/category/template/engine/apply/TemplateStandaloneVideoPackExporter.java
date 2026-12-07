package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateStandaloneVideoPackExporter;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "videoFile", "outputVideoRoot", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "b", "(Landroid/content/Context;Ljava/io/File;Ljava/io/File;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dir", "", "c", "(Ljava/io/File;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateStandaloneVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStandaloneVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateStandaloneVideoPackExporter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n3829#2:133\n4344#2,2:134\n1056#3:136\n*S KotlinDebug\n*F\n+ 1 TemplateStandaloneVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateStandaloneVideoPackExporter\n*L\n127#1:133\n127#1:134,2\n128#1:136\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateStandaloneVideoPackExporter {

    @NotNull
    public static final TemplateStandaloneVideoPackExporter a = new TemplateStandaloneVideoPackExporter();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateStandaloneVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateStandaloneVideoPackExporter\n*L\n1#1,328:1\n128#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Nullable
    public final Object b(@NotNull Context context, @NotNull File file, @NotNull File file2, int i, int i2, @NotNull Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2(file, file2, i, i2, context, null), continuation);
    }

    public final List<File> c(File dir) {
        if (!dir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = dir.listFiles();
        List<File> listSortedWith = null;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "frame_", false, 2, (Object) null)) {
                        arrayList.add(file);
                    }
                }
            }
            listSortedWith = CollectionsKt.sortedWith(arrayList, new a());
        }
        return listSortedWith == null ? CollectionsKt.emptyList() : listSortedWith;
    }
}
