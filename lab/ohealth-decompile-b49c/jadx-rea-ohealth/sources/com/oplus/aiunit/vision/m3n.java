package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ/\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\tJ1\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/m3n;", "", "<init>", "()V", "", "videoUri", "templateTempDirPath", "packRoot", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "j", "templateRootDirPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "d", "c", "path", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "fileName", "k", "g", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoPackPathResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackPathResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackPathResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1#2:195\n3829#3:196\n4344#3,2:197\n1999#4,14:199\n1563#4:213\n1634#4,3:214\n774#4:217\n865#4,2:218\n1563#4:220\n1634#4,3:221\n774#4:224\n865#4,2:225\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackPathResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackPathResolver\n*L\n74#1:196\n74#1:197,2\n75#1:199,14\n120#1:213\n120#1:214,3\n120#1:217\n120#1:218,2\n153#1:220\n153#1:221,3\n153#1:224\n153#1:225,2\n*E\n"})
/* loaded from: classes2.dex */
public final class m3n {

    @NotNull
    public static final m3n a = new m3n();

    public static /* synthetic */ String e(m3n m3nVar, TemplateImageItem templateImageItem, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return m3nVar.d(templateImageItem, str, str2);
    }

    public static /* synthetic */ String h(m3n m3nVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return m3nVar.g(str, str2, str3);
    }

