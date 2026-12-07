package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/o74;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "fullClassNames", "", "c", "(Landroid/content/Context;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/pm/PackageManager;", "pm", "Landroid/content/ComponentName;", "componentName", "d", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)V", "b", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nControlComponentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ControlComponentUtils.kt\ncom/heytap/health/base/app/ControlComponentUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1563#2:53\n1634#2,3:54\n1869#2,2:57\n1563#2:59\n1634#2,3:60\n1869#2,2:63\n*S KotlinDebug\n*F\n+ 1 ControlComponentUtils.kt\ncom/heytap/health/base/app/ControlComponentUtils\n*L\n35#1:53\n35#1:54,3\n35#1:57,2\n45#1:59\n45#1:60,3\n45#1:63,2\n*E\n"})
/* loaded from: classes8.dex */
public final class o74 {

    @NotNull
    public static final o74 a = new o74();

    public final void a(@NotNull Context context, @NotNull List<String> fullClassNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fullClassNames, "fullClassNames");
        PackageManager packageManager = context.getPackageManager();
        List<String> list = fullClassNames;
        ArrayList<ComponentName> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComponentName(context, (String) it.next()));
        }
        for (ComponentName componentName : arrayList) {
            if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                o74 o74Var = a;
                Intrinsics.checkNotNull(packageManager);
                o74Var.b(packageManager, componentName);
                f2b.o("ControlComponentUtils", "disableComponent: " + componentName);
            }
        }
    }

    public final void b(PackageManager pm, ComponentName componentName) {
        pm.setComponentEnabledSetting(componentName, 2, 1);
    }

    public final void c(@NotNull Context context, @NotNull List<String> fullClassNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fullClassNames, "fullClassNames");
        PackageManager packageManager = context.getPackageManager();
        List<String> list = fullClassNames;
        ArrayList<ComponentName> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComponentName(context, (String) it.next()));
        }
        for (ComponentName componentName : arrayList) {
            if (packageManager.getComponentEnabledSetting(componentName) != 1) {
                o74 o74Var = a;
                Intrinsics.checkNotNull(packageManager);
                o74Var.d(packageManager, componentName);
                f2b.o("ControlComponentUtils", "enableComponent: " + componentName + " ");
            }
        }
    }

    public final void d(PackageManager pm, ComponentName componentName) {
        pm.setComponentEnabledSetting(componentName, 1, 1);
    }
}
