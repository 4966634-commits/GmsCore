package com.heytap.health.watchface.business.creation.category.template;

import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$previewPageChangeCallback$1;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/TemplateEditActivity$previewPageChangeCallback$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateEditActivity$previewPageChangeCallback$1 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ TemplateEditActivity i;

    public TemplateEditActivity$previewPageChangeCallback$1(TemplateEditActivity templateEditActivity) {
        this.i = templateEditActivity;
    }

    public static final void b(TemplateEditActivity templateEditActivity) {
        templateEditActivity.qd();
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        int j;
        this.i.currentPosition = position;
        ViewPager2 viewPager2 = null;
        if (this.i.previewAdapter != null) {
            TemplatePreviewAdapter templatePreviewAdapter = this.i.previewAdapter;
            if (templatePreviewAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter = null;
            }
            j = templatePreviewAdapter.getJ();
        } else {
            j = 0;
        }
        this.i.Cc().h2(this.i.ed(position, j));
        if (this.i.previewAdapter != null) {
            TemplatePreviewAdapter templatePreviewAdapter2 = this.i.previewAdapter;
            if (templatePreviewAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter2 = null;
            }
            templatePreviewAdapter2.onPageSelected(position);
            TemplateEditActivity templateEditActivity = this.i;
            TemplatePreviewAdapter templatePreviewAdapter3 = templateEditActivity.previewAdapter;
            if (templatePreviewAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAdapter");
                templatePreviewAdapter3 = null;
            }
            templateEditActivity.be(templatePreviewAdapter3.getJ());
            TemplateEditActivity.od(this.i, null, 1, null);
        }
        ViewPager2 viewPager22 = this.i.previewViewPager;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewPager");
        } else {
            viewPager2 = viewPager22;
        }
        final TemplateEditActivity templateEditActivity2 = this.i;
        viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.drm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditActivity$previewPageChangeCallback$1.b(templateEditActivity2);
            }
        });
    }
}
