package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/jvm;", "", "<init>", "()V", "", "packagedRootDir", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "editableWorkspaceRoot", "d", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "item", "e", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "", "slotIndex", "Ljava/io/File;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;)Ljava/io/File;", "path", "", "b", "(Ljava/lang/String;)Z", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Ljava/io/File;", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "source", TypedValues.AttributesType.S_TARGET, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Ljava/io/File;)Z", "c", "(Ljava/io/File;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateMultiReEditAssetStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateMultiReEditAssetStore.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateMultiReEditAssetStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1573#2:183\n1604#2,3:184\n1607#2:188\n774#2:189\n865#2,2:190\n827#2:192\n855#2,2:193\n1617#2,9:195\n1869#2:204\n1870#2:206\n1626#2:207\n774#2:208\n865#2,2:209\n1563#2:211\n1634#2,3:212\n774#2:215\n865#2,2:216\n1869#2,2:218\n1#3:187\n1#3:205\n*S KotlinDebug\n*F\n+ 1 TemplateMultiReEditAssetStore.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateMultiReEditAssetStore\n*L\n28#1:183\n28#1:184,3\n28#1:188\n103#1:189\n103#1:190,2\n104#1:192\n104#1:193,2\n105#1:195,9\n105#1:204\n105#1:206\n105#1:207\n126#1:208\n126#1:209,2\n127#1:211\n127#1:212,3\n128#1:215\n128#1:216,2\n130#1:218,2\n105#1:205\n*E\n"})
/* loaded from: classes2.dex */
public final class jvm {

    @NotNull
    public static final jvm a = new jvm();

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(File source, File target) {
        Object objM4889constructorimpl;
        File file;
        Throwable th;
        Object objM4889constructorimpl2;
        Throwable thM4892exceptionOrNullimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(Intrinsics.areEqual(source.getCanonicalPath(), target.getCanonicalPath())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        if (((Boolean) objM4889constructorimpl).booleanValue()) {
            return c(target);
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(target.getParentFile(), target.getName() + ".tmp");
        try {
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable th3) {
                    th = th3;
                    file = source;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    Boolean bool2 = (Boolean) objM4889constructorimpl2;
                    bool2.getClass();
                    if (file2.exists()) {
                    }
                    return bool2.booleanValue();
                }
            }
            file = source;
        } catch (Throwable th4) {
            th = th4;
            file = source;
        }
        try {
            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
            boolean z = false;
            if (c(file2) && ((!target.exists() || target.delete()) && file2.renameTo(target) && c(target))) {
                z = true;
            }
            objM4889constructorimpl2 = Result.m4889constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th5) {
            th = th5;
            th = th;
            Result.Companion companion32 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl != null) {
            }
            Boolean bool22 = (Boolean) objM4889constructorimpl2;
            bool22.getClass();
            if (file2.exists()) {
            }
            return bool22.booleanValue();
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateMultiReEditAssetStore", "copyToTargetSafely failed source=" + file.getAbsolutePath() + " target=" + target.getAbsolutePath() + " " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl2 = Boolean.FALSE;
        }
        Boolean bool222 = (Boolean) objM4889constructorimpl2;
        bool222.getClass();
        if (file2.exists()) {
            file2.delete();
        }
        return bool222.booleanValue();
    }

    public final boolean b(String path) {
        String name = new File(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "bg_0.png") || Intrinsics.areEqual(lowerCase, "bg_0.jpg") || Intrinsics.areEqual(lowerCase, "fg_0.png") || Intrinsics.areEqual(lowerCase, "fg_kit_0.png");
    }

    public final boolean c(File file) {
        Object objM4889constructorimpl;
        if (file.isFile() && file.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file.getAbsolutePath()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            if (objM4889constructorimpl != null) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<TemplateImageItem> d(@Nullable String packagedRootDir, @NotNull List<TemplateImageItem> items, @Nullable String editableWorkspaceRoot) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (packagedRootDir == null || StringsKt.isBlank(packagedRootDir) || items.isEmpty()) {
            return items;
        }
        q1n.a.k(packagedRootDir);
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItemCopy$default = (TemplateImageItem) obj;
            if (templateImageItemCopy$default.getBehindTime() && !templateImageItemCopy$default.getLocked() && !templateImageItemCopy$default.isVideoSlot()) {
                dom domVar = dom.a;
                q1n q1nVar = q1n.a;
                String widgetId = templateImageItemCopy$default.getWidgetId();
                if (widgetId == null) {
                    widgetId = "idx" + i;
                }
                domVar.b(templateImageItemCopy$default, q1nVar.n(widgetId));
                String widgetId2 = templateImageItemCopy$default.getWidgetId();
                if (widgetId2 == null) {
                    continue;
                } else {
                    if (StringsKt.isBlank(widgetId2)) {
                        widgetId2 = null;
                    }
                    if (widgetId2 != null) {
                        jvm jvmVar = a;
                        File fileG = jvmVar.g(templateImageItemCopy$default, i, packagedRootDir, editableWorkspaceRoot);
                        if (fileG == null) {
                            throw new IllegalStateException("missing image source for re-edit widgetId=" + widgetId2);
                        }
                        domVar.a(fileG, q1nVar.n(widgetId2));
                        File fileM = q1nVar.m(packagedRootDir, widgetId2);
                        if (!jvmVar.a(fileG, fileM)) {
                            throw new IllegalStateException("re-edit image copy failed widgetId=" + widgetId2 + " source=" + fileG.getAbsolutePath());
                        }
                        hnp.d("TemplateMultiReEditAssetStore", "persistForRecord widgetId=" + widgetId2 + " -> " + fileM.getAbsolutePath());
                        String strI = nvm.a.I(fileM.getAbsolutePath(), packagedRootDir);
                        if (strI == null) {
                            strI = q1nVar.n(widgetId2);
                        }
                        String str = strI;
                        templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, str, str, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -1, 3, null);
                    } else {
                        continue;
                    }
                }
            }
            arrayList.add(templateImageItemCopy$default);
            i = i2;
        }
        return arrayList;
    }

    @Nullable
    public final String e(@Nullable String packagedRootDir, @NotNull TemplateImageItem item) {
        String widgetId;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.isVideoSlot() && (widgetId = item.getWidgetId()) != null) {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId != null && packagedRootDir != null) {
                if (StringsKt.isBlank(packagedRootDir)) {
                    packagedRootDir = null;
                }
                if (packagedRootDir != null) {
                    File fileM = q1n.a.m(packagedRootDir, widgetId);
                    if (!a.c(fileM)) {
                        fileM = null;
                    }
                    if (fileM != null) {
                        return fileM.getAbsolutePath();
                    }
                }
            }
        }
        return null;
    }

    public final File f(String path, String packagedRootDir) {
        File file = new File(path);
        if (c(file)) {
            return file;
        }
        String strO = pym.a.o(path, packagedRootDir);
        if (strO == null) {
            return null;
        }
        File file2 = new File(strO);
        if (a.c(file2)) {
            return file2;
        }
        return null;
    }

    public final File g(TemplateImageItem item, int slotIndex, String packagedRootDir, String editableWorkspaceRoot) {
        File fileF;
        String strL = stm.a.l(item);
        if (strL != null && !StringsKt.isBlank(strL) && !b(strL) && (fileF = f(strL, packagedRootDir)) != null) {
            return fileF;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(item.isVideoType() ? CollectionsKt.listOf((Object[]) new String[]{item.getFgPath(), item.getBgPath()}) : CollectionsKt.listOf((Object[]) new String[]{item.getFgPath(), item.getBgPath(), item.getSourceUri(), item.getUserImagePath()}));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!a.b((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            File fileF2 = a.f((String) it.next(), packagedRootDir);
            if (fileF2 != null) {
                arrayList3.add(fileF2);
            }
        }
        File file = (File) CollectionsKt.firstOrNull((List) arrayList3);
        return file != null ? file : h(item, slotIndex, editableWorkspaceRoot);
    }

    public final File h(TemplateImageItem item, int slotIndex, String editableWorkspaceRoot) {
        if (editableWorkspaceRoot != null && !StringsKt.isBlank(editableWorkspaceRoot)) {
            String strC = q1n.a.C(item, slotIndex);
            List listFilterNotNull = CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) new String[]{item.getFgPath(), item.getBgPath()}));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new File(StringsKt.replace$default((String) it.next(), AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)).getName());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                String str = (String) obj2;
                Intrinsics.checkNotNull(str);
                if (!StringsKt.isBlank(str) && !a.b(str)) {
                    arrayList3.add(obj2);
                }
            }
            for (String str2 : CollectionsKt.distinct(arrayList3)) {
                q1n q1nVar = q1n.a;
                Intrinsics.checkNotNull(str2);
                File fileD = q1nVar.D(editableWorkspaceRoot, strC, str2, Integer.valueOf(slotIndex));
                if (fileD != null) {
                    if (!a.c(fileD)) {
                        fileD = null;
                    }
                    if (fileD != null) {
                        hnp.d("TemplateMultiReEditAssetStore", "resolvePersistSource temp fallback slot=" + slotIndex + " widgetId=" + item.getWidgetId() + " path=" + fileD.getAbsolutePath());
                        return fileD;
                    }
                }
            }
        }
        return null;
    }
}
