package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData;
import com.heytap.health.watch.watchface.business.flexible.bean.TimeStyleDesc;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b%\u0010\u001eJ\u001d\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u000f¢\u0006\u0004\b3\u00104J\u001d\u00107\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005¢\u0006\u0004\b9\u00108J\u0015\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005¢\u0006\u0004\b;\u0010\u001cJ\u0015\u0010=\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005¢\u0006\u0004\b=\u0010\u001cJ\u0017\u0010>\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/oplus/aiunit/vision/sz3;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", "resDirPath", "fileName", "Ljava/lang/Class;", "clazz", "", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;", "k", "(Lcom/oplus/aiunit/vision/ufl;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/vpp;", "n", "packageName", "", TtmlNode.TAG_P, "(Ljava/lang/String;)Z", "r", "q", CmcdData.STREAMING_FORMAT_SS, "e", "(Ljava/lang/String;)Ljava/lang/String;", "c", "()Ljava/lang/String;", "basePkgName", "", "num", "j", "(Ljava/lang/String;J)Ljava/lang/String;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "deviceFlag", "Lcom/oplus/aiunit/vision/dc4;", "record", "", "t", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/dc4;)V", "", "providerId", "providerMode", "o", "(Lcom/oplus/aiunit/vision/ufl;II)Ljava/lang/String;", "timeStyleIndex", "timeStyleDesc", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/ufl;ILcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;)Ljava/lang/String;", "baseCachePath", "flexiblePackageName", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "editPreviewPath", CmcdData.STREAMING_FORMAT_HLS, "normalPreviewPath", "f", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraintResHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintResHelper.kt\ncom/heytap/health/watch/watchface/business/flexible/manager/ConstraintResHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,238:1\n1869#2,2:239\n1869#2,2:244\n3829#3:241\n4344#3,2:242\n*S KotlinDebug\n*F\n+ 1 ConstraintResHelper.kt\ncom/heytap/health/watch/watchface/business/flexible/manager/ConstraintResHelper\n*L\n157#1:239,2\n162#1:244,2\n161#1:241\n161#1:242,2\n*E\n"})
/* loaded from: classes2.dex */
public final class sz3 {

    @NotNull
    public static final sz3 a = new sz3();

    @Nullable
    public final String a() {
        return b("com.heytap.wearable.enginewf.creation.album");
    }

    @Nullable
    public final String b(@NotNull String basePkgName) {
        Intrinsics.checkNotNullParameter(basePkgName, "basePkgName");
        if (basePkgName.length() != 0) {
            return j(basePkgName, System.currentTimeMillis());
        }
        hnp.g("ConstraintConfigHelper", "wf basePkgName must not empty");
        return "com.heytap.wearable.enginewf.creation.album";
    }

    @NotNull
    public final String c() {
        return "com.heytap.wearable.enginewf.creation.template_" + System.currentTimeMillis();
    }

    @NotNull
    public final <T> List<T> d(@NotNull String resDirPath, @NotNull String fileName, @NotNull Class<T> clazz) throws Throwable {
        Intrinsics.checkNotNullParameter(resDirPath, "resDirPath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String strQ = hp7.q(new File(resDirPath, fileName));
        vzg vzgVar = vzg.a;
        Intrinsics.checkNotNull(strQ);
        return vzgVar.b(strQ, clazz);
    }

    @NotNull
    public final String e(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.album", false, 2, (Object) null)) {
            String string = jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_flexible_watch_face);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (!StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.template", false, 2, (Object) null)) {
            return "";
        }
        String string2 = jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_template_wf_name);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @NotNull
    public final String f(@NotNull String normalPreviewPath) {
        Intrinsics.checkNotNullParameter(normalPreviewPath, "normalPreviewPath");
        File file = new File(normalPreviewPath);
        String parent = file.getParent();
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return parent + "/" + StringsKt.replace$default(name, "preview", "edit", false, 4, (Object) null);
    }

    @NotNull
    public final String g(@NotNull String baseCachePath, @NotNull String flexiblePackageName) {
        Intrinsics.checkNotNullParameter(baseCachePath, "baseCachePath");
        Intrinsics.checkNotNullParameter(flexiblePackageName, "flexiblePackageName");
        return baseCachePath + "/" + flexiblePackageName + "_" + System.currentTimeMillis() + "_edit.png";
    }

