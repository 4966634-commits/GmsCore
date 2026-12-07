package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/a4e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "c", "(Landroid/content/Context;)Ljava/util/List;", "Landroid/content/pm/ResolveInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "appLists", "instant", "", "d", "(Ljava/util/List;Landroid/content/pm/ResolveInfo;)Z", "", "Ljava/util/Set;", "sPkgSets", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a4e {

    @NotNull
    public static final a4e a = new a4e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> sPkgSets = new LinkedHashSet();
    public static final int c = 8;

    public final List<ResolveInfo> a(Context context) {
        List<ResolveInfo> listB = b(context);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listB);
        Intent intent = new Intent();
        intent.setPackage("com.nearme.instant.platform");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (!listQueryIntentActivities.isEmpty()) {
            ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
            Intrinsics.checkNotNullExpressionValue(resolveInfo, "get(...)");
            if (!d(arrayList, resolveInfo)) {
                ResolveInfo resolveInfo2 = listQueryIntentActivities.get(0);
                Intrinsics.checkNotNullExpressionValue(resolveInfo2, "get(...)");
                arrayList.add(resolveInfo2);
            }
        }
        intent.setPackage("com.heytap.quicksearchbox");
        List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
        if (!listQueryIntentActivities2.isEmpty()) {
            ResolveInfo resolveInfo3 = listQueryIntentActivities2.get(0);
            Intrinsics.checkNotNullExpressionValue(resolveInfo3, "get(...)");
            if (!d(arrayList, resolveInfo3)) {
                ResolveInfo resolveInfo4 = listQueryIntentActivities2.get(0);
                Intrinsics.checkNotNullExpressionValue(resolveInfo4, "get(...)");
                arrayList.add(resolveInfo4);
            }
        }
        intent.setPackage("com.coloros.assistantscreen");
        List<ResolveInfo> listQueryIntentActivities3 = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities3, "queryIntentActivities(...)");
        if (!listQueryIntentActivities3.isEmpty()) {
            ResolveInfo resolveInfo5 = listQueryIntentActivities3.get(0);
            Intrinsics.checkNotNullExpressionValue(resolveInfo5, "get(...)");
            if (!d(arrayList, resolveInfo5)) {
                ResolveInfo resolveInfo6 = listQueryIntentActivities3.get(0);
                Intrinsics.checkNotNullExpressionValue(resolveInfo6, "get(...)");
                arrayList.add(resolveInfo6);
            }
        }
        intent.setPackage("com.coloros.ocrscanner");
        List<ResolveInfo> listQueryIntentActivities4 = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities4, "queryIntentActivities(...)");
        if (!listQueryIntentActivities4.isEmpty()) {
            ResolveInfo resolveInfo7 = listQueryIntentActivities4.get(0);
            Intrinsics.checkNotNullExpressionValue(resolveInfo7, "get(...)");
            if (!d(arrayList, resolveInfo7)) {
                ResolveInfo resolveInfo8 = listQueryIntentActivities4.get(0);
                Intrinsics.checkNotNullExpressionValue(resolveInfo8, "get(...)");
                arrayList.add(resolveInfo8);
            }
        }
        if (sh0.a.a(context)) {
            intent.setPackage("com.heytap.pictorial");
            List<ResolveInfo> listQueryIntentActivities5 = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities5, "queryIntentActivities(...)");
            if (!listQueryIntentActivities5.isEmpty()) {
                ResolveInfo resolveInfo9 = listQueryIntentActivities5.get(0);
                Intrinsics.checkNotNullExpressionValue(resolveInfo9, "get(...)");
                if (!d(arrayList, resolveInfo9)) {
                    ResolveInfo resolveInfo10 = listQueryIntentActivities5.get(0);
                    Intrinsics.checkNotNullExpressionValue(resolveInfo10, "get(...)");
                    arrayList.add(resolveInfo10);
                }
            }
        }
        return arrayList;
    }

    public final List<ResolveInfo> b(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        return listQueryIntentActivities;
    }

    @NotNull
    public final List<String> c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (sPkgSets.isEmpty()) {
            for (ResolveInfo resolveInfo : a(context)) {
                Set<String> set = sPkgSets;
                if (!set.contains(resolveInfo.activityInfo.packageName)) {
                    String packageName = resolveInfo.activityInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    set.add(packageName);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = sPkgSets.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final boolean d(List<? extends ResolveInfo> appLists, ResolveInfo instant) {
        Iterator<? extends ResolveInfo> it = appLists.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().activityInfo.packageName, instant.activityInfo.packageName)) {
                return true;
            }
        }
        return false;
    }
}