    public final boolean a(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String name = new File(path).getName();
        Intrinsics.checkNotNull(name);
        return StringsKt.startsWith$default(name, "save_fg_", false, 2, (Object) null) || StringsKt.startsWith$default(name, "save_bg_", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) path, (CharSequence) "slot_export", false, 2, (Object) null) || (StringsKt.endsWith(name, ".webp", true) && StringsKt.contains$default((CharSequence) path, (CharSequence) "portrait", false, 2, (Object) null));
    }

    public final boolean b(String str) {
        File file = new File(str);
        return file.exists() && file.isFile() && file.length() > 0;
    }

    @Nullable
    public final String c(@NotNull TemplateImageItem item, @Nullable String packRoot, @Nullable String templateRootDirPath) {
        String sourceUri;
        String sourceUri2;
        Intrinsics.checkNotNullParameter(item, "item");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String userImagePath = item.getUserImagePath();
        if (userImagePath != null) {
            if (a.a(userImagePath)) {
                userImagePath = null;
            }
            if (userImagePath != null) {
                listCreateListBuilder.add(userImagePath);
            }
        }
        if (item.getUserImageReplaced() && (sourceUri2 = item.getSourceUri()) != null) {
            if (StringsKt.isBlank(sourceUri2) || a.a(sourceUri2)) {
                sourceUri2 = null;
            }
            if (sourceUri2 != null) {
                listCreateListBuilder.add(sourceUri2);
            }
        }
        String presetImagePath = item.getPresetImagePath();
        if (presetImagePath != null) {
            if (a.a(presetImagePath)) {
                presetImagePath = null;
            }
            if (presetImagePath != null) {
                listCreateListBuilder.add(presetImagePath);
            }
        }
        if (!item.getUserImageReplaced() && (sourceUri = item.getSourceUri()) != null) {
            if (StringsKt.isBlank(sourceUri) || a.a(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                listCreateListBuilder.add(sourceUri);
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listBuild, 10));
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        for (String str : arrayList2) {
            String strG = StringsKt.startsWith$default(str, "content://", false, 2, (Object) null) ? null : a.g(str, packRoot, templateRootDirPath);
            if (strG != null) {
                return strG;
            }
        }
        return null;
    }

    @Nullable
    public final String d(@NotNull TemplateImageItem item, @Nullable String packRoot, @Nullable String templateRootDirPath) {
        Intrinsics.checkNotNullParameter(item, "item");
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{item.getUserImagePath(), item.getPresetImagePath(), item.getSourceUri(), item.getBgPath(), item.getFgPath()});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
        Iterator it = listListOfNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String strG = a.g((String) it2.next(), packRoot, templateRootDirPath);
            if (strG != null) {
                return strG;
            }
        }
        return null;
    }

    @Nullable
    public final String f(@NotNull TemplateImageItem item) {
        String videoFusedUri;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getDofEnabled() && (videoFusedUri = item.getVideoFusedUri()) != null) {
            if (StringsKt.isBlank(videoFusedUri)) {
                videoFusedUri = null;
            }
            if (videoFusedUri != null) {
                File file = new File(videoFusedUri);
                if (k3n.a.a(videoFusedUri)) {
                    return file.getAbsolutePath();
                }
                hnp.g("TemplateVideoPackPathResolver", "resolvePortraitSplitPath invalid fused path=" + videoFusedUri + " len=" + file.length());
            }
        }
        return null;
    }

    public final String g(String path, String packRoot, String templateRootDirPath) {
        String absolutePath;
        String absolutePath2;
        File file = new File(path);
        if (file.isAbsolute() && file.exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        if (packRoot != null) {
            if (StringsKt.isBlank(packRoot)) {
                packRoot = null;
            }
            if (packRoot != null) {
                File file2 = new File(packRoot, path);
                if (!file2.exists() || !file2.isFile()) {
                    file2 = null;
                }
                if (file2 != null && (absolutePath2 = file2.getAbsolutePath()) != null) {
                    return absolutePath2;
                }
            }
        }
        if (templateRootDirPath != null) {
            if (StringsKt.isBlank(templateRootDirPath)) {
                templateRootDirPath = null;
            }
            if (templateRootDirPath != null) {
                File file3 = new File(templateRootDirPath, path);
                if (!file3.exists() || !file3.isFile()) {
                    file3 = null;
                }
                if (file3 != null && (absolutePath = file3.getAbsolutePath()) != null) {
                    return absolutePath;
                }
            }
        }
        if (!file.exists() || !file.isFile()) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public final String i(@NotNull TemplateImageItem item, @Nullable String packRoot, @Nullable String templateRootDirPath) {
        Intrinsics.checkNotNullParameter(item, "item");
        String bgShadeMask = item.getBgShadeMask();
        if (bgShadeMask != null) {
            if (StringsKt.isBlank(bgShadeMask)) {
                bgShadeMask = null;
            }
            if (bgShadeMask != null) {
                return g(bgShadeMask, packRoot, templateRootDirPath);
            }
        }
        return null;
    }

    @Nullable
    public final String j(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String bgPath = item.getBgPath();
        if (bgPath != null) {
            String str = !StringsKt.isBlank(bgPath) ? bgPath : null;
            if (str != null) {
                return h(a, str, null, null, 6, null);
            }
        }
        return null;
    }

    public final String k(String fileName, String templateTempDirPath, String packRoot) {
        File file;
        String absolutePath;
        Object next;
        if (fileName != null) {
            if (StringsKt.isBlank(fileName)) {
                fileName = null;
            }
            if (fileName != null) {
                if (templateTempDirPath != null) {
                    String str = !StringsKt.isBlank(templateTempDirPath) ? templateTempDirPath : null;
                    if (str != null) {
                        String absolutePath2 = new File(str, fileName).getAbsolutePath();
                        m3n m3nVar = a;
                        Intrinsics.checkNotNull(absolutePath2);
                        if (!m3nVar.b(absolutePath2)) {
                            absolutePath2 = null;
                        }
                        if (absolutePath2 != null) {
                            return absolutePath2;
                        }
                    }
                }
                if (packRoot != null) {
                    if (StringsKt.isBlank(packRoot)) {
                        packRoot = null;
                    }
                    if (packRoot != null) {
                        String absolutePath3 = new File(packRoot, "images/" + fileName).getAbsolutePath();
                        m3n m3nVar2 = a;
                        Intrinsics.checkNotNull(absolutePath3);
                        if (!m3nVar2.b(absolutePath3)) {
                            absolutePath3 = null;
                        }
                        if (absolutePath3 != null) {
                            return absolutePath3;
                        }
                    }
                }
            }
        }
        if (templateTempDirPath != null) {
            if (StringsKt.isBlank(templateTempDirPath)) {
                templateTempDirPath = null;
            }
            if (templateTempDirPath != null) {
                File[] fileArrListFiles = new File(templateTempDirPath).listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.startsWith$default(name, "template_trim_", false, 2, (Object) null)) {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                if (StringsKt.endsWith$default(name2, ".mp4", false, 2, (Object) null)) {
                                    arrayList.add(file2);
                                }
                            }
                        }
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
                    } else {
                        next = null;
                    }
                    file = (File) next;
                } else {
                    file = null;
                }
                if (file != null && (absolutePath = file.getAbsolutePath()) != null && a.b(absolutePath)) {
                    return absolutePath;
                }
            }
        }
        return null;
    }

    @Nullable
    public final String l(@Nullable String videoUri, @Nullable String templateTempDirPath, @Nullable String packRoot) {
        if (videoUri != null && !StringsKt.isBlank(videoUri)) {
            Uri uri = Uri.parse(videoUri);
            if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                String path = uri.getPath();
                if (path != null) {
                    if (StringsKt.isBlank(path)) {
                        path = null;
                    }
                    if (path != null) {
                        String absolutePath = new File(path).getAbsolutePath();
                        m3n m3nVar = a;
                        Intrinsics.checkNotNull(absolutePath);
                        str = m3nVar.b(absolutePath) ? absolutePath : null;
                        return str == null ? k(new File(path).getName(), templateTempDirPath, packRoot) : str;
                    }
                }
                return k(null, templateTempDirPath, packRoot);
            }
            String scheme = uri.getScheme();
            if (scheme != null && !StringsKt.isBlank(scheme)) {
                return k(null, templateTempDirPath, packRoot);
            }
            File file = new File(videoUri);
            String absolutePath2 = file.getAbsolutePath();
            m3n m3nVar2 = a;
            Intrinsics.checkNotNull(absolutePath2);
            str = m3nVar2.b(absolutePath2) ? absolutePath2 : null;
            if (str == null) {
                return k(file.getName(), templateTempDirPath, packRoot);
            }
        }
        return str;
    }
}