    @NotNull
    public final String h(@NotNull String editPreviewPath) {
        Intrinsics.checkNotNullParameter(editPreviewPath, "editPreviewPath");
        File file = new File(editPreviewPath);
        String parent = file.getParent();
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return parent + "/" + StringsKt.replace$default(name, "edit", "preview", false, 4, (Object) null);
    }

    @NotNull
    public final String i(@NotNull String baseCachePath, @NotNull String flexiblePackageName) {
        Intrinsics.checkNotNullParameter(baseCachePath, "baseCachePath");
        Intrinsics.checkNotNullParameter(flexiblePackageName, "flexiblePackageName");
        return baseCachePath + "/" + flexiblePackageName + "_" + System.currentTimeMillis() + "_preview.png";
    }

    @NotNull
    public final String j(@NotNull String basePkgName, long num) {
        Intrinsics.checkNotNullParameter(basePkgName, "basePkgName");
        return basePkgName + "_" + num;
    }

    @NotNull
    public final List<TimeStyleDesc> k(@NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        String strR = storeHelper.r();
        Intrinsics.checkNotNullExpressionValue(strR, "getFlexibleTemplateResDirPath(...)");
        return d(strR, "template_desc.json", TimeStyleDesc.class);
    }

    @NotNull
    public final String l(@NotNull ufl storeHelper, int timeStyleIndex, @NotNull TimeStyleDesc timeStyleDesc) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        Intrinsics.checkNotNullParameter(timeStyleDesc, "timeStyleDesc");
        return storeHelper.r() + "/" + timeStyleIndex + "/" + m(timeStyleDesc) + "/";
    }

    public final String m(TimeStyleDesc timeStyleDesc) {
        return timeStyleDesc.getType() == 0 ? timeStyleDesc.getTimeStyleIndex() == 0 ? "up" : "down" : DBTableConstants.ECGRecordTable.HAND;
    }

    @NotNull
    public final List<WidgetSupportConfig> n(@NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        String strS = storeHelper.s();
        Intrinsics.checkNotNullExpressionValue(strS, "getFlexibleWidgetResDirPath(...)");
        return d(strS, "widget_desc_config.json", WidgetSupportConfig.class);
    }

    @NotNull
    public final String o(@NotNull ufl storeHelper, int providerId, int providerMode) {
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        String strS = storeHelper.s();
        String str = File.separator;
        return strS + str + providerId + str + providerId + "_" + providerMode + "_color.png";
    }

    public final boolean p(@Nullable String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        Intrinsics.checkNotNull(packageName);
        return StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.album", false, 2, (Object) null);
    }

    public final boolean q(@Nullable String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        return p(packageName) || r(packageName) || s(packageName);
    }

    public final boolean r(@Nullable String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        Intrinsics.checkNotNull(packageName);
        return StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.livephoto", false, 2, (Object) null);
    }

    public final boolean s(@Nullable String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        Intrinsics.checkNotNull(packageName);
        return StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.template", false, 2, (Object) null);
    }

    public final void t(@NotNull String deviceFlag, @NotNull dc4 record) {
        Intrinsics.checkNotNullParameter(deviceFlag, "deviceFlag");
        Intrinsics.checkNotNullParameter(record, "record");
        hnp.a("ConstraintConfigHelper", "removeFlexibleWf " + record);
        Iterator<T> it = ((AlbumInfoExtraData) GsonUtil.a(record.i, AlbumInfoExtraData.class)).getAlbumPhotoBean().getAllResource().iterator();
        while (it.hasNext()) {
            lp7.j((String) it.next());
        }
        File[] fileArrListFiles = new File(new ufl(p6b.a(record.a)).n()).listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String packageName = record.k;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                if (StringsKt.startsWith$default(name, packageName, false, 2, (Object) null)) {
                    arrayList.add(file);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                lp7.j(((File) it2.next()).getAbsolutePath());
            }
        }
        eb4.a().p(record);
    }
}
