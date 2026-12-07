package com.oplus.aiunit.vision;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/wuh;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/w2n;", "sections", "palette", "", "b", "(Ljava/util/List;Ljava/lang/Object;)V", "Landroid/view/View;", "views", "", "visible", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSectionRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionRenderer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/render/SectionRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n1869#2,2:30\n1869#2,2:32\n*S KotlinDebug\n*F\n+ 1 SectionRenderer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/render/SectionRenderer\n*L\n8#1:30,2\n22#1:32,2\n*E\n"})
/* loaded from: classes2.dex */
public final class wuh {

    @NotNull
    public static final wuh a = new wuh();

    public final void a(List<? extends View> views, boolean visible) {
        int i = visible ? 0 : 8;
        for (View view : views) {
            if (view.getVisibility() != i) {
                view.setVisibility(i);
            }
        }
    }

    public final void b(@NotNull List<TemplateUiSection> sections, @Nullable Object palette) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        for (TemplateUiSection templateUiSection : sections) {
            boolean zBooleanValue = templateUiSection.h().invoke(palette).booleanValue();
            a.a(templateUiSection.g(), zBooleanValue);
            if (zBooleanValue) {
                templateUiSection.f().invoke(palette);
                Function1<Object, Boolean> function1I = templateUiSection.i();
                if (function1I != null) {
                    Boolean boolInvoke = function1I.invoke(palette);
                    boolInvoke.booleanValue();
                    Function1<Boolean, Unit> function1E = templateUiSection.e();
                    if (function1E != null) {
                        function1E.invoke(boolInvoke);
                    }
                }
            }
        }
    }
}
