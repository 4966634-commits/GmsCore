package com.oplus.aiunit.vision;

import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.WindowCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.baseview.base.COUIBaseActivity;
import com.oplus.aiunit.vision.m38;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0002\u0007\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0019j\b\u0012\u0004\u0012\u00020\r`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0019j\b\u0012\u0004\u0012\u00020\r`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0019j\b\u0012\u0004\u0012\u00020\r`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/es;", "", "Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "activity", "<init>", "(Lcom/coui/appcompat/baseview/base/COUIBaseActivity;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "", "requestCode", "", "", "permissions", "", "grantResults", "d", "(I[Ljava/lang/String;[I)V", "Landroid/view/MenuItem;", "item", "c", "(Landroid/view/MenuItem;)V", "e", "Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "permissionNotGrantedList", "permissionRequestList", "permissionRationaleList", "Lcom/oplus/aiunit/vision/es$b;", "Lcom/oplus/aiunit/vision/es$b;", "observer", "f", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityDelegate.kt\ncom/coui/appcompat/baseview/delegate/ActivityDelegate\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n37#2,2:201\n1855#3,2:203\n1855#3,2:205\n*S KotlinDebug\n*F\n+ 1 ActivityDelegate.kt\ncom/coui/appcompat/baseview/delegate/ActivityDelegate\n*L\n87#1:201,2\n101#1:203,2\n118#1:205,2\n*E\n"})
/* loaded from: classes9.dex */
public final class es {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final COUIBaseActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> permissionNotGrantedList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> permissionRequestList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<String> permissionRationaleList;

    /* renamed from: e, reason: from kotlin metadata */
    public b observer;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/es$b;", "Lcom/oplus/aiunit/vision/m38$a;", "Lcom/coui/appcompat/baseview/base/COUIBaseActivity;", "activity", "<init>", "(Lcom/coui/appcompat/baseview/base/COUIBaseActivity;)V", "", "foldStatus", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", Name.REFER, "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements m38.a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<COUIBaseActivity> reference;

        public b(@NotNull COUIBaseActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.reference = new WeakReference<>(activity);
        }

        @Override // com.oplus.aiunit.vision.m38.a
        public void a(int foldStatus) {
            COUIBaseActivity cOUIBaseActivity = this.reference.get();
            if (cOUIBaseActivity != null) {
                cOUIBaseActivity.setRequestedOrientation(cOUIBaseActivity.na(foldStatus));
                cOUIBaseActivity.qa(foldStatus);
            }
        }
    }

    public es(@NotNull COUIBaseActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.permissionNotGrantedList = new ArrayList<>();
        this.permissionRequestList = new ArrayList<>();
        this.permissionRationaleList = new ArrayList<>();
    }

    public final void a() {
        int iOa = this.activity.oa();
        if (iOa == 0) {
            fim.d(this.activity);
            ActionBar supportActionBar = this.activity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(this.activity.pa());
            }
        } else if (iOa == 1) {
            WindowCompat.setDecorFitsSystemWindows(this.activity.getWindow(), false);
            this.activity.getWindow().setStatusBarColor(0);
        }
        jh2.i().b(this.activity);
        if (this.activity.ma()) {
            m38 m38Var = m38.a;
            m38Var.d(this.activity);
            if (m38Var.e()) {
                COUIBaseActivity cOUIBaseActivity = this.activity;
                cOUIBaseActivity.setRequestedOrientation(cOUIBaseActivity.na(m38Var.c()));
                b bVar = new b(this.activity);
                this.observer = bVar;
                m38Var.f(bVar);
            }
        }
    }

    public final void b() {
        if (this.activity.ma()) {
            m38 m38Var = m38.a;
            if (m38Var.e()) {
                b bVar = this.observer;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("observer");
                    bVar = null;
                }
                m38Var.h(bVar);
            }
        }
    }

    public final void c(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            this.activity.finish();
        }
    }

    public final void d(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 1000) {
            if (!(grantResults.length == 0)) {
                ArrayList<String> arrayList = new ArrayList<>();
                ArrayList<String> arrayList2 = new ArrayList<>();
                int length = permissions.length;
                for (int i = 0; i < length; i++) {
                    if (grantResults[i] == 0) {
                        arrayList.add(permissions[i]);
                    } else {
                        arrayList2.add(permissions[i]);
                    }
                }
                this.activity.ra(arrayList);
                this.activity.sa(arrayList2);
            }
        }
        e();
    }

    public final void e() {
        this.activity.ta(this.permissionRationaleList);
    }
}
